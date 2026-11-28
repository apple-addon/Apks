package org.bytedeco.javacpp.tools;

import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipEntry;
import org.bytedeco.javacpp.ClassProperties;
import org.bytedeco.javacpp.Loader;
import p000A.C0002c;
import p118F9.C1357c;
import p118F9.C1365k;
import p133G3.C1491f;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Builder {
    String[] buildCommand;
    ClassScanner classScanner;
    boolean clean;
    CommandExecutor commandExecutor;
    boolean compile;
    Collection<String> compilerOptions;
    File configDirectory;
    boolean copyLibs;
    boolean copyResources;
    boolean deleteJniFiles;
    String encoding;
    Map<String, String> environmentVariables;
    boolean generate;
    boolean header;
    String jarPrefix;
    final Logger logger;
    File outputDirectory;
    String outputName;
    Properties properties;
    File workingDirectory;

    public Builder() {
        this(Logger.create(Builder.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.bytedeco.javacpp.tools.Builder] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static void main(String[] strArr) throws Exception {
        int i10;
        boolean z10;
        String strSubstring;
        int i11 = 2;
        boolean z11 = true;
        ?? builder = new Builder();
        ?? r10 = 0;
        String str = null;
        int length = 0;
        boolean z12 = false;
        boolean z13 = false;
        String str2 = null;
        String[] strArr2 = null;
        while (length < strArr.length) {
            if ("-help".equals(strArr[length]) || "--help".equals(strArr[length])) {
                i11 = i11;
                z10 = z11 ? 1 : 0;
                printHelp();
                System.exit(r10);
            } else if ("-classpath".equals(strArr[length]) || "-cp".equals(strArr[length]) || "-lib".equals(strArr[length])) {
                i11 = i11;
                z10 = z11 ? 1 : 0;
                length++;
                builder.classPaths(strArr[length]);
            } else {
                if ("-encoding".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.encoding(strArr[length]);
                } else if ("-d".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.outputDirectory(strArr[length]);
                } else if ("-o".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.outputName(strArr[length]);
                } else if ("-clean".equals(strArr[length])) {
                    builder.clean(z11);
                } else if ("-nocpp".equals(strArr[length]) || "-nogenerate".equals(strArr[length])) {
                    i11 = i11;
                    z10 = z11 ? 1 : 0;
                    builder.generate(r10);
                } else if ("-cpp".equals(strArr[length]) || "-nocompile".equals(strArr[length])) {
                    i11 = i11;
                    z10 = z11 ? 1 : 0;
                    builder.compile(r10);
                } else if ("-nodelete".equals(strArr[length])) {
                    builder.deleteJniFiles(r10);
                } else if ("-header".equals(strArr[length])) {
                    builder.header(z11);
                } else if ("-copylibs".equals(strArr[length])) {
                    builder.copyLibs(z11);
                } else if ("-copyresources".equals(strArr[length])) {
                    builder.copyResources(z11);
                } else if ("-configdir".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.configDirectory(strArr[length]);
                } else if ("-jarprefix".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.jarPrefix(strArr[length]);
                } else if ("-properties".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.properties(strArr[length]);
                } else if ("-propertyfile".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.propertyFile(strArr[length]);
                } else if (strArr[length].startsWith("-D")) {
                    if (strArr[length].length() > i11) {
                        strSubstring = strArr[length].substring(i11);
                    } else {
                        length += z11 ? 1 : 0;
                        strSubstring = strArr[length];
                    }
                    builder.property(strSubstring);
                } else if ("-Xcompiler".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    builder.compilerOptions(strArr[length]);
                } else if ("-clear".equals(strArr[length])) {
                    i11 = i11;
                    z12 = z11 ? 1 : 0;
                    z10 = z12 ? 1 : 0;
                } else if ("-mod".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    str2 = strArr[length];
                } else if ("-exec".equals(strArr[length])) {
                    strArr2 = (String[]) Arrays.copyOfRange(strArr, length + (z11 ? 1 : 0), strArr.length);
                    length = strArr.length;
                } else if ("-print".equals(strArr[length])) {
                    length += z11 ? 1 : 0;
                    str = strArr[length];
                } else if (strArr[length].startsWith("-")) {
                    builder.logger.error("Invalid option \"" + strArr[length] + "\"");
                    printHelp();
                    System.exit(z11 ? 1 : 0);
                } else {
                    String strSubstring2 = strArr[length];
                    if (strSubstring2.endsWith(".java")) {
                        ArrayList arrayList = new ArrayList(Arrays.asList("javac", "-cp"));
                        String property = System.getProperty("java.class.path");
                        String[] paths = builder.classScanner.getClassLoader().getPaths();
                        int length2 = paths.length;
                        for (?? r11 = r10; r11 < length2; r11++) {
                            property = C2446B.m3847a(C1491f.m2562c(property), File.pathSeparator, paths[r11]);
                            z11 = z11 ? 1 : 0;
                        }
                        z10 = z11;
                        arrayList.add(property);
                        arrayList.add(strSubstring2);
                        int iExecuteCommand = builder.commandExecutor.executeCommand(arrayList, builder.workingDirectory, builder.environmentVariables);
                        if (iExecuteCommand != 0) {
                            throw new RuntimeException("Could not compile " + strSubstring2 + ": " + iExecuteCommand);
                        }
                        strSubstring2 = strSubstring2.replace(File.separatorChar, '.').replace('/', '.').substring(0, strSubstring2.length() - 5);
                    } else {
                        z10 = z11 ? 1 : 0;
                    }
                    builder.classesOrPackages(strSubstring2);
                    z13 = z10 ? 1 : 0;
                }
                i11 = i11;
                z10 = z11 ? 1 : 0;
            }
            length++;
            i11 = i11;
            z11 = z10;
            r10 = 0;
            z12 = z12;
            z13 = z13;
        }
        int i12 = i11;
        boolean z14 = z11 ? 1 : 0;
        if (z12) {
            Loader.clearCacheDir();
        }
        if (str != null) {
            Collection<Class> classes = builder.classScanner.getClasses();
            ClassProperties classPropertiesLoadProperties = Loader.loadProperties((Class[]) classes.toArray(new Class[classes.size()]), builder.properties, z14);
            builder.includeJavaPaths(classPropertiesLoadProperties, builder.header);
            Iterator<String> it = classPropertiesLoadProperties.get(str).iterator();
            while (it.hasNext()) {
                System.out.println(it.next());
            }
            System.exit(0);
        } else if (!z12 && !z13) {
            printHelp();
            System.exit(i12);
        }
        File[] fileArrBuild = builder.build();
        Collection<Class> classes2 = builder.classScanner.getClasses();
        if (str2 != null) {
            String name = classes2.iterator().next().getPackage().getName();
            StringBuilder sbM3022h = C1787a.m3022h("open module ", name, ".");
            sbM3022h.append(builder.properties.getProperty("platform").replace('-', '.'));
            String strM2299c = C1365k.m2299c(sbM3022h, " {\n  requires transitive ", name, ";\n}\n");
            i10 = 0;
            Path path = Paths.get(str2, new String[0]);
            Path parent = path.getParent();
            if (parent != null) {
                Files.createDirectories(parent, new FileAttribute[0]);
            }
            byte[] bytes = strM2299c.getBytes();
            OpenOption[] openOptionArr = new OpenOption[i12];
            openOptionArr[0] = StandardOpenOption.CREATE;
            openOptionArr[1] = StandardOpenOption.TRUNCATE_EXISTING;
            Files.write(path, bytes, openOptionArr);
        } else {
            i10 = 0;
        }
        if (fileArrBuild == null || fileArrBuild.length <= 0 || classes2.isEmpty() || strArr2 == null) {
            return;
        }
        Class next = classes2.iterator().next();
        ArrayList arrayList2 = new ArrayList(Arrays.asList("java", "-cp"));
        String property2 = System.getProperty("java.class.path");
        String[] paths2 = builder.classScanner.getClassLoader().getPaths();
        int length3 = paths2.length;
        while (i10 < length3) {
            property2 = C2446B.m3847a(C1491f.m2562c(property2), File.pathSeparator, paths2[i10]);
            i10++;
        }
        arrayList2.add(property2);
        arrayList2.add(next.getCanonicalName());
        arrayList2.addAll(Arrays.asList(strArr2));
        System.exit(builder.commandExecutor.executeCommand(arrayList2, builder.workingDirectory, builder.environmentVariables));
    }

    public static void printHelp() {
        String implementationVersion = Builder.class.getPackage().getImplementationVersion();
        if (implementationVersion == null) {
            implementationVersion = PlaybackSource.UNKNOWN;
        }
        System.out.println("JavaCPP version " + implementationVersion + "\nCopyright (C) 2011-2022 Samuel Audet <samuel.audet@gmail.com>\nProject site: https://github.com/bytedeco/javacpp");
        System.out.println();
        System.out.println("Usage: java -jar javacpp.jar [options] [class or package (suffixed with .* or .**)] [commands]");
        System.out.println();
        System.out.println("where options include:");
        System.out.println();
        System.out.println("    -classpath <path>      Load user classes from path");
        System.out.println("    -encoding <name>       Character encoding used for input and output files");
        System.out.println("    -d <directory>         Output all generated files to directory");
        System.out.println("    -o <name>              Output everything in a file named after given name");
        System.out.println("    -clean                 Delete the output directory before generating anything in it");
        System.out.println("    -nogenerate            Do not try to generate C++ source files, only try to parse header files");
        System.out.println("    -nocompile             Do not compile or delete the generated C++ source files");
        System.out.println("    -nodelete              Do not delete generated C++ JNI files after compilation");
        System.out.println("    -header                Generate header file with declarations of callbacks functions");
        System.out.println("    -copylibs              Copy to output directory dependent libraries (link and preload)");
        System.out.println("    -copyresources         Copy to output directory resources listed in properties");
        System.out.println("    -configdir <directory> Also create config files for GraalVM native-image in directory");
        System.out.println("    -jarprefix <prefix>    Also create a JAR file named \"<prefix>-<platform>.jar\"");
        System.out.println("    -properties <resource> Load all platform properties from resource");
        System.out.println("    -propertyfile <file>   Load all platform properties from file");
        System.out.println("    -D<property>=<value>   Set platform property to value");
        System.out.println("    -Xcompiler <option>    Pass option directly to compiler");
        System.out.println();
        System.out.println("and where optional commands include:");
        System.out.println();
        System.out.println("    -clear                 Before doing anything else, delete all files from the cache");
        System.out.println("    -mod <file>            Output a module-info.java file for native JAR where module name is the package of the first class");
        System.out.println("    -exec [args...]        After build, call java command on the first class");
        System.out.println("    -print <property>      Print the given platform property, for example, \"platform.includepath\", and exit");
        System.out.println("                           \"platform.includepath\" has jni.h, jni_md.h, etc, and \"platform.linkpath\", the jvm library");
        System.out.println();
    }

    public Builder addProperty(String str, String... strArr) {
        if (strArr != null && strArr.length > 0) {
            String property = this.properties.getProperty("platform.path.separator");
            String property2 = this.properties.getProperty(str, "");
            for (String strM10d : strArr) {
                StringBuilder sbM2562c = C1491f.m2562c(property2);
                if (property2.length() != 0 && !property2.endsWith(property)) {
                    strM10d = C0002c.m10d(property, strM10d);
                }
                sbM2562c.append(strM10d);
                property2 = sbM2562c.toString();
            }
            this.properties.setProperty(str, property2);
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:223:0x05a2  */
    public File[] build() throws ParserException, InterruptedException, IOException {
        Class[] clsArr;
        Iterator it;
        HashMap map;
        HashMap map2;
        File[] fileArrGenerateAndCompile;
        String str;
        String str2;
        int i10;
        File parentFile;
        Iterator<String> it2;
        String str3;
        ClassProperties classProperties;
        File file;
        Iterator<Class> it3;
        File[] fileArr;
        String[] strArr = this.buildCommand;
        String str4 = "platform.link";
        String str5 = "platform.preload";
        boolean z10 = true;
        if (strArr != null && strArr.length > 0) {
            List<String> listAsList = Arrays.asList(strArr);
            String property = this.properties.getProperty("platform.buildpath", "");
            String property2 = this.properties.getProperty("platform.linkresource", "");
            String property3 = this.properties.getProperty("platform.buildresource", "");
            String property4 = this.properties.getProperty("platform.path.separator");
            ArrayList arrayList = new ArrayList();
            ClassProperties classProperties2 = null;
            for (Class cls : this.classScanner.getClasses()) {
                if (Loader.getEnclosingClass(cls) == cls) {
                    classProperties2 = Loader.loadProperties(cls, this.properties, z10);
                    if (classProperties2.isLoaded()) {
                        arrayList.addAll(classProperties2.get("platform.preload"));
                        arrayList.addAll(classProperties2.get("platform.link"));
                    } else {
                        this.logger.warn("Could not load platform properties for " + cls);
                    }
                    z10 = z10;
                }
            }
            if (classProperties2 == null) {
                classProperties2 = new ClassProperties(this.properties);
            }
            includeJavaPaths(classProperties2, this.header);
            if (this.environmentVariables == null) {
                this.environmentVariables = new HashMap();
            }
            for (Map.Entry<String, List<String>> entry : classProperties2.entrySet()) {
                String strReplace = entry.getKey().toUpperCase().replace('.', '_');
                String string = "";
                for (String strM10d : entry.getValue()) {
                    StringBuilder sbM2562c = C1491f.m2562c(string);
                    if (string.length() > 0 && !string.endsWith(property4)) {
                        strM10d = C0002c.m10d(property4, strM10d);
                    }
                    sbM2562c.append(strM10d);
                    string = sbM2562c.toString();
                }
                this.environmentVariables.put(strReplace, string);
            }
            String strReplace2 = property.replace(property4, File.pathSeparator);
            if (strReplace2.length() > 0 || property3.length() > 0) {
                String[] strArrSplit = property3.split(property4);
                int length = strArrSplit.length;
                for (int i11 = 0; i11 < length; i11++) {
                    File[] fileArrCacheResources = Loader.cacheResources(strArrSplit[i11]);
                    int length2 = fileArrCacheResources.length;
                    int i12 = 0;
                    while (i12 < length2) {
                        File file2 = fileArrCacheResources[i12];
                        String canonicalPath = Loader.getCanonicalPath(file2);
                        if (strReplace2.length() > 0) {
                            String str6 = File.pathSeparator;
                            if (!strReplace2.endsWith(str6)) {
                                strReplace2 = C0002c.m10d(strReplace2, str6);
                            }
                        }
                        String strM10d2 = C0002c.m10d(strReplace2, canonicalPath);
                        ArrayList arrayList2 = new ArrayList();
                        String[] strArrSplit2 = property2.split(property4);
                        int length3 = strArrSplit2.length;
                        String[] strArr2 = strArrSplit;
                        int i13 = 0;
                        while (i13 < length3) {
                            int i14 = length3;
                            File[] fileArrCacheResources2 = Loader.cacheResources(strArrSplit2[i13]);
                            int i15 = i13;
                            int length4 = fileArrCacheResources2.length;
                            int i16 = 0;
                            while (i16 < length4) {
                                int i17 = i16;
                                String canonicalPath2 = Loader.getCanonicalPath(fileArrCacheResources2[i16]);
                                if (canonicalPath2.startsWith(canonicalPath) && !canonicalPath2.equals(canonicalPath)) {
                                    arrayList2.add(canonicalPath2);
                                }
                                i16 = i17 + 1;
                            }
                            i13 = i15 + 1;
                            length3 = i14;
                        }
                        File[] fileArrListFiles = file2.listFiles();
                        if (fileArrListFiles != null) {
                            int length5 = fileArrListFiles.length;
                            int i18 = 0;
                            while (i18 < length5) {
                                Loader.createLibraryLink(fileArrListFiles[i18].getAbsolutePath(), classProperties2, null, (String[]) arrayList2.toArray(new String[arrayList2.size()]));
                                i18++;
                                fileArrListFiles = fileArrListFiles;
                            }
                        }
                        i12++;
                        strReplace2 = strM10d2;
                        strArrSplit = strArr2;
                    }
                }
                if (strReplace2.length() > 0) {
                    if (this.environmentVariables == null) {
                        this.environmentVariables = new LinkedHashMap();
                    }
                    this.environmentVariables.put("BUILD_PATH", strReplace2);
                    this.environmentVariables.put("BUILD_PATH_SEPARATOR", File.pathSeparator);
                }
            }
            int iExecuteCommand = this.commandExecutor.executeCommand(listAsList, this.workingDirectory, this.environmentVariables);
            if (iExecuteCommand == 0) {
                return null;
            }
            throw new RuntimeException(C1357c.m2282a(iExecuteCommand, "Process exited with an error: "));
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (this.classScanner.getClasses().isEmpty()) {
            String str7 = this.outputName;
            if (str7 == null || !str7.equals("jnijavacpp")) {
                return null;
            }
            File[] fileArrGenerateAndCompile2 = generateAndCompile(null, this.outputName, true, true);
            if (fileArrGenerateAndCompile2 != null && fileArrGenerateAndCompile2.length > 0) {
                arrayList3.addAll(Arrays.asList(fileArrGenerateAndCompile2));
            }
        }
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        Iterator<Class> it4 = this.classScanner.getClasses().iterator();
        while (it4.hasNext()) {
            Class next = it4.next();
            if (Loader.getEnclosingClass(next) == next) {
                ClassProperties classPropertiesLoadProperties = Loader.loadProperties(next, this.properties, false);
                if (classPropertiesLoadProperties.isLoaded()) {
                    if (Arrays.asList(next.getInterfaces()).contains(BuildEnabled.class)) {
                        try {
                            it3 = it4;
                            try {
                                ((BuildEnabled) next.newInstance()).init(this.logger, this.properties, this.encoding);
                            } catch (ClassCastException | IllegalAccessException | InstantiationException e10) {
                                e = e10;
                                this.logger.warn("Could not create an instance of " + next + ": " + e);
                            }
                        } catch (ClassCastException | IllegalAccessException | InstantiationException e11) {
                            e = e11;
                            it3 = it4;
                        }
                    } else {
                        it3 = it4;
                    }
                    String property5 = classPropertiesLoadProperties.getProperty("global");
                    if (property5 != null && !next.getName().equals(property5)) {
                        Iterator<Class> it5 = this.classScanner.getClasses().iterator();
                        boolean zEquals = false;
                        while (it5.hasNext()) {
                            zEquals |= it5.next().getName().equals(property5);
                        }
                        if ((!this.generate || !zEquals) && (fileArr = parse(this.classScanner.getClassLoader().getPaths(), next)) != null) {
                            arrayList3.addAll(Arrays.asList(fileArr));
                        }
                    }
                    it4 = it3;
                } else {
                    it3 = it4;
                }
                if (!classPropertiesLoadProperties.isLoaded()) {
                    classPropertiesLoadProperties = Loader.loadProperties(next, this.properties, true);
                }
                if (classPropertiesLoadProperties.isLoaded()) {
                    List<String> list = classPropertiesLoadProperties.get("platform.executable");
                    Iterator<String> it6 = list.iterator();
                    while (it6.hasNext()) {
                        String str8 = it6.next().split("#")[0];
                        LinkedHashSet linkedHashSet = (LinkedHashSet) map3.get(str8);
                        if (linkedHashSet == null) {
                            arrayList4.add(str8);
                            linkedHashSet = new LinkedHashSet();
                            map3.put(str8, linkedHashSet);
                        }
                        linkedHashSet.addAll(classPropertiesLoadProperties.getEffectiveClasses());
                    }
                    if (list.size() <= 0) {
                        String property6 = this.outputName;
                        if (property6 == null) {
                            property6 = classPropertiesLoadProperties.getProperty("platform.library", "");
                        }
                        if (this.generate && property6.length() != 0) {
                            LinkedHashSet linkedHashSet2 = (LinkedHashSet) map4.get(property6);
                            if (linkedHashSet2 == null) {
                                arrayList4.add(property6);
                                linkedHashSet2 = new LinkedHashSet();
                                map4.put(property6, linkedHashSet2);
                            }
                            linkedHashSet2.addAll(classPropertiesLoadProperties.getEffectiveClasses());
                        }
                    }
                } else {
                    this.logger.warn("Could not load platform properties for " + next);
                }
                it4 = it3;
            }
        }
        Iterator it7 = arrayList4.iterator();
        int i19 = 0;
        while (it7.hasNext()) {
            String str9 = (String) it7.next();
            LinkedHashSet linkedHashSet3 = (LinkedHashSet) map3.get(str9);
            LinkedHashSet linkedHashSet4 = (LinkedHashSet) map4.get(str9);
            if (linkedHashSet3 != null) {
                clsArr = (Class[]) linkedHashSet3.toArray(new Class[linkedHashSet3.size()]);
                ClassProperties classPropertiesLoadProperties2 = Loader.loadProperties(clsArr, this.properties, true);
                String strM3980a = C2495e.m3980a(classPropertiesLoadProperties2.getProperty("platform.executable.prefix", ""), str9, classPropertiesLoadProperties2.getProperty("platform.executable.suffix", ""));
                Iterator<String> it8 = classPropertiesLoadProperties2.get("platform.executablepath").iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        it = it7;
                        map = map3;
                        map2 = map4;
                        fileArrGenerateAndCompile = null;
                        break;
                    }
                    String next2 = it8.next();
                    it = it7;
                    Path path = Paths.get(next2, strM3980a);
                    map = map3;
                    map2 = map4;
                    if (!Files.exists(path, new LinkOption[0])) {
                        path = Paths.get(next2, str9);
                    }
                    if (Files.exists(path, new LinkOption[0])) {
                        this.logger.info("Copying " + path);
                        Path path2 = new File(getOutputPath(clsArr, null), strM3980a).toPath();
                        Files.copy(path, path2, StandardCopyOption.REPLACE_EXISTING);
                        fileArrGenerateAndCompile = new File[]{path2.toFile()};
                        break;
                    }
                    it7 = it;
                    map3 = map;
                    map4 = map2;
                }
            } else {
                it = it7;
                map = map3;
                map2 = map4;
                if (linkedHashSet4 != null) {
                    clsArr = (Class[]) linkedHashSet4.toArray(new Class[linkedHashSet4.size()]);
                    fileArrGenerateAndCompile = generateAndCompile(clsArr, str9, i19 == 0, i19 == map2.size() + (-1));
                    i19++;
                } else {
                    it7 = it;
                    map3 = map;
                    map4 = map2;
                }
            }
            if (fileArrGenerateAndCompile == null || fileArrGenerateAndCompile.length <= 0) {
                str = str4;
                str2 = str5;
            } else {
                int length6 = fileArrGenerateAndCompile.length;
                int i20 = 0;
                while (true) {
                    if (i20 >= length6) {
                        parentFile = null;
                        break;
                    }
                    File file3 = fileArrGenerateAndCompile[i20];
                    if (file3 != null) {
                        parentFile = file3.getParentFile();
                        break;
                    }
                    i20++;
                }
                arrayList3.addAll(Arrays.asList(fileArrGenerateAndCompile));
                if (this.copyLibs) {
                    ClassProperties classPropertiesLoadProperties3 = Loader.loadProperties(clsArr, this.properties, false);
                    ArrayList<String> arrayList5 = new ArrayList();
                    arrayList5.addAll(classPropertiesLoadProperties3.get(str5));
                    arrayList5.addAll(classPropertiesLoadProperties3.get(str4));
                    ClassProperties classPropertiesLoadProperties4 = Loader.loadProperties(clsArr, this.properties, true);
                    for (String str10 : arrayList5) {
                        String str11 = str4;
                        if (str10.trim().endsWith("#") || str10.trim().length() == 0) {
                            str3 = str5;
                            classProperties = classPropertiesLoadProperties3;
                        } else {
                            try {
                                str3 = str5;
                                try {
                                    classProperties = classPropertiesLoadProperties3;
                                    try {
                                        file = new File(new URI(Loader.findLibrary(null, classPropertiesLoadProperties3, str10)[0].toURI().toString().split("#")[0]));
                                    } catch (Exception unused) {
                                        try {
                                            file = new File(new URI(Loader.findLibrary(null, classPropertiesLoadProperties4, str10)[0].toURI().toString().split("#")[0]));
                                        } catch (Exception unused2) {
                                            this.logger.warn("Could not find library ".concat(str10));
                                        }
                                    }
                                } catch (Exception unused3) {
                                    classProperties = classPropertiesLoadProperties3;
                                    file = new File(new URI(Loader.findLibrary(null, classPropertiesLoadProperties4, str10)[0].toURI().toString().split("#")[0]));
                                    File file4 = new File(parentFile, file.getName());
                                    if (!file.exists()) {
                                    }
                                    str4 = str11;
                                    parentFile = parentFile;
                                    str5 = str3;
                                    classPropertiesLoadProperties3 = classProperties;
                                }
                            } catch (Exception unused4) {
                                str3 = str5;
                            }
                            File file5 = new File(parentFile, file.getName());
                            if (!file.exists() && !arrayList3.contains(file5)) {
                                this.logger.info("Copying " + file);
                                Files.copy(file.toPath(), file5.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                arrayList3.add(file5);
                                fileArrGenerateAndCompile = (File[]) Arrays.copyOf(fileArrGenerateAndCompile, fileArrGenerateAndCompile.length + 1);
                                fileArrGenerateAndCompile[fileArrGenerateAndCompile.length - 1] = file5;
                            }
                        }
                        str4 = str11;
                        parentFile = parentFile;
                        str5 = str3;
                        classPropertiesLoadProperties3 = classProperties;
                    }
                }
                str = str4;
                str2 = str5;
                File file6 = parentFile;
                if (this.copyResources) {
                    List<String> list2 = Loader.loadProperties(clsArr, this.properties, false).get("platform.resource");
                    List<String> list3 = Loader.loadProperties(clsArr, this.properties, true).get("platform.resourcepath");
                    Path path3 = file6.toPath();
                    Iterator<String> it9 = list2.iterator();
                    while (it9.hasNext()) {
                        String next3 = it9.next();
                        final Path pathResolve = path3.resolve(next3);
                        if (!Files.exists(pathResolve, new LinkOption[0])) {
                            Files.createDirectories(pathResolve, new FileAttribute[0]);
                        }
                        Iterator<String> it10 = list3.iterator();
                        while (true) {
                            if (!it10.hasNext()) {
                                it2 = it9;
                                break;
                            }
                            final Path path4 = Paths.get(it10.next(), next3);
                            it2 = it9;
                            if (Files.exists(path4, new LinkOption[0])) {
                                this.logger.info("Copying " + path4);
                                Files.walkFileTree(path4, EnumSet.of(FileVisitOption.FOLLOW_LINKS), Log.LOG_LEVEL_OFF, new SimpleFileVisitor<Path>() { // from class: org.bytedeco.javacpp.tools.Builder.2
                                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                                    public FileVisitResult preVisitDirectory(Path path5, BasicFileAttributes basicFileAttributes) throws IOException {
                                        Path pathResolve2 = pathResolve.resolve(path4.relativize(path5));
                                        try {
                                            Files.copy(path5, pathResolve2, StandardCopyOption.REPLACE_EXISTING);
                                        } catch (DirectoryNotEmptyException | FileAlreadyExistsException e12) {
                                            if (!Files.isDirectory(pathResolve2, new LinkOption[0])) {
                                                throw e12;
                                            }
                                        }
                                        return FileVisitResult.CONTINUE;
                                    }

                                    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                                    public FileVisitResult visitFile(Path path5, BasicFileAttributes basicFileAttributes) throws IOException {
                                        Files.copy(path5, pathResolve.resolve(path4.relativize(path5)), StandardCopyOption.REPLACE_EXISTING);
                                        return FileVisitResult.CONTINUE;
                                    }
                                });
                                fileArrGenerateAndCompile = (File[]) Arrays.copyOf(fileArrGenerateAndCompile, fileArrGenerateAndCompile.length + 1);
                                fileArrGenerateAndCompile[fileArrGenerateAndCompile.length - 1] = path4.toFile();
                                break;
                            }
                            it9 = it2;
                        }
                        it9 = it2;
                    }
                }
            }
            if (this.configDirectory != null) {
                File file7 = new File(this.configDirectory, C0002c.m10d(str9, "/resource-config.json"));
                File parentFile2 = file7.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
                this.logger.info("Generating " + file7);
                PrintWriter printWriter = this.encoding != null ? new PrintWriter(file7, this.encoding) : new PrintWriter(file7);
                try {
                    printWriter.println("{");
                    printWriter.println("  \"resources\": [");
                    printWriter.println("    {\"pattern\": \"META-INF/.*\"},");
                    printWriter.print("    {\"pattern\": \"org/bytedeco/javacpp/properties/.*\"}");
                    String str12 = "," + System.lineSeparator();
                    if (fileArrGenerateAndCompile != null) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        fileArrGenerateAndCompile = new File[0];
                    }
                    int length7 = fileArrGenerateAndCompile.length;
                    for (int i21 = i10; i21 < length7; i21++) {
                        File file8 = fileArrGenerateAndCompile[i21];
                        if (file8 != null && !file8.toPath().startsWith(this.configDirectory.toPath())) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str12);
                            sb2.append("    {\"pattern\": \".*/");
                            sb2.append(file8.getName());
                            sb2.append(file8.isDirectory() ? "/.*" : "");
                            sb2.append("\"}");
                            printWriter.print(sb2.toString());
                        }
                    }
                    printWriter.println();
                    printWriter.println("  ]");
                    printWriter.println("}");
                    printWriter.close();
                    arrayList3.add(file7);
                } catch (Throwable th2) {
                    try {
                        printWriter.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            it7 = it;
            map3 = map;
            map4 = map2;
            str4 = str;
            str5 = str2;
        }
        File[] fileArr2 = (File[]) arrayList3.toArray(new File[arrayList3.size()]);
        if (this.jarPrefix != null && fileArr2.length > 0) {
            File file9 = new File(this.jarPrefix + "-" + this.properties.getProperty("platform") + this.properties.getProperty("platform.extension", "") + ".jar");
            File parentFile3 = file9.getParentFile();
            if (parentFile3 != null && !parentFile3.exists()) {
                parentFile3.mkdir();
            }
            createJar(file9, this.outputDirectory == null ? this.classScanner.getClassLoader().getPaths() : null, fileArr2);
        }
        System.setProperty("org.bytedeco.javacpp.loadlibraries", "true");
        return fileArr2;
    }

    public Builder buildCommand(String[] strArr) {
        this.buildCommand = strArr;
        return this;
    }

    public Builder classPaths(String str) {
        classPaths(str == null ? null : str.split(File.pathSeparator));
        return this;
    }

    public Builder classesOrPackages(String... strArr) throws IOException, ClassNotFoundException, NoClassDefFoundError {
        if (strArr == null) {
            this.classScanner.addPackage(null, true);
            return this;
        }
        for (String str : strArr) {
            this.classScanner.addClassOrPackage(str);
        }
        return this;
    }

    public Builder clean(boolean z10) {
        this.clean = z10;
        return this;
    }

    public void cleanOutputDirectory() throws IOException {
        File file = this.outputDirectory;
        if (file != null && file.isDirectory() && this.clean) {
            Loader.deleteDirectory(this.outputDirectory);
        }
    }

    public Builder commandExecutor(CommandExecutor commandExecutor) {
        this.commandExecutor = commandExecutor;
        return this;
    }

    public int compile(String[] strArr, String str, ClassProperties classProperties, File file) throws InterruptedException, IOException {
        int i10;
        char c10;
        int i11;
        ArrayList arrayList = new ArrayList();
        includeJavaPaths(classProperties, this.header);
        String platform = Loader.getPlatform();
        arrayList.add(classProperties.getProperty("platform.compiler"));
        String property = classProperties.getProperty("platform.sysroot.prefix", "");
        Iterator<String> it = classProperties.get("platform.sysroot").iterator();
        while (it.hasNext()) {
            File file2 = new File(it.next());
            if (file2.isDirectory()) {
                String canonicalPath = Loader.getCanonicalPath(file2);
                if (property.endsWith(" ")) {
                    arrayList.add(property.trim());
                    arrayList.add(canonicalPath);
                } else {
                    arrayList.add(property + canonicalPath);
                }
            }
        }
        String property2 = classProperties.getProperty("platform.toolchain.prefix", "");
        Iterator<String> it2 = classProperties.get("platform.toolchain").iterator();
        while (it2.hasNext()) {
            File file3 = new File(it2.next());
            if (file3.isDirectory()) {
                String canonicalPath2 = Loader.getCanonicalPath(file3);
                if (property2.endsWith(" ")) {
                    arrayList.add(property2.trim());
                    arrayList.add(canonicalPath2);
                } else {
                    arrayList.add(property2 + canonicalPath2);
                }
            }
        }
        String property3 = classProperties.getProperty("platform.includepath.prefix", "");
        Iterator<String> it3 = classProperties.get("platform.includepath").iterator();
        while (it3.hasNext()) {
            File file4 = new File(it3.next());
            if (file4.isDirectory()) {
                String canonicalPath3 = Loader.getCanonicalPath(file4);
                if (property3.endsWith(" ")) {
                    arrayList.add(property3.trim());
                    arrayList.add(canonicalPath3);
                } else {
                    arrayList.add(property3 + canonicalPath3);
                }
            }
        }
        Iterator<String> it4 = classProperties.get("platform.includeresource").iterator();
        while (true) {
            i10 = 0;
            if (!it4.hasNext()) {
                break;
            }
            File[] fileArrCacheResources = Loader.cacheResources(it4.next());
            int length = fileArrCacheResources.length;
            while (i10 < length) {
                File file5 = fileArrCacheResources[i10];
                if (file5.isDirectory()) {
                    if (property3.endsWith(" ")) {
                        arrayList.add(property3.trim());
                        arrayList.add(Loader.getCanonicalPath(file5));
                    } else {
                        StringBuilder sbM2562c = C1491f.m2562c(property3);
                        sbM2562c.append(Loader.getCanonicalPath(file5));
                        arrayList.add(sbM2562c.toString());
                    }
                }
                i10++;
            }
        }
        int i12 = 1;
        for (int length2 = strArr.length - 1; length2 >= 0; length2--) {
            arrayList.add(strArr[length2]);
        }
        List<String> list = classProperties.get("platform.compiler.*");
        if (!list.contains("!default") && !list.contains("default")) {
            list.add(0, "default");
        }
        for (String str2 : list) {
            if (str2 != null && str2.length() != 0) {
                String strConcat = "platform.compiler.".concat(str2);
                String property4 = classProperties.getProperty(strConcat);
                if (property4 != null && property4.length() > 0) {
                    arrayList.addAll(Arrays.asList(property4.split(" ")));
                } else if (!"!default".equals(str2) && !"default".equals(str2)) {
                    this.logger.warn("Could not get the property named \"" + strConcat + "\"");
                }
            }
        }
        arrayList.addAll(this.compilerOptions);
        String property5 = classProperties.getProperty("platform.compiler.output");
        int i13 = 1;
        while (true) {
            c10 = 2;
            if (i13 >= 2 && property5 == null) {
                break;
            }
            if (property5 != null && property5.length() > 0) {
                arrayList.addAll(Arrays.asList(property5.split(" ")));
            }
            if (property5 == null || property5.length() == 0 || property5.endsWith(" ")) {
                i11 = 1;
                arrayList.add(str);
            } else {
                StringBuilder sb2 = new StringBuilder();
                i11 = 1;
                sb2.append((String) arrayList.remove(arrayList.size() - 1));
                sb2.append(str);
                arrayList.add(sb2.toString());
            }
            i13++;
            property5 = classProperties.getProperty("platform.compiler.output" + i13);
            i12 = i11;
        }
        String property6 = classProperties.getProperty("platform.linkpath.prefix", "");
        String property7 = classProperties.getProperty("platform.linkpath.prefix2");
        Iterator<String> it5 = classProperties.get("platform.linkpath").iterator();
        while (it5.hasNext()) {
            File file6 = new File(it5.next());
            if (file6.isDirectory()) {
                String canonicalPath4 = Loader.getCanonicalPath(file6);
                if (property6.endsWith(" ")) {
                    arrayList.add(property6.trim());
                    arrayList.add(canonicalPath4);
                } else {
                    arrayList.add(property6 + canonicalPath4);
                }
                if (property7 != null) {
                    if (property7.endsWith(" ")) {
                        arrayList.add(property7.trim());
                        arrayList.add(canonicalPath4);
                    } else {
                        arrayList.add(property7 + canonicalPath4);
                    }
                }
            }
        }
        Iterator<String> it6 = classProperties.get("platform.linkresource").iterator();
        while (it6.hasNext()) {
            File[] fileArrCacheResources2 = Loader.cacheResources(it6.next());
            int length3 = fileArrCacheResources2.length;
            int i14 = 0;
            while (i14 < length3) {
                File file7 = fileArrCacheResources2[i14];
                if (file7.isDirectory()) {
                    if (property6.endsWith(" ")) {
                        arrayList.add(property6.trim());
                        arrayList.add(Loader.getCanonicalPath(file7));
                    } else {
                        StringBuilder sbM2562c2 = C1491f.m2562c(property6);
                        sbM2562c2.append(Loader.getCanonicalPath(file7));
                        arrayList.add(sbM2562c2.toString());
                    }
                    if (property7 != null) {
                        if (property7.endsWith(" ")) {
                            arrayList.add(property7.trim());
                            arrayList.add(Loader.getCanonicalPath(file7));
                        } else {
                            StringBuilder sbM2562c3 = C1491f.m2562c(property7);
                            sbM2562c3.append(Loader.getCanonicalPath(file7));
                            arrayList.add(sbM2562c3.toString());
                        }
                    }
                } else {
                    i12 = i12;
                    c10 = c10;
                }
                i14++;
                c10 = c10;
                i12 = i12;
            }
        }
        int i15 = i12;
        char c11 = c10;
        String property8 = classProperties.getProperty("platform.link.prefix", "");
        String property9 = classProperties.getProperty("platform.link.suffix", "");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (property8.endsWith(" ")) {
            arrayList2.addAll(Arrays.asList(property8.trim().split(" ")));
            property8 = "";
        } else {
            int iLastIndexOf = property8.lastIndexOf(" ");
            if (iLastIndexOf != -1) {
                arrayList2.addAll(Arrays.asList(property8.substring(0, iLastIndexOf).split(" ")));
                property8 = property8.substring(iLastIndexOf + 1);
            }
        }
        if (property9.startsWith(" ")) {
            arrayList3.addAll(Arrays.asList(property9.trim().split(" ")));
            property9 = "";
        } else {
            int iIndexOf = property9.indexOf(" ");
            if (iIndexOf != -1) {
                String strSubstring = property9.substring(0, iIndexOf);
                arrayList3.addAll(Arrays.asList(property9.substring(iIndexOf + 1).split(" ")));
                property9 = strSubstring;
            }
        }
        int size = arrayList.size();
        Iterator<String> it7 = classProperties.get("platform.link").iterator();
        while (it7.hasNext()) {
            String[] strArrSplit = it7.next().split("#")[i10].split("@");
            String strM3865c = (strArrSplit.length == 3 && strArrSplit[i15].length() == 0) ? strArrSplit[i10] + strArrSplit[c11] : strArrSplit[i10];
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(arrayList2);
            StringBuilder sbM2562c4 = C1491f.m2562c(property8);
            String str3 = property8;
            if (strM3865c.endsWith("!")) {
                i10 = 0;
                strM3865c = C2454F.m3865c(i15, 0, strM3865c);
            } else {
                i10 = 0;
            }
            sbM2562c4.append(strM3865c);
            sbM2562c4.append(property9);
            arrayList4.add(sbM2562c4.toString());
            arrayList4.addAll(arrayList3);
            arrayList.addAll(size, arrayList4);
            property8 = str3;
            i15 = 1;
        }
        String property10 = classProperties.getProperty("platform.frameworkpath.prefix", "");
        Iterator<String> it8 = classProperties.get("platform.frameworkpath").iterator();
        while (it8.hasNext()) {
            File file8 = new File(it8.next());
            if (file8.isDirectory()) {
                String canonicalPath5 = Loader.getCanonicalPath(file8);
                if (property10.endsWith(" ")) {
                    arrayList.add(property10.trim());
                    arrayList.add(canonicalPath5);
                } else {
                    arrayList.add(property10 + canonicalPath5);
                }
            }
        }
        String property11 = classProperties.getProperty("platform.framework.prefix", "");
        String property12 = classProperties.getProperty("platform.framework.suffix", "");
        for (String str4 : classProperties.get("platform.framework")) {
            if (property11.endsWith(" ") && property12.startsWith(" ")) {
                arrayList.add(property11.trim());
                arrayList.add(str4);
                arrayList.add(property12.trim());
            } else if (property11.endsWith(" ")) {
                arrayList.add(property11.trim());
                arrayList.add(str4 + property12);
            } else if (property12.startsWith(" ")) {
                arrayList.add(property11 + str4);
                arrayList.add(property12.trim());
            } else {
                arrayList.add(property11 + str4 + property12);
            }
        }
        boolean zStartsWith = platform.startsWith("windows");
        while (i10 < arrayList.size()) {
            String str5 = (String) arrayList.get(i10);
            if (str5 == null) {
                str5 = "";
            }
            if (str5.trim().isEmpty() && zStartsWith) {
                str5 = "\"\"";
            }
            arrayList.set(i10, str5);
            i10++;
        }
        return this.commandExecutor.executeCommand(arrayList, file, this.environmentVariables);
    }

    public Builder compilerOptions(String... strArr) {
        if (strArr != null) {
            this.compilerOptions.addAll(Arrays.asList(strArr));
        }
        return this;
    }

    public Builder configDirectory(String str) {
        configDirectory(str == null ? null : new File(str));
        return this;
    }

    public Builder copyLibs(boolean z10) {
        this.copyLibs = z10;
        return this;
    }

    public Builder copyResources(boolean z10) {
        this.copyResources = z10;
        return this;
    }

    public void createJar(File file, String[] strArr, File... fileArr) throws IOException {
        this.logger.info("Creating " + file);
        JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(file));
        for (File file2 : fileArr) {
            String path = file2.getPath();
            if (strArr != null) {
                int length = strArr.length;
                String[] strArr2 = new String[length];
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    String canonicalPath = Loader.getCanonicalPath(new File(strArr[i10]));
                    if (path.startsWith(canonicalPath)) {
                        strArr2[i10] = path.substring(canonicalPath.length() + 1);
                    }
                }
                for (int i11 = 0; i11 < length; i11++) {
                    String str = strArr2[i11];
                    if (str != null && str.length() < path.length()) {
                        path = strArr2[i11];
                    }
                }
            }
            ZipEntry zipEntry = new ZipEntry(path.replace(File.separatorChar, '/'));
            zipEntry.setTime(file2.lastModified());
            jarOutputStream.putNextEntry(zipEntry);
            FileInputStream fileInputStream = new FileInputStream(file2);
            byte[] bArr = new byte[C16311C.DEFAULT_BUFFER_SEGMENT_SIZE];
            while (true) {
                int i12 = fileInputStream.read(bArr);
                if (i12 != -1) {
                    jarOutputStream.write(bArr, 0, i12);
                }
            }
            fileInputStream.close();
            jarOutputStream.closeEntry();
        }
        jarOutputStream.close();
    }

    public Builder deleteJniFiles(boolean z10) {
        this.deleteJniFiles = z10;
        return this;
    }

    public Builder encoding(String str) {
        this.encoding = str;
        return this;
    }

    public Builder environmentVariables(Map<String, String> map) {
        this.environmentVariables = map;
        return this;
    }

    public Builder generate(boolean z10) {
        this.generate = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public File[] generateAndCompile(Class[] clsArr, String str, boolean z10, boolean z11) throws InterruptedException, IOException {
        File[] fileArr;
        String[] strArr;
        Class[][] clsArr2;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        String[] strArr5;
        String[] strArr6;
        File[] fileArr2;
        int iCompile;
        int i10;
        String[] strArr7;
        Object objM3847a;
        int i11;
        String strM3847a;
        Object[] objArr;
        File[] fileArr3;
        String[] strArr8 = new String[2];
        File outputPath = getOutputPath(clsArr, strArr8);
        ClassProperties classPropertiesLoadProperties = Loader.loadProperties(clsArr, this.properties, true);
        String property = classPropertiesLoadProperties.getProperty("platform.source.suffix", ".cpp");
        String property2 = classPropertiesLoadProperties.getProperty("platform.library.prefix", "");
        String property3 = classPropertiesLoadProperties.getProperty("platform.library.suffix", "");
        Generator generator = new Generator(this.logger, this.properties, this.encoding);
        String[] strArr9 = {C1365k.m2299c(new StringBuilder(), strArr8[0], "jnijavacpp", property), C1365k.m2299c(new StringBuilder(), strArr8[1], str, property)};
        String[] strArr10 = {this.configDirectory != null ? new File(this.configDirectory, "jnijavacpp").getPath() : null, this.configDirectory != null ? new File(this.configDirectory, str).getPath() : null};
        String[] strArr11 = {null, this.header ? C1365k.m2299c(new StringBuilder(), strArr8[1], str, ".h") : null};
        String[] strArr12 = {"_jnijavacpp", null};
        String[] strArr13 = {null, "_jnijavacpp"};
        String property4 = System.getProperty("java.class.path");
        String[] paths = this.classScanner.getClassLoader().getPaths();
        int i12 = 0;
        for (int length = paths.length; i12 < length; length = length) {
            int i13 = i12;
            property4 = C2446B.m3847a(C1491f.m2562c(property4), File.pathSeparator, paths[i13]);
            i12 = i13 + 1;
        }
        String[] strArr14 = {null, property4};
        Class[][] clsArr3 = {null, clsArr};
        String[] strArr15 = {C2495e.m3980a(property2, "jnijavacpp", property3), C2495e.m3980a(property2, str, property3)};
        if (str.equals("jnijavacpp")) {
            strArr9 = new String[]{C1365k.m2299c(new StringBuilder(), strArr8[0], str, property)};
            strArr6 = new String[]{this.configDirectory != null ? new File(this.configDirectory, str).getPath() : null};
            String[] strArr16 = {this.header ? C1365k.m2299c(new StringBuilder(), strArr8[0], str, ".h") : null};
            fileArr = null;
            strArr5 = new String[]{null};
            strArr4 = new String[]{null};
            strArr = new String[]{C2495e.m3980a(property2, str, property3)};
            clsArr2 = new Class[][]{clsArr};
            strArr2 = new String[]{property4};
            strArr3 = strArr16;
        } else {
            fileArr = null;
            strArr = strArr15;
            clsArr2 = clsArr3;
            strArr2 = strArr14;
            strArr3 = strArr11;
            strArr4 = strArr13;
            strArr5 = strArr12;
            strArr6 = strArr10;
        }
        String[] strArr17 = strArr9;
        int length2 = strArr17.length;
        int length3 = strArr17.length;
        String[] strArr18 = strArr6;
        String[] strArr19 = new String[length3];
        String[] strArr20 = strArr5;
        int i14 = 0;
        Object[] objArr2 = new String[length2];
        while (i14 < strArr17.length) {
            if (i14 != 0 || z10) {
                i10 = i14;
                strArr7 = strArr2;
                this.logger.info("Generating " + strArr17[i10]);
                if (strArr18[i10] != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strArr18[i10]);
                    objM3847a = C2446B.m3847a(sb2, File.separator, "jni-config.json");
                } else {
                    objM3847a = fileArr;
                }
                objArr2[i10] = objM3847a;
                if (strArr18[i10] != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(strArr18[i10]);
                    int i15 = length3;
                    strM3847a = C2446B.m3847a(sb3, File.separator, "reflect-config.json");
                    i11 = i15;
                } else {
                    i11 = length3;
                    strM3847a = fileArr;
                }
                strArr19[i10] = strM3847a;
                objArr = objArr2;
                fileArr3 = fileArr;
                if (!generator.generate(strArr17[i10], objArr[i10], strM3847a, strArr3[i10], strArr20[i10], strArr4[i10], strArr7[i10], clsArr2[i10])) {
                    this.logger.info("Nothing generated for " + strArr17[i10]);
                    return fileArr3;
                }
            } else {
                i10 = i14;
                strArr7 = strArr2;
                objArr = objArr2;
                i11 = length3;
                fileArr3 = fileArr;
            }
            length3 = i11;
            objArr2 = objArr;
            i14 = i10 + 1;
            strArr2 = strArr7;
            fileArr = fileArr3;
            length2 = length2;
        }
        int i16 = length2;
        Object[] objArr3 = objArr2;
        int i17 = length3;
        if (this.compile) {
            String lowerCase = this.properties.getProperty("platform.library.static", "false").toLowerCase();
            if (lowerCase.equals("true") || lowerCase.equals("t") || lowerCase.equals("")) {
                fileArr2 = new File[strArr17.length];
                int iCompile2 = 0;
                for (int i18 = 0; iCompile2 == 0 && i18 < strArr17.length; i18++) {
                    if (i18 != 0 || z10) {
                        this.logger.info("Compiling " + outputPath.getPath() + File.separator + strArr[i18]);
                        iCompile2 = compile(new String[]{strArr17[i18]}, strArr[i18], classPropertiesLoadProperties, outputPath);
                        fileArr2[i18] = new File(outputPath, strArr[i18]);
                    }
                }
                iCompile = iCompile2;
            } else {
                String str2 = strArr[strArr.length - 1];
                this.logger.info("Compiling " + outputPath.getPath() + File.separator + str2);
                iCompile = compile(strArr17, str2, classPropertiesLoadProperties, outputPath);
                fileArr2 = new File[]{new File(outputPath, str2)};
            }
            if (iCompile != 0) {
                throw new RuntimeException(C1357c.m2282a(iCompile, "Process exited with an error: "));
            }
            for (int length4 = strArr17.length - 1; length4 >= 0; length4--) {
                if (length4 != 0 || z11) {
                    if (this.deleteJniFiles) {
                        this.logger.info("Deleting " + strArr17[length4]);
                        new File(strArr17[length4]).delete();
                    } else {
                        this.logger.info("Keeping " + strArr17[length4]);
                    }
                }
            }
        } else {
            fileArr2 = new File[strArr17.length];
            for (int i19 = 0; i19 < strArr17.length; i19++) {
                fileArr2[i19] = new File(strArr17[i19]);
            }
        }
        if (this.header) {
            for (String str3 : strArr3) {
                if (str3 != null) {
                    File[] fileArr4 = (File[]) Arrays.copyOf(fileArr2, fileArr2.length + 1);
                    fileArr4[fileArr4.length - 1] = new File(str3);
                    fileArr2 = fileArr4;
                }
            }
        }
        if (this.configDirectory != null) {
            for (int i20 = 0; i20 < i16; i20++) {
                String str4 = objArr3[i20];
                if (str4 != 0) {
                    File[] fileArr5 = (File[]) Arrays.copyOf(fileArr2, fileArr2.length + 1);
                    fileArr5[fileArr5.length - 1] = new File(str4);
                    fileArr2 = fileArr5;
                }
            }
            for (int i21 = 0; i21 < i17; i21++) {
                String str5 = strArr19[i21];
                if (str5 != 0) {
                    File[] fileArr6 = (File[]) Arrays.copyOf(fileArr2, fileArr2.length + 1);
                    fileArr6[fileArr6.length - 1] = new File(str5);
                    fileArr2 = fileArr6;
                }
            }
        }
        return fileArr2;
    }

    public File getOutputPath(Class[] clsArr, String[] strArr) throws IOException {
        String str;
        URI uri;
        File file;
        cleanOutputDirectory();
        File file2 = this.outputDirectory;
        File canonicalFile = file2 != null ? Loader.getCanonicalFile(file2) : null;
        boolean z10 = true;
        ClassProperties classPropertiesLoadProperties = Loader.loadProperties(clsArr, this.properties, true);
        String property = this.properties.getProperty("platform");
        String property2 = this.properties.getProperty("platform.extension");
        if (canonicalFile != null) {
            str = canonicalFile.getPath() + File.separator;
        } else {
            str = "";
        }
        String property3 = classPropertiesLoadProperties.getProperty("platform.library.path", "");
        int i10 = 0;
        if (strArr != null) {
            strArr[1] = str;
            strArr[0] = str;
        }
        if (canonicalFile == null) {
            try {
                try {
                    StringBuilder sb2 = new StringBuilder("/");
                    char c10 = '.';
                    sb2.append(clsArr[0].getName().replace('.', '/'));
                    sb2.append(".class");
                    String string = sb2.toString();
                    String string2 = Loader.findResource(clsArr[0], string).toString();
                    String strSubstring = string2.substring(0, string2.lastIndexOf(47) + 1);
                    int i11 = 1;
                    while (i11 < clsArr.length) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append('/');
                        boolean z11 = z10;
                        sb3.append(clsArr[i11].getName().replace(c10, '/'));
                        sb3.append(".class");
                        String string3 = Loader.findResource(clsArr[i11], sb3.toString()).toString();
                        String strSubstring2 = string3.substring(i10, string3.lastIndexOf(47) + 1);
                        String str2 = strSubstring2.length() >= strSubstring.length() ? strSubstring2 : strSubstring;
                        if (strSubstring2.length() < strSubstring.length()) {
                            strSubstring = strSubstring2;
                        }
                        while (!str2.startsWith(strSubstring) && strSubstring.lastIndexOf(47) > 0) {
                            strSubstring = strSubstring.substring(0, strSubstring.lastIndexOf(47));
                        }
                        i11++;
                        z10 = z11;
                        c10 = '.';
                        i10 = 0;
                    }
                    boolean z12 = z10;
                    URI uri2 = new URI(strSubstring);
                    try {
                        boolean zEquals = "file".equals(uri2.getScheme());
                        File canonicalFile2 = Loader.getCanonicalFile(new File(this.classScanner.getClassLoader().getPaths()[0]));
                        File file3 = zEquals ? new File(uri2) : new File(canonicalFile2, string.substring(0, string.lastIndexOf(47) + 1));
                        URI uri3 = new URI(string2.substring(0, (string2.length() - string.length()) + 1));
                        try {
                            if (property3.length() > 0) {
                                file = zEquals ? new File(uri3) : canonicalFile2;
                            } else {
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(property);
                                if (property2 == null) {
                                    property2 = "";
                                }
                                sb4.append(property2);
                                file = new File(file3, sb4.toString());
                            }
                            canonicalFile = new File(file, property3);
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(file3.getPath());
                            String str3 = File.separator;
                            sb5.append(str3);
                            String string4 = sb5.toString();
                            if (strArr != null) {
                                strArr[0] = canonicalFile2.getPath() + str3;
                                strArr[z12 ? 1 : 0] = string4;
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            uri = uri3;
                            throw new RuntimeException("URI: " + uri, e);
                        }
                    } catch (IllegalArgumentException e11) {
                        e = e11;
                        uri = uri2;
                    }
                } catch (IllegalArgumentException e12) {
                    e = e12;
                    uri = null;
                }
            } catch (URISyntaxException e13) {
                throw new RuntimeException(e13);
            }
        }
        if (!canonicalFile.exists()) {
            canonicalFile.mkdirs();
        }
        return canonicalFile;
    }

    public Properties getProperties() {
        return this.properties;
    }

    public String getProperty(String str) {
        return this.properties.getProperty(str);
    }

    public Builder header(boolean z10) {
        this.header = z10;
        return this;
    }

    public void includeJavaPaths(ClassProperties classProperties, boolean z10) {
        File absoluteFile;
        if (classProperties.getProperty("platform", "").startsWith("android")) {
            return;
        }
        String platform = Loader.getPlatform();
        final String str = classProperties.getProperty("platform.link.prefix", "") + "jvm" + classProperties.getProperty("platform.link.suffix", "");
        final String str2 = classProperties.getProperty("platform.library.prefix", "") + "jvm" + classProperties.getProperty("platform.library.suffix", "");
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: org.bytedeco.javacpp.tools.Builder.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str3) {
                if (new File(file, "jni.h").exists()) {
                    hashSet.add(file.getAbsolutePath());
                }
                if (new File(file, "jni_md.h").exists()) {
                    hashSet.add(file.getAbsolutePath());
                }
                if (new File(file, str).exists()) {
                    hashSet2.add(file.getAbsolutePath());
                }
                if (new File(file, str2).exists()) {
                    hashSet2.add(file.getAbsolutePath());
                }
                return new File(file, str3).isDirectory();
            }
        };
        int i10 = 2;
        File[] fileArr = new File[2];
        try {
            File canonicalFile = Loader.getCanonicalFile(new File(System.getProperty("java.home")));
            fileArr[0] = canonicalFile;
            int i11 = 1;
            fileArr[1] = Loader.getCanonicalFile(canonicalFile.getParentFile());
            int i12 = 0;
            while (i12 < i10) {
                File file = fileArr[i12];
                hashSet.clear();
                hashSet2.clear();
                ArrayList arrayList = new ArrayList(Arrays.asList(file.listFiles(filenameFilter)));
                while (!arrayList.isEmpty()) {
                    File file2 = (File) arrayList.remove(arrayList.size() - i11);
                    String path = file2.getPath();
                    File[] fileArrListFiles = file2.listFiles(filenameFilter);
                    if (path != null && fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        int i13 = 0;
                        while (i13 < length) {
                            File file3 = fileArrListFiles[i13];
                            try {
                                absoluteFile = Loader.getCanonicalFile(file3);
                            } catch (IOException unused) {
                                absoluteFile = file3.getAbsoluteFile();
                            }
                            File file4 = absoluteFile;
                            if (!path.startsWith(file4.getPath())) {
                                arrayList.add(file4);
                            }
                            i13++;
                            i11 = 1;
                        }
                    }
                }
                if (!hashSet.isEmpty() && !hashSet2.isEmpty()) {
                    break;
                }
                i12++;
                i10 = 2;
                i11 = 1;
            }
            if (hashSet.isEmpty() && new File("/System/Library/Frameworks/JavaVM.framework/Headers/").isDirectory()) {
                hashSet.add("/System/Library/Frameworks/JavaVM.framework/Headers/");
            }
            classProperties.addAll("platform.includepath", hashSet);
            if (platform.equals(classProperties.getProperty("platform", platform)) && z10) {
                classProperties.get("platform.link").add(0, "jvm");
                classProperties.addAll("platform.linkpath", hashSet2);
                if (platform.startsWith("macosx") && hashSet2.isEmpty()) {
                    classProperties.addAll("platform.framework", "JavaVM");
                }
            }
        } catch (IOException | NullPointerException e10) {
            this.logger.warn("Could not include header files from java.home:" + e10);
        }
    }

    public Builder jarPrefix(String str) {
        this.jarPrefix = str;
        return this;
    }

    public Builder outputDirectory(String str) {
        outputDirectory(str == null ? null : new File(str));
        return this;
    }

    public Builder outputName(String str) {
        this.outputName = str;
        return this;
    }

    public File[] parse(String[] strArr, Class cls) throws ParserException, IOException {
        cleanOutputDirectory();
        return new Parser(this.logger, this.properties, this.encoding, null).parse(this.outputDirectory, strArr, cls);
    }

    public Builder properties(String str) {
        if (str != null) {
            this.properties = Loader.loadProperties(str, null);
        }
        return this;
    }

    public Builder property(String str) {
        int iIndexOf = str.indexOf(61);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(58);
        }
        property(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        return this;
    }

    public Builder propertyFile(String str) throws IOException {
        propertyFile(str == null ? null : new File(str));
        return this;
    }

    public Builder workingDirectory(String str) {
        workingDirectory(str == null ? null : new File(str));
        return this;
    }

    public Builder(Logger logger) {
        this.encoding = null;
        this.outputDirectory = null;
        this.outputName = null;
        this.configDirectory = null;
        this.jarPrefix = null;
        this.clean = false;
        this.generate = true;
        this.compile = true;
        this.deleteJniFiles = true;
        this.header = false;
        this.copyLibs = false;
        this.copyResources = false;
        this.properties = null;
        this.classScanner = null;
        this.buildCommand = null;
        this.workingDirectory = null;
        this.environmentVariables = null;
        this.compilerOptions = null;
        this.commandExecutor = null;
        this.logger = logger;
        System.setProperty("org.bytedeco.javacpp.loadlibraries", "false");
        this.properties = Loader.loadProperties();
        this.classScanner = new ClassScanner(logger, new ArrayList(), new UserClassLoader(Thread.currentThread().getContextClassLoader()));
        this.compilerOptions = new ArrayList();
        this.commandExecutor = new CommandExecutor(logger);
    }

    public Builder classPaths(String... strArr) {
        this.classScanner.getClassLoader().addPaths(strArr);
        return this;
    }

    public Builder configDirectory(File file) {
        this.configDirectory = file;
        return this;
    }

    public Builder outputDirectory(File file) {
        this.outputDirectory = file;
        return this;
    }

    public Builder properties(Properties properties) {
        if (properties != null) {
            for (Map.Entry entry : properties.entrySet()) {
                property((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return this;
    }

    public Builder propertyFile(File file) throws IOException {
        if (file == null) {
            return this;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        Properties properties = new Properties();
        this.properties = properties;
        try {
            properties.load(new InputStreamReader(fileInputStream));
        } catch (NoSuchMethodError unused) {
            this.properties.load(fileInputStream);
        }
        fileInputStream.close();
        return this;
    }

    public Builder workingDirectory(File file) {
        this.workingDirectory = file;
        return this;
    }

    public Builder property(String str, String str2) {
        if (str.length() > 0 && str2.length() > 0) {
            this.properties.put(str, str2);
        }
        return this;
    }

    public Builder compile(boolean z10) {
        this.compile = z10;
        return this;
    }
}
