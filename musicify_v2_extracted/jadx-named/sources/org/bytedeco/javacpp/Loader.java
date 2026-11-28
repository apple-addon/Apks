package org.bytedeco.javacpp;

import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.presets.javacpp;
import org.bytedeco.javacpp.tools.Logger;
import p000A.C0004e;
import p133G3.C1491f;
import p174I3.C2212d;
import p195J3.C2446B;
import p195J3.C2454F;
import p195J3.C2495e;
import p195J3.C2505j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Properties(inherit = {javacpp.class})
public class Loader {
    private static final String PLATFORM;
    private static final boolean WINDOWS;
    static File cacheDir;
    static boolean cacheLibraries;
    static boolean canCreateSymbolicLink;
    private static final ThreadLocal<Deque<Class<?>>> classStack;
    static boolean findLibraries;
    static Map<String, URL[]> foundLibraries;
    static Map<String, String> loadedLibraries;
    private static final Logger logger = Logger.create(Loader.class);
    static WeakHashMap<Class<? extends Pointer>, HashMap<String, Integer>> memberOffsets;
    static boolean pathsFirst;
    private static java.util.Properties platformProperties;
    static File tempDir;

    /* JADX INFO: compiled from: MusicApp */
    public static class Detector {
        public static String getPlatform() {
            String lowerCase = System.getProperty("java.vm.name", "").toLowerCase();
            String lowerCase2 = System.getProperty("os.name", "").toLowerCase();
            String lowerCase3 = System.getProperty("os.arch", "").toLowerCase();
            String lowerCase4 = System.getProperty("sun.arch.abi", "").toLowerCase();
            String lowerCase5 = System.getProperty("sun.boot.library.path", "").toLowerCase();
            String str = "arm";
            if (lowerCase.startsWith("dalvik") && lowerCase2.startsWith("linux")) {
                lowerCase2 = "android";
            } else if (lowerCase.startsWith("robovm") && lowerCase2.startsWith("darwin")) {
                lowerCase2 = "ios";
                lowerCase3 = "arm";
            } else if (lowerCase2.startsWith("mac os x") || lowerCase2.startsWith("darwin")) {
                lowerCase2 = "macosx";
            } else {
                int iIndexOf = lowerCase2.indexOf(32);
                if (iIndexOf > 0) {
                    lowerCase2 = lowerCase2.substring(0, iIndexOf);
                }
            }
            if (lowerCase3.equals("i386") || lowerCase3.equals("i486") || lowerCase3.equals("i586") || lowerCase3.equals("i686")) {
                str = "x86";
            } else if (lowerCase3.equals("amd64") || lowerCase3.equals("x86-64") || lowerCase3.equals("x64")) {
                str = "x86_64";
            } else if (lowerCase3.startsWith("aarch64") || lowerCase3.startsWith("armv8") || lowerCase3.startsWith("arm64")) {
                str = "arm64";
            } else if (lowerCase3.startsWith("arm") && (lowerCase4.equals("gnueabihf") || lowerCase5.contains("jdk-armhf"))) {
                str = "armhf";
            } else if (!lowerCase3.startsWith("arm")) {
                str = lowerCase3;
            }
            return System.getProperty("org.bytedeco.javacpp.platform", lowerCase2 + "-" + str);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Helper {
        static {
            try {
                Loader.load();
            } catch (Throwable th2) {
                if (Loader.logger.isDebugEnabled()) {
                    Loader.logger.debug("Could not load Loader.Helper: " + th2);
                }
            }
        }

        @Name({"JavaCPP_accessGlobalRef"})
        @Raw(withEnv = true)
        public static native Object accessGlobalRef(@Cast({"jobject"}) Pointer pointer);

        @Name({"JavaCPP_addressof"})
        public static native Pointer addressof(String str);

        @Name({"JavaCPP_deleteGlobalRef"})
        @Raw(withEnv = true)
        public static native void deleteGlobalRef(@Cast({"jobject"}) Pointer pointer);

        @Cast({"JavaVM*"})
        @Name({"JavaCPP_getJavaVM"})
        public static native Pointer getJavaVM();

        @Name({"JavaCPP_loadGlobal"})
        @Raw(withEnv = true)
        public static native void loadGlobal(String str);

        @Cast({"jobject"})
        @Name({"JavaCPP_newGlobalRef"})
        public static native Pointer newGlobalRef(@Raw(withEnv = true) Object obj);

        @Name({"JavaCPP_totalChips"})
        public static native int totalChips();

        @Name({"JavaCPP_totalCores"})
        public static native int totalCores();

        @Name({"JavaCPP_totalProcessors"})
        public static native int totalProcessors();
    }

    static {
        String platform = Detector.getPlatform();
        PLATFORM = platform;
        boolean zStartsWith = platform.startsWith("windows");
        WINDOWS = zStartsWith;
        platformProperties = null;
        classStack = new ThreadLocal<Deque<Class<?>>>() { // from class: org.bytedeco.javacpp.Loader.1
            @Override // java.lang.ThreadLocal
            public Deque<Class<?>> initialValue() {
                return new ArrayDeque();
            }
        };
        cacheDir = null;
        tempDir = null;
        foundLibraries = new HashMap();
        loadedLibraries = new HashMap();
        canCreateSymbolicLink = !zStartsWith;
        pathsFirst = false;
        cacheLibraries = true;
        findLibraries = true;
        String lowerCase = System.getProperty("org.bytedeco.javacpp.pathsFirst", System.getProperty("org.bytedeco.javacpp.pathsfirst", "false").toLowerCase()).toLowerCase();
        pathsFirst = lowerCase.equals("true") || lowerCase.equals("t") || lowerCase.equals("");
        String lowerCase2 = System.getProperty("org.bytedeco.javacpp.canCreateSymbolicLink", System.getProperty("org.bytedeco.javacpp.cancreatesymboliclink", zStartsWith ? "false" : "true").toLowerCase()).toLowerCase();
        canCreateSymbolicLink = lowerCase2.equals("true") || lowerCase2.equals("t") || lowerCase2.equals("");
        String lowerCase3 = System.getProperty("org.bytedeco.javacpp.cacheLibraries", System.getProperty("org.bytedeco.javacpp.cachelibraries", "true").toLowerCase()).toLowerCase();
        cacheLibraries = lowerCase3.equals("true") || lowerCase3.equals("t") || lowerCase3.equals("");
        String lowerCase4 = System.getProperty("org.bytedeco.javacpp.findLibraries", System.getProperty("org.bytedeco.javacpp.findlibraries", "true").toLowerCase()).toLowerCase();
        findLibraries = lowerCase4.equals("true") || lowerCase4.equals("t") || lowerCase4.equals("");
        memberOffsets = new WeakHashMap<>();
    }

    public static Object accessGlobalRef(Pointer pointer) {
        return Helper.accessGlobalRef(pointer);
    }

    public static Pointer addressof(String str) {
        return Helper.addressof(str);
    }

    public static File cacheResource(String str) throws IOException {
        return cacheResource(getCallerClass(2), str);
    }

    public static File[] cacheResources(String str) throws IOException {
        return cacheResources(getCallerClass(2), str);
    }

    public static boolean checkPlatform(Class<?> cls, java.util.Properties properties) {
        return checkPlatform(cls, properties, false);
    }

    public static boolean checkVersion(String str, String str2) {
        return checkVersion(str, str2, "-", true, getCallerClass(2));
    }

    public static void clearCacheDir() throws IOException {
        logger.info("Deleting " + getCacheDir());
        deleteDirectory(getCacheDir());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c0 A[Catch: IOException | RuntimeException -> 0x01eb, IOException | RuntimeException -> 0x01eb, TRY_ENTER, TryCatch #3 {IOException | RuntimeException -> 0x01eb, blocks: (B:91:0x018f, B:100:0x01c0, B:100:0x01c0, B:102:0x01c6, B:102:0x01c6, B:104:0x01d0, B:104:0x01d0, B:106:0x01d8, B:106:0x01d8, B:109:0x01ef, B:109:0x01ef), top: B:127:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01c6 A[Catch: IOException | RuntimeException -> 0x01eb, IOException | RuntimeException -> 0x01eb, TryCatch #3 {IOException | RuntimeException -> 0x01eb, blocks: (B:91:0x018f, B:100:0x01c0, B:100:0x01c0, B:102:0x01c6, B:102:0x01c6, B:104:0x01d0, B:104:0x01d0, B:106:0x01d8, B:106:0x01d8, B:109:0x01ef, B:109:0x01ef), top: B:127:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:125:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01f8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0136 A[Catch: IOException | RuntimeException -> 0x01fe, IOException | RuntimeException -> 0x01fe, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException | RuntimeException -> 0x01fe, blocks: (B:63:0x010c, B:81:0x0168, B:81:0x0168, B:83:0x0170, B:83:0x0170, B:86:0x017a, B:86:0x017a, B:89:0x0182, B:89:0x0182, B:73:0x0136, B:73:0x0136), top: B:121:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:79:0x014e A[Catch: IOException | RuntimeException -> 0x012f, IOException | RuntimeException -> 0x012f, TryCatch #1 {IOException | RuntimeException -> 0x012f, blocks: (B:66:0x011e, B:68:0x0124, B:75:0x013c, B:75:0x013c, B:77:0x0146, B:77:0x0146, B:79:0x014e, B:79:0x014e, B:80:0x0160, B:80:0x0160), top: B:123:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0170 A[Catch: IOException | RuntimeException -> 0x01fe, IOException | RuntimeException -> 0x01fe, TryCatch #0 {IOException | RuntimeException -> 0x01fe, blocks: (B:63:0x010c, B:81:0x0168, B:81:0x0168, B:83:0x0170, B:83:0x0170, B:86:0x017a, B:86:0x017a, B:89:0x0182, B:89:0x0182, B:73:0x0136, B:73:0x0136), top: B:121:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:86:0x017a A[Catch: IOException | RuntimeException -> 0x01fe, IOException | RuntimeException -> 0x01fe, TryCatch #0 {IOException | RuntimeException -> 0x01fe, blocks: (B:63:0x010c, B:81:0x0168, B:81:0x0168, B:83:0x0170, B:83:0x0170, B:86:0x017a, B:86:0x017a, B:89:0x0182, B:89:0x0182, B:73:0x0136, B:73:0x0136), top: B:121:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0182 A[Catch: IOException | RuntimeException -> 0x01fe, IOException | RuntimeException -> 0x01fe, TRY_LEAVE, TryCatch #0 {IOException | RuntimeException -> 0x01fe, blocks: (B:63:0x010c, B:81:0x0168, B:81:0x0168, B:83:0x0170, B:83:0x0170, B:86:0x017a, B:86:0x017a, B:89:0x0182, B:89:0x0182, B:73:0x0136, B:73:0x0136), top: B:121:0x010c }] */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x014e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static String createLibraryLink(String str, ClassProperties classProperties, String str2, String... strArr) {
        String string;
        String str3;
        boolean z10;
        String string2;
        int length;
        int i10;
        String str4;
        String[] strArr2;
        int i11;
        File file;
        Path path;
        Path pathResolve;
        Logger logger2;
        String strSubstring = str2;
        int i12 = 0;
        if (strSubstring != null && strSubstring.startsWith(":")) {
            strSubstring = strSubstring.substring(1);
        } else if (strSubstring != null && strSubstring.contains(":")) {
            strSubstring = strSubstring.substring(0, strSubstring.indexOf(":"));
        }
        if (strSubstring != null && strSubstring.endsWith("!")) {
            strSubstring = C2454F.m3865c(1, 0, strSubstring);
        }
        File file2 = new File(str);
        String parent = file2.getParent();
        String name = file2.getName();
        String[] strArrSplit = strSubstring != null ? strSubstring.split("#") : new String[]{""};
        String[] strArrSplit2 = ((strArrSplit.length <= 1 || strArrSplit[1].length() <= 0) ? strArrSplit[0] : strArrSplit[1]).split("@");
        String str5 = strArrSplit2[0];
        String str6 = strArrSplit2.length > 1 ? strArrSplit2[strArrSplit2.length - 1] : "";
        if (name.contains(str5)) {
            Iterator<String> it = classProperties.get("platform.library.suffix").iterator();
            while (true) {
                if (!it.hasNext()) {
                    string = null;
                    break;
                }
                String next = it.next();
                int iLastIndexOf = name.lastIndexOf(next);
                int iLastIndexOf2 = str6.length() != 0 ? name.lastIndexOf(str6) : name.indexOf(".");
                int iLastIndexOf3 = name.lastIndexOf(".");
                if (iLastIndexOf2 < iLastIndexOf && iLastIndexOf < iLastIndexOf3) {
                    string = name.substring(0, iLastIndexOf) + next;
                    break;
                }
                if (iLastIndexOf > 0 && iLastIndexOf2 > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    if (iLastIndexOf >= iLastIndexOf2) {
                        iLastIndexOf = iLastIndexOf2;
                    }
                    sb2.append(name.substring(0, iLastIndexOf));
                    sb2.append(next);
                    string = sb2.toString();
                    break;
                }
            }
            if (string == null) {
                Iterator<String> it2 = classProperties.get("platform.library.suffix").iterator();
                while (it2.hasNext()) {
                    if (name.endsWith(it2.next())) {
                        string = name;
                        break;
                    }
                }
            }
            if (canCreateSymbolicLink && string != null && string.length() > 0) {
                File file3 = new File(parent, string);
                try {
                    Path path2 = file3.toPath();
                    Path path3 = Paths.get(name, new String[0]);
                    if (!file3.exists()) {
                        if (!path3.isAbsolute()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Creating symbolic link " + path2);
                            }
                            file3.delete();
                            Files.createSymbolicLink(path2, path3, new FileAttribute[0]);
                        }
                        string2 = file3.toString();
                        length = strArr.length;
                        i10 = 0;
                        while (i10 < length) {
                            str4 = strArr[i10];
                            if (str4 != null) {
                                strArr2 = new String[]{string, name};
                                i11 = i12;
                                while (i11 < 2) {
                                    file = new File(str4, strArr2[i11]);
                                    path = file.toPath();
                                    str3 = null;
                                    String str7 = string2;
                                    pathResolve = Paths.get(str4, new String[i12]).relativize(Paths.get(parent, new String[i12])).resolve(name);
                                    if (file.exists()) {
                                        if (Files.isSymbolicLink(path)) {
                                            if (pathResolve.isAbsolute()) {
                                            }
                                        } else if (pathResolve.isAbsolute()) {
                                        }
                                    } else if (pathResolve.isAbsolute()) {
                                    }
                                    i11++;
                                    i12 = 0;
                                    string2 = str7;
                                }
                            }
                            i10++;
                            i12 = 0;
                            string2 = string2;
                        }
                        return string2;
                    }
                    try {
                        if (!Files.isSymbolicLink(path2) || !Files.readSymbolicLink(path2).equals(path3)) {
                            if (!path3.isAbsolute() && !path3.equals(path2.getFileName())) {
                                logger2 = logger;
                                if (logger2.isDebugEnabled()) {
                                    logger2.debug("Creating symbolic link " + path2);
                                }
                                file3.delete();
                                Files.createSymbolicLink(path2, path3, new FileAttribute[0]);
                            }
                        }
                        string2 = file3.toString();
                        length = strArr.length;
                        i10 = 0;
                        while (i10 < length) {
                            str4 = strArr[i10];
                            if (str4 != null) {
                                strArr2 = new String[]{string, name};
                                i11 = i12;
                                while (i11 < 2) {
                                    file = new File(str4, strArr2[i11]);
                                    path = file.toPath();
                                    str3 = null;
                                    try {
                                        String str8 = string2;
                                        pathResolve = Paths.get(str4, new String[i12]).relativize(Paths.get(parent, new String[i12])).resolve(name);
                                        if (file.exists()) {
                                            try {
                                                if (Files.isSymbolicLink(path) || !Files.readSymbolicLink(path).equals(pathResolve)) {
                                                    if (pathResolve.isAbsolute() && !pathResolve.equals(path.getFileName())) {
                                                        Logger logger3 = logger;
                                                        if (logger3.isDebugEnabled()) {
                                                            logger3.debug("Creating symbolic link " + path);
                                                        }
                                                        file.delete();
                                                        Files.createSymbolicLink(path, pathResolve, new FileAttribute[0]);
                                                    }
                                                }
                                            } catch (IOException | RuntimeException e10) {
                                                e = e10;
                                                z10 = i12;
                                            }
                                        } else if (pathResolve.isAbsolute()) {
                                        }
                                        i11++;
                                        i12 = 0;
                                        string2 = str8;
                                    } catch (IOException | RuntimeException e11) {
                                        e = e11;
                                        z10 = 0;
                                    }
                                }
                            }
                            i10++;
                            i12 = 0;
                            string2 = string2;
                        }
                        return string2;
                    } catch (IOException | RuntimeException e12) {
                        e = e12;
                        z10 = 0;
                        str3 = null;
                    }
                } catch (IOException | RuntimeException e13) {
                    e = e13;
                    str3 = null;
                }
                canCreateSymbolicLink = z10;
                Logger logger4 = logger;
                if (logger4.isDebugEnabled()) {
                    logger4.debug("Failed to create symbolic link " + file3 + ": " + e);
                }
                return str3;
            }
        }
        return str;
    }

    public static void deleteDirectory(File file) throws IOException {
        Files.walkFileTree(file.toPath(), new SimpleFileVisitor<Path>() { // from class: org.bytedeco.javacpp.Loader.3
            @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
            public FileVisitResult postVisitDirectory(Path path, IOException iOException) throws IOException {
                if (iOException != null) {
                    throw iOException;
                }
                Files.delete(path);
                return FileVisitResult.CONTINUE;
            }

            @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
            public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
                Files.delete(path);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    public static void deleteGlobalRef(Pointer pointer) {
        Helper.deleteGlobalRef(pointer);
    }

    public static File extractResource(String str, File file, String str2, String str3) throws IOException {
        return extractResource(getCallerClass(2), str, file, str2, str3);
    }

    public static File[] extractResources(String str, File file, String str2, String str3) throws IOException {
        return extractResources(getCallerClass(2), str, file, str2, str3);
    }

    public static URL[] findLibrary(Class cls, ClassProperties classProperties, String str) {
        return findLibrary(cls, classProperties, str, pathsFirst);
    }

    public static URL findResource(Class cls, String str) throws IOException {
        URL[] urlArrFindResources = findResources(cls, str, 1);
        if (urlArrFindResources.length > 0) {
            return urlArrFindResources[0];
        }
        return null;
    }

    public static URL[] findResources(Class cls, String str) throws IOException {
        return findResources(cls, str, -1);
    }

    public static File getCacheDir() throws IOException {
        if (cacheDir == null) {
            String[] strArr = {System.getProperty("org.bytedeco.javacpp.cachedir"), System.getProperty("org.bytedeco.javacpp.cacheDir"), System.getProperty("user.home") + "/.javacpp/cache/", System.getProperty("java.io.tmpdir") + "/.javacpp-" + System.getProperty("user.name") + "/cache/"};
            for (int i10 = 0; i10 < 4; i10++) {
                String str = strArr[i10];
                if (str != null) {
                    File file = new File(str);
                    try {
                        if (file.exists() || file.mkdirs()) {
                            if (file.canRead() && file.canWrite() && file.canExecute()) {
                                cacheDir = getCanonicalFile(file);
                                break;
                            }
                        }
                    } catch (SecurityException e10) {
                        logger.warn("Could not access " + file + ": " + e10.getMessage());
                    }
                }
            }
        }
        File file2 = cacheDir;
        if (file2 != null) {
            return file2;
        }
        throw new IOException("Could not create the cache: Set the \"org.bytedeco.javacpp.cachedir\" system property.");
    }

    public static Class getCallerClass(int i10) {
        Class[] classContext;
        try {
            classContext = new SecurityManager() { // from class: org.bytedeco.javacpp.Loader.2
                @Override // java.lang.SecurityManager
                public Class[] getClassContext() {
                    return super.getClassContext();
                }
            }.getClassContext();
        } catch (NoSuchMethodError | SecurityException e10) {
            logger.warn("Could not create an instance of SecurityManager: " + e10.getMessage());
            classContext = null;
        }
        int i11 = 0;
        if (classContext != null) {
            while (i11 < classContext.length) {
                if (classContext[i11] == Loader.class) {
                    return classContext[i10 + i11];
                }
                i11++;
            }
        } else {
            try {
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                while (i11 < stackTrace.length) {
                    if (Class.forName(stackTrace[i11].getClassName()) == Loader.class) {
                        return Class.forName(stackTrace[i10 + i11].getClassName());
                    }
                    i11++;
                }
            } catch (ClassNotFoundException e11) {
                logger.error("No definition for the class found : " + e11.getMessage());
            }
        }
        return null;
    }

    public static File getCanonicalFile(File file) throws IOException {
        return (WINDOWS && file.exists()) ? file.toPath().toRealPath(new LinkOption[0]).toFile() : file.getCanonicalFile();
    }

    public static String getCanonicalPath(File file) throws IOException {
        return (WINDOWS && file.exists()) ? file.toPath().toRealPath(new LinkOption[0]).toString() : file.getCanonicalPath();
    }

    public static Class getEnclosingClass(Class cls) {
        while (cls.getEnclosingClass() != null && !cls.isAnnotationPresent(Properties.class)) {
            if (cls.isAnnotationPresent(Platform.class)) {
                Platform platform = (Platform) cls.getAnnotation(Platform.class);
                if (platform.pragma().length > 0 || platform.define().length > 0 || platform.exclude().length > 0 || platform.include().length > 0 || platform.cinclude().length > 0 || platform.includepath().length > 0 || platform.includeresource().length > 0 || platform.compiler().length > 0 || platform.linkpath().length > 0 || platform.linkresource().length > 0 || platform.link().length > 0 || platform.frameworkpath().length > 0 || platform.framework().length > 0 || platform.preloadresource().length > 0 || platform.preloadpath().length > 0 || platform.preload().length > 0 || platform.resourcepath().length > 0 || platform.resource().length > 0 || platform.library().length() > 0) {
                    break;
                }
            }
            cls = cls.getEnclosingClass();
        }
        return cls;
    }

    public static Pointer getJavaVM() {
        return Helper.getJavaVM();
    }

    public static synchronized Map<String, String> getLoadedLibraries() {
        return new HashMap(loadedLibraries);
    }

    public static String getPlatform() {
        return PLATFORM;
    }

    public static File getTempDir() {
        if (tempDir == null) {
            File file = new File(System.getProperty("java.io.tmpdir"));
            for (int i10 = 0; i10 < 1000; i10++) {
                File file2 = new File(file, "javacpp" + System.nanoTime());
                if (file2.mkdir()) {
                    tempDir = file2;
                    file2.deleteOnExit();
                    break;
                }
            }
        }
        return tempDir;
    }

    public static String getVersion() throws IOException {
        return getVersion("org.bytedeco", "javacpp");
    }

    public static boolean isLoadLibraries() {
        String lowerCase = System.getProperty("org.bytedeco.javacpp.loadLibraries", System.getProperty("org.bytedeco.javacpp.loadlibraries", "true").toLowerCase()).toLowerCase();
        return lowerCase.equals("true") || lowerCase.equals("t") || lowerCase.equals("");
    }

    public static String[] load(Class... clsArr) {
        return load(clsArr, true);
    }

    public static void loadGlobal(String str) {
        Helper.loadGlobal(str);
    }

    public static String loadLibrary(String str, String... strArr) {
        return loadLibrary((Class<?>) getCallerClass(2), str, strArr);
    }

    public static java.util.Properties loadProperties() {
        return loadProperties(false);
    }

    public static Pointer newGlobalRef(Object obj) {
        return Helper.newGlobalRef(obj);
    }

    public static int offsetof(Class<? extends Pointer> cls, String str) {
        HashMap<String, Integer> map = memberOffsets.get(cls);
        while (map == null && cls.getSuperclass() != null) {
            cls = cls.getSuperclass().asSubclass(Pointer.class);
            map = memberOffsets.get(cls);
        }
        return map.get(str).intValue();
    }

    public static Class putMemberOffset(String str, String str2, int i10) throws ClassNotFoundException {
        try {
            Class<?> clsPeek = classStack.get().peek();
            String strReplace = str.replace('/', '.');
            if (clsPeek == null) {
                clsPeek = Loader.class;
            }
            Class<?> cls = Class.forName(strReplace, false, clsPeek.getClassLoader());
            if (str2 != null) {
                putMemberOffset((Class<? extends Pointer>) cls.asSubclass(Pointer.class), str2, i10);
            }
            return cls;
        } catch (ClassNotFoundException e10) {
            logger.warn("Loader.putMemberOffset(): " + e10);
            return null;
        }
    }

    public static int sizeof(Class<? extends Pointer> cls) {
        return offsetof(cls, "sizeof");
    }

    public static int totalChips() {
        return Helper.totalChips();
    }

    public static int totalCores() {
        return Helper.totalCores();
    }

    public static int totalProcessors() {
        return Helper.totalProcessors();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ad  */
    public static boolean checkPlatform(Class<?> cls, java.util.Properties properties, boolean z10) {
        Class<?> enclosingClass = getEnclosingClass(cls);
        while (!cls.isAnnotationPresent(Properties.class) && !cls.isAnnotationPresent(Platform.class) && cls.getSuperclass() != null) {
            if (enclosingClass == null || cls.getSuperclass() != Object.class) {
                cls = cls.getSuperclass();
            } else {
                Class<?> cls2 = enclosingClass;
                enclosingClass = null;
                cls = cls2;
            }
        }
        Properties properties2 = (Properties) cls.getAnnotation(Properties.class);
        Platform platform = (Platform) cls.getAnnotation(Platform.class);
        boolean z11 = true;
        boolean z12 = properties2 == null && platform == null;
        if (properties2 != null) {
            Class[] clsArrInherit = properties2.inherit();
            String[] strArrNames = properties2.names();
            ArrayDeque arrayDeque = new ArrayDeque(Arrays.asList(clsArrInherit));
            while (arrayDeque.size() > 0 && (strArrNames == null || strArrNames.length == 0)) {
                Properties properties3 = (Properties) ((Class) arrayDeque.removeFirst()).getAnnotation(Properties.class);
                if (properties3 != null) {
                    strArrNames = properties3.names();
                    arrayDeque.addAll(Arrays.asList(properties3.inherit()));
                }
            }
            Platform[] platformArrValue = properties2.value();
            if (platformArrValue != null && platformArrValue.length > 0) {
                for (Platform platform2 : platformArrValue) {
                    if (!checkPlatform(platform2, properties, z10, strArrNames)) {
                    }
                }
                z11 = z12;
            } else if (clsArrInherit == null || clsArrInherit.length <= 0) {
                z11 = z12;
            } else {
                for (Class cls3 : clsArrInherit) {
                    if (!checkPlatform(cls3, properties, z10)) {
                    }
                }
                z11 = z12;
            }
        } else {
            z11 = z12;
        }
        return platform != null ? checkPlatform((Platform) cls.getAnnotation(Platform.class), properties, z10, new String[0]) : z11;
    }

    public static boolean checkVersion(String str, String str2, String str3, boolean z10, Class cls) {
        try {
            String version = getVersion();
            String version2 = getVersion(str, str2, cls);
            if (version2 == null) {
                if (z10 && isLoadLibraries()) {
                    logger.warn("Version of " + str + ":" + str2 + " could not be found.");
                }
                return false;
            }
            String[] strArrSplit = version.split(str3);
            String[] strArrSplit2 = version2.split(str3);
            boolean zEquals = strArrSplit2[strArrSplit2.length - (strArrSplit2[strArrSplit2.length - 1].equals("SNAPSHOT") ? 2 : 1)].equals(strArrSplit[0]);
            if (!zEquals && z10 && isLoadLibraries()) {
                logger.warn("Versions of org.bytedeco:javacpp:" + version + " and " + str + ":" + str2 + ":" + version2 + " do not match.");
            }
            return zEquals;
        } catch (Exception e10) {
            if (z10 && isLoadLibraries()) {
                logger.warn("Unable to load properties : " + e10.getMessage());
            }
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x02cb A[Catch: IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, TryCatch #0 {IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, blocks: (B:105:0x02af, B:108:0x02cb, B:110:0x02ee, B:112:0x02fc, B:114:0x0302), top: B:154:0x02af }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02ee A[Catch: IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, TryCatch #0 {IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, blocks: (B:105:0x02af, B:108:0x02cb, B:110:0x02ee, B:112:0x02fc, B:114:0x0302), top: B:154:0x02af }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0302 A[Catch: IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, TRY_LEAVE, TryCatch #0 {IOException | IllegalAccessException | NoSuchFieldException -> 0x030d, blocks: (B:105:0x02af, B:108:0x02cb, B:110:0x02ee, B:112:0x02fc, B:114:0x0302), top: B:154:0x02af }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0331  */
    /* JADX WARN: Code duplicated, block: B:124:0x0333  */
    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:133:0x034c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0369 A[Catch: IOException | IllegalAccessException | NoSuchFieldException -> 0x03ab, TryCatch #1 {IOException | IllegalAccessException | NoSuchFieldException -> 0x03ab, blocks: (B:135:0x035f, B:137:0x0369, B:139:0x038c, B:143:0x039e, B:145:0x03a4), top: B:156:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:139:0x038c A[Catch: IOException | IllegalAccessException | NoSuchFieldException -> 0x03ab, TryCatch #1 {IOException | IllegalAccessException | NoSuchFieldException -> 0x03ab, blocks: (B:135:0x035f, B:137:0x0369, B:139:0x038c, B:143:0x039e, B:145:0x03a4), top: B:156:0x035f }] */
    /* JADX WARN: Code duplicated, block: B:140:0x039a  */
    /* JADX WARN: Code duplicated, block: B:142:0x039d  */
    /* JADX WARN: Code duplicated, block: B:156:0x035f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:45:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128 A[LOOP:0: B:46:0x0125->B:48:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:62:0x020e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0214  */
    /* JADX WARN: Code duplicated, block: B:80:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0253  */
    /* JADX WARN: Code duplicated, block: B:82:0x0256  */
    /* JADX WARN: Code duplicated, block: B:86:0x0261  */
    /* JADX WARN: Code duplicated, block: B:96:0x028e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0297  */
    /* JADX WARN: Code duplicated, block: B:99:0x0299  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x02cb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x0369, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x0128, please report this as an issue */
    public static URL[] findLibrary(Class cls, ClassProperties classProperties, String str, boolean z10) {
        boolean z11;
        String[] strArrSplit;
        boolean z12;
        String[] strArrSplit2;
        String str2;
        String[] strArrSplit3;
        String str3;
        String str4;
        String str5;
        String str6;
        String property;
        String[] strArr;
        String property2;
        String property3;
        int i10;
        String[] strArr2;
        String[] strArr3;
        String[] strArr4;
        ArrayList arrayList;
        List<String> list;
        String property4;
        int i11;
        String property5;
        String property6;
        ArrayList arrayList2;
        int i12;
        ArrayList arrayList3;
        String[] strArr5;
        int size;
        int i13;
        int i14;
        Iterator it;
        File file;
        URL url;
        URL url2;
        int length;
        String str7;
        Iterator<String> it2;
        String next;
        String[] strArr6;
        String strConcat;
        String str8;
        String string;
        URL urlFindResource;
        URL url3;
        int i15;
        String strSubstring = str;
        if (!strSubstring.startsWith(":")) {
            if (strSubstring.contains(":")) {
                strSubstring = strSubstring.substring(strSubstring.indexOf(":") + 1);
            } else {
                z11 = false;
            }
            if (strSubstring.endsWith("!")) {
                strSubstring = C2454F.m3865c(1, 0, strSubstring);
            }
            if (!strSubstring.trim().endsWith("#") && !strSubstring.trim().endsWith("##")) {
                return new URL[0];
            }
            strArrSplit = strSubstring.split("#");
            if (strArrSplit.length > 1 || strArrSplit[1].length() <= 0) {
                z12 = false;
            } else {
                z12 = true;
            }
            strArrSplit2 = strArrSplit[0].split("@");
            if (z12) {
                str2 = strArrSplit[1];
            } else {
                str2 = strArrSplit[0];
            }
            strArrSplit3 = str2.split("@");
            str3 = strArrSplit2[0];
            str4 = strArrSplit3[0];
            if (strArrSplit2.length > 1) {
                str5 = strArrSplit2[strArrSplit2.length - 1];
            } else {
                str5 = "";
            }
            if (strArrSplit3.length > 1) {
                str6 = strArrSplit3[strArrSplit3.length - 1];
            } else {
                str6 = "";
            }
            property = classProperties.getProperty("platform");
            strArr = (String[]) classProperties.get("platform.extension").toArray(new String[0]);
            property2 = classProperties.getProperty("platform.library.prefix", "");
            property3 = classProperties.getProperty("platform.library.suffix", "");
            if (str5.length() == 0 || str6.length() != 0) {
                i10 = 1;
                String[] strArr7 = {C2212d.m3577d(property2, str3, property3, str5), C2212d.m3577d(property2, str3, str5, property3), C2495e.m3980a(property2, str3, property3)};
                strArr2 = new String[]{C2212d.m3577d(property2, str4, property3, str6), C2212d.m3577d(property2, str4, str6, property3), C2495e.m3980a(property2, str4, property3)};
                strArr3 = strArr7;
            } else {
                String[] strArr8 = {C2495e.m3980a(property2, str3, property3)};
                strArr2 = new String[]{C2495e.m3980a(property2, str4, property3)};
                strArr3 = strArr8;
                i10 = 1;
            }
            strArr4 = (String[]) classProperties.get("platform.library.suffix").toArray(new String[0]);
            if (strArr4.length > i10) {
                strArr3 = new String[strArr4.length * 3];
                strArr2 = new String[strArr4.length * 3];
                i15 = 0;
                while (i15 < strArr4.length) {
                    int i16 = i15 * 3;
                    String[] strArr9 = strArr3;
                    String[] strArr10 = strArr2;
                    strArr9[i16] = C2446B.m3847a(C0004e.m32e(property2, str3), strArr4[i15], str5);
                    int i17 = i16 + 1;
                    strArr9[i17] = property2 + str3 + str5 + strArr4[i15];
                    int i18 = i16 + 2;
                    StringBuilder sbM32e = C0004e.m32e(property2, str3);
                    sbM32e.append(strArr4[i15]);
                    strArr9[i18] = sbM32e.toString();
                    strArr10[i16] = C2446B.m3847a(C0004e.m32e(property2, str4), strArr4[i15], str6);
                    strArr10[i17] = property2 + str4 + str6 + strArr4[i15];
                    StringBuilder sbM32e2 = C0004e.m32e(property2, str4);
                    sbM32e2.append(strArr4[i15]);
                    strArr10[i18] = sbM32e2.toString();
                    i15++;
                    strArr2 = strArr10;
                    strArr3 = strArr9;
                }
            }
            if (z11) {
                strArr3 = new String[]{str3};
                strArr2 = new String[]{str4};
            }
            arrayList = new ArrayList();
            arrayList.addAll(classProperties.get("platform.linkpath"));
            arrayList.addAll(classProperties.get("platform.preloadpath"));
            list = classProperties.get("platform.preloadresource");
            property4 = classProperties.getProperty("platform.library.path", "");
            if (property4.length() > 0 || !z10) {
                i11 = 0;
            } else {
                i11 = 0;
                list.add(0, property4);
            }
            list.add(null);
            property5 = System.getProperty("sun.boot.library.path", "");
            property6 = System.getProperty("java.library.path", "");
            if (property5.length() <= 0 && property6.length() > 0) {
                property5 = C2446B.m3847a(C1491f.m2562c(property5), File.pathSeparator, property6);
            } else if (property6.length() > 0) {
                property5 = property6;
            }
            if (property5.length() > 0 && (z10 || !isLoadLibraries() || z12)) {
                arrayList.addAll(Arrays.asList(property5.split(File.pathSeparator)));
            }
            arrayList2 = new ArrayList((arrayList.size() + 1) * strArr3.length);
            for (i12 = i11; cls != null && i12 < strArr3.length; i12++) {
                length = strArr.length;
                while (true) {
                    length--;
                    if (length >= -1) {
                        if (length >= 0) {
                            str7 = strArr[length];
                        } else {
                            str7 = "";
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            ArrayList arrayList4 = arrayList;
                            next = it2.next();
                            strArr6 = strArr2;
                            if (next != null && !next.endsWith("/")) {
                                next = next.concat("/");
                            }
                            if (property4.length() > 0 || !property4.equals(next)) {
                                StringBuilder sb2 = new StringBuilder();
                                if (next == null) {
                                    strConcat = "";
                                } else {
                                    strConcat = "/".concat(next);
                                }
                                sb2.append(strConcat);
                                sb2.append(property);
                                if (str7 == null) {
                                    str8 = "";
                                } else {
                                    str8 = str7;
                                }
                                sb2.append(str8);
                                string = sb2.toString();
                            } else {
                                string = "/".concat(property4);
                            }
                            try {
                                urlFindResource = findResource(cls, string + "/" + strArr3[i12]);
                                if (urlFindResource == null) {
                                    if (z12 != 0) {
                                        url3 = new URL(urlFindResource + "#" + strArr6[i12]);
                                        if (!url3.toString().contains("#")) {
                                            Field declaredField = URL.class.getDeclaredField("ref");
                                            declaredField.setAccessible(true);
                                            declaredField.set(url3, strArr6[i12]);
                                        }
                                        urlFindResource = url3;
                                    }
                                    if (!arrayList2.contains(urlFindResource)) {
                                        arrayList2.add(urlFindResource);
                                    }
                                }
                                property4 = property4;
                                arrayList = arrayList4;
                                strArr2 = strArr6;
                            } catch (IOException | IllegalAccessException | NoSuchFieldException e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    }
                }
            }
            arrayList3 = arrayList;
            strArr5 = strArr2;
            if (z10) {
                size = 0;
            } else {
                size = arrayList2.size();
            }
            i13 = size;
            for (i14 = 0; arrayList3.size() > 0 && i14 < strArr3.length; i14++) {
                it = arrayList3.iterator();
                while (it.hasNext()) {
                    file = new File((String) it.next(), strArr3[i14]);
                    if (file.exists()) {
                        try {
                            url = file.toURI().toURL();
                            if (z12 != 0) {
                                url2 = new URL(url + "#" + strArr5[i14]);
                                if (!url2.toString().contains("#")) {
                                    Field declaredField2 = URL.class.getDeclaredField("ref");
                                    declaredField2.setAccessible(true);
                                    declaredField2.set(url2, strArr5[i14]);
                                }
                                url = url2;
                            }
                            if (!arrayList2.contains(url)) {
                                int i19 = i13 + 1;
                                arrayList2.add(i13, url);
                                i13 = i19;
                            }
                        } catch (IOException | IllegalAccessException | NoSuchFieldException e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                }
            }
            return (URL[]) arrayList2.toArray(new URL[arrayList2.size()]);
        }
        strSubstring = strSubstring.substring(1);
        z11 = true;
        if (strSubstring.endsWith("!")) {
            strSubstring = C2454F.m3865c(1, 0, strSubstring);
        }
        if (!strSubstring.trim().endsWith("#")) {
        }
        strArrSplit = strSubstring.split("#");
        if (strArrSplit.length > 1) {
            z12 = false;
        } else {
            z12 = false;
        }
        strArrSplit2 = strArrSplit[0].split("@");
        if (z12) {
            str2 = strArrSplit[1];
        } else {
            str2 = strArrSplit[0];
        }
        strArrSplit3 = str2.split("@");
        str3 = strArrSplit2[0];
        str4 = strArrSplit3[0];
        if (strArrSplit2.length > 1) {
            str5 = strArrSplit2[strArrSplit2.length - 1];
        } else {
            str5 = "";
        }
        if (strArrSplit3.length > 1) {
            str6 = strArrSplit3[strArrSplit3.length - 1];
        } else {
            str6 = "";
        }
        property = classProperties.getProperty("platform");
        strArr = (String[]) classProperties.get("platform.extension").toArray(new String[0]);
        property2 = classProperties.getProperty("platform.library.prefix", "");
        property3 = classProperties.getProperty("platform.library.suffix", "");
        if (str5.length() == 0) {
            i10 = 1;
            String[] strArr11 = {C2212d.m3577d(property2, str3, property3, str5), C2212d.m3577d(property2, str3, str5, property3), C2495e.m3980a(property2, str3, property3)};
            strArr2 = new String[]{C2212d.m3577d(property2, str4, property3, str6), C2212d.m3577d(property2, str4, str6, property3), C2495e.m3980a(property2, str4, property3)};
            strArr3 = strArr11;
        } else {
            i10 = 1;
            String[] strArr12 = {C2212d.m3577d(property2, str3, property3, str5), C2212d.m3577d(property2, str3, str5, property3), C2495e.m3980a(property2, str3, property3)};
            strArr2 = new String[]{C2212d.m3577d(property2, str4, property3, str6), C2212d.m3577d(property2, str4, str6, property3), C2495e.m3980a(property2, str4, property3)};
            strArr3 = strArr12;
        }
        strArr4 = (String[]) classProperties.get("platform.library.suffix").toArray(new String[0]);
        if (strArr4.length > i10) {
            strArr3 = new String[strArr4.length * 3];
            strArr2 = new String[strArr4.length * 3];
            i15 = 0;
            while (i15 < strArr4.length) {
                int i110 = i15 * 3;
                String[] strArr13 = strArr3;
                String[] strArr14 = strArr2;
                strArr13[i110] = C2446B.m3847a(C0004e.m32e(property2, str3), strArr4[i15], str5);
                int i111 = i110 + 1;
                strArr13[i111] = property2 + str3 + str5 + strArr4[i15];
                int i112 = i110 + 2;
                StringBuilder sbM32e3 = C0004e.m32e(property2, str3);
                sbM32e3.append(strArr4[i15]);
                strArr13[i112] = sbM32e3.toString();
                strArr14[i110] = C2446B.m3847a(C0004e.m32e(property2, str4), strArr4[i15], str6);
                strArr14[i111] = property2 + str4 + str6 + strArr4[i15];
                StringBuilder sbM32e4 = C0004e.m32e(property2, str4);
                sbM32e4.append(strArr4[i15]);
                strArr14[i112] = sbM32e4.toString();
                i15++;
                strArr2 = strArr14;
                strArr3 = strArr13;
            }
        }
        if (z11) {
            strArr3 = new String[]{str3};
            strArr2 = new String[]{str4};
        }
        arrayList = new ArrayList();
        arrayList.addAll(classProperties.get("platform.linkpath"));
        arrayList.addAll(classProperties.get("platform.preloadpath"));
        list = classProperties.get("platform.preloadresource");
        property4 = classProperties.getProperty("platform.library.path", "");
        if (property4.length() > 0) {
            i11 = 0;
        } else {
            i11 = 0;
        }
        list.add(null);
        property5 = System.getProperty("sun.boot.library.path", "");
        property6 = System.getProperty("java.library.path", "");
        if (property5.length() <= 0) {
            if (property6.length() > 0) {
                property5 = property6;
            }
        } else if (property6.length() > 0) {
            property5 = property6;
        }
        if (property5.length() > 0) {
            arrayList.addAll(Arrays.asList(property5.split(File.pathSeparator)));
        }
        arrayList2 = new ArrayList((arrayList.size() + 1) * strArr3.length);
        while (cls != null) {
            length = strArr.length;
            while (true) {
                length--;
                if (length >= -1) {
                    if (length >= 0) {
                        str7 = strArr[length];
                    } else {
                        str7 = "";
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        ArrayList arrayList5 = arrayList;
                        next = it2.next();
                        strArr6 = strArr2;
                        if (next != null) {
                            next = next.concat("/");
                        }
                        if (property4.length() > 0) {
                            StringBuilder sb3 = new StringBuilder();
                            if (next == null) {
                                strConcat = "";
                            } else {
                                strConcat = "/".concat(next);
                            }
                            sb3.append(strConcat);
                            sb3.append(property);
                            if (str7 == null) {
                                str8 = "";
                            } else {
                                str8 = str7;
                            }
                            sb3.append(str8);
                            string = sb3.toString();
                        } else {
                            StringBuilder sb4 = new StringBuilder();
                            if (next == null) {
                                strConcat = "";
                            } else {
                                strConcat = "/".concat(next);
                            }
                            sb4.append(strConcat);
                            sb4.append(property);
                            if (str7 == null) {
                                str8 = "";
                            } else {
                                str8 = str7;
                            }
                            sb4.append(str8);
                            string = sb4.toString();
                        }
                        urlFindResource = findResource(cls, string + "/" + strArr3[i12]);
                        if (urlFindResource == null) {
                            if (z12 != 0) {
                                url3 = new URL(urlFindResource + "#" + strArr6[i12]);
                                if (!url3.toString().contains("#")) {
                                    Field declaredField3 = URL.class.getDeclaredField("ref");
                                    declaredField3.setAccessible(true);
                                    declaredField3.set(url3, strArr6[i12]);
                                }
                                urlFindResource = url3;
                            }
                            if (!arrayList2.contains(urlFindResource)) {
                                arrayList2.add(urlFindResource);
                            }
                        }
                        property4 = property4;
                        arrayList = arrayList5;
                        strArr2 = strArr6;
                    }
                }
            }
        }
        arrayList3 = arrayList;
        strArr5 = strArr2;
        if (z10) {
            size = 0;
        } else {
            size = arrayList2.size();
        }
        i13 = size;
        while (arrayList3.size() > 0) {
            it = arrayList3.iterator();
            while (it.hasNext()) {
                file = new File((String) it.next(), strArr3[i14]);
                if (file.exists()) {
                    url = file.toURI().toURL();
                    if (z12 != 0) {
                        url2 = new URL(url + "#" + strArr5[i14]);
                        if (!url2.toString().contains("#")) {
                            Field declaredField4 = URL.class.getDeclaredField("ref");
                            declaredField4.setAccessible(true);
                            declaredField4.set(url2, strArr5[i14]);
                        }
                        url = url2;
                    }
                    if (!arrayList2.contains(url)) {
                        int i113 = i13 + 1;
                        arrayList2.add(i13, url);
                        i13 = i113;
                    }
                }
            }
        }
        return (URL[]) arrayList2.toArray(new URL[arrayList2.size()]);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5 A[SYNTHETIC] */
    public static URL[] findResources(Class cls, String str, int i10) throws IOException {
        String strSubstring;
        ClassLoader classLoader;
        Enumeration<URL> resources;
        ArrayList arrayList;
        URL urlNextElement;
        int iLastIndexOf;
        if (i10 == 0) {
            return new URL[0];
        }
        while (str.contains("//")) {
            str = str.replace("//", "/");
        }
        URL resource = cls.getResource(str);
        if (resource != null && i10 == 1) {
            return new URL[]{resource};
        }
        if (!str.startsWith("/")) {
            String strReplace = cls.getName().replace('.', '/');
            int iLastIndexOf2 = strReplace.lastIndexOf(47);
            strSubstring = iLastIndexOf2 >= 0 ? strReplace.substring(0, iLastIndexOf2 + 1) : "";
            classLoader = cls.getClassLoader();
            if (classLoader == null) {
                classLoader = ClassLoader.getSystemClassLoader();
            }
            resources = classLoader.getResources(strSubstring + str);
            arrayList = new ArrayList();
            if (resource != null) {
                arrayList.add(resource);
            }
            while (resource == null && !resources.hasMoreElements() && strSubstring.length() > 0) {
                iLastIndexOf = strSubstring.lastIndexOf(47, strSubstring.length() - 2);
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(0, iLastIndexOf + 1);
                } else {
                    strSubstring = "";
                }
                resources = classLoader.getResources(strSubstring + str);
            }
            while (resources.hasMoreElements() && (i10 < 0 || arrayList.size() < i10)) {
                urlNextElement = resources.nextElement();
                if (!arrayList.contains(urlNextElement)) {
                    arrayList.add(urlNextElement);
                }
            }
            return (URL[]) arrayList.toArray(new URL[arrayList.size()]);
        }
        str = str.substring(1);
        classLoader = cls.getClassLoader();
        if (classLoader == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        resources = classLoader.getResources(strSubstring + str);
        arrayList = new ArrayList();
        if (resource != null) {
            arrayList.add(resource);
        }
        while (resource == null) {
            iLastIndexOf = strSubstring.lastIndexOf(47, strSubstring.length() - 2);
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(0, iLastIndexOf + 1);
            } else {
                strSubstring = "";
            }
            resources = classLoader.getResources(strSubstring + str);
        }
        while (resources.hasMoreElements()) {
            urlNextElement = resources.nextElement();
            if (!arrayList.contains(urlNextElement)) {
                arrayList.add(urlNextElement);
            }
        }
        return (URL[]) arrayList.toArray(new URL[arrayList.size()]);
    }

    public static String getVersion(String str, String str2) throws IOException {
        return getVersion(str, str2, getCallerClass(2));
    }

    public static String[] load(Class[] clsArr, boolean z10) {
        String[] strArr = new String[clsArr.length];
        java.util.Properties propertiesLoadProperties = loadProperties();
        for (int i10 = 0; i10 < clsArr.length; i10++) {
            Class cls = clsArr[i10];
            if (getEnclosingClass(cls) == cls && loadProperties(cls, propertiesLoadProperties, false).isLoaded()) {
                if (loadProperties(cls, propertiesLoadProperties, true).isLoaded()) {
                    if (z10) {
                        try {
                            logger.info("Loading " + cls);
                        } catch (NoClassDefFoundError | UnsatisfiedLinkError e10) {
                            if (z10) {
                                logger.warn("Could not load " + cls + ": " + e10);
                            }
                        }
                    }
                    strArr[i10] = load(cls);
                } else if (z10) {
                    logger.warn("Could not load platform properties for " + cls);
                }
            }
        }
        return strArr;
    }

    public static String loadLibrary(Class<?> cls, String str, String... strArr) {
        try {
            return loadLibrary(findResources(cls, str), str, strArr);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static java.util.Properties loadProperties(boolean z10) {
        java.util.Properties properties;
        String platform = getPlatform();
        if (!z10 && (properties = platformProperties) != null && platform.equals(properties.getProperty("platform"))) {
            return platformProperties;
        }
        java.util.Properties propertiesLoadProperties = loadProperties(platform, null);
        platformProperties = propertiesLoadProperties;
        return propertiesLoadProperties;
    }

    public static File cacheResource(Class cls, String str) throws IOException {
        URL urlFindResource = findResource(cls, str);
        if (urlFindResource != null) {
            return cacheResource(urlFindResource);
        }
        return null;
    }

    public static File[] cacheResources(Class cls, String str) throws IOException {
        URL[] urlArrFindResources = findResources(cls, str);
        File[] fileArr = new File[urlArrFindResources.length];
        for (int i10 = 0; i10 < urlArrFindResources.length; i10++) {
            fileArr[i10] = cacheResource(urlArrFindResources[i10]);
        }
        return fileArr;
    }

    public static File extractResource(Class cls, String str, File file, String str2, String str3) throws IOException {
        URL urlFindResource = findResource(cls, str);
        if (urlFindResource != null) {
            return extractResource(urlFindResource, file, str2, str3);
        }
        return null;
    }

    public static File[] extractResources(Class cls, String str, File file, String str2, String str3) throws IOException {
        URL[] urlArrFindResources = findResources(cls, str);
        File[] fileArr = new File[urlArrFindResources.length];
        for (int i10 = 0; i10 < urlArrFindResources.length; i10++) {
            fileArr[i10] = extractResource(urlArrFindResources[i10], file, str2, str3);
        }
        return fileArr;
    }

    public static String getVersion(String str, String str2, Class cls) throws IOException {
        java.util.Properties properties = new java.util.Properties();
        InputStream resourceAsStream = cls.getClassLoader().getResourceAsStream(C2505j.m3999e("META-INF/maven/", str, "/", str2, "/pom.properties"));
        try {
            if (resourceAsStream == null) {
                return null;
            }
            try {
                properties.load(new InputStreamReader(resourceAsStream));
            } catch (NoSuchMethodError unused) {
                properties.load(resourceAsStream);
            }
            return properties.getProperty("version");
        } finally {
            try {
                resourceAsStream.close();
            } catch (IOException e10) {
                logger.error("Unable to close resource : " + e10.getMessage());
            }
        }
    }

    public static String loadLibrary(URL[] urlArr, String str, String... strArr) {
        return loadLibrary(null, urlArr, str, strArr);
    }

    public static File cacheResource(URL url) throws IOException {
        return cacheResource(url, (String) null);
    }

    public static File extractResource(URL url, File file, String str, String str2) throws IOException {
        return extractResource(url, file, str, str2, false);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018f A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | RuntimeException -> 0x01ba, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0197 A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | RuntimeException -> 0x01ba, TRY_LEAVE, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01be  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e0 A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | URISyntaxException -> 0x00a5, TRY_LEAVE, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0205  */
    /* JADX WARN: Code duplicated, block: B:133:0x0238  */
    /* JADX WARN: Code duplicated, block: B:134:0x023a A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | URISyntaxException -> 0x00a5, TRY_ENTER, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0485 A[Catch: all -> 0x0095, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x04a2 A[Catch: all -> 0x0095, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x04c6 A[Catch: all -> 0x0095, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x04d7 A[Catch: all -> 0x0095, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x022b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0333 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:? A[Catch: all -> 0x0095, SYNTHETIC, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x0118 A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | URISyntaxException -> 0x00a5, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x016c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0179 A[Catch: all -> 0x0095, UnsatisfiedLinkError -> 0x0098, IOException | URISyntaxException -> 0x00a5, IOException | RuntimeException -> 0x01ca, TRY_LEAVE, TryCatch #22 {all -> 0x0095, blocks: (B:31:0x007d, B:34:0x0082, B:36:0x008a, B:134:0x023a, B:136:0x0240, B:137:0x0244, B:139:0x024c, B:142:0x0265, B:144:0x026c, B:146:0x0278, B:157:0x02fa, B:149:0x0299, B:151:0x02a1, B:152:0x02d0, B:153:0x02d2, B:154:0x02d3, B:155:0x02f5, B:161:0x030a, B:163:0x0317, B:42:0x009c, B:44:0x00a0, B:72:0x010f, B:74:0x0118, B:77:0x0129, B:79:0x012f, B:80:0x013a, B:82:0x0148, B:84:0x0152, B:87:0x015a, B:95:0x0173, B:97:0x0179, B:100:0x0183, B:102:0x018f, B:104:0x0197, B:106:0x019e, B:112:0x01c0, B:120:0x01d6, B:122:0x01e0, B:51:0x00b0, B:53:0x00ba, B:66:0x00e5, B:68:0x00ed, B:60:0x00d1, B:62:0x00d7, B:170:0x0354, B:173:0x0362, B:176:0x0380, B:178:0x0399, B:184:0x03ad, B:186:0x03b5, B:187:0x03c9, B:189:0x03d0, B:191:0x03dc, B:194:0x03fd, B:196:0x0405, B:197:0x0434, B:198:0x0436, B:199:0x0437, B:200:0x0459, B:211:0x047e, B:213:0x0485, B:215:0x048b, B:216:0x048e, B:218:0x04a2, B:219:0x04be, B:220:0x04bf, B:222:0x04c6, B:224:0x04cc, B:225:0x04cf, B:227:0x04d7, B:228:0x04f3, B:30:0x007a), top: B:255:0x007a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x017f  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x01e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:218:0x04a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:227:0x04d7, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    public static synchronized String loadLibrary(Class<?> cls, URL[] urlArr, String str, String... strArr) {
        boolean z10;
        URL[] urlArr2;
        UnsatisfiedLinkError unsatisfiedLinkError;
        Logger logger2;
        Logger logger3;
        boolean z11;
        ?? r10;
        boolean z12;
        String str2;
        ?? file;
        File parentFile;
        int length;
        int i10;
        ?? r23;
        File file2;
        int i11;
        boolean z13;
        ?? r24;
        String str3;
        Logger logger4;
        Logger logger5;
        Object file3;
        String strSubstring = str;
        synchronized (Loader.class) {
            try {
                UnsatisfiedLinkError unsatisfiedLinkError2 = null;
                if (!isLoadLibraries()) {
                    return null;
                }
                boolean z14 = false;
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                } else if (strSubstring.contains(":")) {
                    strSubstring = strSubstring.substring(0, strSubstring.indexOf(":"));
                }
                if (strSubstring.endsWith("!")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    z10 = true;
                } else {
                    z10 = false;
                }
                String str4 = strSubstring;
                String[] strArrSplit = str4.split("#");
                String str5 = strArrSplit[0];
                if (strArrSplit.length > 1 && strArrSplit[1].length() > 0) {
                    str5 = strArrSplit[1];
                }
                String str6 = loadedLibraries.get(str5);
                classStack.get().push(cls);
                if (urlArr != null) {
                    urlArr2 = urlArr;
                } else {
                    try {
                        try {
                            urlArr2 = new URL[0];
                        } catch (Throwable th2) {
                            classStack.get().pop();
                            throw th2;
                        }
                    } catch (IOException | URISyntaxException e10) {
                        e = e10;
                        loadedLibraries.remove(str5);
                        if (unsatisfiedLinkError2 != null) {
                            e.initCause(unsatisfiedLinkError2);
                        }
                        unsatisfiedLinkError = new UnsatisfiedLinkError(e.toString());
                        unsatisfiedLinkError.initCause(e);
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Failed to extract for " + str4 + ": " + unsatisfiedLinkError);
                            throw unsatisfiedLinkError;
                        }
                        throw unsatisfiedLinkError;
                    } catch (UnsatisfiedLinkError e11) {
                        e = e11;
                        loadedLibraries.remove(str5);
                        if (unsatisfiedLinkError2 != null) {
                            e.initCause(unsatisfiedLinkError2);
                        }
                        logger3 = logger;
                        if (logger3.isDebugEnabled()) {
                            logger3.debug("Failed to load for " + str4 + ": " + e);
                        }
                        throw e;
                    }
                }
                int length2 = urlArr2.length;
                UnsatisfiedLinkError unsatisfiedLinkError3 = null;
                int i12 = 0;
                boolean z15 = z10;
                while (i12 < length2) {
                    try {
                        try {
                            URL url = urlArr2[i12];
                            URI uri = url.toURI();
                            UnsatisfiedLinkError unsatisfiedLinkError4 = unsatisfiedLinkError2;
                            try {
                                z12 = z15;
                                str2 = str6;
                                file = new File(uri);
                            } catch (Exception unused) {
                                Object objCacheResource = cacheLibraries ? cacheResource(url, str6) : unsatisfiedLinkError4;
                                if (objCacheResource != null) {
                                    z11 = z14;
                                    file3 = objCacheResource;
                                } else {
                                    try {
                                        z11 = z14;
                                        try {
                                            try {
                                                file3 = new File(new URI(uri.toString().split("#")[z11 ? 1 : 0]));
                                            } catch (IllegalArgumentException | URISyntaxException unused2) {
                                                file3 = uri.getPath() != null ? new File(uri.getPath()) : unsatisfiedLinkError4;
                                                r10 = file3;
                                                if (r10 != 0) {
                                                    parentFile = r10.getParentFile();
                                                    length = strArr.length;
                                                    i10 = z11 ? 1 : 0;
                                                    r10 = r10;
                                                    z15 = z15;
                                                    while (i10 < length) {
                                                        File file4 = new File(strArr[i10]);
                                                        File parentFile2 = file4.getParentFile();
                                                        if (canCreateSymbolicLink) {
                                                            r23 = r10;
                                                            file2 = parentFile;
                                                            i11 = length;
                                                            z13 = z15;
                                                            r24 = r23;
                                                            str3 = str6;
                                                        } else {
                                                            r23 = r10;
                                                            file2 = parentFile;
                                                            i11 = length;
                                                            z13 = z15;
                                                            r24 = r23;
                                                            str3 = str6;
                                                        }
                                                        i10++;
                                                        r10 = r24;
                                                        parentFile = file2;
                                                        strArr = strArr;
                                                        length = i11;
                                                        z15 = z13;
                                                        str6 = str3;
                                                        z11 = false;
                                                    }
                                                }
                                                z12 = z15;
                                                str2 = str6;
                                                file = r10;
                                                if (str2 != null) {
                                                    classStack.get().pop();
                                                    return str2;
                                                }
                                                if (file == 0) {
                                                }
                                                i12++;
                                                unsatisfiedLinkError2 = unsatisfiedLinkError4;
                                                z15 = z12;
                                                str6 = str2;
                                                z14 = false;
                                            }
                                        } catch (Exception e12) {
                                            e = e12;
                                            Logger logger6 = logger;
                                            if (logger6.isDebugEnabled()) {
                                                logger6.debug("Failed to access " + uri + ": " + e);
                                            }
                                            r10 = unsatisfiedLinkError4;
                                            if (r10 != 0) {
                                                parentFile = r10.getParentFile();
                                                length = strArr.length;
                                                i10 = z11 ? 1 : 0;
                                                r10 = r10;
                                                z15 = z15;
                                                while (i10 < length) {
                                                    File file5 = new File(strArr[i10]);
                                                    File parentFile3 = file5.getParentFile();
                                                    if (canCreateSymbolicLink) {
                                                        r23 = r10;
                                                        file2 = parentFile;
                                                        i11 = length;
                                                        z13 = z15;
                                                        r24 = r23;
                                                        str3 = str6;
                                                    } else {
                                                        r23 = r10;
                                                        file2 = parentFile;
                                                        i11 = length;
                                                        z13 = z15;
                                                        r24 = r23;
                                                        str3 = str6;
                                                    }
                                                    i10++;
                                                    r10 = r24;
                                                    parentFile = file2;
                                                    strArr = strArr;
                                                    length = i11;
                                                    z15 = z13;
                                                    str6 = str3;
                                                    z11 = false;
                                                }
                                            }
                                            z12 = z15;
                                            str2 = str6;
                                            file = r10;
                                            if (str2 != null) {
                                                classStack.get().pop();
                                                return str2;
                                            }
                                            if (file == 0) {
                                            }
                                            i12++;
                                            unsatisfiedLinkError2 = unsatisfiedLinkError4;
                                            z15 = z12;
                                            str6 = str2;
                                            z14 = false;
                                        }
                                    } catch (IllegalArgumentException | URISyntaxException unused3) {
                                        z11 = z14;
                                    } catch (Exception e13) {
                                        e = e13;
                                        z11 = z14;
                                    }
                                }
                                r10 = file3;
                                if (r10 != 0 && strArr != 0) {
                                    parentFile = r10.getParentFile();
                                    length = strArr.length;
                                    i10 = z11 ? 1 : 0;
                                    r10 = r10;
                                    z15 = z15;
                                    while (i10 < length) {
                                        File file6 = new File(strArr[i10]);
                                        File parentFile4 = file6.getParentFile();
                                        if (canCreateSymbolicLink || parentFile4 == null || parentFile4.equals(parentFile)) {
                                            r23 = r10;
                                            file2 = parentFile;
                                            i11 = length;
                                        } else {
                                            r24 = r10;
                                            File file7 = new File(parentFile, file6.getName());
                                            try {
                                                Path pathNormalize = file7.toPath().normalize();
                                                file2 = parentFile;
                                                try {
                                                    Path pathNormalize2 = file6.toPath().normalize();
                                                    if (file7.exists()) {
                                                        try {
                                                            try {
                                                                if (Files.isSymbolicLink(pathNormalize)) {
                                                                    i11 = length;
                                                                    try {
                                                                        r23 = r24;
                                                                        if (!Files.readSymbolicLink(pathNormalize).equals(pathNormalize2)) {
                                                                        }
                                                                    } catch (IOException | RuntimeException e14) {
                                                                        e = e14;
                                                                        z13 = z15;
                                                                        str3 = str6;
                                                                        canCreateSymbolicLink = z11;
                                                                        logger4 = logger;
                                                                        if (logger4.isDebugEnabled()) {
                                                                            logger4.debug("Failed to create symbolic link " + file7 + " to " + file6 + ": " + e);
                                                                        }
                                                                        i10++;
                                                                        r10 = r24;
                                                                        parentFile = file2;
                                                                        strArr = strArr;
                                                                        length = i11;
                                                                        z15 = z13;
                                                                        str6 = str3;
                                                                        z11 = false;
                                                                    }
                                                                    i10++;
                                                                    r10 = r24;
                                                                    parentFile = file2;
                                                                    strArr = strArr;
                                                                    length = i11;
                                                                    z15 = z13;
                                                                    str6 = str3;
                                                                    z11 = false;
                                                                } else {
                                                                    i11 = length;
                                                                }
                                                                r23 = r24;
                                                                if (pathNormalize2.isAbsolute()) {
                                                                    r23 = r24;
                                                                    if (!pathNormalize2.equals(pathNormalize)) {
                                                                        z13 = z15;
                                                                        try {
                                                                            z13 = z13;
                                                                            r24 = r24;
                                                                            if (!pathNormalize2.toRealPath(new LinkOption[z11 ? 1 : 0]).equals(pathNormalize)) {
                                                                                logger5 = logger;
                                                                                if (logger5.isDebugEnabled()) {
                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                    str3 = str6;
                                                                                    try {
                                                                                        sb2.append("Creating symbolic link ");
                                                                                        sb2.append(pathNormalize);
                                                                                        sb2.append(" to ");
                                                                                        sb2.append(pathNormalize2);
                                                                                        logger5.debug(sb2.toString());
                                                                                    } catch (IOException | RuntimeException e15) {
                                                                                        e = e15;
                                                                                        z11 = false;
                                                                                        z13 = z13;
                                                                                        canCreateSymbolicLink = z11;
                                                                                        logger4 = logger;
                                                                                        if (logger4.isDebugEnabled()) {
                                                                                            logger4.debug("Failed to create symbolic link " + file7 + " to " + file6 + ": " + e);
                                                                                        }
                                                                                        i10++;
                                                                                        r10 = r24;
                                                                                        parentFile = file2;
                                                                                        strArr = strArr;
                                                                                        length = i11;
                                                                                        z15 = z13;
                                                                                        str6 = str3;
                                                                                        z11 = false;
                                                                                    }
                                                                                } else {
                                                                                    str3 = str6;
                                                                                }
                                                                                file7.delete();
                                                                                Files.createSymbolicLink(pathNormalize, pathNormalize2, new FileAttribute[0]);
                                                                            }
                                                                        } catch (IOException | RuntimeException e16) {
                                                                            e = e16;
                                                                            str3 = str6;
                                                                            z11 = false;
                                                                            z13 = z13;
                                                                            canCreateSymbolicLink = z11;
                                                                            logger4 = logger;
                                                                            if (logger4.isDebugEnabled()) {
                                                                                logger4.debug("Failed to create symbolic link " + file7 + " to " + file6 + ": " + e);
                                                                            }
                                                                            i10++;
                                                                            r10 = r24;
                                                                            parentFile = file2;
                                                                            strArr = strArr;
                                                                            length = i11;
                                                                            z15 = z13;
                                                                            str6 = str3;
                                                                            z11 = false;
                                                                        }
                                                                    }
                                                                    str3 = str6;
                                                                }
                                                            } catch (IOException | RuntimeException e17) {
                                                                e = e17;
                                                                z13 = z15;
                                                                str3 = str6;
                                                                z11 = false;
                                                                z13 = z13;
                                                                canCreateSymbolicLink = z11;
                                                                logger4 = logger;
                                                                if (logger4.isDebugEnabled()) {
                                                                    logger4.debug("Failed to create symbolic link " + file7 + " to " + file6 + ": " + e);
                                                                }
                                                                i10++;
                                                                r10 = r24;
                                                                parentFile = file2;
                                                                strArr = strArr;
                                                                length = i11;
                                                                z15 = z13;
                                                                str6 = str3;
                                                                z11 = false;
                                                            }
                                                        } catch (IOException | RuntimeException e18) {
                                                            e = e18;
                                                            i11 = length;
                                                        }
                                                        i10++;
                                                        r10 = r24;
                                                        parentFile = file2;
                                                        strArr = strArr;
                                                        length = i11;
                                                        z15 = z13;
                                                        str6 = str3;
                                                        z11 = false;
                                                    } else {
                                                        i11 = length;
                                                        r23 = r24;
                                                        if (pathNormalize2.isAbsolute()) {
                                                            r23 = r24;
                                                            if (!pathNormalize2.equals(pathNormalize)) {
                                                                z13 = z15;
                                                                z13 = z13;
                                                                r24 = r24;
                                                                if (!pathNormalize2.toRealPath(new LinkOption[z11 ? 1 : 0]).equals(pathNormalize)) {
                                                                    logger5 = logger;
                                                                    if (logger5.isDebugEnabled()) {
                                                                        StringBuilder sb3 = new StringBuilder();
                                                                        str3 = str6;
                                                                        sb3.append("Creating symbolic link ");
                                                                        sb3.append(pathNormalize);
                                                                        sb3.append(" to ");
                                                                        sb3.append(pathNormalize2);
                                                                        logger5.debug(sb3.toString());
                                                                    } else {
                                                                        str3 = str6;
                                                                    }
                                                                    file7.delete();
                                                                    Files.createSymbolicLink(pathNormalize, pathNormalize2, new FileAttribute[0]);
                                                                }
                                                            }
                                                            str3 = str6;
                                                        }
                                                        i10++;
                                                        r10 = r24;
                                                        parentFile = file2;
                                                        strArr = strArr;
                                                        length = i11;
                                                        z15 = z13;
                                                        str6 = str3;
                                                        z11 = false;
                                                    }
                                                } catch (IOException | RuntimeException e19) {
                                                    e = e19;
                                                    i11 = length;
                                                    z13 = z15;
                                                    str3 = str6;
                                                    z11 = false;
                                                    z13 = z13;
                                                    canCreateSymbolicLink = z11;
                                                    logger4 = logger;
                                                    if (logger4.isDebugEnabled()) {
                                                        logger4.debug("Failed to create symbolic link " + file7 + " to " + file6 + ": " + e);
                                                    }
                                                    i10++;
                                                    r10 = r24;
                                                    parentFile = file2;
                                                    strArr = strArr;
                                                    length = i11;
                                                    z15 = z13;
                                                    str6 = str3;
                                                    z11 = false;
                                                }
                                            } catch (IOException | RuntimeException e20) {
                                                e = e20;
                                                file2 = parentFile;
                                            }
                                        }
                                        z13 = z15;
                                        r24 = r23;
                                        str3 = str6;
                                        i10++;
                                        r10 = r24;
                                        parentFile = file2;
                                        strArr = strArr;
                                        length = i11;
                                        z15 = z13;
                                        str6 = str3;
                                        z11 = false;
                                    }
                                }
                                z12 = z15;
                                str2 = str6;
                                file = r10;
                            }
                            if (str2 != null) {
                                classStack.get().pop();
                                return str2;
                            }
                            if (file == 0 && file.exists()) {
                                String absolutePath = file.getAbsolutePath();
                                try {
                                    Logger logger7 = logger;
                                    if (logger7.isDebugEnabled()) {
                                        logger7.debug("Loading " + absolutePath);
                                    }
                                    loadedLibraries.put(str5, absolutePath);
                                    if (cls != null && Loader.class.getClassLoader() != cls.getClassLoader()) {
                                        try {
                                            Method declaredMethod = Runtime.class.getDeclaredMethod("load0", Class.class, String.class);
                                            declaredMethod.setAccessible(true);
                                            declaredMethod.invoke(Runtime.getRuntime(), cls, absolutePath);
                                        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException unused4) {
                                            logger.warn("Unable to load the library " + str5 + " within the ClassLoader scope of " + cls.getName());
                                            System.load(absolutePath);
                                        } catch (InvocationTargetException e21) {
                                            Throwable targetException = e21.getTargetException();
                                            if (!(targetException instanceof UnsatisfiedLinkError)) {
                                                logger.warn("Unable to load the library " + str5 + " within the ClassLoader scope of " + cls.getName() + " because: " + targetException.getMessage());
                                                System.load(absolutePath);
                                            } else {
                                                throw ((UnsatisfiedLinkError) targetException);
                                            }
                                        }
                                    } else {
                                        System.load(absolutePath);
                                    }
                                    if (z12) {
                                        loadGlobal(absolutePath);
                                    }
                                    classStack.get().pop();
                                    return absolutePath;
                                } catch (UnsatisfiedLinkError e22) {
                                    unsatisfiedLinkError3 = e22;
                                    loadedLibraries.remove(str5);
                                    Logger logger8 = logger;
                                    if (logger8.isDebugEnabled()) {
                                        logger8.debug("Failed to load " + absolutePath + ": " + unsatisfiedLinkError3);
                                    }
                                }
                            }
                            i12++;
                            unsatisfiedLinkError2 = unsatisfiedLinkError4;
                            z15 = z12;
                            str6 = str2;
                            z14 = false;
                        } catch (UnsatisfiedLinkError e23) {
                            e = e23;
                            unsatisfiedLinkError2 = unsatisfiedLinkError3;
                            loadedLibraries.remove(str5);
                            if (unsatisfiedLinkError2 != null && e.getCause() == null) {
                                e.initCause(unsatisfiedLinkError2);
                            }
                            logger3 = logger;
                            if (logger3.isDebugEnabled()) {
                                logger3.debug("Failed to load for " + str4 + ": " + e);
                            }
                            throw e;
                        }
                    } catch (IOException | URISyntaxException e24) {
                        e = e24;
                        unsatisfiedLinkError2 = unsatisfiedLinkError3;
                        loadedLibraries.remove(str5);
                        if (unsatisfiedLinkError2 != null && e.getCause() == null) {
                            e.initCause(unsatisfiedLinkError2);
                        }
                        unsatisfiedLinkError = new UnsatisfiedLinkError(e.toString());
                        unsatisfiedLinkError.initCause(e);
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Failed to extract for " + str4 + ": " + unsatisfiedLinkError);
                            throw unsatisfiedLinkError;
                        }
                        throw unsatisfiedLinkError;
                    }
                }
                ?? r16 = unsatisfiedLinkError2;
                String str7 = str6;
                if (str7 != null) {
                    classStack.get().pop();
                    return str7;
                }
                if (!str4.trim().endsWith("#")) {
                    if (unsatisfiedLinkError3 == null) {
                        unsatisfiedLinkError2 = new UnsatisfiedLinkError("Could not find " + str4 + " in class, module, and library paths.");
                    } else {
                        unsatisfiedLinkError2 = unsatisfiedLinkError3;
                    }
                    try {
                        try {
                            String strSubstring2 = str4.split("#")[0].split("@")[0];
                            if (strSubstring2.endsWith("!")) {
                                strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                            }
                            String str8 = strSubstring2;
                            Logger logger9 = logger;
                            if (logger9.isDebugEnabled()) {
                                logger9.debug("Loading library " + str8);
                            }
                            loadedLibraries.put(str5, str8);
                            if (cls != null && Loader.class.getClassLoader() != cls.getClassLoader()) {
                                try {
                                    Method declaredMethod2 = Runtime.class.getDeclaredMethod("loadLibrary0", Class.class, String.class);
                                    declaredMethod2.setAccessible(true);
                                    declaredMethod2.invoke(Runtime.getRuntime(), cls, str8);
                                } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException unused5) {
                                    logger.warn("Unable to load the library " + str8 + " within the ClassLoader scope of " + cls.getName());
                                    System.loadLibrary(str8);
                                } catch (InvocationTargetException e25) {
                                    Throwable targetException2 = e25.getTargetException();
                                    if (!(targetException2 instanceof UnsatisfiedLinkError)) {
                                        logger.warn("Unable to load the library " + str8 + " within the ClassLoader scope of " + cls.getName() + " because: " + targetException2.getMessage());
                                        System.loadLibrary(str8);
                                    } else {
                                        throw ((UnsatisfiedLinkError) targetException2);
                                    }
                                }
                            } else {
                                System.loadLibrary(str8);
                            }
                            classStack.get().pop();
                            return str8;
                        } catch (IOException | URISyntaxException e26) {
                            e = e26;
                            loadedLibraries.remove(str5);
                            if (unsatisfiedLinkError2 != null) {
                                e.initCause(unsatisfiedLinkError2);
                            }
                            unsatisfiedLinkError = new UnsatisfiedLinkError(e.toString());
                            unsatisfiedLinkError.initCause(e);
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Failed to extract for " + str4 + ": " + unsatisfiedLinkError);
                                throw unsatisfiedLinkError;
                            }
                            throw unsatisfiedLinkError;
                        }
                    } catch (UnsatisfiedLinkError e27) {
                        e = e27;
                        loadedLibraries.remove(str5);
                        if (unsatisfiedLinkError2 != null) {
                            e.initCause(unsatisfiedLinkError2);
                        }
                        logger3 = logger;
                        if (logger3.isDebugEnabled()) {
                            logger3.debug("Failed to load for " + str4 + ": " + e);
                        }
                        throw e;
                    }
                }
                classStack.get().pop();
                return r16;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ea A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #5 {all -> 0x0270, blocks: (B:100:0x0259, B:102:0x025f, B:104:0x0265, B:111:0x0276, B:113:0x027c, B:115:0x0282, B:117:0x028f, B:119:0x0295, B:120:0x02ac, B:122:0x02ba, B:137:0x02e0, B:139:0x02ea), top: B:306:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0303 A[Catch: all -> 0x02d6, TRY_ENTER, TryCatch #22 {all -> 0x02d6, blocks: (B:130:0x02d2, B:134:0x02da, B:135:0x02dd, B:148:0x0311, B:150:0x0316, B:151:0x0319, B:141:0x0303, B:143:0x0308, B:144:0x030b), top: B:323:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0308 A[Catch: all -> 0x02d6, TryCatch #22 {all -> 0x02d6, blocks: (B:130:0x02d2, B:134:0x02da, B:135:0x02dd, B:148:0x0311, B:150:0x0316, B:151:0x0319, B:141:0x0303, B:143:0x0308, B:144:0x030b), top: B:323:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0311 A[Catch: all -> 0x02d6, TryCatch #22 {all -> 0x02d6, blocks: (B:130:0x02d2, B:134:0x02da, B:135:0x02dd, B:148:0x0311, B:150:0x0316, B:151:0x0319, B:141:0x0303, B:143:0x0308, B:144:0x030b), top: B:323:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0316 A[Catch: all -> 0x02d6, TryCatch #22 {all -> 0x02d6, blocks: (B:130:0x02d2, B:134:0x02da, B:135:0x02dd, B:148:0x0311, B:150:0x0316, B:151:0x0319, B:141:0x0303, B:143:0x0308, B:144:0x030b), top: B:323:0x01e5 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x031c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0320  */
    /* JADX WARN: Code duplicated, block: B:192:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:198:0x03c2 A[Catch: all -> 0x041c, IOException | RuntimeException -> 0x0420, IOException | RuntimeException -> 0x0420, TRY_ENTER, TryCatch #4 {IOException | RuntimeException -> 0x0420, blocks: (B:185:0x039f, B:198:0x03c2, B:198:0x03c2, B:200:0x03c8, B:200:0x03c8), top: B:304:0x039f }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:226:0x0435  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:237:0x0452 A[Catch: all -> 0x03ba, TRY_LEAVE, TryCatch #7 {all -> 0x03ba, blocks: (B:187:0x03a5, B:189:0x03ab, B:235:0x0448, B:237:0x0452), top: B:308:0x03a5 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x046b A[Catch: all -> 0x043e, TRY_ENTER, TryCatch #9 {all -> 0x043e, blocks: (B:228:0x043a, B:232:0x0442, B:233:0x0445, B:245:0x0477, B:247:0x047c, B:248:0x047f, B:239:0x046b, B:241:0x0470, B:242:0x0473), top: B:312:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0470 A[Catch: all -> 0x043e, TryCatch #9 {all -> 0x043e, blocks: (B:228:0x043a, B:232:0x0442, B:233:0x0445, B:245:0x0477, B:247:0x047c, B:248:0x047f, B:239:0x046b, B:241:0x0470, B:242:0x0473), top: B:312:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0477 A[Catch: all -> 0x043e, TryCatch #9 {all -> 0x043e, blocks: (B:228:0x043a, B:232:0x0442, B:233:0x0445, B:245:0x0477, B:247:0x047c, B:248:0x047f, B:239:0x046b, B:241:0x0470, B:242:0x0473), top: B:312:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:247:0x047c A[Catch: all -> 0x043e, TryCatch #9 {all -> 0x043e, blocks: (B:228:0x043a, B:232:0x0442, B:233:0x0445, B:245:0x0477, B:247:0x047c, B:248:0x047f, B:239:0x046b, B:241:0x0470, B:242:0x0473), top: B:312:0x032d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:251:0x0482  */
    /* JADX WARN: Code duplicated, block: B:254:0x048a  */
    /* JADX WARN: Code duplicated, block: B:262:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:266:0x04b9 A[Catch: all -> 0x04ce, TryCatch #16 {all -> 0x04ce, blocks: (B:264:0x04b1, B:266:0x04b9, B:269:0x04d0, B:271:0x04e3, B:273:0x04eb, B:275:0x04f3, B:277:0x04f7, B:279:0x0505, B:281:0x050b, B:283:0x0521), top: B:307:0x04b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:271:0x04e3 A[Catch: all -> 0x04ce, TryCatch #16 {all -> 0x04ce, blocks: (B:264:0x04b1, B:266:0x04b9, B:269:0x04d0, B:271:0x04e3, B:273:0x04eb, B:275:0x04f3, B:277:0x04f7, B:279:0x0505, B:281:0x050b, B:283:0x0521), top: B:307:0x04b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x0505 A[Catch: all -> 0x04ce, TryCatch #16 {all -> 0x04ce, blocks: (B:264:0x04b1, B:266:0x04b9, B:269:0x04d0, B:271:0x04e3, B:273:0x04eb, B:275:0x04f3, B:277:0x04f7, B:279:0x0505, B:281:0x050b, B:283:0x0521), top: B:307:0x04b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x050b A[Catch: all -> 0x04ce, TryCatch #16 {all -> 0x04ce, blocks: (B:264:0x04b1, B:266:0x04b9, B:269:0x04d0, B:271:0x04e3, B:273:0x04eb, B:275:0x04f3, B:277:0x04f7, B:279:0x0505, B:281:0x050b, B:283:0x0521), top: B:307:0x04b1, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x051f  */
    /* JADX WARN: Code duplicated, block: B:285:0x052e A[Catch: all -> 0x0532, TRY_ENTER, TryCatch #6 {all -> 0x0532, blocks: (B:285:0x052e, B:288:0x0534, B:289:0x0537, B:292:0x053b, B:294:0x0540, B:295:0x0543, B:264:0x04b1, B:266:0x04b9, B:269:0x04d0, B:271:0x04e3, B:273:0x04eb, B:275:0x04f3, B:277:0x04f7, B:279:0x0505, B:281:0x050b, B:283:0x0521), top: B:307:0x04b1, inners: #16 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:307:0x04b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0110  */
    /* JADX WARN: Code duplicated, block: B:37:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x016c  */
    /* JADX WARN: Code duplicated, block: B:50:0x017b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0183  */
    /* JADX WARN: Code duplicated, block: B:54:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0194  */
    /* JADX WARN: Code duplicated, block: B:56:0x019d  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01af A[PHI: r11 r21 r23
      0x01af: PHI (r11v17 long) = (r11v13 long), (r11v20 long) binds: [B:57:0x019f, B:48:0x016a] A[DONT_GENERATE, DONT_INLINE]
      0x01af: PHI (r21v6 long) = (r21v2 long), (r21v8 long) binds: [B:57:0x019f, B:48:0x016a] A[DONT_GENERATE, DONT_INLINE]
      0x01af: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v4 java.lang.String) binds: [B:57:0x019f, B:48:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:139:0x02ea, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:237:0x0452, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:266:0x04b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00df, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40, types: [java.nio.channels.FileLock] */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    public static File cacheResource(URL url, String str) throws IOException {
        URL url2;
        File file;
        int i10;
        int i11;
        URLConnection uRLConnectionOpenConnection;
        int i12;
        URL url3;
        long size;
        String str2;
        long millis;
        long contentLengthLong;
        long lastModified;
        File file2;
        String path;
        Path path2;
        long size2;
        long contentLength;
        long lastModified2;
        int i13;
        boolean zEquals;
        File file3;
        File file4;
        FileChannel channel;
        FileLock fileLockLock;
        Logger logger2;
        URL url4;
        FileLock fileLock;
        FileChannel fileChannel;
        Logger logger3;
        FileChannel fileChannel2;
        FileChannel fileChannel3;
        FileLock fileLock2;
        FileChannel channel2;
        ?? r11;
        ?? r10;
        FileLock fileLockLock2;
        FileChannel fileChannel4;
        Logger logger4;
        FileChannel fileChannel5;
        FileLock fileLock3;
        String str3;
        File file5;
        File file6;
        String name;
        String parent;
        String str4 = "Creating symbolic link ";
        String[] strArrSplit = url.toString().split("#");
        try {
            url2 = new URL(strArrSplit[0]);
            try {
                file = new File(new URI(strArrSplit[0]));
            } catch (IllegalArgumentException | URISyntaxException unused) {
                file = new File(url2.getPath());
            }
        } catch (IllegalArgumentException | URISyntaxException unused2) {
            url2 = url;
        }
        String name2 = file.getName();
        File cacheDir2 = getCacheDir();
        File file7 = file;
        String lowerCase = System.getProperty("org.bytedeco.javacpp.cachedir.nosubdir", "false").toLowerCase();
        if (!lowerCase.equals("true")) {
            i10 = 1;
            if (!lowerCase.equals("t") && !lowerCase.equals("")) {
                i11 = 0;
            }
            uRLConnectionOpenConnection = url2.openConnection();
            i12 = i11;
            if (uRLConnectionOpenConnection instanceof JarURLConnection) {
                JarURLConnection jarURLConnection = (JarURLConnection) uRLConnectionOpenConnection;
                JarFile jarFile = jarURLConnection.getJarFile();
                JarEntry jarEntry = jarURLConnection.getJarEntry();
                file5 = new File(jarFile.getName());
                file6 = new File(jarEntry.getName());
                size = jarEntry.getSize();
                lastModified2 = jarEntry.getTime();
                if (i12 == 0) {
                    name = file5.getName();
                    parent = file6.getParent();
                    if (parent != null) {
                        name = C2446B.m3847a(C1491f.m2562c(name), File.separator, parent);
                    }
                    file2 = new File(cacheDir2, name);
                } else {
                    file2 = cacheDir2;
                }
                url3 = url2;
            } else {
                if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                    url3 = url2;
                    contentLength = uRLConnectionOpenConnection.getContentLength();
                    lastModified2 = uRLConnectionOpenConnection.getLastModified();
                    if (i12 == 0) {
                        String str5 = url3.getHost() + url3.getPath();
                        size = contentLength;
                        file2 = new File(cacheDir2, str5.substring(0, str5.lastIndexOf(47) + 1));
                    } else {
                        size = contentLength;
                        file2 = cacheDir2;
                    }
                } else {
                    url3 = url2;
                    size = 0;
                    if (url3.getProtocol().equals("jrt")) {
                        str2 = "Extracting ";
                        if (file7.exists()) {
                            contentLengthLong = file7.length();
                            lastModified = file7.lastModified();
                        } else {
                            if (uRLConnectionOpenConnection != null) {
                                contentLengthLong = uRLConnectionOpenConnection.getContentLengthLong();
                                lastModified = uRLConnectionOpenConnection.getLastModified();
                            } else {
                                millis = 0;
                            }
                            if (i12 == 0) {
                                file2 = new File(cacheDir2, file7.getParentFile().getName());
                            } else {
                                file2 = cacheDir2;
                            }
                        }
                        long j10 = lastModified;
                        size = contentLengthLong;
                        millis = j10;
                        if (i12 == 0) {
                            file2 = new File(cacheDir2, file7.getParentFile().getName());
                        } else {
                            file2 = cacheDir2;
                        }
                    } else {
                        path = url3.getPath();
                        try {
                            str2 = "Extracting ";
                            try {
                                path2 = Paths.get(new URI("jrt", path, null));
                                try {
                                    size2 = Files.size(path2);
                                } catch (NoSuchFileException unused3) {
                                    path2 = Paths.get(new URI("jrt", "/modules" + path, null));
                                    size2 = Files.size(path2);
                                }
                                size = size2;
                                millis = Files.getLastModifiedTime(path2, new LinkOption[0]).toMillis();
                            } catch (URISyntaxException unused4) {
                                millis = 0;
                            }
                        } catch (URISyntaxException unused5) {
                            str2 = "Extracting ";
                        }
                        if (i12 == 0) {
                            file2 = new File(cacheDir2, file7.getParentFile().getName());
                        } else {
                            file2 = cacheDir2;
                        }
                    }
                }
                i13 = i10;
                if (strArrSplit.length > i13 || (str3 = strArrSplit[i13]) == null || str3.length() <= 0) {
                    zEquals = false;
                } else {
                    String str6 = strArrSplit[i13];
                    zEquals = str6.equals(name2);
                    name2 = str6;
                }
                file3 = new File(file2, name2);
                file4 = new File(cacheDir2, ".lock");
                if (!canCreateSymbolicLink && str != null && str.length() > 0) {
                    synchronized (Runtime.getRuntime()) {
                        try {
                            try {
                                try {
                                    Path path3 = file3.toPath();
                                    Path pathNormalize = Paths.get(str, new String[0]).normalize();
                                    if (file3.exists() && Files.isSymbolicLink(path3) && Files.readSymbolicLink(path3).equals(pathNormalize)) {
                                        fileLock3 = null;
                                        fileChannel5 = null;
                                    } else if (!pathNormalize.isAbsolute() || pathNormalize.equals(path3) || pathNormalize.toRealPath(new LinkOption[0]).equals(path3)) {
                                        fileLock3 = null;
                                        fileChannel5 = null;
                                    } else {
                                        Logger logger5 = logger;
                                        if (logger5.isDebugEnabled()) {
                                            logger5.debug("Locking " + cacheDir2 + " to create symbolic link");
                                        }
                                        channel2 = new FileOutputStream(file4).getChannel();
                                        try {
                                            fileLockLock2 = channel2.lock();
                                            try {
                                                if (!file3.exists() || !Files.isSymbolicLink(path3) || !Files.readSymbolicLink(path3).equals(pathNormalize)) {
                                                    if (pathNormalize.isAbsolute() && !pathNormalize.equals(path3) && !pathNormalize.toRealPath(new LinkOption[0]).equals(path3)) {
                                                        if (logger5.isDebugEnabled()) {
                                                            logger5.debug("Creating symbolic link " + path3 + " to " + pathNormalize);
                                                        }
                                                        try {
                                                            file3.getParentFile().mkdirs();
                                                            Files.createSymbolicLink(path3, pathNormalize, new FileAttribute[0]);
                                                        } catch (FileAlreadyExistsException unused6) {
                                                            file3.delete();
                                                            Files.createSymbolicLink(path3, pathNormalize, new FileAttribute[0]);
                                                        }
                                                    }
                                                }
                                                fileChannel5 = channel2;
                                                fileLock3 = fileLockLock2;
                                            } catch (IOException | RuntimeException e10) {
                                                e = e10;
                                                fileChannel4 = channel2;
                                                canCreateSymbolicLink = false;
                                                logger4 = logger;
                                                if (logger4.isDebugEnabled()) {
                                                    logger4.debug("Failed to create symbolic link " + file3 + ": " + e);
                                                }
                                                if (fileLockLock2 != null) {
                                                    fileLockLock2.release();
                                                }
                                                if (fileChannel4 != null) {
                                                    fileChannel4.close();
                                                }
                                                return null;
                                            }
                                        } catch (IOException | RuntimeException e11) {
                                            e = e11;
                                            fileLockLock2 = null;
                                            fileChannel4 = channel2;
                                            canCreateSymbolicLink = false;
                                            logger4 = logger;
                                            if (logger4.isDebugEnabled()) {
                                                logger4.debug("Failed to create symbolic link " + file3 + ": " + e);
                                            }
                                            if (fileLockLock2 != null) {
                                                fileLockLock2.release();
                                            }
                                            if (fileChannel4 != null) {
                                                fileChannel4.close();
                                            }
                                            return null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r11 = 0;
                                            r10 = channel2;
                                            if (r11 != 0) {
                                                r11.release();
                                            }
                                            if (r10 != 0) {
                                                r10.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    if (fileLock3 != null) {
                                        fileLock3.release();
                                    }
                                    if (fileChannel5 != null) {
                                        fileChannel5.close();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    r11 = "Locking ";
                                    r10 = str4;
                                    if (r11 != 0) {
                                        r11.release();
                                    }
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    throw th;
                                }
                            } catch (IOException | RuntimeException e12) {
                                e = e12;
                                channel2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                channel2 = null;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                } else {
                    if (!canCreateSymbolicLink && file7.exists() && zEquals) {
                        synchronized (Runtime.getRuntime()) {
                            try {
                                try {
                                    Path path4 = file3.toPath();
                                    Path pathNormalize2 = file7.toPath().normalize();
                                    if (file3.exists() && Files.isSymbolicLink(path4) && Files.readSymbolicLink(path4).equals(pathNormalize2)) {
                                        fileLock2 = null;
                                        fileChannel3 = null;
                                    } else if (!pathNormalize2.isAbsolute() || pathNormalize2.equals(path4) || pathNormalize2.toRealPath(new LinkOption[0]).equals(path4)) {
                                        fileLock2 = null;
                                        fileChannel3 = null;
                                    } else {
                                        Logger logger6 = logger;
                                        if (logger6.isDebugEnabled()) {
                                            logger6.debug("Locking " + cacheDir2 + " to create symbolic link");
                                        }
                                        channel = new FileOutputStream(file4).getChannel();
                                        try {
                                            fileLockLock = channel.lock();
                                            try {
                                                try {
                                                    if (!file3.exists()) {
                                                        if (pathNormalize2.isAbsolute()) {
                                                            fileChannel2 = channel;
                                                        } else {
                                                            fileChannel2 = channel;
                                                        }
                                                    } else {
                                                        try {
                                                            try {
                                                                if (Files.isSymbolicLink(path4) && Files.readSymbolicLink(path4).equals(pathNormalize2)) {
                                                                    fileChannel2 = channel;
                                                                } else if (pathNormalize2.isAbsolute() || pathNormalize2.equals(path4)) {
                                                                    fileChannel2 = channel;
                                                                } else {
                                                                    fileChannel2 = channel;
                                                                    try {
                                                                        try {
                                                                            if (!pathNormalize2.toRealPath(new LinkOption[0]).equals(path4)) {
                                                                                if (logger6.isDebugEnabled()) {
                                                                                    logger6.debug("Creating symbolic link " + path4 + " to " + pathNormalize2);
                                                                                }
                                                                                try {
                                                                                    file3.getParentFile().mkdirs();
                                                                                    Files.createSymbolicLink(path4, pathNormalize2, new FileAttribute[0]);
                                                                                } catch (FileAlreadyExistsException unused7) {
                                                                                    file3.delete();
                                                                                    Files.createSymbolicLink(path4, pathNormalize2, new FileAttribute[0]);
                                                                                }
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            fileChannel = fileChannel2;
                                                                            fileLock = fileLockLock;
                                                                            if (fileLock != null) {
                                                                                fileLock.release();
                                                                            }
                                                                            if (fileChannel != null) {
                                                                                fileChannel.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (IOException | RuntimeException e13) {
                                                                        e = e13;
                                                                        channel = fileChannel2;
                                                                        canCreateSymbolicLink = false;
                                                                        logger3 = logger;
                                                                        if (logger3.isDebugEnabled()) {
                                                                            logger3.debug("Could not create symbolic link " + file3 + ": " + e);
                                                                        }
                                                                        if (fileLockLock != null) {
                                                                            fileLockLock.release();
                                                                        }
                                                                        if (channel != null) {
                                                                            channel.close();
                                                                        }
                                                                        if (file3.exists()) {
                                                                            synchronized (Runtime.getRuntime()) {
                                                                                try {
                                                                                    try {
                                                                                        logger2 = logger;
                                                                                        if (logger2.isDebugEnabled()) {
                                                                                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                                                        }
                                                                                        channel = new FileOutputStream(file4).getChannel();
                                                                                        fileLockLock = channel.lock();
                                                                                        if (file3.exists()) {
                                                                                            if (logger2.isDebugEnabled()) {
                                                                                                StringBuilder sb2 = new StringBuilder(str2);
                                                                                                url4 = url3;
                                                                                                sb2.append(url4);
                                                                                                logger2.debug(sb2.toString());
                                                                                            } else {
                                                                                                url4 = url3;
                                                                                            }
                                                                                            file3.delete();
                                                                                            extractResource(url4, file3, (String) null, (String) null, true);
                                                                                            file3.setLastModified(millis);
                                                                                        } else {
                                                                                            if (logger2.isDebugEnabled()) {
                                                                                                StringBuilder sb3 = new StringBuilder(str2);
                                                                                                url4 = url3;
                                                                                                sb3.append(url4);
                                                                                                logger2.debug(sb3.toString());
                                                                                            } else {
                                                                                                url4 = url3;
                                                                                            }
                                                                                            file3.delete();
                                                                                            extractResource(url4, file3, (String) null, (String) null, true);
                                                                                            file3.setLastModified(millis);
                                                                                        }
                                                                                        if (fileLockLock != null) {
                                                                                            fileLockLock.release();
                                                                                        }
                                                                                        channel.close();
                                                                                    } catch (Throwable th7) {
                                                                                        throw th7;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    if (fileLockLock != null) {
                                                                                        fileLockLock.release();
                                                                                    }
                                                                                    if (channel != null) {
                                                                                        channel.close();
                                                                                    }
                                                                                    throw th8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            synchronized (Runtime.getRuntime()) {
                                                                                logger2 = logger;
                                                                                if (logger2.isDebugEnabled()) {
                                                                                    logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                                                }
                                                                                channel = new FileOutputStream(file4).getChannel();
                                                                                fileLockLock = channel.lock();
                                                                                if (file3.exists()) {
                                                                                    if (logger2.isDebugEnabled()) {
                                                                                        StringBuilder sb4 = new StringBuilder(str2);
                                                                                        url4 = url3;
                                                                                        sb4.append(url4);
                                                                                        logger2.debug(sb4.toString());
                                                                                    } else {
                                                                                        url4 = url3;
                                                                                    }
                                                                                    file3.delete();
                                                                                    extractResource(url4, file3, (String) null, (String) null, true);
                                                                                    file3.setLastModified(millis);
                                                                                } else {
                                                                                    if (logger2.isDebugEnabled()) {
                                                                                        StringBuilder sb5 = new StringBuilder(str2);
                                                                                        url4 = url3;
                                                                                        sb5.append(url4);
                                                                                        logger2.debug(sb5.toString());
                                                                                    } else {
                                                                                        url4 = url3;
                                                                                    }
                                                                                    file3.delete();
                                                                                    extractResource(url4, file3, (String) null, (String) null, true);
                                                                                    file3.setLastModified(millis);
                                                                                }
                                                                                if (fileLockLock != null) {
                                                                                    fileLockLock.release();
                                                                                }
                                                                                channel.close();
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                fileChannel = channel;
                                                                fileLock = fileLockLock;
                                                                if (fileLock != null) {
                                                                    fileLock.release();
                                                                }
                                                                if (fileChannel != null) {
                                                                    fileChannel.close();
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (IOException | RuntimeException e14) {
                                                            e = e14;
                                                            canCreateSymbolicLink = false;
                                                            logger3 = logger;
                                                            if (logger3.isDebugEnabled()) {
                                                                logger3.debug("Could not create symbolic link " + file3 + ": " + e);
                                                            }
                                                            if (fileLockLock != null) {
                                                                fileLockLock.release();
                                                            }
                                                            if (channel != null) {
                                                                channel.close();
                                                            }
                                                            if (file3.exists()) {
                                                                synchronized (Runtime.getRuntime()) {
                                                                    logger2 = logger;
                                                                    if (logger2.isDebugEnabled()) {
                                                                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                                    }
                                                                    channel = new FileOutputStream(file4).getChannel();
                                                                    fileLockLock = channel.lock();
                                                                    if (file3.exists()) {
                                                                        if (logger2.isDebugEnabled()) {
                                                                            StringBuilder sb6 = new StringBuilder(str2);
                                                                            url4 = url3;
                                                                            sb6.append(url4);
                                                                            logger2.debug(sb6.toString());
                                                                        } else {
                                                                            url4 = url3;
                                                                        }
                                                                        file3.delete();
                                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                                        file3.setLastModified(millis);
                                                                    } else {
                                                                        if (logger2.isDebugEnabled()) {
                                                                            StringBuilder sb7 = new StringBuilder(str2);
                                                                            url4 = url3;
                                                                            sb7.append(url4);
                                                                            logger2.debug(sb7.toString());
                                                                        } else {
                                                                            url4 = url3;
                                                                        }
                                                                        file3.delete();
                                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                                        file3.setLastModified(millis);
                                                                    }
                                                                    if (fileLockLock != null) {
                                                                        fileLockLock.release();
                                                                    }
                                                                    channel.close();
                                                                }
                                                            } else {
                                                                synchronized (Runtime.getRuntime()) {
                                                                    logger2 = logger;
                                                                    if (logger2.isDebugEnabled()) {
                                                                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                                    }
                                                                    channel = new FileOutputStream(file4).getChannel();
                                                                    fileLockLock = channel.lock();
                                                                    if (file3.exists()) {
                                                                        if (logger2.isDebugEnabled()) {
                                                                            StringBuilder sb8 = new StringBuilder(str2);
                                                                            url4 = url3;
                                                                            sb8.append(url4);
                                                                            logger2.debug(sb8.toString());
                                                                        } else {
                                                                            url4 = url3;
                                                                        }
                                                                        file3.delete();
                                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                                        file3.setLastModified(millis);
                                                                    } else {
                                                                        if (logger2.isDebugEnabled()) {
                                                                            StringBuilder sb9 = new StringBuilder(str2);
                                                                            url4 = url3;
                                                                            sb9.append(url4);
                                                                            logger2.debug(sb9.toString());
                                                                        } else {
                                                                            url4 = url3;
                                                                        }
                                                                        file3.delete();
                                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                                        file3.setLastModified(millis);
                                                                    }
                                                                    if (fileLockLock != null) {
                                                                        fileLockLock.release();
                                                                    }
                                                                    channel.close();
                                                                }
                                                            }
                                                            return file3;
                                                        }
                                                    }
                                                    fileChannel3 = fileChannel2;
                                                    fileLock2 = fileLockLock;
                                                } catch (IOException | RuntimeException e15) {
                                                    e = e15;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                fileChannel2 = channel;
                                            }
                                        } catch (IOException | RuntimeException e16) {
                                            e = e16;
                                            fileLockLock = null;
                                            canCreateSymbolicLink = false;
                                            logger3 = logger;
                                            if (logger3.isDebugEnabled()) {
                                                logger3.debug("Could not create symbolic link " + file3 + ": " + e);
                                            }
                                            if (fileLockLock != null) {
                                                fileLockLock.release();
                                            }
                                            if (channel != null) {
                                                channel.close();
                                            }
                                            if (file3.exists()) {
                                                synchronized (Runtime.getRuntime()) {
                                                    logger2 = logger;
                                                    if (logger2.isDebugEnabled()) {
                                                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                    }
                                                    channel = new FileOutputStream(file4).getChannel();
                                                    fileLockLock = channel.lock();
                                                    if (file3.exists()) {
                                                        if (logger2.isDebugEnabled()) {
                                                            StringBuilder sb10 = new StringBuilder(str2);
                                                            url4 = url3;
                                                            sb10.append(url4);
                                                            logger2.debug(sb10.toString());
                                                        } else {
                                                            url4 = url3;
                                                        }
                                                        file3.delete();
                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                        file3.setLastModified(millis);
                                                    } else {
                                                        if (logger2.isDebugEnabled()) {
                                                            StringBuilder sb11 = new StringBuilder(str2);
                                                            url4 = url3;
                                                            sb11.append(url4);
                                                            logger2.debug(sb11.toString());
                                                        } else {
                                                            url4 = url3;
                                                        }
                                                        file3.delete();
                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                        file3.setLastModified(millis);
                                                    }
                                                    if (fileLockLock != null) {
                                                        fileLockLock.release();
                                                    }
                                                    channel.close();
                                                }
                                            } else {
                                                synchronized (Runtime.getRuntime()) {
                                                    logger2 = logger;
                                                    if (logger2.isDebugEnabled()) {
                                                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                                                    }
                                                    channel = new FileOutputStream(file4).getChannel();
                                                    fileLockLock = channel.lock();
                                                    if (file3.exists()) {
                                                        if (logger2.isDebugEnabled()) {
                                                            StringBuilder sb12 = new StringBuilder(str2);
                                                            url4 = url3;
                                                            sb12.append(url4);
                                                            logger2.debug(sb12.toString());
                                                        } else {
                                                            url4 = url3;
                                                        }
                                                        file3.delete();
                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                        file3.setLastModified(millis);
                                                    } else {
                                                        if (logger2.isDebugEnabled()) {
                                                            StringBuilder sb13 = new StringBuilder(str2);
                                                            url4 = url3;
                                                            sb13.append(url4);
                                                            logger2.debug(sb13.toString());
                                                        } else {
                                                            url4 = url3;
                                                        }
                                                        file3.delete();
                                                        extractResource(url4, file3, (String) null, (String) null, true);
                                                        file3.setLastModified(millis);
                                                    }
                                                    if (fileLockLock != null) {
                                                        fileLockLock.release();
                                                    }
                                                    channel.close();
                                                }
                                            }
                                            return file3;
                                        } catch (Throwable th11) {
                                            th = th11;
                                            fileChannel = channel;
                                            fileLock = null;
                                            if (fileLock != null) {
                                                fileLock.release();
                                            }
                                            if (fileChannel != null) {
                                                fileChannel.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    if (fileLock2 != null) {
                                        fileLock2.release();
                                    }
                                    if (fileChannel3 != null) {
                                        fileChannel3.close();
                                    }
                                } catch (Throwable th12) {
                                    throw th12;
                                }
                            } catch (IOException | RuntimeException e17) {
                                e = e17;
                                channel = null;
                            } catch (Throwable th13) {
                                th = th13;
                                fileLock = null;
                                fileChannel = null;
                            }
                        }
                    } else {
                        channel = null;
                        fileLockLock = null;
                    }
                    if (file3.exists() || file3.length() != size || file3.lastModified() != millis || (canCreateSymbolicLink && !file2.equals(getCanonicalFile(file3).getParentFile()))) {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists() || file3.length() != size || file3.lastModified() != millis || (canCreateSymbolicLink && !file2.equals(getCanonicalFile(file3).getParentFile()))) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb14 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb14.append(url4);
                                    logger2.debug(sb14.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    }
                }
                return file3;
            }
            millis = lastModified2;
            str2 = "Extracting ";
            i13 = i10;
            if (strArrSplit.length > i13) {
                zEquals = false;
            } else {
                zEquals = false;
            }
            file3 = new File(file2, name2);
            file4 = new File(cacheDir2, ".lock");
            if (!canCreateSymbolicLink) {
                if (!canCreateSymbolicLink) {
                    channel = null;
                    fileLockLock = null;
                    if (file3.exists()) {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb15 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb15.append(url4);
                                    logger2.debug(sb15.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb16 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb16.append(url4);
                                    logger2.debug(sb16.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    } else {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb17 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb17.append(url4);
                                    logger2.debug(sb17.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb18 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb18.append(url4);
                                    logger2.debug(sb18.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    }
                } else {
                    channel = null;
                    fileLockLock = null;
                    if (file3.exists()) {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb19 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb19.append(url4);
                                    logger2.debug(sb19.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb110 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb110.append(url4);
                                    logger2.debug(sb110.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    } else {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb111 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb111.append(url4);
                                    logger2.debug(sb111.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb112 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb112.append(url4);
                                    logger2.debug(sb112.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    }
                }
            } else if (!canCreateSymbolicLink) {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb113 = new StringBuilder(str2);
                                url4 = url3;
                                sb113.append(url4);
                                logger2.debug(sb113.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb114 = new StringBuilder(str2);
                                url4 = url3;
                                sb114.append(url4);
                                logger2.debug(sb114.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb115 = new StringBuilder(str2);
                                url4 = url3;
                                sb115.append(url4);
                                logger2.debug(sb115.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb116 = new StringBuilder(str2);
                                url4 = url3;
                                sb116.append(url4);
                                logger2.debug(sb116.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            } else {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb117 = new StringBuilder(str2);
                                url4 = url3;
                                sb117.append(url4);
                                logger2.debug(sb117.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb118 = new StringBuilder(str2);
                                url4 = url3;
                                sb118.append(url4);
                                logger2.debug(sb118.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb119 = new StringBuilder(str2);
                                url4 = url3;
                                sb119.append(url4);
                                logger2.debug(sb119.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb1110 = new StringBuilder(str2);
                                url4 = url3;
                                sb1110.append(url4);
                                logger2.debug(sb1110.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            }
            return file3;
        }
        i10 = 1;
        i11 = i10;
        uRLConnectionOpenConnection = url2.openConnection();
        i12 = i11;
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            JarURLConnection jarURLConnection2 = (JarURLConnection) uRLConnectionOpenConnection;
            JarFile jarFile2 = jarURLConnection2.getJarFile();
            JarEntry jarEntry2 = jarURLConnection2.getJarEntry();
            file5 = new File(jarFile2.getName());
            file6 = new File(jarEntry2.getName());
            size = jarEntry2.getSize();
            lastModified2 = jarEntry2.getTime();
            if (i12 == 0) {
                name = file5.getName();
                parent = file6.getParent();
                if (parent != null) {
                    name = C2446B.m3847a(C1491f.m2562c(name), File.separator, parent);
                }
                file2 = new File(cacheDir2, name);
            } else {
                file2 = cacheDir2;
            }
            url3 = url2;
        } else {
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                url3 = url2;
                contentLength = uRLConnectionOpenConnection.getContentLength();
                lastModified2 = uRLConnectionOpenConnection.getLastModified();
                if (i12 == 0) {
                    String str7 = url3.getHost() + url3.getPath();
                    size = contentLength;
                    file2 = new File(cacheDir2, str7.substring(0, str7.lastIndexOf(47) + 1));
                } else {
                    size = contentLength;
                    file2 = cacheDir2;
                }
            } else {
                url3 = url2;
                size = 0;
                if (url3.getProtocol().equals("jrt")) {
                    str2 = "Extracting ";
                    if (file7.exists()) {
                        contentLengthLong = file7.length();
                        lastModified = file7.lastModified();
                    } else {
                        if (uRLConnectionOpenConnection != null) {
                            contentLengthLong = uRLConnectionOpenConnection.getContentLengthLong();
                            lastModified = uRLConnectionOpenConnection.getLastModified();
                        } else {
                            millis = 0;
                        }
                        if (i12 == 0) {
                            file2 = new File(cacheDir2, file7.getParentFile().getName());
                        } else {
                            file2 = cacheDir2;
                        }
                    }
                    long j11 = lastModified;
                    size = contentLengthLong;
                    millis = j11;
                    if (i12 == 0) {
                        file2 = new File(cacheDir2, file7.getParentFile().getName());
                    } else {
                        file2 = cacheDir2;
                    }
                } else {
                    path = url3.getPath();
                    str2 = "Extracting ";
                    path2 = Paths.get(new URI("jrt", path, null));
                    size2 = Files.size(path2);
                    size = size2;
                    millis = Files.getLastModifiedTime(path2, new LinkOption[0]).toMillis();
                    if (i12 == 0) {
                        file2 = new File(cacheDir2, file7.getParentFile().getName());
                    } else {
                        file2 = cacheDir2;
                    }
                }
            }
            i13 = i10;
            if (strArrSplit.length > i13) {
                zEquals = false;
            } else {
                zEquals = false;
            }
            file3 = new File(file2, name2);
            file4 = new File(cacheDir2, ".lock");
            if (!canCreateSymbolicLink) {
                if (!canCreateSymbolicLink) {
                    channel = null;
                    fileLockLock = null;
                    if (file3.exists()) {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1111 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1111.append(url4);
                                    logger2.debug(sb1111.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1112 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1112.append(url4);
                                    logger2.debug(sb1112.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    } else {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1113 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1113.append(url4);
                                    logger2.debug(sb1113.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1114 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1114.append(url4);
                                    logger2.debug(sb1114.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    }
                } else {
                    channel = null;
                    fileLockLock = null;
                    if (file3.exists()) {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1115 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1115.append(url4);
                                    logger2.debug(sb1115.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1116 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1116.append(url4);
                                    logger2.debug(sb1116.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    } else {
                        synchronized (Runtime.getRuntime()) {
                            logger2 = logger;
                            if (logger2.isDebugEnabled()) {
                                logger2.debug("Locking " + cacheDir2 + " before extracting");
                            }
                            channel = new FileOutputStream(file4).getChannel();
                            fileLockLock = channel.lock();
                            if (file3.exists()) {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1117 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1117.append(url4);
                                    logger2.debug(sb1117.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            } else {
                                if (logger2.isDebugEnabled()) {
                                    StringBuilder sb1118 = new StringBuilder(str2);
                                    url4 = url3;
                                    sb1118.append(url4);
                                    logger2.debug(sb1118.toString());
                                } else {
                                    url4 = url3;
                                }
                                file3.delete();
                                extractResource(url4, file3, (String) null, (String) null, true);
                                file3.setLastModified(millis);
                            }
                            if (fileLockLock != null) {
                                fileLockLock.release();
                            }
                            channel.close();
                        }
                    }
                }
            } else if (!canCreateSymbolicLink) {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb1119 = new StringBuilder(str2);
                                url4 = url3;
                                sb1119.append(url4);
                                logger2.debug(sb1119.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11110 = new StringBuilder(str2);
                                url4 = url3;
                                sb11110.append(url4);
                                logger2.debug(sb11110.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11111 = new StringBuilder(str2);
                                url4 = url3;
                                sb11111.append(url4);
                                logger2.debug(sb11111.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11112 = new StringBuilder(str2);
                                url4 = url3;
                                sb11112.append(url4);
                                logger2.debug(sb11112.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            } else {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11113 = new StringBuilder(str2);
                                url4 = url3;
                                sb11113.append(url4);
                                logger2.debug(sb11113.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11114 = new StringBuilder(str2);
                                url4 = url3;
                                sb11114.append(url4);
                                logger2.debug(sb11114.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11115 = new StringBuilder(str2);
                                url4 = url3;
                                sb11115.append(url4);
                                logger2.debug(sb11115.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11116 = new StringBuilder(str2);
                                url4 = url3;
                                sb11116.append(url4);
                                logger2.debug(sb11116.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            }
            return file3;
        }
        millis = lastModified2;
        str2 = "Extracting ";
        i13 = i10;
        if (strArrSplit.length > i13) {
            zEquals = false;
        } else {
            zEquals = false;
        }
        file3 = new File(file2, name2);
        file4 = new File(cacheDir2, ".lock");
        if (!canCreateSymbolicLink) {
            if (!canCreateSymbolicLink) {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11117 = new StringBuilder(str2);
                                url4 = url3;
                                sb11117.append(url4);
                                logger2.debug(sb11117.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11118 = new StringBuilder(str2);
                                url4 = url3;
                                sb11118.append(url4);
                                logger2.debug(sb11118.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb11119 = new StringBuilder(str2);
                                url4 = url3;
                                sb11119.append(url4);
                                logger2.debug(sb11119.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb111110 = new StringBuilder(str2);
                                url4 = url3;
                                sb111110.append(url4);
                                logger2.debug(sb111110.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            } else {
                channel = null;
                fileLockLock = null;
                if (file3.exists()) {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb111111 = new StringBuilder(str2);
                                url4 = url3;
                                sb111111.append(url4);
                                logger2.debug(sb111111.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb111112 = new StringBuilder(str2);
                                url4 = url3;
                                sb111112.append(url4);
                                logger2.debug(sb111112.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                } else {
                    synchronized (Runtime.getRuntime()) {
                        logger2 = logger;
                        if (logger2.isDebugEnabled()) {
                            logger2.debug("Locking " + cacheDir2 + " before extracting");
                        }
                        channel = new FileOutputStream(file4).getChannel();
                        fileLockLock = channel.lock();
                        if (file3.exists()) {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb111113 = new StringBuilder(str2);
                                url4 = url3;
                                sb111113.append(url4);
                                logger2.debug(sb111113.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        } else {
                            if (logger2.isDebugEnabled()) {
                                StringBuilder sb111114 = new StringBuilder(str2);
                                url4 = url3;
                                sb111114.append(url4);
                                logger2.debug(sb111114.toString());
                            } else {
                                url4 = url3;
                            }
                            file3.delete();
                            extractResource(url4, file3, (String) null, (String) null, true);
                            file3.setLastModified(millis);
                        }
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        channel.close();
                    }
                }
            }
        } else if (!canCreateSymbolicLink) {
            channel = null;
            fileLockLock = null;
            if (file3.exists()) {
                synchronized (Runtime.getRuntime()) {
                    logger2 = logger;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                    }
                    channel = new FileOutputStream(file4).getChannel();
                    fileLockLock = channel.lock();
                    if (file3.exists()) {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb111115 = new StringBuilder(str2);
                            url4 = url3;
                            sb111115.append(url4);
                            logger2.debug(sb111115.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    } else {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb111116 = new StringBuilder(str2);
                            url4 = url3;
                            sb111116.append(url4);
                            logger2.debug(sb111116.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    }
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    channel.close();
                }
            } else {
                synchronized (Runtime.getRuntime()) {
                    logger2 = logger;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                    }
                    channel = new FileOutputStream(file4).getChannel();
                    fileLockLock = channel.lock();
                    if (file3.exists()) {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb111117 = new StringBuilder(str2);
                            url4 = url3;
                            sb111117.append(url4);
                            logger2.debug(sb111117.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    } else {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb111118 = new StringBuilder(str2);
                            url4 = url3;
                            sb111118.append(url4);
                            logger2.debug(sb111118.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    }
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    channel.close();
                }
            }
        } else {
            channel = null;
            fileLockLock = null;
            if (file3.exists()) {
                synchronized (Runtime.getRuntime()) {
                    logger2 = logger;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                    }
                    channel = new FileOutputStream(file4).getChannel();
                    fileLockLock = channel.lock();
                    if (file3.exists()) {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb111119 = new StringBuilder(str2);
                            url4 = url3;
                            sb111119.append(url4);
                            logger2.debug(sb111119.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    } else {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb1111110 = new StringBuilder(str2);
                            url4 = url3;
                            sb1111110.append(url4);
                            logger2.debug(sb1111110.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    }
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    channel.close();
                }
            } else {
                synchronized (Runtime.getRuntime()) {
                    logger2 = logger;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("Locking " + cacheDir2 + " before extracting");
                    }
                    channel = new FileOutputStream(file4).getChannel();
                    fileLockLock = channel.lock();
                    if (file3.exists()) {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb1111111 = new StringBuilder(str2);
                            url4 = url3;
                            sb1111111.append(url4);
                            logger2.debug(sb1111111.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    } else {
                        if (logger2.isDebugEnabled()) {
                            StringBuilder sb1111112 = new StringBuilder(str2);
                            url4 = url3;
                            sb1111112.append(url4);
                            logger2.debug(sb1111112.toString());
                        } else {
                            url4 = url3;
                        }
                        file3.delete();
                        extractResource(url4, file3, (String) null, (String) null, true);
                        file3.setLastModified(millis);
                    }
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    channel.close();
                }
            }
        }
        return file3;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x017f  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r5 != null) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File extractResource(URL url, File file, String str, String str2, boolean z10) throws Throwable {
        File fileCreateTempFile;
        File file2;
        File parentFile = file;
        File file3 = null;
        ?? r10 = 0;
        URLConnection uRLConnectionOpenConnection = url != null ? url.openConnection() : null;
        boolean z11 = uRLConnectionOpenConnection instanceof JarURLConnection;
        boolean zExists = false;
        ?? r11 = z11;
        if (z11) {
            JarURLConnection jarURLConnection = (JarURLConnection) uRLConnectionOpenConnection;
            JarFile jarFile = jarURLConnection.getJarFile();
            JarEntry jarEntry = jarURLConnection.getJarEntry();
            jarFile.getName();
            String name = jarEntry.getName();
            if (!name.endsWith("/")) {
                name = name.concat("/");
            }
            if (!jarEntry.isDirectory()) {
                JarEntry jarEntry2 = jarFile.getJarEntry(name);
                r11 = jarEntry2;
            }
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                String name2 = jarEntryNextElement.getName();
                long size = jarEntryNextElement.getSize();
                long time = jarEntryNextElement.getTime();
                if (name2.startsWith(name)) {
                    File file4 = new File(parentFile, name2.substring(name.length()));
                    if (jarEntryNextElement.isDirectory()) {
                        file4.mkdirs();
                    } else if (!z10 || !file4.exists() || file4.length() != size || file4.lastModified() != time || (canCreateSymbolicLink && !file4.equals(getCanonicalFile(file4)))) {
                        file4.delete();
                        String string = url.toString();
                        file4 = extractResource(new URL(string.substring(0, string.lastIndexOf("!/") + 2) + name2), file4, str, str2);
                    }
                    file4.setLastModified(time);
                }
            }
            return parentFile;
        }
        InputStream inputStream = uRLConnectionOpenConnection != null ? uRLConnectionOpenConnection.getInputStream() : null;
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                try {
                    if (str == null && str2 == null) {
                        if (parentFile == null) {
                            parentFile = new File(System.getProperty("java.io.tmpdir"));
                        }
                        if (parentFile.isDirectory()) {
                            try {
                                file2 = new File(parentFile, new File(new URI(url.toString().split("#")[0])).getName());
                            } catch (IllegalArgumentException | URISyntaxException unused) {
                                file2 = new File(parentFile, new File(url.getPath()).getName());
                            }
                        } else {
                            file2 = parentFile;
                            parentFile = parentFile.getParentFile();
                        }
                        if (parentFile != null) {
                            try {
                                parentFile.mkdirs();
                            } catch (IOException e10) {
                                e = e10;
                                file3 = file2;
                                if (file3 != null && !zExists) {
                                    file3.delete();
                                }
                                throw e;
                            }
                        }
                        fileCreateTempFile = file2;
                        zExists = file2.exists();
                    } else {
                        fileCreateTempFile = File.createTempFile(str, str2, parentFile);
                        zExists = false;
                    }
                    try {
                        fileCreateTempFile.delete();
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            byte[] bArr = new byte[C16311C.DEFAULT_BUFFER_SEGMENT_SIZE];
                            while (true) {
                                int i10 = inputStream.read(bArr);
                                if (i10 != -1) {
                                    fileOutputStream.write(bArr, 0, i10);
                                } else {
                                    inputStream.close();
                                    fileOutputStream.close();
                                    return fileCreateTempFile;
                                }
                            }
                        } catch (IOException e11) {
                            e = e11;
                            file3 = fileCreateTempFile;
                            if (file3 != null) {
                                file3.delete();
                            }
                            throw e;
                        }
                    } catch (IOException e12) {
                        e = e12;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r10 = r11;
                    inputStream.close();
                    if (r10 != 0) {
                        r10.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream.close();
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (IOException e13) {
            e = e13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0116  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0110 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static java.util.Properties loadProperties(String str, String str2) {
        Logger logger2;
        String str3;
        Logger logger3;
        StringBuilder sb2;
        if (str2 == null) {
            str2 = "generic";
        }
        java.util.Properties properties = new java.util.Properties();
        properties.put("platform", str);
        properties.put("platform.path.separator", File.pathSeparator);
        String strMapLibraryName = System.mapLibraryName("/");
        int iIndexOf = strMapLibraryName.indexOf(47);
        properties.put("platform.library.prefix", strMapLibraryName.substring(0, iIndexOf));
        properties.put("platform.library.suffix", strMapLibraryName.substring(iIndexOf + 1));
        InputStream resourceAsStream = Loader.class.getResourceAsStream("properties/" + str + ".properties");
        try {
            try {
                try {
                    properties.load(new InputStreamReader(resourceAsStream));
                } catch (Exception unused) {
                    InputStream resourceAsStream2 = Loader.class.getResourceAsStream("properties/" + str2 + ".properties");
                    try {
                        try {
                            properties.load(new InputStreamReader(resourceAsStream2));
                        } catch (Exception unused2) {
                            if (resourceAsStream2 != null) {
                                try {
                                    resourceAsStream2.close();
                                } catch (IOException e10) {
                                    logger2 = logger;
                                    str3 = "Unable to close resource : " + e10.getMessage();
                                    logger2.error(str3);
                                    if (resourceAsStream != null) {
                                        try {
                                            resourceAsStream.close();
                                        } catch (IOException e11) {
                                            e = e11;
                                            logger3 = logger;
                                            sb2 = new StringBuilder("Unable to close resource : ");
                                            sb2.append(e.getMessage());
                                            logger3.error(sb2.toString());
                                        }
                                    }
                                    for (Map.Entry entry : System.getProperties().entrySet()) {
                                        if (!(entry.getKey() instanceof String)) {
                                        }
                                    }
                                    return properties;
                                }
                            }
                            if (resourceAsStream != null) {
                                resourceAsStream.close();
                            }
                            while (r6.hasNext()) {
                                if (!(entry.getKey() instanceof String)) {
                                }
                            }
                            return properties;
                        } catch (Throwable th2) {
                            if (resourceAsStream2 != null) {
                                try {
                                    resourceAsStream2.close();
                                } catch (IOException e12) {
                                    logger.error("Unable to close resource : " + e12.getMessage());
                                }
                            }
                            throw th2;
                        }
                    } catch (NoSuchMethodError unused3) {
                        properties.load(resourceAsStream2);
                    }
                    if (resourceAsStream2 != null) {
                        try {
                            resourceAsStream2.close();
                        } catch (IOException e13) {
                            logger2 = logger;
                            str3 = "Unable to close resource : " + e13.getMessage();
                            logger2.error(str3);
                            if (resourceAsStream != null) {
                                resourceAsStream.close();
                            }
                            while (r6.hasNext()) {
                                if (!(entry.getKey() instanceof String)) {
                                }
                            }
                            return properties;
                        }
                    }
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                    }
                }
            } catch (NoSuchMethodError unused4) {
                properties.load(resourceAsStream);
            }
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (IOException e14) {
                    e = e14;
                    logger3 = logger;
                    sb2 = new StringBuilder("Unable to close resource : ");
                    sb2.append(e.getMessage());
                    logger3.error(sb2.toString());
                }
            }
            while (r6.hasNext()) {
                if (!(entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                    String str4 = (String) entry.getKey();
                    String str5 = (String) entry.getValue();
                    if (str4 != null && str5 != null && str4.startsWith("org.bytedeco.javacpp.platform.")) {
                        properties.put(str4.substring(str4.indexOf("platform.")), str5);
                    }
                }
            }
            return properties;
        } catch (Throwable th3) {
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (IOException e15) {
                    logger.error("Unable to close resource : " + e15.getMessage());
                }
            }
            throw th3;
        }
    }

    public static synchronized void putMemberOffset(Class<? extends Pointer> cls, String str, int i10) {
        try {
            HashMap<String, Integer> map = memberOffsets.get(cls);
            if (map == null) {
                WeakHashMap<Class<? extends Pointer>, HashMap<String, Integer>> weakHashMap = memberOffsets;
                HashMap<String, Integer> map2 = new HashMap<>();
                weakHashMap.put(cls, map2);
                map = map2;
            }
            map.put(str, Integer.valueOf(i10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static String load() {
        return load(getCallerClass(2), loadProperties(), pathsFirst);
    }

    public static String load(boolean z10) {
        return load(getCallerClass(2), loadProperties(), z10);
    }

    public static String load(Class cls) {
        return load(cls, loadProperties(), pathsFirst);
    }

    public static String load(Class cls, String str) {
        return load(cls, loadProperties(), pathsFirst, str);
    }

    public static String load(Class cls, java.util.Properties properties, boolean z10) {
        return load(cls, properties, z10, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String load(Class cls, java.util.Properties properties, boolean z10, String str) {
        String string;
        URL[] urlArrFindLibrary;
        Iterator<String> it;
        String string2;
        ArrayList arrayList;
        int i10;
        URL[] urlArr;
        URL[] urlArrFindLibrary2;
        if (!isLoadLibraries() || cls == null) {
            return null;
        }
        int i11 = 0;
        int i12 = 1;
        if (checkPlatform(cls, properties, properties.getProperty("platform.extension") == null)) {
            Class enclosingClass = getEnclosingClass(cls);
            ClassProperties classPropertiesLoadProperties = loadProperties(enclosingClass, properties, true);
            List<String> list = classPropertiesLoadProperties.get("global");
            if (list.isEmpty()) {
                if (classPropertiesLoadProperties.getInheritedClasses() != null) {
                    Iterator<Class> it2 = classPropertiesLoadProperties.getInheritedClasses().iterator();
                    while (it2.hasNext()) {
                        list.add(it2.next().getName());
                    }
                }
                list.add(enclosingClass.getName());
            }
            if (!list.contains(cls.getName())) {
                list.add(cls.getName());
            }
            for (String str2 : list) {
                try {
                    Logger logger2 = logger;
                    if (logger2.isDebugEnabled()) {
                        logger2.debug("Loading class " + str2);
                    }
                    Class.forName(str2, true, enclosingClass.getClassLoader());
                } catch (ClassNotFoundException e10) {
                    Logger logger3 = logger;
                    if (logger3.isDebugEnabled()) {
                        logger3.debug("Failed to load class " + str2 + ": " + e10);
                    }
                    NoClassDefFoundError noClassDefFoundError = new NoClassDefFoundError(e10.toString());
                    noClassDefFoundError.initCause(e10);
                    throw noClassDefFoundError;
                }
            }
            try {
                string = (cacheLibraries && findLibraries) ? getCacheDir().toString() : null;
            } catch (IOException unused) {
                string = null;
            }
            ArrayList<String> arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            arrayList2.addAll(classPropertiesLoadProperties.get("platform.preload"));
            arrayList2.addAll(classPropertiesLoadProperties.get("platform.link"));
            UnsatisfiedLinkError unsatisfiedLinkError = null;
            for (String strSubstring : arrayList2) {
                int i13 = i12;
                try {
                    if (strSubstring.endsWith("!")) {
                        try {
                            strSubstring = strSubstring.substring(i11, strSubstring.length() - 1);
                            i10 = i13;
                        } catch (UnsatisfiedLinkError e11) {
                            unsatisfiedLinkError = e11;
                        }
                    } else {
                        i10 = i11;
                    }
                    URL[] urlArr2 = foundLibraries.get(strSubstring);
                    if (urlArr2 == null && findLibraries) {
                        urlArr = urlArr2;
                        Map<String, URL[]> map = foundLibraries;
                        urlArrFindLibrary2 = findLibrary(enclosingClass, classPropertiesLoadProperties, strSubstring, z10);
                        map.put(strSubstring, urlArrFindLibrary2);
                    } else {
                        urlArr = urlArr2;
                        urlArrFindLibrary2 = urlArr;
                    }
                    String strLoadLibrary = (urlArr == null || urlArrFindLibrary2.length > 0) ? loadLibrary(enclosingClass, urlArrFindLibrary2, strSubstring, (String[]) arrayList3.toArray(new String[arrayList3.size()])) : null;
                    if (strLoadLibrary != null && new File(strLoadLibrary).exists()) {
                        arrayList3.add(strLoadLibrary);
                        if (i10 != 0) {
                            arrayList4.add(strLoadLibrary);
                        }
                    }
                    if (string == null || strLoadLibrary == null || !strLoadLibrary.startsWith(string)) {
                        arrayList = arrayList2;
                    } else {
                        arrayList = arrayList2;
                        try {
                            createLibraryLink(strLoadLibrary, classPropertiesLoadProperties, strSubstring, new String[0]);
                        } catch (UnsatisfiedLinkError e12) {
                            e = e12;
                            unsatisfiedLinkError = e;
                        }
                    }
                } catch (UnsatisfiedLinkError e13) {
                    e = e13;
                    arrayList = arrayList2;
                }
                arrayList2 = arrayList;
                i12 = i13;
                i11 = 0;
            }
            int i14 = i12;
            ArrayList arrayList5 = arrayList2;
            List<String> list2 = classPropertiesLoadProperties.get("platform.executable");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (list2.size() == 0 && str != null) {
                throw new IllegalArgumentException("executable specified for class which does not have any executables");
            }
            if (list2.size() > 0) {
                String property = classPropertiesLoadProperties.getProperty("platform");
                String[] strArr = (String[]) classPropertiesLoadProperties.get("platform.extension").toArray(new String[0]);
                String str3 = "";
                String property2 = classPropertiesLoadProperties.getProperty("platform.executable.prefix", "");
                String property3 = classPropertiesLoadProperties.getProperty("platform.executable.suffix", "");
                String strM3847a = C2446B.m3847a(C1491f.m2562c(property2), list2.get(0), property3);
                String property4 = classPropertiesLoadProperties.getProperty("platform.library.path", "");
                try {
                    if (property4.length() > 0) {
                        Iterator it3 = arrayList5.iterator();
                        while (it3.hasNext()) {
                            String str4 = str3;
                            URL[] urlArrFindLibrary3 = findLibrary(enclosingClass, classPropertiesLoadProperties, (String) it3.next(), i14);
                            int length = urlArrFindLibrary3.length;
                            List<String> list3 = list2;
                            int i15 = 0;
                            while (i15 < length) {
                                int i16 = i15;
                                File fileCacheResource = cacheResource(urlArrFindLibrary3[i15]);
                                if (fileCacheResource != null) {
                                    fileCacheResource.setExecutable(true);
                                    break;
                                }
                                i15 = i16 + 1;
                            }
                            str3 = str4;
                            list2 = list3;
                            i14 = 1;
                        }
                    }
                    String str5 = str3;
                    Iterator<String> it4 = list2.iterator();
                    while (it4.hasNext()) {
                        String next = it4.next();
                        String[] strArrSplit = next.split("#");
                        strM3847a = property2 + strArrSplit[0] + property3;
                        String str6 = strArrSplit.length > 1 ? property2 + strArrSplit[1] + property3 : null;
                        int length2 = strArr.length - 1;
                        while (true) {
                            if (length2 < -1) {
                                it = it4;
                                property = property;
                                break;
                            }
                            String str7 = length2 >= 0 ? strArr[length2] : str5;
                            it = it4;
                            if (property4.length() > 0) {
                                string2 = "/" + property4;
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(property);
                                sb2.append(str7 == null ? str5 : str7);
                                string2 = sb2.toString();
                            }
                            URL urlFindResource = findResource(enclosingClass, string2 + "/" + strM3847a);
                            if (urlFindResource != null) {
                                if (str6 != null) {
                                    URL url = new URL(urlFindResource + "#" + str6);
                                    if (!url.toString().contains("#")) {
                                        Field declaredField = URL.class.getDeclaredField("ref");
                                        declaredField.setAccessible(true);
                                        declaredField.set(url, str6);
                                    }
                                    urlFindResource = url;
                                }
                                File fileCacheResource2 = cacheResource(urlFindResource);
                                if (fileCacheResource2 != null) {
                                    fileCacheResource2.setExecutable(true);
                                    linkedHashMap.put(next, fileCacheResource2.getAbsolutePath());
                                    break;
                                }
                            }
                            length2--;
                            it4 = it;
                            property = property;
                        }
                        it4 = it;
                        property = property;
                    }
                } catch (IOException | IllegalAccessException | NoSuchFieldException e14) {
                    logger.error("Could not extract executable " + strM3847a + ": " + e14);
                }
                if (str != null) {
                    return (String) linkedHashMap.get(str);
                }
                if (linkedHashMap.size() > 0) {
                    return (String) linkedHashMap.values().iterator().next();
                }
                return null;
            }
            int i17 = -1;
            while (true) {
                try {
                    String property5 = classPropertiesLoadProperties.getProperty("platform.library");
                    if (i17 >= 0) {
                        property5 = property5 + "#" + property5 + i17;
                    }
                    URL[] urlArr3 = foundLibraries.get(property5);
                    if (urlArr3 == null && findLibraries) {
                        Map<String, URL[]> map2 = foundLibraries;
                        urlArrFindLibrary = findLibrary(enclosingClass, classPropertiesLoadProperties, property5, z10);
                        map2.put(property5, urlArrFindLibrary);
                    } else {
                        urlArrFindLibrary = urlArr3;
                    }
                    String strLoadLibrary2 = (urlArr3 == null || urlArrFindLibrary.length > 0) ? loadLibrary(enclosingClass, urlArrFindLibrary, property5, (String[]) arrayList3.toArray(new String[arrayList3.size()])) : null;
                    if (string != null && strLoadLibrary2 != null && strLoadLibrary2.startsWith(string)) {
                        createLibraryLink(strLoadLibrary2, classPropertiesLoadProperties, property5, new String[0]);
                    }
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        loadGlobal((String) it5.next());
                    }
                    return strLoadLibrary2;
                } catch (UnsatisfiedLinkError e15) {
                    Throwable cause = e15;
                    while (true) {
                        if (cause != null) {
                            if (!(cause instanceof UnsatisfiedLinkError) || !cause.getMessage().contains("already loaded in another classloader")) {
                                cause = cause.getCause() != cause ? cause.getCause() : null;
                            }
                        } else {
                            if (unsatisfiedLinkError != null && e15.getCause() == null) {
                                e15.initCause(unsatisfiedLinkError);
                            }
                            if (checkPlatform(enclosingClass, properties, false)) {
                                throw e15;
                            }
                            return null;
                        }
                    }
                    i17++;
                }
            }
        } else {
            throw new UnsatisfiedLinkError("Platform \"" + properties.getProperty("platform") + "\" not supported by " + cls);
        }
    }

    public static boolean checkPlatform(Platform platform, java.util.Properties properties) {
        return checkPlatform(platform, properties, false, new String[0]);
    }

    public static boolean checkPlatform(Platform platform, java.util.Properties properties, boolean z10, String... strArr) {
        if (platform == null) {
            return true;
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        String property = properties.getProperty("platform");
        String property2 = properties.getProperty("platform.extension");
        if (platform.value().length > 0) {
            strArr = platform.value();
        }
        String[][] strArr2 = {strArr, platform.not(), platform.pattern()};
        boolean[] zArr = new boolean[3];
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        for (int i10 = 0; i10 < 3; i10++) {
            for (String str : strArr2[i10]) {
                if ((i10 < 2 && property.startsWith(str)) || (str.length() > 0 && property.matches(str))) {
                    zArr[i10] = true;
                    break;
                }
            }
        }
        if ((strArr2[0].length != 0 && !zArr[0]) || ((strArr2[1].length != 0 && zArr[1]) || (strArr2[2].length != 0 && !zArr[2]))) {
            return false;
        }
        boolean z11 = platform.extension().length == 0 || z10;
        for (String str2 : platform.extension()) {
            if (property2 != null && property2.length() > 0 && property2.endsWith(str2)) {
                return true;
            }
        }
        return z11;
    }

    public static ClassProperties loadProperties(Class[] clsArr, java.util.Properties properties, boolean z10) {
        ClassProperties classProperties = new ClassProperties(properties);
        if (clsArr != null) {
            for (Class cls : clsArr) {
                classProperties.load(cls, z10);
            }
        }
        return classProperties;
    }

    public static ClassProperties loadProperties(Class cls, java.util.Properties properties, boolean z10) {
        ClassProperties classProperties = new ClassProperties(properties);
        if (cls != null) {
            classProperties.load(cls, z10);
        }
        return classProperties;
    }
}
