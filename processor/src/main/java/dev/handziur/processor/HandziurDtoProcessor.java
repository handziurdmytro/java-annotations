package dev.handziur.processor;

import dev.handziur.processor.annotations.HandziurDto;
import dev.handziur.processor.annotations.HandziurLength;
import dev.handziur.processor.annotations.HandziurNotNull;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.tools.JavaFileObject;
import java.io.PrintWriter;
import java.util.Set;

@SupportedAnnotationTypes("dev.handziur.processor.annotations.HandziurDto")
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class HandziurDtoProcessor extends AbstractProcessor {

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(HandziurDto.class)) {
            if (element.getKind() == ElementKind.CLASS) {
                processClassGeneration((TypeElement) element);
            }
        }
        return true;
    }

    private void processClassGeneration(TypeElement classElement) {
        String packageName = processingEnv.getElementUtils().getPackageOf(classElement).getQualifiedName().toString();
        HandziurDto annotation = classElement.getAnnotation(HandziurDto.class);
        String generatedClassName = annotation.value();

        try {
            JavaFileObject sourceFile = processingEnv.getFiler().createSourceFile(packageName + "." + generatedClassName);
            try (PrintWriter writer = new PrintWriter(sourceFile.openWriter())) {
                writer.println("package " + packageName + ";");
                writer.println();
                writer.println("import dev.handziur.processor.annotations.HandziurNotNull;");
                writer.println("import dev.handziur.processor.annotations.HandziurLength;");
                writer.println();
                writer.println("public class " + generatedClassName + " {");
                writer.println();

                for (Element e : classElement.getEnclosedElements()) {
                    if (e.getKind() == ElementKind.FIELD) {
                        VariableElement field = (VariableElement) e;
                        String fieldName = field.getSimpleName().toString();
                        String fieldType = field.asType().toString();

                        HandziurNotNull notNullNode = field.getAnnotation(HandziurNotNull.class);
                        if (notNullNode != null) {
                            writer.println("    @HandziurNotNull(message = \"" + notNullNode.message() + "\")");
                        }

                        HandziurLength lengthNode = field.getAnnotation(HandziurLength.class);
                        if (lengthNode != null) {
                            writer.println("    @HandziurLength(min = " + lengthNode.min() + ", max = " + lengthNode.max() + ", message = \"" + lengthNode.message() + "\")");
                        }

                        writer.println("    private " + fieldType + " " + fieldName + ";");
                        writer.println();
                        
                        String capitalizedName = fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
                        
                        writer.println("    public " + fieldType + " get" + capitalizedName + "() {");
                        writer.println("        return this." + fieldName + ";");
                        writer.println("    }");
                        writer.println();
                        writer.println("    public void set" + capitalizedName + "(" + fieldType + " " + fieldName + ") {");
                        writer.println("        this." + fieldName + " = " + fieldName + ";");
                        writer.println("    }");
                        writer.println();
                    }
                }
                writer.println("}");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
