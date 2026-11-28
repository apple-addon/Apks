package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Builder {
    java.lang.String[] buildCommand;
    org.bytedeco.javacpp.tools.ClassScanner classScanner;
    boolean clean;
    org.bytedeco.javacpp.tools.CommandExecutor commandExecutor;
    boolean compile;
    java.util.Collection<java.lang.String> compilerOptions;
    java.io.File configDirectory;
    boolean copyLibs;
    boolean copyResources;
    boolean deleteJniFiles;
    java.lang.String encoding;
    java.util.Map<java.lang.String, java.lang.String> environmentVariables;
    boolean generate;
    boolean header;
    java.lang.String jarPrefix;
    final org.bytedeco.javacpp.tools.Logger logger;
    java.io.File outputDirectory;
    java.lang.String outputName;
    java.util.Properties properties;
    java.io.File workingDirectory;



    public Builder() {
            r1 = this;
            java.lang.Class<org.bytedeco.javacpp.tools.Builder> r0 = org.bytedeco.javacpp.tools.Builder.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            r1.<init>(r0)
            return
    }

    public Builder(org.bytedeco.javacpp.tools.Logger r5) {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.encoding = r0
            r4.outputDirectory = r0
            r4.outputName = r0
            r4.configDirectory = r0
            r4.jarPrefix = r0
            r1 = 0
            r4.clean = r1
            r2 = 1
            r4.generate = r2
            r4.compile = r2
            r4.deleteJniFiles = r2
            r4.header = r1
            r4.copyLibs = r1
            r4.copyResources = r1
            r4.properties = r0
            r4.classScanner = r0
            r4.buildCommand = r0
            r4.workingDirectory = r0
            r4.environmentVariables = r0
            r4.compilerOptions = r0
            r4.commandExecutor = r0
            r4.logger = r5
            java.lang.String r0 = "org.bytedeco.javacpp.loadlibraries"
            java.lang.String r1 = "false"
            java.lang.System.setProperty(r0, r1)
            java.util.Properties r0 = org.bytedeco.javacpp.Loader.loadProperties()
            r4.properties = r0
            org.bytedeco.javacpp.tools.ClassScanner r0 = new org.bytedeco.javacpp.tools.ClassScanner
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            org.bytedeco.javacpp.tools.UserClassLoader r2 = new org.bytedeco.javacpp.tools.UserClassLoader
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r3 = r3.getContextClassLoader()
            r2.<init>(r3)
            r0.<init>(r5, r1, r2)
            r4.classScanner = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4.compilerOptions = r0
            org.bytedeco.javacpp.tools.CommandExecutor r0 = new org.bytedeco.javacpp.tools.CommandExecutor
            r0.<init>(r5)
            r4.commandExecutor = r0
            return
    }

    public static void main(java.lang.String[] r19) throws java.lang.Exception {
            r0 = r19
            r1 = 2
            r2 = 1
            org.bytedeco.javacpp.tools.Builder r3 = new org.bytedeco.javacpp.tools.Builder
            r3.<init>()
            r4 = 0
            r5 = 0
            r8 = r4
            r9 = r8
            r10 = r9
            r6 = r5
            r7 = r6
        L10:
            int r11 = r0.length
            java.lang.String r12 = "java.class.path"
            r13 = 46
            java.lang.String r14 = "-cp"
            if (r8 >= r11) goto L2af
            java.lang.String r11 = "-help"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto L2d
            java.lang.String r11 = "--help"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L33
        L2d:
            r16 = r1
            r17 = r2
            goto L2a0
        L33:
            java.lang.String r11 = "-classpath"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto L4f
            r11 = r0[r8]
            boolean r11 = r14.equals(r11)
            if (r11 != 0) goto L4f
            java.lang.String r11 = "-lib"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L55
        L4f:
            r16 = r1
            r17 = r2
            goto L298
        L55:
            java.lang.String r11 = "-encoding"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L6b
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.encoding(r11)
        L65:
            r16 = r1
            r17 = r2
            goto L2a6
        L6b:
            java.lang.String r11 = "-d"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L7c
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.outputDirectory(r11)
            goto L65
        L7c:
            java.lang.String r11 = "-o"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L8d
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.outputName(r11)
            goto L65
        L8d:
            java.lang.String r11 = "-clean"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L9b
            r3.clean(r2)
            goto L65
        L9b:
            java.lang.String r11 = "-nocpp"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto Laf
            java.lang.String r11 = "-nogenerate"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto Lb5
        Laf:
            r16 = r1
            r17 = r2
            goto L294
        Lb5:
            java.lang.String r11 = "-cpp"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 != 0) goto Lc9
            java.lang.String r11 = "-nocompile"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto Lcf
        Lc9:
            r16 = r1
            r17 = r2
            goto L290
        Lcf:
            java.lang.String r11 = "-nodelete"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto Ldd
            r3.deleteJniFiles(r4)
            goto L65
        Ldd:
            java.lang.String r11 = "-header"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto Lec
            r3.header(r2)
            goto L65
        Lec:
            java.lang.String r11 = "-copylibs"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto Lfb
            r3.copyLibs(r2)
            goto L65
        Lfb:
            java.lang.String r11 = "-copyresources"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L10a
            r3.copyResources(r2)
            goto L65
        L10a:
            java.lang.String r11 = "-configdir"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L11c
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.configDirectory(r11)
            goto L65
        L11c:
            java.lang.String r11 = "-jarprefix"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L12e
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.jarPrefix(r11)
            goto L65
        L12e:
            java.lang.String r11 = "-properties"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L140
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.properties(r11)
            goto L65
        L140:
            java.lang.String r11 = "-propertyfile"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L152
            int r8 = r8 + r2
            r11 = r0[r8]
            r3.propertyFile(r11)
            goto L65
        L152:
            r11 = r0[r8]
            java.lang.String r15 = "-D"
            boolean r11 = r11.startsWith(r15)
            if (r11 == 0) goto L173
            r11 = r0[r8]
            int r11 = r11.length()
            if (r11 <= r1) goto L16b
            r11 = r0[r8]
            java.lang.String r11 = r11.substring(r1)
            goto L16e
        L16b:
            int r8 = r8 + r2
            r11 = r0[r8]
        L16e:
            r3.property(r11)
            goto L65
        L173:
            java.lang.String r11 = "-Xcompiler"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L189
            int r8 = r8 + r2
            r11 = r0[r8]
            java.lang.String[] r11 = new java.lang.String[]{r11}
            r3.compilerOptions(r11)
            goto L65
        L189:
            java.lang.String r11 = "-clear"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L19a
            r16 = r1
            r9 = r2
            r17 = r9
            goto L2a6
        L19a:
            java.lang.String r11 = "-mod"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L1a9
            int r8 = r8 + r2
            r6 = r0[r8]
            goto L65
        L1a9:
            java.lang.String r11 = "-exec"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L1be
            int r8 = r8 + r2
            int r7 = r0.length
            java.lang.Object[] r7 = java.util.Arrays.copyOfRange(r0, r8, r7)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r8 = r0.length
            goto L65
        L1be:
            java.lang.String r11 = "-print"
            r15 = r0[r8]
            boolean r11 = r11.equals(r15)
            if (r11 == 0) goto L1cd
            int r8 = r8 + r2
            r5 = r0[r8]
            goto L65
        L1cd:
            r11 = r0[r8]
            java.lang.String r15 = "-"
            boolean r11 = r11.startsWith(r15)
            if (r11 == 0) goto L1f9
            org.bytedeco.javacpp.tools.Logger r11 = r3.logger
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Invalid option \""
            r12.<init>(r13)
            r13 = r0[r8]
            r12.append(r13)
            java.lang.String r13 = "\""
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.error(r12)
            printHelp()
            java.lang.System.exit(r2)
            goto L65
        L1f9:
            r10 = r0[r8]
            java.lang.String r11 = ".java"
            boolean r11 = r10.endsWith(r11)
            if (r11 == 0) goto L282
            java.util.ArrayList r11 = new java.util.ArrayList
            java.lang.String r15 = "javac"
            java.lang.String[] r14 = new java.lang.String[]{r15, r14}
            java.util.List r14 = java.util.Arrays.asList(r14)
            r11.<init>(r14)
            java.lang.String r12 = java.lang.System.getProperty(r12)
            org.bytedeco.javacpp.tools.ClassScanner r14 = r3.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r14 = r14.getClassLoader()
            java.lang.String[] r14 = r14.getPaths()
            int r15 = r14.length
            r16 = r1
            r1 = r4
        L224:
            if (r1 >= r15) goto L23a
            r17 = r2
            r2 = r14[r1]
            java.lang.StringBuilder r12 = G3.f.c(r12)
            java.lang.String r4 = java.io.File.pathSeparator
            java.lang.String r12 = J3.B.a(r12, r4, r2)
            int r1 = r1 + 1
            r2 = r17
            r4 = 0
            goto L224
        L23a:
            r17 = r2
            r11.add(r12)
            r11.add(r10)
            org.bytedeco.javacpp.tools.CommandExecutor r1 = r3.commandExecutor
            java.io.File r2 = r3.workingDirectory
            java.util.Map<java.lang.String, java.lang.String> r4 = r3.environmentVariables
            int r1 = r1.executeCommand(r11, r2, r4)
            if (r1 != 0) goto L266
            char r1 = java.io.File.separatorChar
            java.lang.String r1 = r10.replace(r1, r13)
            r2 = 47
            java.lang.String r1 = r1.replace(r2, r13)
            int r2 = r10.length()
            int r2 = r2 + (-5)
            r4 = 0
            java.lang.String r10 = r1.substring(r4, r2)
            goto L286
        L266:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not compile "
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r3 = ": "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L282:
            r16 = r1
            r17 = r2
        L286:
            java.lang.String[] r1 = new java.lang.String[]{r10}
            r3.classesOrPackages(r1)
            r10 = r17
            goto L2a6
        L290:
            r3.compile(r4)
            goto L2a6
        L294:
            r3.generate(r4)
            goto L2a6
        L298:
            int r8 = r8 + 1
            r1 = r0[r8]
            r3.classPaths(r1)
            goto L2a6
        L2a0:
            printHelp()
            java.lang.System.exit(r4)
        L2a6:
            int r8 = r8 + 1
            r1 = r16
            r2 = r17
            r4 = 0
            goto L10
        L2af:
            r16 = r1
            r17 = r2
            if (r9 == 0) goto L2b8
            org.bytedeco.javacpp.Loader.clearCacheDir()
        L2b8:
            if (r5 == 0) goto L2f9
            org.bytedeco.javacpp.tools.ClassScanner r0 = r3.classScanner
            java.util.Collection r0 = r0.getClasses()
            int r1 = r0.size()
            java.lang.Class[] r1 = new java.lang.Class[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            java.lang.Class[] r0 = (java.lang.Class[]) r0
            java.util.Properties r1 = r3.properties
            r2 = r17
            org.bytedeco.javacpp.ClassProperties r0 = org.bytedeco.javacpp.Loader.loadProperties(r0, r1, r2)
            boolean r1 = r3.header
            r3.includeJavaPaths(r0, r1)
            java.util.List r0 = r0.get(r5)
            java.util.Iterator r0 = r0.iterator()
        L2e1:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f3
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.io.PrintStream r2 = java.lang.System.out
            r2.println(r1)
            goto L2e1
        L2f3:
            r18 = 0
            java.lang.System.exit(r18)
            goto L303
        L2f9:
            if (r9 != 0) goto L303
            if (r10 != 0) goto L303
            printHelp()
            java.lang.System.exit(r16)
        L303:
            java.io.File[] r0 = r3.build()
            org.bytedeco.javacpp.tools.ClassScanner r1 = r3.classScanner
            java.util.Collection r1 = r1.getClasses()
            if (r6 == 0) goto L36a
            java.util.Iterator r2 = r1.iterator()
            java.lang.Object r2 = r2.next()
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.Package r2 = r2.getPackage()
            java.lang.String r2 = r2.getName()
            java.lang.String r4 = "open module "
            java.lang.String r5 = "."
            java.lang.StringBuilder r4 = H.C1151a.h(r4, r2, r5)
            java.util.Properties r5 = r3.properties
            java.lang.String r8 = "platform"
            java.lang.String r5 = r5.getProperty(r8)
            r8 = 45
            java.lang.String r5 = r5.replace(r8, r13)
            r4.append(r5)
            java.lang.String r5 = " {\n  requires transitive "
            java.lang.String r8 = ";\n}\n"
            java.lang.String r2 = F9.k.c(r4, r5, r2, r8)
            r4 = 0
            java.lang.String[] r5 = new java.lang.String[r4]
            java.nio.file.Path r5 = java.nio.file.Paths.get(r6, r5)
            java.nio.file.Path r6 = r5.getParent()
            if (r6 == 0) goto L354
            java.nio.file.attribute.FileAttribute[] r8 = new java.nio.file.attribute.FileAttribute[r4]
            java.nio.file.Files.createDirectories(r6, r8)
        L354:
            byte[] r2 = r2.getBytes()
            r6 = r16
            java.nio.file.OpenOption[] r6 = new java.nio.file.OpenOption[r6]
            java.nio.file.StandardOpenOption r8 = java.nio.file.StandardOpenOption.CREATE
            r6[r4] = r8
            java.nio.file.StandardOpenOption r8 = java.nio.file.StandardOpenOption.TRUNCATE_EXISTING
            r17 = 1
            r6[r17] = r8
            java.nio.file.Files.write(r5, r2, r6)
            goto L36b
        L36a:
            r4 = 0
        L36b:
            if (r0 == 0) goto L3d1
            int r0 = r0.length
            if (r0 <= 0) goto L3d1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L3d1
            if (r7 == 0) goto L3d1
            java.util.Iterator r0 = r1.iterator()
            java.lang.Object r0 = r0.next()
            java.lang.Class r0 = (java.lang.Class) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            java.lang.String r2 = "java"
            java.lang.String[] r2 = new java.lang.String[]{r2, r14}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            java.lang.String r2 = java.lang.System.getProperty(r12)
            org.bytedeco.javacpp.tools.ClassScanner r5 = r3.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r5 = r5.getClassLoader()
            java.lang.String[] r5 = r5.getPaths()
            int r6 = r5.length
        L3a0:
            if (r4 >= r6) goto L3b3
            r8 = r5[r4]
            java.lang.StringBuilder r2 = G3.f.c(r2)
            java.lang.String r9 = java.io.File.pathSeparator
            java.lang.String r2 = J3.B.a(r2, r9, r8)
            r17 = 1
            int r4 = r4 + 1
            goto L3a0
        L3b3:
            r1.add(r2)
            java.lang.String r0 = r0.getCanonicalName()
            r1.add(r0)
            java.util.List r0 = java.util.Arrays.asList(r7)
            r1.addAll(r0)
            org.bytedeco.javacpp.tools.CommandExecutor r0 = r3.commandExecutor
            java.io.File r2 = r3.workingDirectory
            java.util.Map<java.lang.String, java.lang.String> r3 = r3.environmentVariables
            int r0 = r0.executeCommand(r1, r2, r3)
            java.lang.System.exit(r0)
        L3d1:
            return
    }

    public static void printHelp() {
            java.lang.Class<org.bytedeco.javacpp.tools.Builder> r0 = org.bytedeco.javacpp.tools.Builder.class
            java.lang.Package r0 = r0.getPackage()
            java.lang.String r0 = r0.getImplementationVersion()
            if (r0 != 0) goto Le
            java.lang.String r0 = "unknown"
        Le:
            java.io.PrintStream r1 = java.lang.System.out
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "JavaCPP version "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "\nCopyright (C) 2011-2022 Samuel Audet <samuel.audet@gmail.com>\nProject site: https://github.com/bytedeco/javacpp"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.println(r0)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "Usage: java -jar javacpp.jar [options] [class or package (suffixed with .* or .**)] [commands]"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "where options include:"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -classpath <path>      Load user classes from path"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -encoding <name>       Character encoding used for input and output files"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -d <directory>         Output all generated files to directory"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -o <name>              Output everything in a file named after given name"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -clean                 Delete the output directory before generating anything in it"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -nogenerate            Do not try to generate C++ source files, only try to parse header files"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -nocompile             Do not compile or delete the generated C++ source files"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -nodelete              Do not delete generated C++ JNI files after compilation"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -header                Generate header file with declarations of callbacks functions"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -copylibs              Copy to output directory dependent libraries (link and preload)"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -copyresources         Copy to output directory resources listed in properties"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -configdir <directory> Also create config files for GraalVM native-image in directory"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -jarprefix <prefix>    Also create a JAR file named \"<prefix>-<platform>.jar\""
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -properties <resource> Load all platform properties from resource"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -propertyfile <file>   Load all platform properties from file"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -D<property>=<value>   Set platform property to value"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -Xcompiler <option>    Pass option directly to compiler"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "and where optional commands include:"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -clear                 Before doing anything else, delete all files from the cache"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -mod <file>            Output a module-info.java file for native JAR where module name is the package of the first class"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -exec [args...]        After build, call java command on the first class"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "    -print <property>      Print the given platform property, for example, \"platform.includepath\", and exit"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = "                           \"platform.includepath\" has jni.h, jni_md.h, etc, and \"platform.linkpath\", the jvm library"
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            r0.println()
            return
    }

    public org.bytedeco.javacpp.tools.Builder addProperty(java.lang.String r8, java.lang.String... r9) {
            r7 = this;
            if (r9 == 0) goto L3f
            int r0 = r9.length
            if (r0 <= 0) goto L3f
            java.util.Properties r0 = r7.properties
            java.lang.String r1 = "platform.path.separator"
            java.lang.String r0 = r0.getProperty(r1)
            java.util.Properties r1 = r7.properties
            java.lang.String r2 = ""
            java.lang.String r1 = r1.getProperty(r8, r2)
            int r2 = r9.length
            r3 = 0
        L17:
            if (r3 >= r2) goto L3a
            r4 = r9[r3]
            java.lang.StringBuilder r5 = G3.f.c(r1)
            int r6 = r1.length()
            if (r6 == 0) goto L30
            boolean r1 = r1.endsWith(r0)
            if (r1 == 0) goto L2c
            goto L30
        L2c:
            java.lang.String r4 = A.c.d(r0, r4)
        L30:
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            int r3 = r3 + 1
            goto L17
        L3a:
            java.util.Properties r9 = r7.properties
            r9.setProperty(r8, r1)
        L3f:
            return r7
    }

    public java.io.File[] build() throws java.io.IOException, java.lang.InterruptedException, org.bytedeco.javacpp.tools.ParserException {
            r26 = this;
            r1 = r26
            java.lang.String[] r0 = r1.buildCommand
            java.lang.String r2 = "platform.link"
            java.lang.String r3 = "platform.preload"
            java.lang.String r4 = "Could not load platform properties for "
            java.lang.String r5 = ""
            r7 = 1
            if (r0 == 0) goto L1f9
            int r9 = r0.length
            if (r9 <= 0) goto L1f9
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.Properties r9 = r1.properties
            java.lang.String r10 = "platform.buildpath"
            java.lang.String r9 = r9.getProperty(r10, r5)
            java.util.Properties r10 = r1.properties
            java.lang.String r11 = "platform.linkresource"
            java.lang.String r10 = r10.getProperty(r11, r5)
            java.util.Properties r11 = r1.properties
            java.lang.String r12 = "platform.buildresource"
            java.lang.String r11 = r11.getProperty(r12, r5)
            java.util.Properties r12 = r1.properties
            java.lang.String r13 = "platform.path.separator"
            java.lang.String r12 = r12.getProperty(r13)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            org.bytedeco.javacpp.tools.ClassScanner r14 = r1.classScanner
            java.util.Collection r14 = r14.getClasses()
            java.util.Iterator r14 = r14.iterator()
            r15 = 0
        L46:
            boolean r16 = r14.hasNext()
            if (r16 == 0) goto L8e
            java.lang.Object r16 = r14.next()
            r8 = r16
            java.lang.Class r8 = (java.lang.Class) r8
            java.lang.Class r6 = org.bytedeco.javacpp.Loader.getEnclosingClass(r8)
            if (r6 == r8) goto L5b
            goto L46
        L5b:
            java.util.Properties r6 = r1.properties
            org.bytedeco.javacpp.ClassProperties r15 = org.bytedeco.javacpp.Loader.loadProperties(r8, r6, r7)
            boolean r6 = r15.isLoaded()
            if (r6 != 0) goto L7b
            org.bytedeco.javacpp.tools.Logger r6 = r1.logger
            r18 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r4)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.warn(r7)
            goto L8b
        L7b:
            r18 = r7
            java.util.List r6 = r15.get(r3)
            r13.addAll(r6)
            java.util.List r6 = r15.get(r2)
            r13.addAll(r6)
        L8b:
            r7 = r18
            goto L46
        L8e:
            r18 = r7
            if (r15 != 0) goto L99
            org.bytedeco.javacpp.ClassProperties r15 = new org.bytedeco.javacpp.ClassProperties
            java.util.Properties r2 = r1.properties
            r15.<init>(r2)
        L99:
            boolean r2 = r1.header
            r1.includeJavaPaths(r15, r2)
            java.util.Map<java.lang.String, java.lang.String> r2 = r1.environmentVariables
            if (r2 != 0) goto La9
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.environmentVariables = r2
        La9:
            java.util.Set r2 = r15.entrySet()
            java.util.Iterator r2 = r2.iterator()
        Lb1:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L108
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.toUpperCase()
            r6 = 46
            r7 = 95
            java.lang.String r4 = r4.replace(r6, r7)
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r3 = r3.iterator()
            r6 = r5
        Lda:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L102
            java.lang.Object r7 = r3.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.StringBuilder r8 = G3.f.c(r6)
            int r13 = r6.length()
            if (r13 <= 0) goto Lfa
            boolean r6 = r6.endsWith(r12)
            if (r6 != 0) goto Lfa
            java.lang.String r7 = A.c.d(r12, r7)
        Lfa:
            r8.append(r7)
            java.lang.String r6 = r8.toString()
            goto Lda
        L102:
            java.util.Map<java.lang.String, java.lang.String> r3 = r1.environmentVariables
            r3.put(r4, r6)
            goto Lb1
        L108:
            java.lang.String r2 = java.io.File.pathSeparator
            java.lang.String r2 = r9.replace(r12, r2)
            int r3 = r2.length()
            if (r3 > 0) goto L11a
            int r3 = r11.length()
            if (r3 <= 0) goto L1de
        L11a:
            java.lang.String[] r3 = r11.split(r12)
            int r4 = r3.length
            r5 = 0
        L120:
            if (r5 >= r4) goto L1bd
            r6 = r3[r5]
            java.io.File[] r6 = org.bytedeco.javacpp.Loader.cacheResources(r6)
            int r7 = r6.length
            r8 = 0
        L12a:
            if (r8 >= r7) goto L1b7
            r9 = r6[r8]
            java.lang.String r11 = org.bytedeco.javacpp.Loader.getCanonicalPath(r9)
            int r13 = r2.length()
            if (r13 <= 0) goto L144
            java.lang.String r13 = java.io.File.pathSeparator
            boolean r14 = r2.endsWith(r13)
            if (r14 != 0) goto L144
            java.lang.String r2 = A.c.d(r2, r13)
        L144:
            java.lang.String r2 = A.c.d(r2, r11)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.String[] r14 = r10.split(r12)
            r19 = r2
            int r2 = r14.length
            r20 = r3
            r3 = 0
        L157:
            if (r3 >= r2) goto L188
            r21 = r14[r3]
            r22 = r2
            java.io.File[] r2 = org.bytedeco.javacpp.Loader.cacheResources(r21)
            r21 = r3
            int r3 = r2.length
            r23 = r2
            r2 = 0
        L167:
            if (r2 >= r3) goto L183
            r24 = r23[r2]
            r25 = r2
            java.lang.String r2 = org.bytedeco.javacpp.Loader.getCanonicalPath(r24)
            boolean r24 = r2.startsWith(r11)
            if (r24 == 0) goto L180
            boolean r24 = r2.equals(r11)
            if (r24 != 0) goto L180
            r13.add(r2)
        L180:
            int r2 = r25 + 1
            goto L167
        L183:
            int r3 = r21 + 1
            r2 = r22
            goto L157
        L188:
            java.io.File[] r2 = r9.listFiles()
            if (r2 == 0) goto L1af
            int r3 = r2.length
            r9 = 0
        L190:
            if (r9 >= r3) goto L1af
            r11 = r2[r9]
            java.lang.String r11 = r11.getAbsolutePath()
            int r14 = r13.size()
            java.lang.String[] r14 = new java.lang.String[r14]
            java.lang.Object[] r14 = r13.toArray(r14)
            java.lang.String[] r14 = (java.lang.String[]) r14
            r21 = r2
            r2 = 0
            org.bytedeco.javacpp.Loader.createLibraryLink(r11, r15, r2, r14)
            int r9 = r9 + 1
            r2 = r21
            goto L190
        L1af:
            int r8 = r8 + 1
            r2 = r19
            r3 = r20
            goto L12a
        L1b7:
            r20 = r3
            int r5 = r5 + 1
            goto L120
        L1bd:
            int r3 = r2.length()
            if (r3 <= 0) goto L1de
            java.util.Map<java.lang.String, java.lang.String> r3 = r1.environmentVariables
            if (r3 != 0) goto L1ce
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r1.environmentVariables = r3
        L1ce:
            java.util.Map<java.lang.String, java.lang.String> r3 = r1.environmentVariables
            java.lang.String r4 = "BUILD_PATH"
            r3.put(r4, r2)
            java.util.Map<java.lang.String, java.lang.String> r2 = r1.environmentVariables
            java.lang.String r3 = "BUILD_PATH_SEPARATOR"
            java.lang.String r4 = java.io.File.pathSeparator
            r2.put(r3, r4)
        L1de:
            org.bytedeco.javacpp.tools.CommandExecutor r2 = r1.commandExecutor
            java.io.File r3 = r1.workingDirectory
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.environmentVariables
            int r0 = r2.executeCommand(r0, r3, r1)
            if (r0 != 0) goto L1ed
            r16 = 0
            return r16
        L1ed:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Process exited with an error: "
            java.lang.String r0 = F9.c.a(r0, r2)
            r1.<init>(r0)
            throw r1
        L1f9:
            r18 = r7
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            org.bytedeco.javacpp.tools.ClassScanner r0 = r1.classScanner
            java.util.Collection r0 = r0.getClasses()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L236
            java.lang.String r0 = r1.outputName
            if (r0 == 0) goto L233
            java.lang.String r8 = "jnijavacpp"
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto L233
            java.lang.String r0 = r1.outputName
            r9 = r18
            r8 = 0
            java.io.File[] r0 = r1.generateAndCompile(r8, r0, r9, r9)
            if (r0 == 0) goto L236
            int r8 = r0.length
            if (r8 <= 0) goto L236
            java.util.List r0 = java.util.Arrays.asList(r0)
            r6.addAll(r0)
            goto L236
        L233:
            r16 = 0
            return r16
        L236:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            org.bytedeco.javacpp.tools.ClassScanner r0 = r1.classScanner
            java.util.Collection r0 = r0.getClasses()
            java.util.Iterator r10 = r0.iterator()
        L24a:
            boolean r0 = r10.hasNext()
            java.lang.String r11 = "#"
            if (r0 == 0) goto L3a3
            java.lang.Object r0 = r10.next()
            r12 = r0
            java.lang.Class r12 = (java.lang.Class) r12
            java.lang.Class r0 = org.bytedeco.javacpp.Loader.getEnclosingClass(r12)
            if (r0 == r12) goto L260
            goto L24a
        L260:
            java.util.Properties r0 = r1.properties
            r13 = 0
            org.bytedeco.javacpp.ClassProperties r14 = org.bytedeco.javacpp.Loader.loadProperties(r12, r0, r13)
            boolean r0 = r14.isLoaded()
            if (r0 == 0) goto L308
            java.lang.Class[] r0 = r12.getInterfaces()
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.lang.Class<org.bytedeco.javacpp.tools.BuildEnabled> r13 = org.bytedeco.javacpp.tools.BuildEnabled.class
            boolean r0 = r0.contains(r13)
            if (r0 == 0) goto L2b0
            java.lang.Object r0 = r12.newInstance()     // Catch: java.lang.Throwable -> L291
            org.bytedeco.javacpp.tools.BuildEnabled r0 = (org.bytedeco.javacpp.tools.BuildEnabled) r0     // Catch: java.lang.Throwable -> L291
            org.bytedeco.javacpp.tools.Logger r13 = r1.logger     // Catch: java.lang.Throwable -> L291
            java.util.Properties r15 = r1.properties     // Catch: java.lang.Throwable -> L291
            r19 = r10
            java.lang.String r10 = r1.encoding     // Catch: java.lang.Throwable -> L28f
            r0.init(r13, r15, r10)     // Catch: java.lang.Throwable -> L28f
            goto L2b2
        L28f:
            r0 = move-exception
            goto L294
        L291:
            r0 = move-exception
            r19 = r10
        L294:
            org.bytedeco.javacpp.tools.Logger r10 = r1.logger
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r15 = "Could not create an instance of "
            r13.<init>(r15)
            r13.append(r12)
            java.lang.String r15 = ": "
            r13.append(r15)
            r13.append(r0)
            java.lang.String r0 = r13.toString()
            r10.warn(r0)
            goto L2b2
        L2b0:
            r19 = r10
        L2b2:
            java.lang.String r0 = "global"
            java.lang.String r0 = r14.getProperty(r0)
            if (r0 == 0) goto L30a
            java.lang.String r10 = r12.getName()
            boolean r10 = r10.equals(r0)
            if (r10 != 0) goto L30a
            org.bytedeco.javacpp.tools.ClassScanner r10 = r1.classScanner
            java.util.Collection r10 = r10.getClasses()
            java.util.Iterator r10 = r10.iterator()
            r11 = 0
        L2cf:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto L2e5
            java.lang.Object r13 = r10.next()
            java.lang.Class r13 = (java.lang.Class) r13
            java.lang.String r13 = r13.getName()
            boolean r13 = r13.equals(r0)
            r11 = r11 | r13
            goto L2cf
        L2e5:
            boolean r0 = r1.generate
            if (r0 == 0) goto L2f0
            if (r11 != 0) goto L2ec
            goto L2f0
        L2ec:
            r10 = r19
            goto L24a
        L2f0:
            org.bytedeco.javacpp.tools.ClassScanner r0 = r1.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r0 = r0.getClassLoader()
            java.lang.String[] r0 = r0.getPaths()
            java.io.File[] r0 = r1.parse(r0, r12)
            if (r0 == 0) goto L2ec
            java.util.List r0 = java.util.Arrays.asList(r0)
            r6.addAll(r0)
            goto L2ec
        L308:
            r19 = r10
        L30a:
            boolean r0 = r14.isLoaded()
            if (r0 != 0) goto L317
            java.util.Properties r0 = r1.properties
            r10 = 1
            org.bytedeco.javacpp.ClassProperties r14 = org.bytedeco.javacpp.Loader.loadProperties(r12, r0, r10)
        L317:
            boolean r0 = r14.isLoaded()
            if (r0 != 0) goto L32f
            org.bytedeco.javacpp.tools.Logger r0 = r1.logger
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r4)
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            r0.warn(r10)
            goto L2ec
        L32f:
            java.lang.String r0 = "platform.executable"
            java.util.List r0 = r14.get(r0)
            java.util.Iterator r10 = r0.iterator()
        L339:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L368
            java.lang.Object r12 = r10.next()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String[] r12 = r12.split(r11)
            r17 = 0
            r12 = r12[r17]
            java.lang.Object r13 = r8.get(r12)
            java.util.LinkedHashSet r13 = (java.util.LinkedHashSet) r13
            if (r13 != 0) goto L360
            r7.add(r12)
            java.util.LinkedHashSet r13 = new java.util.LinkedHashSet
            r13.<init>()
            r8.put(r12, r13)
        L360:
            java.util.List r12 = r14.getEffectiveClasses()
            r13.addAll(r12)
            goto L339
        L368:
            int r0 = r0.size()
            if (r0 <= 0) goto L370
            goto L2ec
        L370:
            java.lang.String r0 = r1.outputName
            if (r0 == 0) goto L375
            goto L37b
        L375:
            java.lang.String r0 = "platform.library"
            java.lang.String r0 = r14.getProperty(r0, r5)
        L37b:
            boolean r10 = r1.generate
            if (r10 == 0) goto L2ec
            int r10 = r0.length()
            if (r10 != 0) goto L387
            goto L2ec
        L387:
            java.lang.Object r10 = r9.get(r0)
            java.util.LinkedHashSet r10 = (java.util.LinkedHashSet) r10
            if (r10 != 0) goto L39a
            r7.add(r0)
            java.util.LinkedHashSet r10 = new java.util.LinkedHashSet
            r10.<init>()
            r9.put(r0, r10)
        L39a:
            java.util.List r0 = r14.getEffectiveClasses()
            r10.addAll(r0)
            goto L2ec
        L3a3:
            java.util.Iterator r0 = r7.iterator()
            r13 = 0
        L3a8:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L75f
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r7 = r8.get(r4)
            java.util.LinkedHashSet r7 = (java.util.LinkedHashSet) r7
            java.lang.Object r10 = r9.get(r4)
            java.util.LinkedHashSet r10 = (java.util.LinkedHashSet) r10
            java.lang.String r12 = "Copying "
            if (r7 == 0) goto L467
            int r10 = r7.size()
            java.lang.Class[] r10 = new java.lang.Class[r10]
            java.lang.Object[] r7 = r7.toArray(r10)
            java.lang.Class[] r7 = (java.lang.Class[]) r7
            java.util.Properties r10 = r1.properties
            r14 = 1
            org.bytedeco.javacpp.ClassProperties r10 = org.bytedeco.javacpp.Loader.loadProperties(r7, r10, r14)
            java.lang.String r14 = "platform.executable.prefix"
            java.lang.String r14 = r10.getProperty(r14, r5)
            java.lang.String r15 = "platform.executable.suffix"
            java.lang.String r15 = r10.getProperty(r15, r5)
            java.lang.String r14 = J3.C1334e.a(r14, r4, r15)
            java.lang.String r15 = "platform.executablepath"
            java.util.List r10 = r10.get(r15)
            java.util.Iterator r10 = r10.iterator()
        L3f1:
            boolean r15 = r10.hasNext()
            if (r15 == 0) goto L45f
            java.lang.Object r15 = r10.next()
            java.lang.String r15 = (java.lang.String) r15
            r19 = r0
            java.lang.String[] r0 = new java.lang.String[]{r14}
            java.nio.file.Path r0 = java.nio.file.Paths.get(r15, r0)
            r20 = r8
            r21 = r9
            r8 = 0
            java.nio.file.LinkOption[] r9 = new java.nio.file.LinkOption[r8]
            boolean r9 = java.nio.file.Files.exists(r0, r9)
            if (r9 != 0) goto L41c
            java.lang.String[] r0 = new java.lang.String[]{r4}
            java.nio.file.Path r0 = java.nio.file.Paths.get(r15, r0)
        L41c:
            java.nio.file.LinkOption[] r9 = new java.nio.file.LinkOption[r8]
            boolean r8 = java.nio.file.Files.exists(r0, r9)
            if (r8 == 0) goto L458
            org.bytedeco.javacpp.tools.Logger r8 = r1.logger
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r12)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            r8.info(r9)
            r8 = 0
            java.io.File r9 = r1.getOutputPath(r7, r8)
            java.io.File r8 = new java.io.File
            r8.<init>(r9, r14)
            java.nio.file.Path r8 = r8.toPath()
            r9 = 1
            java.nio.file.CopyOption[] r10 = new java.nio.file.CopyOption[r9]
            java.nio.file.StandardCopyOption r14 = java.nio.file.StandardCopyOption.REPLACE_EXISTING
            r17 = 0
            r10[r17] = r14
            java.nio.file.Files.copy(r0, r8, r10)
            java.io.File[] r0 = new java.io.File[r9]
            java.io.File r8 = r8.toFile()
            r0[r17] = r8
            goto L495
        L458:
            r0 = r19
            r8 = r20
            r9 = r21
            goto L3f1
        L45f:
            r19 = r0
            r20 = r8
            r21 = r9
            r0 = 0
            goto L495
        L467:
            r19 = r0
            r20 = r8
            r21 = r9
            if (r10 == 0) goto L755
            int r0 = r10.size()
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Object[] r0 = r10.toArray(r0)
            r7 = r0
            java.lang.Class[] r7 = (java.lang.Class[]) r7
            if (r13 != 0) goto L480
            r0 = 1
            goto L481
        L480:
            r0 = 0
        L481:
            int r8 = r21.size()
            r18 = 1
            int r8 = r8 + (-1)
            if (r13 != r8) goto L48e
            r8 = r18
            goto L48f
        L48e:
            r8 = 0
        L48f:
            java.io.File[] r0 = r1.generateAndCompile(r7, r4, r0, r8)
            int r13 = r13 + 1
        L495:
            if (r0 == 0) goto L668
            int r8 = r0.length
            if (r8 <= 0) goto L668
            int r8 = r0.length
            r9 = 0
        L49c:
            if (r9 >= r8) goto L4ac
            r10 = r0[r9]
            if (r10 == 0) goto L4a7
            java.io.File r8 = r10.getParentFile()
            goto L4ad
        L4a7:
            r18 = 1
            int r9 = r9 + 1
            goto L49c
        L4ac:
            r8 = 0
        L4ad:
            java.util.List r9 = java.util.Arrays.asList(r0)
            r6.addAll(r9)
            boolean r9 = r1.copyLibs
            if (r9 == 0) goto L5bc
            java.util.Properties r9 = r1.properties
            r10 = 0
            org.bytedeco.javacpp.ClassProperties r9 = org.bytedeco.javacpp.Loader.loadProperties(r7, r9, r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r14 = r9.get(r3)
            r10.addAll(r14)
            java.util.List r14 = r9.get(r2)
            r10.addAll(r14)
            java.util.Properties r14 = r1.properties
            r15 = 1
            org.bytedeco.javacpp.ClassProperties r14 = org.bytedeco.javacpp.Loader.loadProperties(r7, r14, r15)
            java.util.Iterator r10 = r10.iterator()
        L4dd:
            boolean r15 = r10.hasNext()
            if (r15 == 0) goto L5bc
            java.lang.Object r15 = r10.next()
            java.lang.String r15 = (java.lang.String) r15
            r22 = r2
            java.lang.String r2 = r15.trim()
            boolean r2 = r2.endsWith(r11)
            if (r2 != 0) goto L4ff
            java.lang.String r2 = r15.trim()
            int r2 = r2.length()
            if (r2 != 0) goto L507
        L4ff:
            r24 = r3
            r23 = r8
            r25 = r9
            goto L5a4
        L507:
            r2 = 0
            java.net.URL[] r23 = org.bytedeco.javacpp.Loader.findLibrary(r2, r9, r15)
            java.io.File r2 = new java.io.File     // Catch: java.lang.Exception -> L532
            r24 = r3
            java.net.URI r3 = new java.net.URI     // Catch: java.lang.Exception -> L52f
            r17 = 0
            r23 = r23[r17]     // Catch: java.lang.Exception -> L52f
            java.net.URI r23 = r23.toURI()     // Catch: java.lang.Exception -> L52f
            r25 = r9
            java.lang.String r9 = r23.toString()     // Catch: java.lang.Exception -> L52d
            java.lang.String[] r9 = r9.split(r11)     // Catch: java.lang.Exception -> L52d
            r9 = r9[r17]     // Catch: java.lang.Exception -> L52d
            r3.<init>(r9)     // Catch: java.lang.Exception -> L52d
            r2.<init>(r3)     // Catch: java.lang.Exception -> L52d
            goto L556
        L52d:
            r2 = 0
            goto L535
        L52f:
            r25 = r9
            goto L52d
        L532:
            r24 = r3
            goto L52f
        L535:
            java.net.URL[] r3 = org.bytedeco.javacpp.Loader.findLibrary(r2, r14, r15)
            java.io.File r9 = new java.io.File     // Catch: java.lang.Exception -> L5ae
            java.net.URI r2 = new java.net.URI     // Catch: java.lang.Exception -> L5ae
            r17 = 0
            r3 = r3[r17]     // Catch: java.lang.Exception -> L5ae
            java.net.URI r3 = r3.toURI()     // Catch: java.lang.Exception -> L5ae
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L5ae
            java.lang.String[] r3 = r3.split(r11)     // Catch: java.lang.Exception -> L5ae
            r3 = r3[r17]     // Catch: java.lang.Exception -> L5ae
            r2.<init>(r3)     // Catch: java.lang.Exception -> L5ae
            r9.<init>(r2)     // Catch: java.lang.Exception -> L5ae
            r2 = r9
        L556:
            java.io.File r3 = new java.io.File
            java.lang.String r9 = r2.getName()
            r3.<init>(r8, r9)
            boolean r9 = r2.exists()
            if (r9 == 0) goto L5a2
            boolean r9 = r6.contains(r3)
            if (r9 != 0) goto L5a2
            org.bytedeco.javacpp.tools.Logger r9 = r1.logger
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r12)
            r15.append(r2)
            java.lang.String r15 = r15.toString()
            r9.info(r15)
            java.nio.file.Path r2 = r2.toPath()
            java.nio.file.Path r9 = r3.toPath()
            r23 = r8
            r15 = 1
            java.nio.file.CopyOption[] r8 = new java.nio.file.CopyOption[r15]
            java.nio.file.StandardCopyOption r18 = java.nio.file.StandardCopyOption.REPLACE_EXISTING
            r17 = 0
            r8[r17] = r18
            java.nio.file.Files.copy(r2, r9, r8)
            r6.add(r3)
            int r2 = r0.length
            int r2 = r2 + r15
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.io.File[] r0 = (java.io.File[]) r0
            int r2 = r0.length
            int r2 = r2 - r15
            r0[r2] = r3
            goto L5a4
        L5a2:
            r23 = r8
        L5a4:
            r2 = r22
            r8 = r23
            r3 = r24
            r9 = r25
            goto L4dd
        L5ae:
            r23 = r8
            org.bytedeco.javacpp.tools.Logger r2 = r1.logger
            java.lang.String r3 = "Could not find library "
            java.lang.String r3 = r3.concat(r15)
            r2.warn(r3)
            goto L5a4
        L5bc:
            r22 = r2
            r24 = r3
            r23 = r8
            boolean r2 = r1.copyResources
            if (r2 == 0) goto L66c
            java.util.Properties r2 = r1.properties
            r8 = 0
            org.bytedeco.javacpp.ClassProperties r2 = org.bytedeco.javacpp.Loader.loadProperties(r7, r2, r8)
            java.lang.String r3 = "platform.resource"
            java.util.List r2 = r2.get(r3)
            java.util.Properties r3 = r1.properties
            r15 = 1
            org.bytedeco.javacpp.ClassProperties r3 = org.bytedeco.javacpp.Loader.loadProperties(r7, r3, r15)
            java.lang.String r7 = "platform.resourcepath"
            java.util.List r3 = r3.get(r7)
            java.nio.file.Path r7 = r23.toPath()
            java.util.Iterator r2 = r2.iterator()
        L5e8:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L66c
            java.lang.Object r8 = r2.next()
            java.lang.String r8 = (java.lang.String) r8
            java.nio.file.Path r9 = r7.resolve(r8)
            r10 = 0
            java.nio.file.LinkOption[] r14 = new java.nio.file.LinkOption[r10]
            boolean r14 = java.nio.file.Files.exists(r9, r14)
            if (r14 != 0) goto L606
            java.nio.file.attribute.FileAttribute[] r14 = new java.nio.file.attribute.FileAttribute[r10]
            java.nio.file.Files.createDirectories(r9, r14)
        L606:
            java.util.Iterator r10 = r3.iterator()
        L60a:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto L663
            java.lang.Object r14 = r10.next()
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String[] r15 = new java.lang.String[]{r8}
            java.nio.file.Path r14 = java.nio.file.Paths.get(r14, r15)
            r23 = r2
            r15 = 0
            java.nio.file.LinkOption[] r2 = new java.nio.file.LinkOption[r15]
            boolean r2 = java.nio.file.Files.exists(r14, r2)
            if (r2 == 0) goto L660
            org.bytedeco.javacpp.tools.Logger r2 = r1.logger
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r12)
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            r2.info(r8)
            java.nio.file.FileVisitOption r2 = java.nio.file.FileVisitOption.FOLLOW_LINKS
            java.util.EnumSet r2 = java.util.EnumSet.of(r2)
            org.bytedeco.javacpp.tools.Builder$2 r8 = new org.bytedeco.javacpp.tools.Builder$2
            r8.<init>(r1, r9, r14)
            r9 = 2147483647(0x7fffffff, float:NaN)
            java.nio.file.Files.walkFileTree(r14, r2, r9, r8)
            int r2 = r0.length
            r18 = 1
            int r2 = r2 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            java.io.File[] r0 = (java.io.File[]) r0
            int r2 = r0.length
            int r2 = r2 + (-1)
            java.io.File r8 = r14.toFile()
            r0[r2] = r8
            goto L665
        L660:
            r2 = r23
            goto L60a
        L663:
            r23 = r2
        L665:
            r2 = r23
            goto L5e8
        L668:
            r22 = r2
            r24 = r3
        L66c:
            java.io.File r2 = r1.configDirectory
            if (r2 == 0) goto L746
            java.io.File r2 = new java.io.File
            java.io.File r3 = r1.configDirectory
            java.lang.String r7 = "/resource-config.json"
            java.lang.String r4 = A.c.d(r4, r7)
            r2.<init>(r3, r4)
            java.io.File r3 = r2.getParentFile()
            if (r3 == 0) goto L686
            r3.mkdirs()
        L686:
            org.bytedeco.javacpp.tools.Logger r3 = r1.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "Generating "
            r4.<init>(r7)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.info(r4)
            java.lang.String r3 = r1.encoding
            if (r3 == 0) goto L6a5
            java.io.PrintWriter r3 = new java.io.PrintWriter
            java.lang.String r4 = r1.encoding
            r3.<init>(r2, r4)
            goto L6aa
        L6a5:
            java.io.PrintWriter r3 = new java.io.PrintWriter
            r3.<init>(r2)
        L6aa:
            java.lang.String r4 = "{"
            r3.println(r4)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r4 = "  \"resources\": ["
            r3.println(r4)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r4 = "    {\"pattern\": \"META-INF/.*\"},"
            r3.println(r4)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r4 = "    {\"pattern\": \"org/bytedeco/javacpp/properties/.*\"}"
            r3.print(r4)     // Catch: java.lang.Throwable -> L70f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70f
            r4.<init>()     // Catch: java.lang.Throwable -> L70f
            java.lang.String r7 = ","
            r4.append(r7)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r7 = java.lang.System.lineSeparator()     // Catch: java.lang.Throwable -> L70f
            r4.append(r7)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L70f
            if (r0 == 0) goto L6d7
            r8 = 0
            goto L6da
        L6d7:
            r8 = 0
            java.io.File[] r0 = new java.io.File[r8]     // Catch: java.lang.Throwable -> L70f
        L6da:
            int r7 = r0.length     // Catch: java.lang.Throwable -> L70f
            r9 = r8
        L6dc:
            if (r9 >= r7) goto L727
            r10 = r0[r9]     // Catch: java.lang.Throwable -> L70f
            if (r10 == 0) goto L722
            java.nio.file.Path r12 = r10.toPath()     // Catch: java.lang.Throwable -> L70f
            java.io.File r14 = r1.configDirectory     // Catch: java.lang.Throwable -> L70f
            java.nio.file.Path r14 = r14.toPath()     // Catch: java.lang.Throwable -> L70f
            boolean r12 = r12.startsWith(r14)     // Catch: java.lang.Throwable -> L70f
            if (r12 != 0) goto L722
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70f
            r12.<init>()     // Catch: java.lang.Throwable -> L70f
            r12.append(r4)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r14 = "    {\"pattern\": \".*/"
            r12.append(r14)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r14 = r10.getName()     // Catch: java.lang.Throwable -> L70f
            r12.append(r14)     // Catch: java.lang.Throwable -> L70f
            boolean r10 = r10.isDirectory()     // Catch: java.lang.Throwable -> L70f
            if (r10 == 0) goto L712
            java.lang.String r10 = "/.*"
            goto L713
        L70f:
            r0 = move-exception
            r1 = r0
            goto L73d
        L712:
            r10 = r5
        L713:
            r12.append(r10)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r10 = "\"}"
            r12.append(r10)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r10 = r12.toString()     // Catch: java.lang.Throwable -> L70f
            r3.print(r10)     // Catch: java.lang.Throwable -> L70f
        L722:
            r18 = 1
            int r9 = r9 + 1
            goto L6dc
        L727:
            r18 = 1
            r3.println()     // Catch: java.lang.Throwable -> L70f
            java.lang.String r0 = "  ]"
            r3.println(r0)     // Catch: java.lang.Throwable -> L70f
            java.lang.String r0 = "}"
            r3.println(r0)     // Catch: java.lang.Throwable -> L70f
            r3.close()
            r6.add(r2)
            goto L749
        L73d:
            r3.close()     // Catch: java.lang.Throwable -> L741
            goto L745
        L741:
            r0 = move-exception
            r1.addSuppressed(r0)
        L745:
            throw r1
        L746:
            r8 = 0
            r18 = 1
        L749:
            r0 = r19
            r8 = r20
            r9 = r21
            r2 = r22
            r3 = r24
            goto L3a8
        L755:
            r18 = 1
            r0 = r19
            r8 = r20
            r9 = r21
            goto L3a8
        L75f:
            int r0 = r6.size()
            java.io.File[] r0 = new java.io.File[r0]
            java.lang.Object[] r0 = r6.toArray(r0)
            java.io.File[] r0 = (java.io.File[]) r0
            java.lang.String r2 = r1.jarPrefix
            if (r2 == 0) goto L7c7
            int r2 = r0.length
            if (r2 <= 0) goto L7c7
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r1.jarPrefix
            r3.append(r4)
            java.lang.String r4 = "-"
            r3.append(r4)
            java.util.Properties r4 = r1.properties
            java.lang.String r6 = "platform"
            java.lang.String r4 = r4.getProperty(r6)
            r3.append(r4)
            java.util.Properties r4 = r1.properties
            java.lang.String r6 = "platform.extension"
            java.lang.String r4 = r4.getProperty(r6, r5)
            r3.append(r4)
            java.lang.String r4 = ".jar"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            java.io.File r3 = r2.getParentFile()
            if (r3 == 0) goto L7b4
            boolean r4 = r3.exists()
            if (r4 != 0) goto L7b4
            r3.mkdir()
        L7b4:
            java.io.File r3 = r1.outputDirectory
            if (r3 != 0) goto L7c3
            org.bytedeco.javacpp.tools.ClassScanner r3 = r1.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r3 = r3.getClassLoader()
            java.lang.String[] r6 = r3.getPaths()
            goto L7c4
        L7c3:
            r6 = 0
        L7c4:
            r1.createJar(r2, r6, r0)
        L7c7:
            java.lang.String r1 = "org.bytedeco.javacpp.loadlibraries"
            java.lang.String r2 = "true"
            java.lang.System.setProperty(r1, r2)
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder buildCommand(java.lang.String[] r1) {
            r0 = this;
            r0.buildCommand = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder classPaths(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto La
        L4:
            java.lang.String r0 = java.io.File.pathSeparator
            java.lang.String[] r2 = r2.split(r0)
        La:
            r1.classPaths(r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder classPaths(java.lang.String... r2) {
            r1 = this;
            org.bytedeco.javacpp.tools.ClassScanner r0 = r1.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r0 = r0.getClassLoader()
            r0.addPaths(r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder classesOrPackages(java.lang.String... r5) throws java.io.IOException, java.lang.ClassNotFoundException, java.lang.NoClassDefFoundError {
            r4 = this;
            if (r5 != 0) goto La
            org.bytedeco.javacpp.tools.ClassScanner r5 = r4.classScanner
            r0 = 0
            r1 = 1
            r5.addPackage(r0, r1)
            return r4
        La:
            int r0 = r5.length
            r1 = 0
        Lc:
            if (r1 >= r0) goto L18
            r2 = r5[r1]
            org.bytedeco.javacpp.tools.ClassScanner r3 = r4.classScanner
            r3.addClassOrPackage(r2)
            int r1 = r1 + 1
            goto Lc
        L18:
            return r4
    }

    public org.bytedeco.javacpp.tools.Builder clean(boolean r1) {
            r0 = this;
            r0.clean = r1
            return r0
    }

    public void cleanOutputDirectory() throws java.io.IOException {
            r1 = this;
            java.io.File r0 = r1.outputDirectory
            if (r0 == 0) goto L13
            boolean r0 = r0.isDirectory()
            if (r0 == 0) goto L13
            boolean r0 = r1.clean
            if (r0 == 0) goto L13
            java.io.File r1 = r1.outputDirectory
            org.bytedeco.javacpp.Loader.deleteDirectory(r1)
        L13:
            return
    }

    public org.bytedeco.javacpp.tools.Builder commandExecutor(org.bytedeco.javacpp.tools.CommandExecutor r1) {
            r0 = this;
            r0.commandExecutor = r1
            return r0
    }

    public int compile(java.lang.String[] r18, java.lang.String r19, org.bytedeco.javacpp.ClassProperties r20, java.io.File r21) throws java.io.IOException, java.lang.InterruptedException {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r5 = r0.header
            r0.includeJavaPaths(r3, r5)
            java.lang.String r5 = org.bytedeco.javacpp.Loader.getPlatform()
            java.lang.String r6 = "platform.compiler"
            java.lang.String r6 = r3.getProperty(r6)
            r4.add(r6)
            java.lang.String r6 = "platform.sysroot.prefix"
            java.lang.String r7 = ""
            java.lang.String r6 = r3.getProperty(r6, r7)
            java.lang.String r8 = "platform.sysroot"
            java.util.List r8 = r3.get(r8)
            java.util.Iterator r8 = r8.iterator()
        L31:
            boolean r9 = r8.hasNext()
            java.lang.String r10 = " "
            if (r9 == 0) goto L72
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File r11 = new java.io.File
            r11.<init>(r9)
            boolean r9 = r11.isDirectory()
            if (r9 == 0) goto L31
            java.lang.String r9 = org.bytedeco.javacpp.Loader.getCanonicalPath(r11)
            boolean r10 = r6.endsWith(r10)
            if (r10 == 0) goto L5f
            java.lang.String r10 = r6.trim()
            r4.add(r10)
            r4.add(r9)
            goto L31
        L5f:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r6)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r4.add(r9)
            goto L31
        L72:
            java.lang.String r6 = "platform.toolchain.prefix"
            java.lang.String r6 = r3.getProperty(r6, r7)
            java.lang.String r8 = "platform.toolchain"
            java.util.List r8 = r3.get(r8)
            java.util.Iterator r8 = r8.iterator()
        L82:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lc1
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File r11 = new java.io.File
            r11.<init>(r9)
            boolean r9 = r11.isDirectory()
            if (r9 == 0) goto L82
            java.lang.String r9 = org.bytedeco.javacpp.Loader.getCanonicalPath(r11)
            boolean r11 = r6.endsWith(r10)
            if (r11 == 0) goto Lae
            java.lang.String r11 = r6.trim()
            r4.add(r11)
            r4.add(r9)
            goto L82
        Lae:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r6)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r4.add(r9)
            goto L82
        Lc1:
            java.lang.String r6 = "platform.includepath.prefix"
            java.lang.String r6 = r3.getProperty(r6, r7)
            java.lang.String r8 = "platform.includepath"
            java.util.List r8 = r3.get(r8)
            java.util.Iterator r8 = r8.iterator()
        Ld1:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L110
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File r11 = new java.io.File
            r11.<init>(r9)
            boolean r9 = r11.isDirectory()
            if (r9 == 0) goto Ld1
            java.lang.String r9 = org.bytedeco.javacpp.Loader.getCanonicalPath(r11)
            boolean r11 = r6.endsWith(r10)
            if (r11 == 0) goto Lfd
            java.lang.String r11 = r6.trim()
            r4.add(r11)
            r4.add(r9)
            goto Ld1
        Lfd:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r6)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r4.add(r9)
            goto Ld1
        L110:
            java.lang.String r8 = "platform.includeresource"
            java.util.List r8 = r3.get(r8)
            java.util.Iterator r8 = r8.iterator()
        L11a:
            boolean r9 = r8.hasNext()
            r11 = 0
            if (r9 == 0) goto L160
            java.lang.Object r9 = r8.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File[] r9 = org.bytedeco.javacpp.Loader.cacheResources(r9)
            int r12 = r9.length
        L12c:
            if (r11 >= r12) goto L11a
            r13 = r9[r11]
            boolean r14 = r13.isDirectory()
            if (r14 == 0) goto L15d
            boolean r14 = r6.endsWith(r10)
            if (r14 == 0) goto L14b
            java.lang.String r14 = r6.trim()
            r4.add(r14)
            java.lang.String r13 = org.bytedeco.javacpp.Loader.getCanonicalPath(r13)
            r4.add(r13)
            goto L15d
        L14b:
            java.lang.StringBuilder r14 = G3.f.c(r6)
            java.lang.String r13 = org.bytedeco.javacpp.Loader.getCanonicalPath(r13)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r4.add(r13)
        L15d:
            int r11 = r11 + 1
            goto L12c
        L160:
            int r6 = r1.length
            r8 = 1
            int r6 = r6 - r8
        L163:
            if (r6 < 0) goto L16d
            r9 = r1[r6]
            r4.add(r9)
            int r6 = r6 + (-1)
            goto L163
        L16d:
            java.lang.String r1 = "platform.compiler.*"
            java.util.List r1 = r3.get(r1)
            java.lang.String r6 = "!default"
            boolean r9 = r1.contains(r6)
            java.lang.String r12 = "default"
            if (r9 != 0) goto L186
            boolean r9 = r1.contains(r12)
            if (r9 != 0) goto L186
            r1.add(r11, r12)
        L186:
            java.util.Iterator r1 = r1.iterator()
        L18a:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L1e2
            java.lang.Object r9 = r1.next()
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L18a
            int r13 = r9.length()
            if (r13 != 0) goto L19f
            goto L18a
        L19f:
            java.lang.String r13 = "platform.compiler."
            java.lang.String r13 = r13.concat(r9)
            java.lang.String r14 = r3.getProperty(r13)
            if (r14 == 0) goto L1bd
            int r15 = r14.length()
            if (r15 <= 0) goto L1bd
            java.lang.String[] r9 = r14.split(r10)
            java.util.List r9 = java.util.Arrays.asList(r9)
            r4.addAll(r9)
            goto L18a
        L1bd:
            boolean r14 = r6.equals(r9)
            if (r14 != 0) goto L18a
            boolean r9 = r12.equals(r9)
            if (r9 != 0) goto L18a
            org.bytedeco.javacpp.tools.Logger r9 = r0.logger
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Could not get the property named \""
            r14.<init>(r15)
            r14.append(r13)
            java.lang.String r13 = "\""
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            r9.warn(r13)
            goto L18a
        L1e2:
            java.util.Collection<java.lang.String> r1 = r0.compilerOptions
            r4.addAll(r1)
            java.lang.String r1 = "platform.compiler.output"
            java.lang.String r6 = r3.getProperty(r1)
            r9 = r8
        L1ee:
            r12 = 2
            if (r9 < r12) goto L1f3
            if (r6 == 0) goto L1f7
        L1f3:
            r8 = r21
            goto L515
        L1f7:
            java.lang.String r1 = "platform.linkpath.prefix"
            java.lang.String r1 = r3.getProperty(r1, r7)
            java.lang.String r2 = "platform.linkpath.prefix2"
            java.lang.String r2 = r3.getProperty(r2)
            java.lang.String r6 = "platform.linkpath"
            java.util.List r6 = r3.get(r6)
            java.util.Iterator r6 = r6.iterator()
        L20d:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L271
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File r13 = new java.io.File
            r13.<init>(r9)
            boolean r9 = r13.isDirectory()
            if (r9 == 0) goto L20d
            java.lang.String r9 = org.bytedeco.javacpp.Loader.getCanonicalPath(r13)
            boolean r13 = r1.endsWith(r10)
            if (r13 == 0) goto L239
            java.lang.String r13 = r1.trim()
            r4.add(r13)
            r4.add(r9)
            goto L24b
        L239:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r1)
            r13.append(r9)
            java.lang.String r13 = r13.toString()
            r4.add(r13)
        L24b:
            if (r2 == 0) goto L20d
            boolean r13 = r2.endsWith(r10)
            if (r13 == 0) goto L25e
            java.lang.String r13 = r2.trim()
            r4.add(r13)
            r4.add(r9)
            goto L20d
        L25e:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r2)
            r13.append(r9)
            java.lang.String r9 = r13.toString()
            r4.add(r9)
            goto L20d
        L271:
            java.lang.String r6 = "platform.linkresource"
            java.util.List r6 = r3.get(r6)
            java.util.Iterator r6 = r6.iterator()
        L27b:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L2fb
            java.lang.Object r9 = r6.next()
            java.lang.String r9 = (java.lang.String) r9
            java.io.File[] r9 = org.bytedeco.javacpp.Loader.cacheResources(r9)
            int r13 = r9.length
            r14 = r11
        L28d:
            if (r14 >= r13) goto L27b
            r15 = r9[r14]
            boolean r16 = r15.isDirectory()
            if (r16 == 0) goto L2f0
            boolean r16 = r1.endsWith(r10)
            if (r16 == 0) goto L2b0
            r18 = r12
            java.lang.String r12 = r1.trim()
            r4.add(r12)
            java.lang.String r12 = org.bytedeco.javacpp.Loader.getCanonicalPath(r15)
            r4.add(r12)
            r16 = r8
            goto L2c6
        L2b0:
            r18 = r12
            java.lang.StringBuilder r12 = G3.f.c(r1)
            r16 = r8
            java.lang.String r8 = org.bytedeco.javacpp.Loader.getCanonicalPath(r15)
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            r4.add(r8)
        L2c6:
            if (r2 == 0) goto L2f4
            boolean r8 = r2.endsWith(r10)
            if (r8 == 0) goto L2dd
            java.lang.String r8 = r2.trim()
            r4.add(r8)
            java.lang.String r8 = org.bytedeco.javacpp.Loader.getCanonicalPath(r15)
            r4.add(r8)
            goto L2f4
        L2dd:
            java.lang.StringBuilder r8 = G3.f.c(r2)
            java.lang.String r12 = org.bytedeco.javacpp.Loader.getCanonicalPath(r15)
            r8.append(r12)
            java.lang.String r8 = r8.toString()
            r4.add(r8)
            goto L2f4
        L2f0:
            r16 = r8
            r18 = r12
        L2f4:
            int r14 = r14 + 1
            r12 = r18
            r8 = r16
            goto L28d
        L2fb:
            r16 = r8
            r18 = r12
            java.lang.String r1 = "platform.link.prefix"
            java.lang.String r1 = r3.getProperty(r1, r7)
            java.lang.String r2 = "platform.link.suffix"
            java.lang.String r2 = r3.getProperty(r2, r7)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            boolean r9 = r1.endsWith(r10)
            r12 = -1
            if (r9 == 0) goto L32d
            java.lang.String r1 = r1.trim()
            java.lang.String[] r1 = r1.split(r10)
            java.util.List r1 = java.util.Arrays.asList(r1)
            r6.addAll(r1)
            r1 = r7
            goto L348
        L32d:
            int r9 = r1.lastIndexOf(r10)
            if (r9 == r12) goto L348
            java.lang.String r13 = r1.substring(r11, r9)
            java.lang.String[] r13 = r13.split(r10)
            java.util.List r13 = java.util.Arrays.asList(r13)
            r6.addAll(r13)
            int r9 = r9 + 1
            java.lang.String r1 = r1.substring(r9)
        L348:
            boolean r9 = r2.startsWith(r10)
            if (r9 == 0) goto L35f
            java.lang.String r2 = r2.trim()
            java.lang.String[] r2 = r2.split(r10)
            java.util.List r2 = java.util.Arrays.asList(r2)
            r8.addAll(r2)
            r2 = r7
            goto L37b
        L35f:
            int r9 = r2.indexOf(r10)
            if (r9 == r12) goto L37b
            java.lang.String r12 = r2.substring(r11, r9)
            int r9 = r9 + 1
            java.lang.String r2 = r2.substring(r9)
            java.lang.String[] r2 = r2.split(r10)
            java.util.List r2 = java.util.Arrays.asList(r2)
            r8.addAll(r2)
            r2 = r12
        L37b:
            int r9 = r4.size()
            java.lang.String r12 = "platform.link"
            java.util.List r12 = r3.get(r12)
            java.util.Iterator r12 = r12.iterator()
        L389:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L3fc
            java.lang.Object r13 = r12.next()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r14 = "#"
            java.lang.String[] r13 = r13.split(r14)
            r13 = r13[r11]
            java.lang.String r14 = "@"
            java.lang.String[] r13 = r13.split(r14)
            int r14 = r13.length
            r15 = 3
            if (r14 != r15) goto L3c3
            r14 = r13[r16]
            int r14 = r14.length()
            if (r14 != 0) goto L3c3
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r15 = r13[r11]
            r14.append(r15)
            r13 = r13[r18]
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            goto L3c5
        L3c3:
            r13 = r13[r11]
        L3c5:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r14.addAll(r6)
            java.lang.StringBuilder r15 = G3.f.c(r1)
            java.lang.String r11 = "!"
            boolean r11 = r13.endsWith(r11)
            r19 = r1
            if (r11 == 0) goto L3e3
            r1 = r16
            r11 = 0
            java.lang.String r13 = J3.F.c(r1, r11, r13)
            goto L3e4
        L3e3:
            r11 = 0
        L3e4:
            r15.append(r13)
            r15.append(r2)
            java.lang.String r1 = r15.toString()
            r14.add(r1)
            r14.addAll(r8)
            r4.addAll(r9, r14)
            r1 = r19
            r16 = 1
            goto L389
        L3fc:
            java.lang.String r1 = "platform.frameworkpath.prefix"
            java.lang.String r1 = r3.getProperty(r1, r7)
            java.lang.String r2 = "platform.frameworkpath"
            java.util.List r2 = r3.get(r2)
            java.util.Iterator r2 = r2.iterator()
        L40c:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L44b
            java.lang.Object r6 = r2.next()
            java.lang.String r6 = (java.lang.String) r6
            java.io.File r8 = new java.io.File
            r8.<init>(r6)
            boolean r6 = r8.isDirectory()
            if (r6 == 0) goto L40c
            java.lang.String r6 = org.bytedeco.javacpp.Loader.getCanonicalPath(r8)
            boolean r8 = r1.endsWith(r10)
            if (r8 == 0) goto L438
            java.lang.String r8 = r1.trim()
            r4.add(r8)
            r4.add(r6)
            goto L40c
        L438:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r4.add(r6)
            goto L40c
        L44b:
            java.lang.String r1 = "platform.framework.prefix"
            java.lang.String r1 = r3.getProperty(r1, r7)
            java.lang.String r2 = "platform.framework.suffix"
            java.lang.String r2 = r3.getProperty(r2, r7)
            java.lang.String r6 = "platform.framework"
            java.util.List r3 = r3.get(r6)
            java.util.Iterator r3 = r3.iterator()
        L461:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L4e1
            java.lang.Object r6 = r3.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r8 = r1.endsWith(r10)
            if (r8 == 0) goto L48b
            boolean r8 = r2.startsWith(r10)
            if (r8 == 0) goto L48b
            java.lang.String r8 = r1.trim()
            r4.add(r8)
            r4.add(r6)
            java.lang.String r6 = r2.trim()
            r4.add(r6)
            goto L461
        L48b:
            boolean r8 = r1.endsWith(r10)
            if (r8 == 0) goto L4ab
            java.lang.String r8 = r1.trim()
            r4.add(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r6)
            r8.append(r2)
            java.lang.String r6 = r8.toString()
            r4.add(r6)
            goto L461
        L4ab:
            boolean r8 = r2.startsWith(r10)
            if (r8 == 0) goto L4cb
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r4.add(r6)
            java.lang.String r6 = r2.trim()
            r4.add(r6)
            goto L461
        L4cb:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r1)
            r8.append(r6)
            r8.append(r2)
            java.lang.String r6 = r8.toString()
            r4.add(r6)
            goto L461
        L4e1:
            java.lang.String r1 = "windows"
            boolean r1 = r5.startsWith(r1)
        L4e7:
            int r2 = r4.size()
            if (r11 >= r2) goto L50a
            java.lang.Object r2 = r4.get(r11)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L4f6
            r2 = r7
        L4f6:
            java.lang.String r3 = r2.trim()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L504
            if (r1 == 0) goto L504
            java.lang.String r2 = "\"\""
        L504:
            r4.set(r11, r2)
            int r11 = r11 + 1
            goto L4e7
        L50a:
            org.bytedeco.javacpp.tools.CommandExecutor r1 = r0.commandExecutor
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.environmentVariables
            r8 = r21
            int r0 = r1.executeCommand(r4, r8, r0)
            return r0
        L515:
            if (r6 == 0) goto L528
            int r12 = r6.length()
            if (r12 <= 0) goto L528
            java.lang.String[] r12 = r6.split(r10)
            java.util.List r12 = java.util.Arrays.asList(r12)
            r4.addAll(r12)
        L528:
            if (r6 == 0) goto L536
            int r12 = r6.length()
            if (r12 == 0) goto L536
            boolean r6 = r6.endsWith(r10)
            if (r6 == 0) goto L539
        L536:
            r16 = 1
            goto L55a
        L539:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            int r12 = r4.size()
            r16 = 1
            int r12 = r12 + (-1)
            java.lang.Object r12 = r4.remove(r12)
            java.lang.String r12 = (java.lang.String) r12
            r6.append(r12)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            r4.add(r6)
            goto L55d
        L55a:
            r4.add(r2)
        L55d:
            int r9 = r9 + 1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r1)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            java.lang.String r6 = r3.getProperty(r6)
            r8 = r16
            goto L1ee
    }

    public org.bytedeco.javacpp.tools.Builder compile(boolean r1) {
            r0 = this;
            r0.compile = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder compilerOptions(java.lang.String... r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            java.util.Collection<java.lang.String> r0 = r1.compilerOptions
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.addAll(r2)
        Lb:
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder configDirectory(java.io.File r1) {
            r0 = this;
            r0.configDirectory = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder configDirectory(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto La
        L4:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r2 = r0
        La:
            r1.configDirectory(r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder copyLibs(boolean r1) {
            r0 = this;
            r0.copyLibs = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder copyResources(boolean r1) {
            r0 = this;
            r0.copyResources = r1
            return r0
    }

    public void createJar(java.io.File r10, java.lang.String[] r11, java.io.File... r12) throws java.io.IOException {
            r9 = this;
            org.bytedeco.javacpp.tools.Logger r9 = r9.logger
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Creating "
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            r9.info(r0)
            java.util.jar.JarOutputStream r9 = new java.util.jar.JarOutputStream
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r10)
            r9.<init>(r0)
            int r10 = r12.length
            r0 = 0
            r1 = r0
        L20:
            if (r1 >= r10) goto L9b
            r2 = r12[r1]
            java.lang.String r3 = r2.getPath()
            if (r11 == 0) goto L67
            int r4 = r11.length
            java.lang.String[] r5 = new java.lang.String[r4]
            r6 = r0
        L2e:
            int r7 = r11.length
            if (r6 >= r7) goto L51
            java.io.File r7 = new java.io.File
            r8 = r11[r6]
            r7.<init>(r8)
            java.lang.String r7 = org.bytedeco.javacpp.Loader.getCanonicalPath(r7)
            boolean r8 = r3.startsWith(r7)
            if (r8 == 0) goto L4e
            int r7 = r7.length()
            int r7 = r7 + 1
            java.lang.String r7 = r3.substring(r7)
            r5[r6] = r7
        L4e:
            int r6 = r6 + 1
            goto L2e
        L51:
            r6 = r0
        L52:
            if (r6 >= r4) goto L67
            r7 = r5[r6]
            if (r7 == 0) goto L64
            int r7 = r7.length()
            int r8 = r3.length()
            if (r7 >= r8) goto L64
            r3 = r5[r6]
        L64:
            int r6 = r6 + 1
            goto L52
        L67:
            java.util.zip.ZipEntry r4 = new java.util.zip.ZipEntry
            char r5 = java.io.File.separatorChar
            r6 = 47
            java.lang.String r3 = r3.replace(r5, r6)
            r4.<init>(r3)
            long r5 = r2.lastModified()
            r4.setTime(r5)
            r9.putNextEntry(r4)
            java.io.FileInputStream r3 = new java.io.FileInputStream
            r3.<init>(r2)
            r2 = 65536(0x10000, float:9.1835E-41)
            byte[] r2 = new byte[r2]
        L87:
            int r4 = r3.read(r2)
            r5 = -1
            if (r4 == r5) goto L92
            r9.write(r2, r0, r4)
            goto L87
        L92:
            r3.close()
            r9.closeEntry()
            int r1 = r1 + 1
            goto L20
        L9b:
            r9.close()
            return
    }

    public org.bytedeco.javacpp.tools.Builder deleteJniFiles(boolean r1) {
            r0 = this;
            r0.deleteJniFiles = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder encoding(java.lang.String r1) {
            r0 = this;
            r0.encoding = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder environmentVariables(java.util.Map<java.lang.String, java.lang.String> r1) {
            r0 = this;
            r0.environmentVariables = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder generate(boolean r1) {
            r0 = this;
            r0.generate = r1
            return r0
    }

    public java.io.File[] generateAndCompile(java.lang.Class[] r29, java.lang.String r30, boolean r31, boolean r32) throws java.io.IOException, java.lang.InterruptedException {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = 2
            java.lang.String[] r4 = new java.lang.String[r3]
            java.io.File r5 = r0.getOutputPath(r1, r4)
            java.util.Properties r6 = r0.properties
            r7 = 1
            org.bytedeco.javacpp.ClassProperties r6 = org.bytedeco.javacpp.Loader.loadProperties(r1, r6, r7)
            java.lang.String r8 = "platform.source.suffix"
            java.lang.String r9 = ".cpp"
            java.lang.String r8 = r6.getProperty(r8, r9)
            java.lang.String r9 = "platform.library.prefix"
            java.lang.String r10 = ""
            java.lang.String r9 = r6.getProperty(r9, r10)
            java.lang.String r11 = "platform.library.suffix"
            java.lang.String r11 = r6.getProperty(r11, r10)
            org.bytedeco.javacpp.tools.Generator r12 = new org.bytedeco.javacpp.tools.Generator
            org.bytedeco.javacpp.tools.Logger r13 = r0.logger
            java.util.Properties r14 = r0.properties
            java.lang.String r15 = r0.encoding
            r12.<init>(r13, r14, r15)
            java.lang.String[] r13 = new java.lang.String[r3]
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r21 = 0
            r15 = r4[r21]
            r22 = r7
            java.lang.String r7 = "jnijavacpp"
            java.lang.String r14 = F9.k.c(r14, r15, r7, r8)
            r13[r21] = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r15 = r4[r22]
            java.lang.String r14 = F9.k.c(r14, r15, r2, r8)
            r13[r22] = r14
            java.io.File r14 = r0.configDirectory
            if (r14 == 0) goto L67
            java.io.File r14 = new java.io.File
            java.io.File r3 = r0.configDirectory
            r14.<init>(r3, r7)
            java.lang.String r3 = r14.getPath()
            goto L68
        L67:
            r3 = 0
        L68:
            java.io.File r14 = r0.configDirectory
            if (r14 == 0) goto L78
            java.io.File r14 = new java.io.File
            java.io.File r15 = r0.configDirectory
            r14.<init>(r15, r2)
            java.lang.String r14 = r14.getPath()
            goto L79
        L78:
            r14 = 0
        L79:
            java.lang.String[] r3 = new java.lang.String[]{r3, r14}
            boolean r14 = r0.header
            java.lang.String r15 = ".h"
            if (r14 == 0) goto L90
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r1 = r4[r22]
            java.lang.String r1 = F9.k.c(r14, r1, r2, r15)
        L8e:
            r14 = 0
            goto L92
        L90:
            r1 = 0
            goto L8e
        L92:
            java.lang.String[] r1 = new java.lang.String[]{r14, r1}
            r18 = r1
            r17 = r14
            r14 = 2
            java.lang.String[] r1 = new java.lang.String[r14]
            java.lang.String r19 = "_jnijavacpp"
            r1[r21] = r19
            r1[r22] = r17
            r20 = r1
            java.lang.String[] r1 = new java.lang.String[r14]
            r1[r21] = r17
            r1[r22] = r19
            java.lang.String r14 = "java.class.path"
            java.lang.String r14 = java.lang.System.getProperty(r14)
            r19 = r1
            org.bytedeco.javacpp.tools.ClassScanner r1 = r0.classScanner
            org.bytedeco.javacpp.tools.UserClassLoader r1 = r1.getClassLoader()
            java.lang.String[] r1 = r1.getPaths()
            r23 = r3
            int r3 = r1.length
            r24 = r1
            r1 = r21
        Lc4:
            if (r1 >= r3) goto Ldb
            r25 = r1
            r1 = r24[r25]
            java.lang.StringBuilder r14 = G3.f.c(r14)
            r26 = r3
            java.lang.String r3 = java.io.File.pathSeparator
            java.lang.String r14 = J3.B.a(r14, r3, r1)
            int r1 = r25 + 1
            r3 = r26
            goto Lc4
        Ldb:
            r1 = 2
            java.lang.String[] r3 = new java.lang.String[r1]
            r17 = 0
            r3[r21] = r17
            r3[r22] = r14
            r16 = r3
            java.lang.Class[][] r3 = new java.lang.Class[r1][]
            r3[r21] = r17
            r3[r22] = r29
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r24 = J3.C1334e.a(r9, r7, r11)
            r1[r21] = r24
            java.lang.String r24 = J3.C1334e.a(r9, r2, r11)
            r1[r22] = r24
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L15f
            r7 = r22
            java.lang.String[] r13 = new java.lang.String[r7]
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r3 = r4[r21]
            java.lang.String r1 = F9.k.c(r1, r3, r2, r8)
            r13[r21] = r1
            java.io.File r1 = r0.configDirectory
            if (r1 == 0) goto L121
            java.io.File r1 = new java.io.File
            java.io.File r3 = r0.configDirectory
            r1.<init>(r3, r2)
            java.lang.String r1 = r1.getPath()
            goto L122
        L121:
            r1 = 0
        L122:
            java.lang.String[] r3 = new java.lang.String[]{r1}
            boolean r1 = r0.header
            if (r1 == 0) goto L136
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r4 = r4[r21]
            java.lang.String r1 = F9.k.c(r1, r4, r2, r15)
            goto L137
        L136:
            r1 = 0
        L137:
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r7 = 1
            java.lang.String[] r4 = new java.lang.String[r7]
            r17 = 0
            r4[r21] = r17
            java.lang.String[] r8 = new java.lang.String[r7]
            r8[r21] = r17
            java.lang.String[] r15 = new java.lang.String[r7]
            r15[r21] = r14
            java.lang.Class[][] r14 = new java.lang.Class[r7][]
            r14[r21] = r29
            r16 = r1
            java.lang.String[] r1 = new java.lang.String[r7]
            java.lang.String r2 = J3.C1334e.a(r9, r2, r11)
            r1[r21] = r2
            r2 = r1
            r9 = r14
            r7 = r15
            r1 = r16
        L15d:
            r11 = r13
            goto L16e
        L15f:
            r17 = 0
            r2 = r1
            r9 = r3
            r7 = r16
            r1 = r18
            r8 = r19
            r4 = r20
            r3 = r23
            goto L15d
        L16e:
            int r13 = r11.length
            java.lang.String[] r14 = new java.lang.String[r13]
            int r15 = r11.length
            r29 = r3
            java.lang.String[] r3 = new java.lang.String[r15]
            r23 = r3
            r30 = r4
            r3 = r21
        L17c:
            int r4 = r11.length
            if (r3 >= r4) goto L223
            if (r3 != 0) goto L18e
            if (r31 != 0) goto L18e
            r24 = r3
            r25 = r7
            r4 = r13
            r7 = r14
            r3 = r15
            r26 = r17
            goto L217
        L18e:
            org.bytedeco.javacpp.tools.Logger r4 = r0.logger
            r24 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r25 = r7
            java.lang.String r7 = "Generating "
            r3.<init>(r7)
            r7 = r11[r24]
            r3.append(r7)
            java.lang.String r3 = r3.toString()
            r4.info(r3)
            r3 = r29[r24]
            if (r3 == 0) goto L1be
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r29[r24]
            r3.append(r4)
            java.lang.String r4 = java.io.File.separator
            java.lang.String r7 = "jni-config.json"
            java.lang.String r3 = J3.B.a(r3, r4, r7)
            goto L1c0
        L1be:
            r3 = r17
        L1c0:
            r14[r24] = r3
            r3 = r29[r24]
            if (r3 == 0) goto L1de
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r29[r24]
            r3.append(r4)
            java.lang.String r4 = java.io.File.separator
            java.lang.String r7 = "reflect-config.json"
            java.lang.String r3 = J3.B.a(r3, r4, r7)
            r27 = r15
            r15 = r3
            r3 = r27
            goto L1e1
        L1de:
            r3 = r15
            r15 = r17
        L1e1:
            r23[r24] = r15
            r4 = r13
            r13 = r11[r24]
            r7 = r14
            r14 = r7[r24]
            r16 = r1[r24]
            r18 = r17
            r17 = r30[r24]
            r19 = r18
            r18 = r8[r24]
            r20 = r19
            r19 = r25[r24]
            r26 = r20
            r20 = r9[r24]
            boolean r13 = r12.generate(r13, r14, r15, r16, r17, r18, r19, r20)
            if (r13 != 0) goto L217
            org.bytedeco.javacpp.tools.Logger r0 = r0.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Nothing generated for "
            r1.<init>(r2)
            r2 = r11[r24]
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            return r26
        L217:
            int r13 = r24 + 1
            r15 = r3
            r14 = r7
            r3 = r13
            r7 = r25
            r17 = r26
            r13 = r4
            goto L17c
        L223:
            r4 = r13
            r7 = r14
            r3 = r15
            boolean r8 = r0.compile
            if (r8 == 0) goto L322
            java.util.Properties r8 = r0.properties
            java.lang.String r9 = "platform.library.static"
            java.lang.String r12 = "false"
            java.lang.String r8 = r8.getProperty(r9, r12)
            java.lang.String r8 = r8.toLowerCase()
            java.lang.String r9 = "true"
            boolean r9 = r8.equals(r9)
            java.lang.String r12 = "Compiling "
            if (r9 != 0) goto L284
            java.lang.String r9 = "t"
            boolean r9 = r8.equals(r9)
            if (r9 != 0) goto L284
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L251
            goto L284
        L251:
            int r8 = r2.length
            r22 = 1
            int r8 = r8 + (-1)
            r2 = r2[r8]
            org.bytedeco.javacpp.tools.Logger r8 = r0.logger
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r12)
            java.lang.String r10 = r5.getPath()
            r9.append(r10)
            java.lang.String r10 = java.io.File.separator
            r9.append(r10)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r8.info(r9)
            int r6 = r0.compile(r11, r2, r6, r5)
            r8 = 1
            java.io.File[] r9 = new java.io.File[r8]
            java.io.File r8 = new java.io.File
            r8.<init>(r5, r2)
            r9[r21] = r8
            goto L2cc
        L284:
            int r8 = r11.length
            java.io.File[] r9 = new java.io.File[r8]
            r8 = r21
            r10 = r8
        L28a:
            if (r8 != 0) goto L2cb
            int r13 = r11.length
            if (r10 >= r13) goto L2cb
            if (r10 != 0) goto L294
            if (r31 != 0) goto L294
            goto L2c8
        L294:
            org.bytedeco.javacpp.tools.Logger r8 = r0.logger
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>(r12)
            java.lang.String r14 = r5.getPath()
            r13.append(r14)
            java.lang.String r14 = java.io.File.separator
            r13.append(r14)
            r14 = r2[r10]
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r8.info(r13)
            r8 = r11[r10]
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r13 = r2[r10]
            int r8 = r0.compile(r8, r13, r6, r5)
            java.io.File r13 = new java.io.File
            r14 = r2[r10]
            r13.<init>(r5, r14)
            r9[r10] = r13
        L2c8:
            int r10 = r10 + 1
            goto L28a
        L2cb:
            r6 = r8
        L2cc:
            if (r6 != 0) goto L316
            int r2 = r11.length
            r22 = 1
            int r2 = r2 + (-1)
        L2d3:
            if (r2 < 0) goto L336
            if (r2 != 0) goto L2da
            if (r32 != 0) goto L2da
            goto L313
        L2da:
            boolean r5 = r0.deleteJniFiles
            if (r5 == 0) goto L2fe
            org.bytedeco.javacpp.tools.Logger r5 = r0.logger
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Deleting "
            r6.<init>(r8)
            r8 = r11[r2]
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r5.info(r6)
            java.io.File r5 = new java.io.File
            r6 = r11[r2]
            r5.<init>(r6)
            r5.delete()
            goto L313
        L2fe:
            org.bytedeco.javacpp.tools.Logger r5 = r0.logger
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r8 = "Keeping "
            r6.<init>(r8)
            r8 = r11[r2]
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            r5.info(r6)
        L313:
            int r2 = r2 + (-1)
            goto L2d3
        L316:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Process exited with an error: "
            java.lang.String r1 = F9.c.a(r6, r1)
            r0.<init>(r1)
            throw r0
        L322:
            int r2 = r11.length
            java.io.File[] r9 = new java.io.File[r2]
            r2 = r21
        L327:
            int r5 = r11.length
            if (r2 >= r5) goto L336
            java.io.File r5 = new java.io.File
            r6 = r11[r2]
            r5.<init>(r6)
            r9[r2] = r5
            int r2 = r2 + 1
            goto L327
        L336:
            boolean r2 = r0.header
            if (r2 == 0) goto L35c
            int r2 = r1.length
            r5 = r21
        L33d:
            if (r5 >= r2) goto L35c
            r6 = r1[r5]
            if (r6 == 0) goto L359
            int r8 = r9.length
            r22 = 1
            int r8 = r8 + 1
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r9, r8)
            java.io.File[] r8 = (java.io.File[]) r8
            int r9 = r8.length
            int r9 = r9 + (-1)
            java.io.File r10 = new java.io.File
            r10.<init>(r6)
            r8[r9] = r10
            r9 = r8
        L359:
            int r5 = r5 + 1
            goto L33d
        L35c:
            java.io.File r0 = r0.configDirectory
            if (r0 == 0) goto L3a5
            r0 = r21
        L362:
            if (r0 >= r4) goto L381
            r1 = r7[r0]
            if (r1 == 0) goto L37e
            int r2 = r9.length
            r22 = 1
            int r2 = r2 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r9, r2)
            java.io.File[] r2 = (java.io.File[]) r2
            int r5 = r2.length
            int r5 = r5 + (-1)
            java.io.File r6 = new java.io.File
            r6.<init>(r1)
            r2[r5] = r6
            r9 = r2
        L37e:
            int r0 = r0 + 1
            goto L362
        L381:
            r0 = r21
        L383:
            if (r0 >= r3) goto L3a5
            r1 = r23[r0]
            if (r1 == 0) goto L3a0
            int r2 = r9.length
            r22 = 1
            int r2 = r2 + 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r9, r2)
            java.io.File[] r2 = (java.io.File[]) r2
            int r4 = r2.length
            int r4 = r4 + (-1)
            java.io.File r5 = new java.io.File
            r5.<init>(r1)
            r2[r4] = r5
            r9 = r2
            goto L3a2
        L3a0:
            r22 = 1
        L3a2:
            int r0 = r0 + 1
            goto L383
        L3a5:
            return r9
    }

    public java.io.File getOutputPath(java.lang.Class[] r20, java.lang.String[] r21) throws java.io.IOException {
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = ".class"
            java.lang.String r3 = "/"
            r0.cleanOutputDirectory()
            java.io.File r4 = r0.outputDirectory
            if (r4 == 0) goto L14
            java.io.File r4 = org.bytedeco.javacpp.Loader.getCanonicalFile(r4)
            goto L15
        L14:
            r4 = 0
        L15:
            java.util.Properties r6 = r0.properties
            r7 = 1
            org.bytedeco.javacpp.ClassProperties r6 = org.bytedeco.javacpp.Loader.loadProperties(r1, r6, r7)
            java.util.Properties r8 = r0.properties
            java.lang.String r9 = "platform"
            java.lang.String r8 = r8.getProperty(r9)
            java.util.Properties r9 = r0.properties
            java.lang.String r10 = "platform.extension"
            java.lang.String r9 = r9.getProperty(r10)
            java.lang.String r10 = ""
            if (r4 == 0) goto L46
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = r4.getPath()
            r11.append(r12)
            java.lang.String r12 = java.io.File.separator
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            goto L47
        L46:
            r11 = r10
        L47:
            java.lang.String r12 = "platform.library.path"
            java.lang.String r6 = r6.getProperty(r12, r10)
            r12 = 0
            if (r21 == 0) goto L54
            r21[r7] = r11
            r21[r12] = r11
        L54:
            if (r4 != 0) goto L1cb
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r4.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r3 = r1[r12]     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r3 = r3.getName()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r11 = 46
            r13 = 47
            java.lang.String r3 = r3.replace(r11, r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r4.append(r3)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r4.append(r2)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r3 = r4.toString()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r4 = r1[r12]     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.net.URL r4 = org.bytedeco.javacpp.Loader.findResource(r4, r3)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r4 = r4.toString()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r14 = r4.lastIndexOf(r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r14 = r14 + r7
            java.lang.String r14 = r4.substring(r12, r14)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r15 = r7
        L87:
            int r5 = r1.length     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            if (r15 >= r5) goto Lf6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r5.<init>()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r5.append(r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r16 = r1[r15]     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r17 = r7
            java.lang.String r7 = r16.getName()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r7 = r7.replace(r11, r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r5.append(r7)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r5.append(r2)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r5 = r5.toString()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r7 = r1[r15]     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.net.URL r5 = org.bytedeco.javacpp.Loader.findResource(r7, r5)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r5 = r5.toString()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r7 = r5.lastIndexOf(r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r7 = r7 + 1
            java.lang.String r5 = r5.substring(r12, r7)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r7 = r5.length()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r11 = r14.length()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            if (r7 < r11) goto Lc8
            r7 = r5
            goto Lc9
        Lc8:
            r7 = r14
        Lc9:
            int r11 = r5.length()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            int r12 = r14.length()     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            if (r11 >= r12) goto Ld4
            r14 = r5
        Ld4:
            boolean r5 = r7.startsWith(r14)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            if (r5 != 0) goto Lee
            int r5 = r14.lastIndexOf(r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            if (r5 <= 0) goto Lee
            int r5 = r14.lastIndexOf(r13)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r11 = 0
            java.lang.String r14 = r14.substring(r11, r5)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            goto Ld4
        Lea:
            r0 = move-exception
            r5 = 0
            goto L1b0
        Lee:
            int r15 = r15 + 1
            r7 = r17
            r11 = 46
            r12 = 0
            goto L87
        Lf6:
            r17 = r7
            java.net.URI r1 = new java.net.URI     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            r1.<init>(r14)     // Catch: java.lang.IllegalArgumentException -> Lea java.net.URISyntaxException -> L1c4
            java.lang.String r2 = "file"
            java.lang.String r5 = r1.getScheme()     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            boolean r2 = r2.equals(r5)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            java.io.File r5 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            org.bytedeco.javacpp.tools.ClassScanner r0 = r0.classScanner     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            org.bytedeco.javacpp.tools.UserClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            java.lang.String[] r0 = r0.getPaths()     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            r18 = 0
            r0 = r0[r18]     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            r5.<init>(r0)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            java.io.File r0 = org.bytedeco.javacpp.Loader.getCanonicalFile(r5)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            if (r2 == 0) goto L12a
            java.io.File r5 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            r5.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            goto L13a
        L126:
            r0 = move-exception
            r5 = r1
            goto L1b0
        L12a:
            java.io.File r5 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r7 = r3.lastIndexOf(r13)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r7 = r7 + 1
            r11 = 0
            java.lang.String r7 = r3.substring(r11, r7)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            r5.<init>(r0, r7)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
        L13a:
            java.net.URI r7 = new java.net.URI     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r11 = r4.length()     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r3 = r3.length()     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r11 = r11 - r3
            int r11 = r11 + 1
            r3 = 0
            java.lang.String r4 = r4.substring(r3, r11)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            r7.<init>(r4)     // Catch: java.lang.IllegalArgumentException -> L126 java.net.URISyntaxException -> L1c4
            int r1 = r6.length()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            if (r1 <= 0) goto L162
            if (r2 == 0) goto L160
            java.io.File r1 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r1.<init>(r7)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            goto L17a
        L15d:
            r0 = move-exception
            r5 = r7
            goto L1b0
        L160:
            r1 = r0
            goto L17a
        L162:
            java.io.File r1 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r2.<init>()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r2.append(r8)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            if (r9 == 0) goto L16f
            goto L170
        L16f:
            r9 = r10
        L170:
            r2.append(r9)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r2 = r2.toString()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r1.<init>(r5, r2)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
        L17a:
            java.io.File r4 = new java.io.File     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r4.<init>(r1, r6)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r1.<init>()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r2 = r5.getPath()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r1.append(r2)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r2 = java.io.File.separator     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r1.append(r2)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r1 = r1.toString()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            if (r21 == 0) goto L1cb
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r3.<init>()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r3.append(r0)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r3.append(r2)     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            java.lang.String r0 = r3.toString()     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r18 = 0
            r21[r18] = r0     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            r21[r17] = r1     // Catch: java.lang.IllegalArgumentException -> L15d java.net.URISyntaxException -> L1c4
            goto L1cb
        L1b0:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "URI: "
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
        L1c4:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L1cb:
            boolean r0 = r4.exists()
            if (r0 != 0) goto L1d4
            r4.mkdirs()
        L1d4:
            return r4
    }

    public java.util.Properties getProperties() {
            r0 = this;
            java.util.Properties r0 = r0.properties
            return r0
    }

    public java.lang.String getProperty(java.lang.String r1) {
            r0 = this;
            java.util.Properties r0 = r0.properties
            java.lang.String r0 = r0.getProperty(r1)
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder header(boolean r1) {
            r0 = this;
            r0.header = r1
            return r0
    }

    public void includeJavaPaths(org.bytedeco.javacpp.ClassProperties r18, boolean r19) {
            r17 = this;
            r0 = r18
            java.lang.String r1 = "platform"
            java.lang.String r2 = ""
            java.lang.String r3 = r0.getProperty(r1, r2)
            java.lang.String r4 = "android"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L14
            goto L144
        L14:
            java.lang.String r3 = org.bytedeco.javacpp.Loader.getPlatform()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "platform.link.prefix"
            java.lang.String r5 = r0.getProperty(r5, r2)
            r4.append(r5)
            java.lang.String r5 = "jvm"
            r4.append(r5)
            java.lang.String r6 = "platform.link.suffix"
            java.lang.String r6 = r0.getProperty(r6, r2)
            r4.append(r6)
            java.lang.String r10 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "platform.library.prefix"
            java.lang.String r6 = r0.getProperty(r6, r2)
            r4.append(r6)
            r4.append(r5)
            java.lang.String r6 = "platform.library.suffix"
            java.lang.String r2 = r0.getProperty(r6, r2)
            r4.append(r2)
            java.lang.String r12 = r4.toString()
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>()
            org.bytedeco.javacpp.tools.Builder$1 r7 = new org.bytedeco.javacpp.tools.Builder$1
            r8 = r17
            r7.<init>(r8, r9, r10, r11, r12)
            r2 = 2
            java.io.File[] r4 = new java.io.File[r2]
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L145
            java.lang.String r8 = "java.home"
            java.lang.String r8 = java.lang.System.getProperty(r8)     // Catch: java.lang.Throwable -> L145
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L145
            java.io.File r6 = org.bytedeco.javacpp.Loader.getCanonicalFile(r6)     // Catch: java.lang.Throwable -> L145
            r8 = 0
            r4[r8] = r6     // Catch: java.lang.Throwable -> L145
            java.io.File r6 = r6.getParentFile()     // Catch: java.lang.Throwable -> L145
            java.io.File r6 = org.bytedeco.javacpp.Loader.getCanonicalFile(r6)     // Catch: java.lang.Throwable -> L145
            r10 = 1
            r4[r10] = r6     // Catch: java.lang.Throwable -> L145
            r6 = r8
        L88:
            if (r6 >= r2) goto Lf6
            r12 = r4[r6]
            r9.clear()
            r11.clear()
            java.util.ArrayList r13 = new java.util.ArrayList
            java.io.File[] r12 = r12.listFiles(r7)
            java.util.List r12 = java.util.Arrays.asList(r12)
            r13.<init>(r12)
        L9f:
            boolean r12 = r13.isEmpty()
            if (r12 != 0) goto Le4
            int r12 = r13.size()
            int r12 = r12 - r10
            java.lang.Object r12 = r13.remove(r12)
            java.io.File r12 = (java.io.File) r12
            java.lang.String r14 = r12.getPath()
            java.io.File[] r12 = r12.listFiles(r7)
            if (r14 == 0) goto L9f
            if (r12 != 0) goto Lbd
            goto L9f
        Lbd:
            int r15 = r12.length
            r2 = r8
        Lbf:
            if (r2 >= r15) goto Le2
            r16 = r12[r2]
            java.io.File r16 = org.bytedeco.javacpp.Loader.getCanonicalFile(r16)     // Catch: java.io.IOException -> Lca
        Lc7:
            r17 = r16
            goto Lcf
        Lca:
            java.io.File r16 = r16.getAbsoluteFile()
            goto Lc7
        Lcf:
            java.lang.String r10 = r17.getPath()
            boolean r10 = r14.startsWith(r10)
            if (r10 != 0) goto Lde
            r10 = r17
            r13.add(r10)
        Lde:
            int r2 = r2 + 1
            r10 = 1
            goto Lbf
        Le2:
            r2 = 2
            goto L9f
        Le4:
            boolean r2 = r9.isEmpty()
            if (r2 != 0) goto Lf1
            boolean r2 = r11.isEmpty()
            if (r2 != 0) goto Lf1
            goto Lf6
        Lf1:
            int r6 = r6 + 1
            r2 = 2
            r10 = 1
            goto L88
        Lf6:
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L10c
            java.io.File r2 = new java.io.File
            java.lang.String r4 = "/System/Library/Frameworks/JavaVM.framework/Headers/"
            r2.<init>(r4)
            boolean r2 = r2.isDirectory()
            if (r2 == 0) goto L10c
            r9.add(r4)
        L10c:
            java.lang.String r2 = "platform.includepath"
            r0.addAll(r2, r9)
            java.lang.String r1 = r0.getProperty(r1, r3)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L144
            if (r19 == 0) goto L144
            java.lang.String r1 = "platform.link"
            java.util.List r1 = r0.get(r1)
            r1.add(r8, r5)
            java.lang.String r1 = "platform.linkpath"
            r0.addAll(r1, r11)
            java.lang.String r1 = "macosx"
            boolean r1 = r3.startsWith(r1)
            if (r1 == 0) goto L144
            boolean r1 = r11.isEmpty()
            if (r1 == 0) goto L144
            java.lang.String r1 = "JavaVM"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r2 = "platform.framework"
            r0.addAll(r2, r1)
        L144:
            return
        L145:
            r0 = move-exception
            r8 = r17
            org.bytedeco.javacpp.tools.Logger r1 = r8.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not include header files from java.home:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.warn(r0)
            return
    }

    public org.bytedeco.javacpp.tools.Builder jarPrefix(java.lang.String r1) {
            r0 = this;
            r0.jarPrefix = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder outputDirectory(java.io.File r1) {
            r0 = this;
            r0.outputDirectory = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder outputDirectory(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto La
        L4:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r2 = r0
        La:
            r1.outputDirectory(r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder outputName(java.lang.String r1) {
            r0 = this;
            r0.outputName = r1
            return r0
    }

    public java.io.File[] parse(java.lang.String[] r6, java.lang.Class r7) throws java.io.IOException, org.bytedeco.javacpp.tools.ParserException {
            r5 = this;
            r5.cleanOutputDirectory()
            org.bytedeco.javacpp.tools.Parser r0 = new org.bytedeco.javacpp.tools.Parser
            org.bytedeco.javacpp.tools.Logger r1 = r5.logger
            java.util.Properties r2 = r5.properties
            java.lang.String r3 = r5.encoding
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            java.io.File r5 = r5.outputDirectory
            java.io.File[] r5 = r0.parse(r5, r6, r7)
            return r5
    }

    public org.bytedeco.javacpp.tools.Builder properties(java.lang.String r2) {
            r1 = this;
            if (r2 == 0) goto L9
            r0 = 0
            java.util.Properties r2 = org.bytedeco.javacpp.Loader.loadProperties(r2, r0)
            r1.properties = r2
        L9:
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder properties(java.util.Properties r3) {
            r2 = this;
            if (r3 == 0) goto L26
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        La:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r2.property(r1, r0)
            goto La
        L26:
            return r2
    }

    public org.bytedeco.javacpp.tools.Builder property(java.lang.String r3) {
            r2 = this;
            r0 = 61
            int r0 = r3.indexOf(r0)
            if (r0 >= 0) goto Le
            r0 = 58
            int r0 = r3.indexOf(r0)
        Le:
            r1 = 0
            java.lang.String r1 = r3.substring(r1, r0)
            int r0 = r0 + 1
            java.lang.String r3 = r3.substring(r0)
            r2.property(r1, r3)
            return r2
    }

    public org.bytedeco.javacpp.tools.Builder property(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            int r0 = r2.length()
            if (r0 <= 0) goto L11
            int r0 = r3.length()
            if (r0 <= 0) goto L11
            java.util.Properties r0 = r1.properties
            r0.put(r2, r3)
        L11:
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder propertyFile(java.io.File r3) throws java.io.IOException {
            r2 = this;
            if (r3 != 0) goto L3
            return r2
        L3:
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r3)
            java.util.Properties r3 = new java.util.Properties
            r3.<init>()
            r2.properties = r3
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.NoSuchMethodError -> L18
            r1.<init>(r0)     // Catch: java.lang.NoSuchMethodError -> L18
            r3.load(r1)     // Catch: java.lang.NoSuchMethodError -> L18
            goto L1d
        L18:
            java.util.Properties r3 = r2.properties
            r3.load(r0)
        L1d:
            r0.close()
            return r2
    }

    public org.bytedeco.javacpp.tools.Builder propertyFile(java.lang.String r2) throws java.io.IOException {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto La
        L4:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r2 = r0
        La:
            r1.propertyFile(r2)
            return r1
    }

    public org.bytedeco.javacpp.tools.Builder workingDirectory(java.io.File r1) {
            r0 = this;
            r0.workingDirectory = r1
            return r0
    }

    public org.bytedeco.javacpp.tools.Builder workingDirectory(java.lang.String r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto La
        L4:
            java.io.File r0 = new java.io.File
            r0.<init>(r2)
            r2 = r0
        La:
            r1.workingDirectory(r2)
            return r1
    }
}
