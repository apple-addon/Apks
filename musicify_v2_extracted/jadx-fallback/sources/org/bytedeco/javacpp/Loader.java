package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.bytedeco.javacpp.annotation.Properties(inherit = {org.bytedeco.javacpp.presets.javacpp.class})
public class Loader {
    private static final java.lang.String PLATFORM = null;
    private static final boolean WINDOWS = false;
    static java.io.File cacheDir;
    static boolean cacheLibraries;
    static boolean canCreateSymbolicLink;
    private static final java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> classStack = null;
    static boolean findLibraries;
    static java.util.Map<java.lang.String, java.net.URL[]> foundLibraries;
    static java.util.Map<java.lang.String, java.lang.String> loadedLibraries;
    private static final org.bytedeco.javacpp.tools.Logger logger = null;
    static java.util.WeakHashMap<java.lang.Class<? extends org.bytedeco.javacpp.Pointer>, java.util.HashMap<java.lang.String, java.lang.Integer>> memberOffsets;
    static boolean pathsFirst;
    private static java.util.Properties platformProperties;
    static java.io.File tempDir;




    /* JADX INFO: compiled from: MusicApp */
    public static class Detector {
        public Detector() {
                r0 = this;
                r0.<init>()
                return
        }

        public static java.lang.String getPlatform() {
                java.lang.String r0 = "java.vm.name"
                java.lang.String r1 = ""
                java.lang.String r0 = java.lang.System.getProperty(r0, r1)
                java.lang.String r0 = r0.toLowerCase()
                java.lang.String r2 = "os.name"
                java.lang.String r2 = java.lang.System.getProperty(r2, r1)
                java.lang.String r2 = r2.toLowerCase()
                java.lang.String r3 = "os.arch"
                java.lang.String r3 = java.lang.System.getProperty(r3, r1)
                java.lang.String r3 = r3.toLowerCase()
                java.lang.String r4 = "sun.arch.abi"
                java.lang.String r4 = java.lang.System.getProperty(r4, r1)
                java.lang.String r4 = r4.toLowerCase()
                java.lang.String r5 = "sun.boot.library.path"
                java.lang.String r1 = java.lang.System.getProperty(r5, r1)
                java.lang.String r1 = r1.toLowerCase()
                java.lang.String r5 = "dalvik"
                boolean r5 = r0.startsWith(r5)
                java.lang.String r6 = "arm"
                if (r5 == 0) goto L49
                java.lang.String r5 = "linux"
                boolean r5 = r2.startsWith(r5)
                if (r5 == 0) goto L49
                java.lang.String r2 = "android"
                goto L7c
            L49:
                java.lang.String r5 = "robovm"
                boolean r0 = r0.startsWith(r5)
                java.lang.String r5 = "darwin"
                if (r0 == 0) goto L5d
                boolean r0 = r2.startsWith(r5)
                if (r0 == 0) goto L5d
                java.lang.String r2 = "ios"
                r3 = r6
                goto L7c
            L5d:
                java.lang.String r0 = "mac os x"
                boolean r0 = r2.startsWith(r0)
                if (r0 != 0) goto L7a
                boolean r0 = r2.startsWith(r5)
                if (r0 == 0) goto L6c
                goto L7a
            L6c:
                r0 = 32
                int r0 = r2.indexOf(r0)
                if (r0 <= 0) goto L7c
                r5 = 0
                java.lang.String r2 = r2.substring(r5, r0)
                goto L7c
            L7a:
                java.lang.String r2 = "macosx"
            L7c:
                java.lang.String r0 = "i386"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Lf6
                java.lang.String r0 = "i486"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Lf6
                java.lang.String r0 = "i586"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Lf6
                java.lang.String r0 = "i686"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto L9d
                goto Lf6
            L9d:
                java.lang.String r0 = "amd64"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Lf3
                java.lang.String r0 = "x86-64"
                boolean r0 = r3.equals(r0)
                if (r0 != 0) goto Lf3
                java.lang.String r0 = "x64"
                boolean r0 = r3.equals(r0)
                if (r0 == 0) goto Lb6
                goto Lf3
            Lb6:
                java.lang.String r0 = "aarch64"
                boolean r0 = r3.startsWith(r0)
                java.lang.String r5 = "arm64"
                if (r0 != 0) goto Lf1
                java.lang.String r0 = "armv8"
                boolean r0 = r3.startsWith(r0)
                if (r0 != 0) goto Lf1
                boolean r0 = r3.startsWith(r5)
                if (r0 == 0) goto Lcf
                goto Lf1
            Lcf:
                boolean r0 = r3.startsWith(r6)
                if (r0 == 0) goto Le8
                java.lang.String r0 = "gnueabihf"
                boolean r0 = r4.equals(r0)
                if (r0 != 0) goto Le5
                java.lang.String r0 = "jdk-armhf"
                boolean r0 = r1.contains(r0)
                if (r0 == 0) goto Le8
            Le5:
                java.lang.String r6 = "armhf"
                goto Lf8
            Le8:
                boolean r0 = r3.startsWith(r6)
                if (r0 == 0) goto Lef
                goto Lf8
            Lef:
                r6 = r3
                goto Lf8
            Lf1:
                r6 = r5
                goto Lf8
            Lf3:
                java.lang.String r6 = "x86_64"
                goto Lf8
            Lf6:
                java.lang.String r6 = "x86"
            Lf8:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r2)
                java.lang.String r1 = "-"
                r0.append(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "org.bytedeco.javacpp.platform"
                java.lang.String r0 = java.lang.System.getProperty(r1, r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Helper {
        static {
                org.bytedeco.javacpp.Loader.load()     // Catch: java.lang.Throwable -> L4
                return
            L4:
                r0 = move-exception
                org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.access$000()
                boolean r1 = r1.isDebugEnabled()
                if (r1 == 0) goto L24
                org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.access$000()
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r3 = "Could not load Loader.Helper: "
                r2.<init>(r3)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                r1.debug(r0)
            L24:
                return
        }

        public Helper() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_accessGlobalRef"})
        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        public static native java.lang.Object accessGlobalRef(@org.bytedeco.javacpp.annotation.Cast({"jobject"}) org.bytedeco.javacpp.Pointer r0);

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_addressof"})
        public static native org.bytedeco.javacpp.Pointer addressof(java.lang.String r0);

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_deleteGlobalRef"})
        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        public static native void deleteGlobalRef(@org.bytedeco.javacpp.annotation.Cast({"jobject"}) org.bytedeco.javacpp.Pointer r0);

        @org.bytedeco.javacpp.annotation.Cast({"JavaVM*"})
        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_getJavaVM"})
        public static native org.bytedeco.javacpp.Pointer getJavaVM();

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_loadGlobal"})
        @org.bytedeco.javacpp.annotation.Raw(withEnv = true)
        public static native void loadGlobal(java.lang.String r0);

        @org.bytedeco.javacpp.annotation.Cast({"jobject"})
        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_newGlobalRef"})
        public static native org.bytedeco.javacpp.Pointer newGlobalRef(@org.bytedeco.javacpp.annotation.Raw(withEnv = true) java.lang.Object r0);

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_totalChips"})
        public static native int totalChips();

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_totalCores"})
        public static native int totalCores();

        @org.bytedeco.javacpp.annotation.Name({"JavaCPP_totalProcessors"})
        public static native int totalProcessors();
    }

    static {
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.Loader.logger = r0
            java.lang.String r0 = org.bytedeco.javacpp.Loader.Detector.getPlatform()
            org.bytedeco.javacpp.Loader.PLATFORM = r0
            java.lang.String r1 = "windows"
            boolean r0 = r0.startsWith(r1)
            org.bytedeco.javacpp.Loader.WINDOWS = r0
            r1 = 0
            org.bytedeco.javacpp.Loader.platformProperties = r1
            org.bytedeco.javacpp.Loader$1 r2 = new org.bytedeco.javacpp.Loader$1
            r2.<init>()
            org.bytedeco.javacpp.Loader.classStack = r2
            org.bytedeco.javacpp.Loader.cacheDir = r1
            org.bytedeco.javacpp.Loader.tempDir = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            org.bytedeco.javacpp.Loader.foundLibraries = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            org.bytedeco.javacpp.Loader.loadedLibraries = r1
            r1 = r0 ^ 1
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r1
            r1 = 0
            org.bytedeco.javacpp.Loader.pathsFirst = r1
            r2 = 1
            org.bytedeco.javacpp.Loader.cacheLibraries = r2
            org.bytedeco.javacpp.Loader.findLibraries = r2
            java.lang.String r3 = "org.bytedeco.javacpp.pathsfirst"
            java.lang.String r4 = "false"
            java.lang.String r3 = java.lang.System.getProperty(r3, r4)
            java.lang.String r3 = r3.toLowerCase()
            java.lang.String r5 = "org.bytedeco.javacpp.pathsFirst"
            java.lang.String r3 = java.lang.System.getProperty(r5, r3)
            java.lang.String r3 = r3.toLowerCase()
            java.lang.String r5 = "true"
            boolean r6 = r3.equals(r5)
            java.lang.String r7 = ""
            java.lang.String r8 = "t"
            if (r6 != 0) goto L6f
            boolean r6 = r3.equals(r8)
            if (r6 != 0) goto L6f
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L6d
            goto L6f
        L6d:
            r3 = r1
            goto L70
        L6f:
            r3 = r2
        L70:
            org.bytedeco.javacpp.Loader.pathsFirst = r3
            if (r0 == 0) goto L75
            goto L76
        L75:
            r4 = r5
        L76:
            java.lang.String r0 = "org.bytedeco.javacpp.cancreatesymboliclink"
            java.lang.String r0 = java.lang.System.getProperty(r0, r4)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r3 = "org.bytedeco.javacpp.canCreateSymbolicLink"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            java.lang.String r0 = r0.toLowerCase()
            boolean r3 = r0.equals(r5)
            if (r3 != 0) goto L9f
            boolean r3 = r0.equals(r8)
            if (r3 != 0) goto L9f
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L9d
            goto L9f
        L9d:
            r0 = r1
            goto La0
        L9f:
            r0 = r2
        La0:
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r0
            java.lang.String r0 = "org.bytedeco.javacpp.cachelibraries"
            java.lang.String r0 = java.lang.System.getProperty(r0, r5)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r3 = "org.bytedeco.javacpp.cacheLibraries"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            java.lang.String r0 = r0.toLowerCase()
            boolean r3 = r0.equals(r5)
            if (r3 != 0) goto Lcb
            boolean r3 = r0.equals(r8)
            if (r3 != 0) goto Lcb
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lc9
            goto Lcb
        Lc9:
            r0 = r1
            goto Lcc
        Lcb:
            r0 = r2
        Lcc:
            org.bytedeco.javacpp.Loader.cacheLibraries = r0
            java.lang.String r0 = "org.bytedeco.javacpp.findlibraries"
            java.lang.String r0 = java.lang.System.getProperty(r0, r5)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r3 = "org.bytedeco.javacpp.findLibraries"
            java.lang.String r0 = java.lang.System.getProperty(r3, r0)
            java.lang.String r0 = r0.toLowerCase()
            boolean r3 = r0.equals(r5)
            if (r3 != 0) goto Lf4
            boolean r3 = r0.equals(r8)
            if (r3 != 0) goto Lf4
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lf5
        Lf4:
            r1 = r2
        Lf5:
            org.bytedeco.javacpp.Loader.findLibraries = r1
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            org.bytedeco.javacpp.Loader.memberOffsets = r0
            return
    }

    public Loader() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ org.bytedeco.javacpp.tools.Logger access$000() {
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger
            return r0
    }

    public static java.lang.Object accessGlobalRef(org.bytedeco.javacpp.Pointer r0) {
            java.lang.Object r0 = org.bytedeco.javacpp.Loader.Helper.accessGlobalRef(r0)
            return r0
    }

    public static org.bytedeco.javacpp.Pointer addressof(java.lang.String r0) {
            org.bytedeco.javacpp.Pointer r0 = org.bytedeco.javacpp.Loader.Helper.addressof(r0)
            return r0
    }

    public static java.io.File cacheResource(java.lang.Class r0, java.lang.String r1) throws java.io.IOException {
            java.net.URL r0 = findResource(r0, r1)
            if (r0 == 0) goto Lb
            java.io.File r0 = cacheResource(r0)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public static java.io.File cacheResource(java.lang.String r1) throws java.io.IOException {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.io.File r1 = cacheResource(r0, r1)
            return r1
    }

    public static java.io.File cacheResource(java.net.URL r1) throws java.io.IOException {
            r0 = 0
            java.io.File r1 = cacheResource(r1, r0)
            return r1
    }

    public static java.io.File cacheResource(java.net.URL r27, java.lang.String r28) throws java.io.IOException {
            r0 = r28
            java.lang.String r1 = "Extracting "
            java.lang.String r2 = "Locking "
            java.lang.String r3 = "Could not create symbolic link "
            java.lang.String r4 = "Creating symbolic link "
            java.lang.String r5 = "Locking "
            java.lang.String r6 = "Failed to create symbolic link "
            java.lang.String r7 = "Creating symbolic link "
            java.lang.String r8 = "Locking "
            java.lang.String r9 = "/modules"
            java.lang.String r10 = r27.toString()
            java.lang.String r11 = "#"
            java.lang.String[] r10 = r10.split(r11)
            r11 = 0
            java.net.URL r12 = new java.net.URL     // Catch: java.lang.Throwable -> L33
            r13 = r10[r11]     // Catch: java.lang.Throwable -> L33
            r12.<init>(r13)     // Catch: java.lang.Throwable -> L33
            java.io.File r13 = new java.io.File     // Catch: java.lang.Throwable -> L35
            java.net.URI r14 = new java.net.URI     // Catch: java.lang.Throwable -> L35
            r15 = r10[r11]     // Catch: java.lang.Throwable -> L35
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L35
            r13.<init>(r14)     // Catch: java.lang.Throwable -> L35
            goto L3e
        L33:
            r12 = r27
        L35:
            java.io.File r13 = new java.io.File
            java.lang.String r14 = r12.getPath()
            r13.<init>(r14)
        L3e:
            java.lang.String r14 = r13.getName()
            java.io.File r15 = getCacheDir()
            java.lang.String r11 = "org.bytedeco.javacpp.cachedir.nosubdir"
            r27 = r13
            java.lang.String r13 = "false"
            java.lang.String r11 = java.lang.System.getProperty(r11, r13)
            java.lang.String r11 = r11.toLowerCase()
            java.lang.String r13 = "true"
            boolean r13 = r11.equals(r13)
            r17 = r13
            if (r17 != 0) goto L73
            r17 = 1
            java.lang.String r13 = "t"
            boolean r13 = r11.equals(r13)
            if (r13 != 0) goto L75
            java.lang.String r13 = ""
            boolean r11 = r11.equals(r13)
            if (r11 == 0) goto L71
            goto L75
        L71:
            r11 = 0
            goto L77
        L73:
            r17 = 1
        L75:
            r11 = r17
        L77:
            java.net.URLConnection r13 = r12.openConnection()
            r18 = r11
            boolean r11 = r13 instanceof java.net.JarURLConnection
            r19 = r11
            if (r19 == 0) goto Lce
            java.net.JarURLConnection r13 = (java.net.JarURLConnection) r13
            java.util.jar.JarFile r9 = r13.getJarFile()
            java.util.jar.JarEntry r13 = r13.getJarEntry()
            java.io.File r11 = new java.io.File
            java.lang.String r9 = r9.getName()
            r11.<init>(r9)
            java.io.File r9 = new java.io.File
            r20 = r11
            java.lang.String r11 = r13.getName()
            r9.<init>(r11)
            long r21 = r13.getSize()
            long r23 = r13.getTime()
            if (r18 != 0) goto Lc5
            java.lang.String r11 = r20.getName()
            java.lang.String r9 = r9.getParent()
            if (r9 == 0) goto Lbf
            java.lang.StringBuilder r11 = G3.f.c(r11)
            java.lang.String r13 = java.io.File.separator
            java.lang.String r11 = J3.B.a(r11, r13, r9)
        Lbf:
            java.io.File r9 = new java.io.File
            r9.<init>(r15, r11)
            goto Lc6
        Lc5:
            r9 = r15
        Lc6:
            r20 = r12
        Lc8:
            r11 = r23
            r23 = r1
            goto L1b0
        Lce:
            boolean r11 = r13 instanceof java.net.HttpURLConnection
            if (r11 == 0) goto L110
            int r9 = r13.getContentLength()
            r20 = r12
            long r11 = (long) r9
            long r23 = r13.getLastModified()
            if (r18 != 0) goto L10c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r13 = r20.getHost()
            r9.append(r13)
            java.lang.String r13 = r20.getPath()
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            java.io.File r13 = new java.io.File
            r21 = r11
            r11 = 47
            int r11 = r9.lastIndexOf(r11)
            int r11 = r11 + 1
            r12 = 0
            java.lang.String r9 = r9.substring(r12, r11)
            r13.<init>(r15, r9)
            r9 = r13
            goto Lc8
        L10c:
            r21 = r11
            r9 = r15
            goto Lc8
        L110:
            r20 = r12
            java.lang.String r11 = r20.getProtocol()
            java.lang.String r12 = "jrt"
            boolean r11 = r11.equals(r12)
            r21 = 0
            if (r11 == 0) goto L17b
            java.lang.String r11 = r20.getPath()
            java.net.URI r12 = new java.net.URI     // Catch: java.net.URISyntaxException -> L166
            java.lang.String r13 = "jrt"
            r23 = r1
            r1 = 0
            r12.<init>(r13, r11, r1)     // Catch: java.net.URISyntaxException -> L168
            java.nio.file.Path r1 = java.nio.file.Paths.get(r12)     // Catch: java.net.URISyntaxException -> L168
            long r11 = java.nio.file.Files.size(r1)     // Catch: java.nio.file.NoSuchFileException -> L138 java.net.URISyntaxException -> L168
        L136:
            r9 = 0
            goto L155
        L138:
            java.net.URI r1 = new java.net.URI     // Catch: java.net.URISyntaxException -> L168
            java.lang.String r12 = "jrt"
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.net.URISyntaxException -> L168
            r13.<init>(r9)     // Catch: java.net.URISyntaxException -> L168
            r13.append(r11)     // Catch: java.net.URISyntaxException -> L168
            java.lang.String r9 = r13.toString()     // Catch: java.net.URISyntaxException -> L168
            r11 = 0
            r1.<init>(r12, r9, r11)     // Catch: java.net.URISyntaxException -> L168
            java.nio.file.Path r1 = java.nio.file.Paths.get(r1)     // Catch: java.net.URISyntaxException -> L168
            long r11 = java.nio.file.Files.size(r1)     // Catch: java.net.URISyntaxException -> L168
            goto L136
        L155:
            java.nio.file.LinkOption[] r13 = new java.nio.file.LinkOption[r9]     // Catch: java.net.URISyntaxException -> L168
            java.nio.file.attribute.FileTime r1 = java.nio.file.Files.getLastModifiedTime(r1, r13)     // Catch: java.net.URISyntaxException -> L168
            long r21 = r1.toMillis()     // Catch: java.net.URISyntaxException -> L168
            r25 = r21
            r21 = r11
            r11 = r25
            goto L16a
        L166:
            r23 = r1
        L168:
            r11 = r21
        L16a:
            if (r18 != 0) goto L1af
            java.io.File r1 = new java.io.File
            java.io.File r9 = r27.getParentFile()
            java.lang.String r9 = r9.getName()
            r1.<init>(r15, r9)
            r9 = r1
            goto L1b0
        L17b:
            r23 = r1
            boolean r1 = r27.exists()
            if (r1 == 0) goto L192
            long r11 = r27.length()
            long r21 = r27.lastModified()
        L18b:
            r25 = r21
            r21 = r11
            r11 = r25
            goto L19f
        L192:
            if (r13 == 0) goto L19d
            long r11 = r13.getContentLengthLong()
            long r21 = r13.getLastModified()
            goto L18b
        L19d:
            r11 = r21
        L19f:
            if (r18 != 0) goto L1af
            java.io.File r9 = new java.io.File
            java.io.File r1 = r27.getParentFile()
            java.lang.String r1 = r1.getName()
            r9.<init>(r15, r1)
            goto L1b0
        L1af:
            r9 = r15
        L1b0:
            int r1 = r10.length
            r13 = r17
            if (r1 <= r13) goto L1c7
            r1 = r10[r13]
            if (r1 == 0) goto L1c7
            int r1 = r1.length()
            if (r1 <= 0) goto L1c7
            r1 = r10[r13]
            boolean r10 = r1.equals(r14)
            r14 = r1
            goto L1c8
        L1c7:
            r10 = 0
        L1c8:
            java.io.File r1 = new java.io.File
            r1.<init>(r9, r14)
            java.io.File r13 = new java.io.File
            java.lang.String r14 = ".lock"
            r13.<init>(r15, r14)
            boolean r14 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink
            if (r14 == 0) goto L31c
            if (r0 == 0) goto L31c
            int r14 = r0.length()
            if (r14 <= 0) goto L31c
            java.lang.Runtime r14 = java.lang.Runtime.getRuntime()
            monitor-enter(r14)
            java.nio.file.Path r2 = r1.toPath()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            r9 = 0
            java.lang.String[] r3 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.nio.file.Path r0 = java.nio.file.Paths.get(r0, r3)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.nio.file.Path r0 = r0.normalize()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 == 0) goto L217
            boolean r3 = java.nio.file.Files.isSymbolicLink(r2)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 == 0) goto L217
            java.nio.file.Path r3 = java.nio.file.Files.readSymbolicLink(r2)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            boolean r3 = r3.equals(r0)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 != 0) goto L2cd
            goto L217
        L20b:
            r0 = move-exception
            r4 = 0
        L20d:
            r11 = 0
            goto L30f
        L210:
            r0 = move-exception
            r4 = 0
        L212:
            r5 = 0
        L213:
            r16 = 0
            goto L2e0
        L217:
            boolean r3 = r0.isAbsolute()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 == 0) goto L2cd
            boolean r3 = r0.equals(r2)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 != 0) goto L2cd
            r9 = 0
            java.nio.file.LinkOption[] r3 = new java.nio.file.LinkOption[r9]     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.nio.file.Path r3 = r0.toRealPath(r3)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            boolean r3 = r3.equals(r2)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r3 != 0) goto L2cd
            org.bytedeco.javacpp.tools.Logger r3 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            boolean r4 = r3.isDebugEnabled()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            if (r4 == 0) goto L24c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            r4.append(r15)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.lang.String r5 = " to create symbolic link"
            r4.append(r5)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            r3.debug(r4)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
        L24c:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            r4.<init>(r13)     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.nio.channels.FileChannel r4 = r4.getChannel()     // Catch: java.lang.Throwable -> L20b java.lang.Throwable -> L210
            java.nio.channels.FileLock r5 = r4.lock()     // Catch: java.lang.Throwable -> L2c7 java.lang.Throwable -> L2ca
            boolean r8 = r1.exists()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 == 0) goto L276
            boolean r8 = java.nio.file.Files.isSymbolicLink(r2)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 == 0) goto L276
            java.nio.file.Path r8 = java.nio.file.Files.readSymbolicLink(r2)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            boolean r8 = r8.equals(r0)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 != 0) goto L2c3
            goto L276
        L270:
            r0 = move-exception
            r11 = r5
            goto L30f
        L274:
            r0 = move-exception
            goto L213
        L276:
            boolean r8 = r0.isAbsolute()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 == 0) goto L2c3
            boolean r8 = r0.equals(r2)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 != 0) goto L2c3
            r9 = 0
            java.nio.file.LinkOption[] r8 = new java.nio.file.LinkOption[r9]     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            java.nio.file.Path r8 = r0.toRealPath(r8)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            boolean r8 = r8.equals(r2)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 != 0) goto L2c3
            boolean r8 = r3.isDebugEnabled()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            if (r8 == 0) goto L2ac
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            r8.append(r2)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            java.lang.String r7 = " to "
            r8.append(r7)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            r8.append(r0)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
            r3.debug(r7)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274
        L2ac:
            java.io.File r3 = r1.getParentFile()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274 java.nio.file.FileAlreadyExistsException -> L2ba
            r3.mkdirs()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274 java.nio.file.FileAlreadyExistsException -> L2ba
            r9 = 0
            java.nio.file.attribute.FileAttribute[] r3 = new java.nio.file.attribute.FileAttribute[r9]     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274 java.nio.file.FileAlreadyExistsException -> L2ba
            java.nio.file.Files.createSymbolicLink(r2, r0, r3)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274 java.nio.file.FileAlreadyExistsException -> L2ba
            goto L2c3
        L2ba:
            r1.delete()     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274
            r9 = 0
            java.nio.file.attribute.FileAttribute[] r3 = new java.nio.file.attribute.FileAttribute[r9]     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274
            java.nio.file.Files.createSymbolicLink(r2, r0, r3)     // Catch: java.lang.Throwable -> L270 java.lang.Throwable -> L274 java.lang.Throwable -> L274
        L2c3:
            r19 = r4
            r11 = r5
            goto L2d0
        L2c7:
            r0 = move-exception
            goto L20d
        L2ca:
            r0 = move-exception
            goto L212
        L2cd:
            r11 = 0
            r19 = 0
        L2d0:
            if (r11 == 0) goto L2d8
            r11.release()     // Catch: java.lang.Throwable -> L2d6
            goto L2d8
        L2d6:
            r0 = move-exception
            goto L31a
        L2d8:
            if (r19 == 0) goto L2dd
            r19.close()     // Catch: java.lang.Throwable -> L2d6
        L2dd:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2d6
            goto L538
        L2e0:
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r16     // Catch: java.lang.Throwable -> L270
            org.bytedeco.javacpp.tools.Logger r2 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L270
            boolean r3 = r2.isDebugEnabled()     // Catch: java.lang.Throwable -> L270
            if (r3 == 0) goto L301
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L270
            r3.<init>(r6)     // Catch: java.lang.Throwable -> L270
            r3.append(r1)     // Catch: java.lang.Throwable -> L270
            java.lang.String r1 = ": "
            r3.append(r1)     // Catch: java.lang.Throwable -> L270
            r3.append(r0)     // Catch: java.lang.Throwable -> L270
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L270
            r2.debug(r0)     // Catch: java.lang.Throwable -> L270
        L301:
            if (r5 == 0) goto L306
            r5.release()     // Catch: java.lang.Throwable -> L2d6
        L306:
            if (r4 == 0) goto L30b
            r4.close()     // Catch: java.lang.Throwable -> L2d6
        L30b:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2d6
            r19 = 0
            return r19
        L30f:
            if (r11 == 0) goto L314
            r11.release()     // Catch: java.lang.Throwable -> L2d6
        L314:
            if (r4 == 0) goto L319
            r4.close()     // Catch: java.lang.Throwable -> L2d6
        L319:
            throw r0     // Catch: java.lang.Throwable -> L2d6
        L31a:
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L2d6
            throw r0
        L31c:
            boolean r0 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink
            if (r0 == 0) goto L482
            boolean r0 = r27.exists()
            if (r0 == 0) goto L482
            if (r10 == 0) goto L482
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
            monitor-enter(r6)
            java.nio.file.Path r0 = r1.toPath()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.nio.file.Path r7 = r27.toPath()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.nio.file.Path r7 = r7.normalize()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            boolean r8 = r1.exists()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 == 0) goto L35d
            boolean r8 = java.nio.file.Files.isSymbolicLink(r0)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 == 0) goto L35d
            java.nio.file.Path r8 = java.nio.file.Files.readSymbolicLink(r0)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            boolean r8 = r8.equals(r7)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 != 0) goto L435
            goto L35d
        L350:
            r0 = move-exception
            r11 = 0
            r19 = 0
            goto L475
        L356:
            r0 = move-exception
            r5 = 0
        L358:
            r10 = 0
        L359:
            r16 = 0
            goto L448
        L35d:
            boolean r8 = r7.isAbsolute()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 == 0) goto L435
            boolean r8 = r7.equals(r0)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 != 0) goto L435
            r8 = 0
            java.nio.file.LinkOption[] r10 = new java.nio.file.LinkOption[r8]     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.nio.file.Path r8 = r7.toRealPath(r10)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            boolean r8 = r8.equals(r0)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r8 != 0) goto L435
            org.bytedeco.javacpp.tools.Logger r8 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            boolean r10 = r8.isDebugEnabled()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            if (r10 == 0) goto L392
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            r10.<init>(r5)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            r10.append(r15)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.lang.String r5 = " to create symbolic link"
            r10.append(r5)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.lang.String r5 = r10.toString()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            r8.debug(r5)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
        L392:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            r5.<init>(r13)     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.nio.channels.FileChannel r5 = r5.getChannel()     // Catch: java.lang.Throwable -> L350 java.lang.Throwable -> L356
            java.nio.channels.FileLock r10 = r5.lock()     // Catch: java.lang.Throwable -> L429 java.lang.Throwable -> L430
            boolean r14 = r1.exists()     // Catch: java.lang.Throwable -> L41c java.lang.Throwable -> L420
            if (r14 == 0) goto L3c2
            boolean r14 = java.nio.file.Files.isSymbolicLink(r0)     // Catch: java.lang.Throwable -> L3ba java.lang.Throwable -> L3c0
            if (r14 == 0) goto L3c2
            java.nio.file.Path r14 = java.nio.file.Files.readSymbolicLink(r0)     // Catch: java.lang.Throwable -> L3ba java.lang.Throwable -> L3c0
            boolean r14 = r14.equals(r7)     // Catch: java.lang.Throwable -> L3ba java.lang.Throwable -> L3c0
            if (r14 != 0) goto L3b6
            goto L3c2
        L3b6:
            r27 = r5
            goto L425
        L3ba:
            r0 = move-exception
            r19 = r5
        L3bd:
            r11 = r10
            goto L475
        L3c0:
            r0 = move-exception
            goto L359
        L3c2:
            boolean r14 = r7.isAbsolute()     // Catch: java.lang.Throwable -> L41c java.lang.Throwable -> L420 java.lang.Throwable -> L420
            if (r14 == 0) goto L3b6
            boolean r14 = r7.equals(r0)     // Catch: java.lang.Throwable -> L41c java.lang.Throwable -> L420 java.lang.Throwable -> L420
            if (r14 != 0) goto L3b6
            r27 = r5
            r14 = 0
            java.nio.file.LinkOption[] r5 = new java.nio.file.LinkOption[r14]     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            java.nio.file.Path r5 = r7.toRealPath(r5)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            boolean r5 = r5.equals(r0)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            if (r5 != 0) goto L425
            boolean r5 = r8.isDebugEnabled()     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            if (r5 == 0) goto L404
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            r5.append(r0)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            java.lang.String r4 = " to "
            r5.append(r4)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            r5.append(r7)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            r8.debug(r4)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff
            goto L404
        L3fb:
            r0 = move-exception
        L3fc:
            r19 = r27
            goto L3bd
        L3ff:
            r0 = move-exception
            r5 = r27
            goto L359
        L404:
            java.io.File r4 = r1.getParentFile()     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff java.nio.file.FileAlreadyExistsException -> L412
            r4.mkdirs()     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff java.nio.file.FileAlreadyExistsException -> L412
            r14 = 0
            java.nio.file.attribute.FileAttribute[] r4 = new java.nio.file.attribute.FileAttribute[r14]     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff java.nio.file.FileAlreadyExistsException -> L412
            java.nio.file.Files.createSymbolicLink(r0, r7, r4)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff java.nio.file.FileAlreadyExistsException -> L412
            goto L425
        L412:
            r1.delete()     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff
            r14 = 0
            java.nio.file.attribute.FileAttribute[] r4 = new java.nio.file.attribute.FileAttribute[r14]     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff
            java.nio.file.Files.createSymbolicLink(r0, r7, r4)     // Catch: java.lang.Throwable -> L3fb java.lang.Throwable -> L3ff java.lang.Throwable -> L3ff
            goto L425
        L41c:
            r0 = move-exception
            r27 = r5
            goto L3fc
        L420:
            r0 = move-exception
            r27 = r5
            goto L359
        L425:
            r19 = r27
            r11 = r10
            goto L438
        L429:
            r0 = move-exception
            r27 = r5
            r19 = r27
            r11 = 0
            goto L475
        L430:
            r0 = move-exception
            r27 = r5
            goto L358
        L435:
            r11 = 0
            r19 = 0
        L438:
            if (r11 == 0) goto L440
            r11.release()     // Catch: java.lang.Throwable -> L43e
            goto L440
        L43e:
            r0 = move-exception
            goto L480
        L440:
            if (r19 == 0) goto L445
            r19.close()     // Catch: java.lang.Throwable -> L43e
        L445:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43e
            goto L538
        L448:
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r16     // Catch: java.lang.Throwable -> L3ba
            org.bytedeco.javacpp.tools.Logger r4 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L3ba
            boolean r7 = r4.isDebugEnabled()     // Catch: java.lang.Throwable -> L3ba
            if (r7 == 0) goto L469
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3ba
            r7.<init>(r3)     // Catch: java.lang.Throwable -> L3ba
            r7.append(r1)     // Catch: java.lang.Throwable -> L3ba
            java.lang.String r3 = ": "
            r7.append(r3)     // Catch: java.lang.Throwable -> L3ba
            r7.append(r0)     // Catch: java.lang.Throwable -> L3ba
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L3ba
            r4.debug(r0)     // Catch: java.lang.Throwable -> L3ba
        L469:
            if (r10 == 0) goto L46e
            r10.release()     // Catch: java.lang.Throwable -> L43e
        L46e:
            if (r5 == 0) goto L473
            r5.close()     // Catch: java.lang.Throwable -> L43e
        L473:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43e
            goto L484
        L475:
            if (r11 == 0) goto L47a
            r11.release()     // Catch: java.lang.Throwable -> L43e
        L47a:
            if (r19 == 0) goto L47f
            r19.close()     // Catch: java.lang.Throwable -> L43e
        L47f:
            throw r0     // Catch: java.lang.Throwable -> L43e
        L480:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L43e
            throw r0
        L482:
            r5 = 0
            r10 = 0
        L484:
            boolean r0 = r1.exists()
            if (r0 == 0) goto L4ac
            long r3 = r1.length()
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 != 0) goto L4ac
            long r3 = r1.lastModified()
            int r0 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r0 != 0) goto L4ac
            boolean r0 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink
            if (r0 == 0) goto L538
            java.io.File r0 = getCanonicalFile(r1)
            java.io.File r0 = r0.getParentFile()
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L538
        L4ac:
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            monitor-enter(r3)
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L4ce
            boolean r4 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L4ce
            if (r4 == 0) goto L4d0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4ce
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L4ce
            r4.append(r15)     // Catch: java.lang.Throwable -> L4ce
            java.lang.String r2 = " before extracting"
            r4.append(r2)     // Catch: java.lang.Throwable -> L4ce
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L4ce
            r0.debug(r2)     // Catch: java.lang.Throwable -> L4ce
            goto L4d0
        L4ce:
            r0 = move-exception
            goto L539
        L4d0:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L4ce
            r2.<init>(r13)     // Catch: java.lang.Throwable -> L4ce
            java.nio.channels.FileChannel r5 = r2.getChannel()     // Catch: java.lang.Throwable -> L4ce
            java.nio.channels.FileLock r10 = r5.lock()     // Catch: java.lang.Throwable -> L4ce
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L4ce
            if (r2 == 0) goto L505
            long r6 = r1.length()     // Catch: java.lang.Throwable -> L4ce
            int r2 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r2 != 0) goto L505
            long r6 = r1.lastModified()     // Catch: java.lang.Throwable -> L4ce
            int r2 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r2 != 0) goto L505
            boolean r2 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink     // Catch: java.lang.Throwable -> L4ce
            if (r2 == 0) goto L52c
            java.io.File r2 = getCanonicalFile(r1)     // Catch: java.lang.Throwable -> L4ce
            java.io.File r2 = r2.getParentFile()     // Catch: java.lang.Throwable -> L4ce
            boolean r2 = r9.equals(r2)     // Catch: java.lang.Throwable -> L4ce
            if (r2 != 0) goto L52c
        L505:
            boolean r2 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L4ce
            if (r2 == 0) goto L51f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4ce
            r4 = r23
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L4ce
            r4 = r20
            r2.append(r4)     // Catch: java.lang.Throwable -> L4ce
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L4ce
            r0.debug(r2)     // Catch: java.lang.Throwable -> L4ce
            goto L521
        L51f:
            r4 = r20
        L521:
            r1.delete()     // Catch: java.lang.Throwable -> L4ce
            r2 = 0
            r13 = 1
            extractResource(r4, r1, r2, r2, r13)     // Catch: java.lang.Throwable -> L4ce
            r1.setLastModified(r11)     // Catch: java.lang.Throwable -> L4ce
        L52c:
            if (r10 == 0) goto L534
            r10.release()     // Catch: java.lang.Throwable -> L532
            goto L534
        L532:
            r0 = move-exception
            goto L544
        L534:
            r5.close()     // Catch: java.lang.Throwable -> L532
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L532
        L538:
            return r1
        L539:
            if (r10 == 0) goto L53e
            r10.release()     // Catch: java.lang.Throwable -> L532
        L53e:
            if (r5 == 0) goto L543
            r5.close()     // Catch: java.lang.Throwable -> L532
        L543:
            throw r0     // Catch: java.lang.Throwable -> L532
        L544:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L532
            throw r0
    }

    public static java.io.File[] cacheResources(java.lang.Class r2, java.lang.String r3) throws java.io.IOException {
            java.net.URL[] r2 = findResources(r2, r3)
            int r3 = r2.length
            java.io.File[] r3 = new java.io.File[r3]
            r0 = 0
        L8:
            int r1 = r2.length
            if (r0 >= r1) goto L16
            r1 = r2[r0]
            java.io.File r1 = cacheResource(r1)
            r3[r0] = r1
            int r0 = r0 + 1
            goto L8
        L16:
            return r3
    }

    public static java.io.File[] cacheResources(java.lang.String r1) throws java.io.IOException {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.io.File[] r1 = cacheResources(r0, r1)
            return r1
    }

    public static boolean checkPlatform(java.lang.Class<?> r1, java.util.Properties r2) {
            r0 = 0
            boolean r1 = checkPlatform(r1, r2, r0)
            return r1
    }

    public static boolean checkPlatform(java.lang.Class<?> r12, java.util.Properties r13, boolean r14) {
            java.lang.Class r0 = getEnclosingClass(r12)
        L4:
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r1 = org.bytedeco.javacpp.annotation.Properties.class
            boolean r2 = r12.isAnnotationPresent(r1)
            java.lang.Class<org.bytedeco.javacpp.annotation.Platform> r3 = org.bytedeco.javacpp.annotation.Platform.class
            if (r2 != 0) goto L2e
            boolean r2 = r12.isAnnotationPresent(r3)
            if (r2 != 0) goto L2e
            java.lang.Class r2 = r12.getSuperclass()
            if (r2 == 0) goto L2e
            if (r0 == 0) goto L29
            java.lang.Class r1 = r12.getSuperclass()
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r1 != r2) goto L29
            r12 = 0
            r11 = r0
            r0 = r12
            r12 = r11
            goto L4
        L29:
            java.lang.Class r12 = r12.getSuperclass()
            goto L4
        L2e:
            java.lang.annotation.Annotation r0 = r12.getAnnotation(r1)
            org.bytedeco.javacpp.annotation.Properties r0 = (org.bytedeco.javacpp.annotation.Properties) r0
            java.lang.annotation.Annotation r2 = r12.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Platform r2 = (org.bytedeco.javacpp.annotation.Platform) r2
            r4 = 0
            r5 = 1
            if (r0 != 0) goto L42
            if (r2 != 0) goto L42
            r6 = r5
            goto L43
        L42:
            r6 = r4
        L43:
            if (r0 == 0) goto Lad
            java.lang.Class[] r7 = r0.inherit()
            java.lang.String[] r8 = r0.names()
            java.util.ArrayDeque r9 = new java.util.ArrayDeque
            java.util.List r10 = java.util.Arrays.asList(r7)
            r9.<init>(r10)
        L56:
            int r10 = r9.size()
            if (r10 <= 0) goto L7f
            if (r8 == 0) goto L61
            int r10 = r8.length
            if (r10 != 0) goto L7f
        L61:
            java.lang.Object r10 = r9.removeFirst()
            java.lang.Class r10 = (java.lang.Class) r10
            java.lang.annotation.Annotation r10 = r10.getAnnotation(r1)
            org.bytedeco.javacpp.annotation.Properties r10 = (org.bytedeco.javacpp.annotation.Properties) r10
            if (r10 == 0) goto L56
            java.lang.String[] r8 = r10.names()
            java.lang.Class[] r10 = r10.inherit()
            java.util.List r10 = java.util.Arrays.asList(r10)
            r9.addAll(r10)
            goto L56
        L7f:
            org.bytedeco.javacpp.annotation.Platform[] r0 = r0.value()
            if (r0 == 0) goto L98
            int r1 = r0.length
            if (r1 <= 0) goto L98
            int r1 = r0.length
            r7 = r4
        L8a:
            if (r7 >= r1) goto Lad
            r9 = r0[r7]
            boolean r9 = checkPlatform(r9, r13, r14, r8)
            if (r9 == 0) goto L95
            goto Lae
        L95:
            int r7 = r7 + 1
            goto L8a
        L98:
            if (r7 == 0) goto Lad
            int r0 = r7.length
            if (r0 <= 0) goto Lad
            int r0 = r7.length
            r1 = r4
        L9f:
            if (r1 >= r0) goto Lad
            r8 = r7[r1]
            boolean r8 = checkPlatform(r8, r13, r14)
            if (r8 == 0) goto Laa
            goto Lae
        Laa:
            int r1 = r1 + 1
            goto L9f
        Lad:
            r5 = r6
        Lae:
            if (r2 == 0) goto Lbd
            java.lang.annotation.Annotation r12 = r12.getAnnotation(r3)
            org.bytedeco.javacpp.annotation.Platform r12 = (org.bytedeco.javacpp.annotation.Platform) r12
            java.lang.String[] r0 = new java.lang.String[r4]
            boolean r12 = checkPlatform(r12, r13, r14, r0)
            return r12
        Lbd:
            return r5
    }

    public static boolean checkPlatform(org.bytedeco.javacpp.annotation.Platform r2, java.util.Properties r3) {
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            boolean r2 = checkPlatform(r2, r3, r0, r1)
            return r2
    }

    public static boolean checkPlatform(org.bytedeco.javacpp.annotation.Platform r12, java.util.Properties r13, boolean r14, java.lang.String... r15) {
            r0 = 1
            if (r12 != 0) goto L4
            return r0
        L4:
            r1 = 0
            if (r15 != 0) goto L9
            java.lang.String[] r15 = new java.lang.String[r1]
        L9:
            java.lang.String r2 = "platform"
            java.lang.String r2 = r13.getProperty(r2)
            java.lang.String r3 = "platform.extension"
            java.lang.String r13 = r13.getProperty(r3)
            java.lang.String[] r3 = r12.value()
            int r3 = r3.length
            if (r3 <= 0) goto L20
            java.lang.String[] r15 = r12.value()
        L20:
            java.lang.String[] r3 = r12.not()
            java.lang.String[] r4 = r12.pattern()
            java.lang.String[][] r15 = new java.lang.String[][]{r15, r3, r4}
            r3 = 3
            boolean[] r4 = new boolean[r3]
            r4[r1] = r1
            r4[r0] = r1
            r5 = 2
            r4[r5] = r1
            r6 = r1
        L37:
            if (r6 >= r3) goto L5e
            r7 = r15[r6]
            int r8 = r7.length
            r9 = r1
        L3d:
            if (r9 >= r8) goto L5b
            r10 = r7[r9]
            if (r6 >= r5) goto L49
            boolean r11 = r2.startsWith(r10)
            if (r11 != 0) goto L55
        L49:
            int r11 = r10.length()
            if (r11 <= 0) goto L58
            boolean r10 = r2.matches(r10)
            if (r10 == 0) goto L58
        L55:
            r4[r6] = r0
            goto L5b
        L58:
            int r9 = r9 + 1
            goto L3d
        L5b:
            int r6 = r6 + 1
            goto L37
        L5e:
            r2 = r15[r1]
            int r2 = r2.length
            if (r2 == 0) goto L67
            boolean r2 = r4[r1]
            if (r2 == 0) goto L7a
        L67:
            r2 = r15[r0]
            int r2 = r2.length
            if (r2 == 0) goto L70
            boolean r2 = r4[r0]
            if (r2 != 0) goto L7a
        L70:
            r15 = r15[r5]
            int r15 = r15.length
            if (r15 == 0) goto L7b
            boolean r15 = r4[r5]
            if (r15 == 0) goto L7a
            goto L7b
        L7a:
            return r1
        L7b:
            java.lang.String[] r15 = r12.extension()
            int r15 = r15.length
            if (r15 == 0) goto L87
            if (r14 == 0) goto L85
            goto L87
        L85:
            r14 = r1
            goto L88
        L87:
            r14 = r0
        L88:
            java.lang.String[] r12 = r12.extension()
            int r15 = r12.length
        L8d:
            if (r1 >= r15) goto La3
            r2 = r12[r1]
            if (r13 == 0) goto La0
            int r3 = r13.length()
            if (r3 <= 0) goto La0
            boolean r2 = r13.endsWith(r2)
            if (r2 == 0) goto La0
            return r0
        La0:
            int r1 = r1 + 1
            goto L8d
        La3:
            return r14
    }

    public static boolean checkVersion(java.lang.String r3, java.lang.String r4) {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.lang.String r1 = "-"
            r2 = 1
            boolean r3 = checkVersion(r3, r4, r1, r2, r0)
            return r3
    }

    public static boolean checkVersion(java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12, java.lang.Class r13) {
            java.lang.String r0 = "Versions of org.bytedeco:javacpp:"
            java.lang.String r1 = "Version of "
            r2 = 0
            java.lang.String r3 = getVersion()     // Catch: java.lang.Exception -> L36
            java.lang.String r13 = getVersion(r9, r10, r13)     // Catch: java.lang.Exception -> L36
            java.lang.String r4 = ":"
            if (r13 != 0) goto L39
            if (r12 == 0) goto L38
            boolean r11 = isLoadLibraries()     // Catch: java.lang.Exception -> L36
            if (r11 == 0) goto L38
            org.bytedeco.javacpp.tools.Logger r11 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Exception -> L36
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36
            r13.<init>(r1)     // Catch: java.lang.Exception -> L36
            r13.append(r9)     // Catch: java.lang.Exception -> L36
            r13.append(r4)     // Catch: java.lang.Exception -> L36
            r13.append(r10)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = " could not be found."
            r13.append(r9)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = r13.toString()     // Catch: java.lang.Exception -> L36
            r11.warn(r9)     // Catch: java.lang.Exception -> L36
            goto L38
        L36:
            r9 = move-exception
            goto L8e
        L38:
            return r2
        L39:
            java.lang.String[] r1 = r3.split(r11)     // Catch: java.lang.Exception -> L36
            java.lang.String[] r11 = r13.split(r11)     // Catch: java.lang.Exception -> L36
            int r5 = r11.length     // Catch: java.lang.Exception -> L36
            int r6 = r11.length     // Catch: java.lang.Exception -> L36
            r7 = 1
            int r6 = r6 - r7
            r6 = r11[r6]     // Catch: java.lang.Exception -> L36
            java.lang.String r8 = "SNAPSHOT"
            boolean r6 = r6.equals(r8)     // Catch: java.lang.Exception -> L36
            if (r6 == 0) goto L50
            r7 = 2
        L50:
            int r5 = r5 - r7
            r11 = r11[r5]     // Catch: java.lang.Exception -> L36
            r1 = r1[r2]     // Catch: java.lang.Exception -> L36
            boolean r11 = r11.equals(r1)     // Catch: java.lang.Exception -> L36
            if (r11 != 0) goto L8d
            if (r12 == 0) goto L8d
            boolean r1 = isLoadLibraries()     // Catch: java.lang.Exception -> L36
            if (r1 == 0) goto L8d
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Exception -> L36
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L36
            r5.<init>(r0)     // Catch: java.lang.Exception -> L36
            r5.append(r3)     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = " and "
            r5.append(r0)     // Catch: java.lang.Exception -> L36
            r5.append(r9)     // Catch: java.lang.Exception -> L36
            r5.append(r4)     // Catch: java.lang.Exception -> L36
            r5.append(r10)     // Catch: java.lang.Exception -> L36
            r5.append(r4)     // Catch: java.lang.Exception -> L36
            r5.append(r13)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = " do not match."
            r5.append(r9)     // Catch: java.lang.Exception -> L36
            java.lang.String r9 = r5.toString()     // Catch: java.lang.Exception -> L36
            r1.warn(r9)     // Catch: java.lang.Exception -> L36
        L8d:
            return r11
        L8e:
            if (r12 == 0) goto Lad
            boolean r10 = isLoadLibraries()
            if (r10 == 0) goto Lad
            org.bytedeco.javacpp.tools.Logger r10 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Unable to load properties : "
            r11.<init>(r12)
            java.lang.String r9 = r9.getMessage()
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r10.warn(r9)
        Lad:
            return r2
    }

    public static void clearCacheDir() throws java.io.IOException {
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Deleting "
            r1.<init>(r2)
            java.io.File r2 = getCacheDir()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.info(r1)
            java.io.File r0 = getCacheDir()
            deleteDirectory(r0)
            return
    }

    public static java.lang.String createLibraryLink(java.lang.String r17, org.bytedeco.javacpp.ClassProperties r18, java.lang.String r19, java.lang.String... r20) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.String r4 = ":"
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L19
            boolean r7 = r2.startsWith(r4)
            if (r7 == 0) goto L19
            java.lang.String r2 = r2.substring(r5)
            goto L29
        L19:
            if (r2 == 0) goto L29
            boolean r7 = r2.contains(r4)
            if (r7 == 0) goto L29
            int r4 = r2.indexOf(r4)
            java.lang.String r2 = r2.substring(r6, r4)
        L29:
            if (r2 == 0) goto L37
            java.lang.String r4 = "!"
            boolean r4 = r2.endsWith(r4)
            if (r4 == 0) goto L37
            java.lang.String r2 = J3.F.c(r5, r6, r2)
        L37:
            java.io.File r4 = new java.io.File
            r4.<init>(r0)
            java.lang.String r7 = r4.getParent()
            java.lang.String r4 = r4.getName()
            java.lang.String r8 = ""
            if (r2 == 0) goto L4f
            java.lang.String r9 = "#"
            java.lang.String[] r2 = r2.split(r9)
            goto L53
        L4f:
            java.lang.String[] r2 = new java.lang.String[r5]
            r2[r6] = r8
        L53:
            int r9 = r2.length
            if (r9 <= r5) goto L61
            r9 = r2[r5]
            int r9 = r9.length()
            if (r9 <= 0) goto L61
            r2 = r2[r5]
            goto L63
        L61:
            r2 = r2[r6]
        L63:
            java.lang.String r9 = "@"
            java.lang.String[] r2 = r2.split(r9)
            r9 = r2[r6]
            int r10 = r2.length
            if (r10 <= r5) goto L72
            int r8 = r2.length
            int r8 = r8 - r5
            r8 = r2[r8]
        L72:
            boolean r2 = r4.contains(r9)
            if (r2 != 0) goto L7a
            goto L230
        L7a:
            java.lang.String r2 = "platform.library.suffix"
            java.util.List r5 = r1.get(r2)
            java.util.Iterator r5 = r5.iterator()
        L84:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto Ldd
            java.lang.Object r9 = r5.next()
            java.lang.String r9 = (java.lang.String) r9
            int r11 = r4.lastIndexOf(r9)
            int r12 = r8.length()
            java.lang.String r13 = "."
            if (r12 == 0) goto La1
            int r12 = r4.lastIndexOf(r8)
            goto La5
        La1:
            int r12 = r4.indexOf(r13)
        La5:
            int r13 = r4.lastIndexOf(r13)
            if (r12 >= r11) goto Lc1
            if (r11 >= r13) goto Lc1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r8 = r4.substring(r6, r11)
            r5.append(r8)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            goto Lde
        Lc1:
            if (r11 <= 0) goto L84
            if (r12 <= 0) goto L84
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            if (r11 >= r12) goto Lcd
            goto Lce
        Lcd:
            r11 = r12
        Lce:
            java.lang.String r8 = r4.substring(r6, r11)
            r5.append(r8)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            goto Lde
        Ldd:
            r5 = 0
        Lde:
            if (r5 != 0) goto Lfb
            java.util.List r1 = r1.get(r2)
            java.util.Iterator r1 = r1.iterator()
        Le8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lfb
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r4.endsWith(r2)
            if (r2 == 0) goto Le8
            r5 = r4
        Lfb:
            boolean r1 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink
            if (r1 == 0) goto L230
            if (r5 == 0) goto L230
            int r1 = r5.length()
            if (r1 <= 0) goto L230
            java.io.File r1 = new java.io.File
            r1.<init>(r7, r5)
            java.nio.file.Path r0 = r1.toPath()     // Catch: java.lang.Throwable -> L1fe
            java.lang.String[] r2 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L1fe
            java.nio.file.Path r2 = java.nio.file.Paths.get(r4, r2)     // Catch: java.lang.Throwable -> L1fe
            boolean r8 = r1.exists()     // Catch: java.lang.Throwable -> L1fe
            java.lang.String r9 = "Creating symbolic link "
            if (r8 == 0) goto L136
            boolean r8 = java.nio.file.Files.isSymbolicLink(r0)     // Catch: java.lang.Throwable -> L12f
            if (r8 == 0) goto L136
            java.nio.file.Path r8 = java.nio.file.Files.readSymbolicLink(r0)     // Catch: java.lang.Throwable -> L12f
            boolean r8 = r8.equals(r2)     // Catch: java.lang.Throwable -> L12f
            if (r8 != 0) goto L168
            goto L136
        L12f:
            r0 = move-exception
            r16 = r6
            r19 = 0
            goto L20c
        L136:
            boolean r8 = r2.isAbsolute()     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            if (r8 != 0) goto L168
            java.nio.file.Path r8 = r0.getFileName()     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            boolean r8 = r2.equals(r8)     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            if (r8 != 0) goto L168
            org.bytedeco.javacpp.tools.Logger r8 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            boolean r11 = r8.isDebugEnabled()     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            if (r11 == 0) goto L160
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            r11.<init>()     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            r11.append(r9)     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            r11.append(r0)     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            java.lang.String r11 = r11.toString()     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            r8.debug(r11)     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
        L160:
            r1.delete()     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            java.nio.file.attribute.FileAttribute[] r8 = new java.nio.file.attribute.FileAttribute[r6]     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
            java.nio.file.Files.createSymbolicLink(r0, r2, r8)     // Catch: java.lang.Throwable -> L12f java.lang.Throwable -> L12f
        L168:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            int r2 = r3.length     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            r8 = r6
        L16e:
            if (r8 >= r2) goto L209
            r11 = r3[r8]     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            if (r11 != 0) goto L17a
        L174:
            r17 = r0
            r19 = 0
            goto L202
        L17a:
            java.lang.String[] r12 = new java.lang.String[]{r5, r4}     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            r13 = r6
        L17f:
            r14 = 2
            if (r13 >= r14) goto L174
            r14 = r12[r13]     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            java.io.File r15 = new java.io.File     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            r15.<init>(r11, r14)     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            java.nio.file.Path r14 = r15.toPath()     // Catch: java.lang.Throwable -> L1fe java.lang.Throwable -> L1fe
            r19 = 0
            java.lang.String[] r10 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L1eb
            java.nio.file.Path r10 = java.nio.file.Paths.get(r11, r10)     // Catch: java.lang.Throwable -> L1eb
            r17 = r0
            java.lang.String[] r0 = new java.lang.String[r6]     // Catch: java.lang.Throwable -> L1eb
            java.nio.file.Path r0 = java.nio.file.Paths.get(r7, r0)     // Catch: java.lang.Throwable -> L1eb
            java.nio.file.Path r0 = r10.relativize(r0)     // Catch: java.lang.Throwable -> L1eb
            java.nio.file.Path r0 = r0.resolve(r4)     // Catch: java.lang.Throwable -> L1eb
            boolean r10 = r15.exists()     // Catch: java.lang.Throwable -> L1eb
            if (r10 == 0) goto L1c0
            boolean r10 = java.nio.file.Files.isSymbolicLink(r14)     // Catch: java.lang.Throwable -> L1bc
            if (r10 == 0) goto L1c0
            java.nio.file.Path r10 = java.nio.file.Files.readSymbolicLink(r14)     // Catch: java.lang.Throwable -> L1bc
            boolean r10 = r10.equals(r0)     // Catch: java.lang.Throwable -> L1bc
            if (r10 != 0) goto L1f8
            goto L1c0
        L1bc:
            r0 = move-exception
            r16 = r6
            goto L20c
        L1c0:
            boolean r10 = r0.isAbsolute()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            if (r10 != 0) goto L1f8
            java.nio.file.Path r10 = r14.getFileName()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            boolean r10 = r0.equals(r10)     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            if (r10 != 0) goto L1f8
            org.bytedeco.javacpp.tools.Logger r10 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            boolean r16 = r10.isDebugEnabled()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            if (r16 == 0) goto L1ef
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            r6.<init>()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            r6.append(r9)     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            r6.append(r14)     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            r10.debug(r6)     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            goto L1ef
        L1eb:
            r0 = move-exception
        L1ec:
            r16 = 0
            goto L20c
        L1ef:
            r15.delete()     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            r6 = 0
            java.nio.file.attribute.FileAttribute[] r10 = new java.nio.file.attribute.FileAttribute[r6]     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
            java.nio.file.Files.createSymbolicLink(r14, r0, r10)     // Catch: java.lang.Throwable -> L1eb java.lang.Throwable -> L1eb
        L1f8:
            int r13 = r13 + 1
            r6 = 0
            r0 = r17
            goto L17f
        L1fe:
            r0 = move-exception
            r19 = 0
            goto L1ec
        L202:
            int r8 = r8 + 1
            r6 = 0
            r0 = r17
            goto L16e
        L209:
            r17 = r0
            return r17
        L20c:
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r16
            org.bytedeco.javacpp.tools.Logger r2 = org.bytedeco.javacpp.Loader.logger
            boolean r3 = r2.isDebugEnabled()
            if (r3 == 0) goto L22f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to create symbolic link "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = ": "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.debug(r0)
        L22f:
            return r19
        L230:
            return r0
    }

    public static void deleteDirectory(java.io.File r1) throws java.io.IOException {
            java.nio.file.Path r1 = r1.toPath()
            org.bytedeco.javacpp.Loader$3 r0 = new org.bytedeco.javacpp.Loader$3
            r0.<init>()
            java.nio.file.Files.walkFileTree(r1, r0)
            return
    }

    public static void deleteGlobalRef(org.bytedeco.javacpp.Pointer r0) {
            org.bytedeco.javacpp.Loader.Helper.deleteGlobalRef(r0)
            return
    }

    public static java.io.File extractResource(java.lang.Class r0, java.lang.String r1, java.io.File r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            java.net.URL r0 = findResource(r0, r1)
            if (r0 == 0) goto Lb
            java.io.File r0 = extractResource(r0, r2, r3, r4)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public static java.io.File extractResource(java.lang.String r1, java.io.File r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.io.File r1 = extractResource(r0, r1, r2, r3, r4)
            return r1
    }

    public static java.io.File extractResource(java.net.URL r1, java.io.File r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            r0 = 0
            java.io.File r1 = extractResource(r1, r2, r3, r4, r0)
            return r1
    }

    public static java.io.File extractResource(java.net.URL r16, java.io.File r17, java.lang.String r18, java.lang.String r19, boolean r20) throws java.io.IOException {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 0
            if (r16 == 0) goto Le
            java.net.URLConnection r4 = r16.openConnection()
            goto Lf
        Le:
            r4 = r3
        Lf:
            boolean r5 = r4 instanceof java.net.JarURLConnection
            r6 = 0
            if (r5 == 0) goto Lce
            r5 = r4
            java.net.JarURLConnection r5 = (java.net.JarURLConnection) r5
            java.util.jar.JarFile r7 = r5.getJarFile()
            java.util.jar.JarEntry r5 = r5.getJarEntry()
            r7.getName()
            java.lang.String r8 = r5.getName()
            java.lang.String r9 = "/"
            boolean r10 = r8.endsWith(r9)
            if (r10 != 0) goto L32
            java.lang.String r8 = r8.concat(r9)
        L32:
            boolean r5 = r5.isDirectory()
            if (r5 != 0) goto L3e
            java.util.jar.JarEntry r5 = r7.getJarEntry(r8)
            if (r5 == 0) goto Lce
        L3e:
            java.util.Enumeration r3 = r7.entries()
        L42:
            boolean r4 = r3.hasMoreElements()
            if (r4 == 0) goto Lcd
            java.lang.Object r4 = r3.nextElement()
            java.util.jar.JarEntry r4 = (java.util.jar.JarEntry) r4
            java.lang.String r5 = r4.getName()
            long r9 = r4.getSize()
            long r11 = r4.getTime()
            boolean r7 = r5.startsWith(r8)
            if (r7 == 0) goto L42
            java.io.File r7 = new java.io.File
            int r13 = r8.length()
            java.lang.String r13 = r5.substring(r13)
            r7.<init>(r0, r13)
            boolean r4 = r4.isDirectory()
            if (r4 == 0) goto L77
            r7.mkdirs()
            goto Lc8
        L77:
            if (r20 == 0) goto L9d
            boolean r4 = r7.exists()
            if (r4 == 0) goto L9d
            long r13 = r7.length()
            int r4 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r4 != 0) goto L9d
            long r9 = r7.lastModified()
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 != 0) goto L9d
            boolean r4 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink
            if (r4 == 0) goto Lc8
            java.io.File r4 = getCanonicalFile(r7)
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto Lc8
        L9d:
            r7.delete()
            java.lang.String r4 = r16.toString()
            java.net.URL r9 = new java.net.URL
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r13 = "!/"
            int r13 = r4.lastIndexOf(r13)
            int r13 = r13 + 2
            java.lang.String r4 = r4.substring(r6, r13)
            r10.append(r4)
            r10.append(r5)
            java.lang.String r4 = r10.toString()
            r9.<init>(r4)
            java.io.File r7 = extractResource(r9, r7, r1, r2)
        Lc8:
            r7.setLastModified(r11)
            goto L42
        Lcd:
            return r0
        Lce:
            if (r4 == 0) goto Ld5
            java.io.InputStream r4 = r4.getInputStream()
            goto Ld6
        Ld5:
            r4 = r3
        Ld6:
            if (r4 != 0) goto Ld9
            return r3
        Ld9:
            if (r1 != 0) goto L143
            if (r2 != 0) goto L143
            if (r0 != 0) goto Lf2
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            java.lang.String r1 = "java.io.tmpdir"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            goto Lf2
        Leb:
            r0 = move-exception
            goto L17a
        Lee:
            r0 = move-exception
            r5 = r3
            goto L172
        Lf2:
            boolean r1 = r0.isDirectory()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            if (r1 == 0) goto L12b
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            java.net.URI r5 = new java.net.URI     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            java.lang.String r7 = r16.toString()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            java.lang.String r8 = "#"
            java.lang.String[] r7 = r7.split(r8)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            r7 = r7[r6]     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            r5.<init>(r7)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            r2.<init>(r5)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee java.lang.Throwable -> L118
            goto L132
        L118:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            java.lang.String r5 = r16.getPath()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            r2.<init>(r5)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            goto L132
        L12b:
            java.io.File r1 = r0.getParentFile()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            r15 = r1
            r1 = r0
            r0 = r15
        L132:
            if (r0 == 0) goto L13c
            r0.mkdirs()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> L138
            goto L13c
        L138:
            r0 = move-exception
            r5 = r3
            r3 = r1
            goto L172
        L13c:
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> L138
            r2 = r1
            r1 = r0
            goto L149
        L143:
            java.io.File r1 = java.io.File.createTempFile(r1, r2, r0)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> Lee
            r2 = r1
            r1 = r6
        L149:
            r2.delete()     // Catch: java.lang.Throwable -> Leb java.io.IOException -> L16e
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Leb java.io.IOException -> L16e
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Leb java.io.IOException -> L16e
            r0 = 65536(0x10000, float:9.1835E-41)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L160 java.io.IOException -> L163
        L155:
            int r3 = r4.read(r0)     // Catch: java.lang.Throwable -> L160 java.io.IOException -> L163
            r7 = -1
            if (r3 == r7) goto L167
            r5.write(r0, r6, r3)     // Catch: java.lang.Throwable -> L160 java.io.IOException -> L163
            goto L155
        L160:
            r0 = move-exception
            r3 = r5
            goto L17a
        L163:
            r0 = move-exception
            r6 = r1
        L165:
            r3 = r2
            goto L172
        L167:
            r4.close()
            r5.close()
            return r2
        L16e:
            r0 = move-exception
            r6 = r1
            r5 = r3
            goto L165
        L172:
            if (r3 == 0) goto L179
            if (r6 != 0) goto L179
            r3.delete()     // Catch: java.lang.Throwable -> L160
        L179:
            throw r0     // Catch: java.lang.Throwable -> L160
        L17a:
            r4.close()
            if (r3 == 0) goto L182
            r3.close()
        L182:
            throw r0
    }

    public static java.io.File[] extractResources(java.lang.Class r2, java.lang.String r3, java.io.File r4, java.lang.String r5, java.lang.String r6) throws java.io.IOException {
            java.net.URL[] r2 = findResources(r2, r3)
            int r3 = r2.length
            java.io.File[] r3 = new java.io.File[r3]
            r0 = 0
        L8:
            int r1 = r2.length
            if (r0 >= r1) goto L16
            r1 = r2[r0]
            java.io.File r1 = extractResource(r1, r4, r5, r6)
            r3[r0] = r1
            int r0 = r0 + 1
            goto L8
        L16:
            return r3
    }

    public static java.io.File[] extractResources(java.lang.String r1, java.io.File r2, java.lang.String r3, java.lang.String r4) throws java.io.IOException {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.io.File[] r1 = extractResources(r0, r1, r2, r3, r4)
            return r1
    }

    public static java.net.URL[] findLibrary(java.lang.Class r1, org.bytedeco.javacpp.ClassProperties r2, java.lang.String r3) {
            boolean r0 = org.bytedeco.javacpp.Loader.pathsFirst
            java.net.URL[] r1 = findLibrary(r1, r2, r3, r0)
            return r1
    }

    public static java.net.URL[] findLibrary(java.lang.Class r23, org.bytedeco.javacpp.ClassProperties r24, java.lang.String r25, boolean r26) {
            r0 = r23
            r1 = r24
            r2 = r25
            java.lang.String r3 = ":"
            boolean r4 = r2.startsWith(r3)
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L16
            java.lang.String r2 = r2.substring(r5)
        L14:
            r3 = r5
            goto L27
        L16:
            boolean r4 = r2.contains(r3)
            if (r4 == 0) goto L26
            int r3 = r2.indexOf(r3)
            int r3 = r3 + r5
            java.lang.String r2 = r2.substring(r3)
            goto L14
        L26:
            r3 = r6
        L27:
            java.lang.String r4 = "!"
            boolean r4 = r2.endsWith(r4)
            if (r4 == 0) goto L33
            java.lang.String r2 = J3.F.c(r5, r6, r2)
        L33:
            java.lang.String r4 = r2.trim()
            java.lang.String r7 = "#"
            boolean r4 = r4.endsWith(r7)
            if (r4 == 0) goto L4e
            java.lang.String r4 = r2.trim()
            java.lang.String r8 = "##"
            boolean r4 = r4.endsWith(r8)
            if (r4 != 0) goto L4e
            java.net.URL[] r0 = new java.net.URL[r6]
            return r0
        L4e:
            java.lang.String[] r2 = r2.split(r7)
            int r4 = r2.length
            if (r4 <= r5) goto L5f
            r4 = r2[r5]
            int r4 = r4.length()
            if (r4 <= 0) goto L5f
            r4 = r5
            goto L60
        L5f:
            r4 = r6
        L60:
            r8 = r2[r6]
            java.lang.String r9 = "@"
            java.lang.String[] r8 = r8.split(r9)
            if (r4 == 0) goto L6d
            r2 = r2[r5]
            goto L6f
        L6d:
            r2 = r2[r6]
        L6f:
            java.lang.String[] r2 = r2.split(r9)
            r9 = r8[r6]
            r10 = r2[r6]
            int r11 = r8.length
            java.lang.String r12 = ""
            if (r11 <= r5) goto L81
            int r11 = r8.length
            int r11 = r11 - r5
            r8 = r8[r11]
            goto L82
        L81:
            r8 = r12
        L82:
            int r11 = r2.length
            if (r11 <= r5) goto L8a
            int r11 = r2.length
            int r11 = r11 - r5
            r2 = r2[r11]
            goto L8b
        L8a:
            r2 = r12
        L8b:
            java.lang.String r11 = "platform"
            java.lang.String r11 = r1.getProperty(r11)
            java.lang.String r13 = "platform.extension"
            java.util.List r13 = r1.get(r13)
            java.lang.String[] r14 = new java.lang.String[r6]
            java.lang.Object[] r13 = r13.toArray(r14)
            java.lang.String[] r13 = (java.lang.String[]) r13
            java.lang.String r14 = "platform.library.prefix"
            java.lang.String r14 = r1.getProperty(r14, r12)
            java.lang.String r15 = "platform.library.suffix"
            r16 = r6
            java.lang.String r6 = r1.getProperty(r15, r12)
            int r17 = r8.length()
            if (r17 != 0) goto Ld6
            int r17 = r2.length()
            if (r17 != 0) goto Ld6
            r17 = r3
            r5 = 1
            java.lang.String[] r3 = new java.lang.String[r5]
            java.lang.String r18 = J3.C1334e.a(r14, r9, r6)
            r3[r16] = r18
            r18 = r3
            java.lang.String[] r3 = new java.lang.String[r5]
            java.lang.String r6 = J3.C1334e.a(r14, r10, r6)
            r3[r16] = r6
            r19 = r4
            r4 = r3
            r3 = r18
            r18 = r5
            goto L108
        Ld6:
            r17 = r3
            r3 = 3
            r18 = 1
            java.lang.String[] r5 = new java.lang.String[r3]
            java.lang.String r19 = I3.C1283d.d(r14, r9, r6, r8)
            r5[r16] = r19
            java.lang.String r19 = I3.C1283d.d(r14, r9, r8, r6)
            r5[r18] = r19
            java.lang.String r19 = J3.C1334e.a(r14, r9, r6)
            r20 = 2
            r5[r20] = r19
            r19 = r4
            java.lang.String[] r4 = new java.lang.String[r3]
            java.lang.String r3 = I3.C1283d.d(r14, r10, r6, r2)
            r4[r16] = r3
            java.lang.String r3 = I3.C1283d.d(r14, r10, r2, r6)
            r4[r18] = r3
            java.lang.String r3 = J3.C1334e.a(r14, r10, r6)
            r4[r20] = r3
            r3 = r5
        L108:
            java.util.List r5 = r1.get(r15)
            r6 = r16
            java.lang.String[] r15 = new java.lang.String[r6]
            java.lang.Object[] r5 = r5.toArray(r15)
            java.lang.String[] r5 = (java.lang.String[]) r5
            int r6 = r5.length
            r15 = r18
            if (r6 <= r15) goto L1a9
            int r3 = r5.length
            r4 = 3
            int r3 = r3 * r4
            java.lang.String[] r3 = new java.lang.String[r3]
            int r6 = r5.length
            int r6 = r6 * r4
            java.lang.String[] r4 = new java.lang.String[r6]
            r6 = 0
        L125:
            int r15 = r5.length
            if (r6 >= r15) goto L1a5
            int r15 = r6 * 3
            r20 = r3
            java.lang.StringBuilder r3 = A.e.e(r14, r9)
            r25 = r4
            r4 = r5[r6]
            java.lang.String r3 = J3.B.a(r3, r4, r8)
            r20[r15] = r3
            int r3 = r15 + 1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r14)
            r4.append(r9)
            r4.append(r8)
            r21 = r3
            r3 = r5[r6]
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r20[r21] = r3
            int r3 = r15 + 2
            java.lang.StringBuilder r4 = A.e.e(r14, r9)
            r22 = r3
            r3 = r5[r6]
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r20[r22] = r3
            java.lang.StringBuilder r3 = A.e.e(r14, r10)
            r4 = r5[r6]
            java.lang.String r3 = J3.B.a(r3, r4, r2)
            r25[r15] = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            r3.append(r10)
            r3.append(r2)
            r4 = r5[r6]
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r25[r21] = r3
            java.lang.StringBuilder r3 = A.e.e(r14, r10)
            r4 = r5[r6]
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r25[r22] = r3
            int r6 = r6 + 1
            r4 = r25
            r3 = r20
            goto L125
        L1a5:
            r20 = r3
            r25 = r4
        L1a9:
            if (r17 == 0) goto L1b6
            r15 = 1
            java.lang.String[] r3 = new java.lang.String[r15]
            r16 = 0
            r3[r16] = r9
            java.lang.String[] r4 = new java.lang.String[r15]
            r4[r16] = r10
        L1b6:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r5 = "platform.linkpath"
            java.util.List r5 = r1.get(r5)
            r2.addAll(r5)
            java.lang.String r5 = "platform.preloadpath"
            java.util.List r5 = r1.get(r5)
            r2.addAll(r5)
            java.lang.String r5 = "platform.preloadresource"
            java.util.List r5 = r1.get(r5)
            java.lang.String r6 = "platform.library.path"
            java.lang.String r1 = r1.getProperty(r6, r12)
            int r6 = r1.length()
            if (r6 <= 0) goto L1e6
            if (r26 == 0) goto L1e6
            r6 = 0
            r5.add(r6, r1)
            goto L1e7
        L1e6:
            r6 = 0
        L1e7:
            r8 = 0
            r5.add(r8)
            java.lang.String r8 = "sun.boot.library.path"
            java.lang.String r8 = java.lang.System.getProperty(r8, r12)
            java.lang.String r9 = "java.library.path"
            java.lang.String r9 = java.lang.System.getProperty(r9, r12)
            int r10 = r8.length()
            if (r10 <= 0) goto L20e
            int r10 = r9.length()
            if (r10 <= 0) goto L20e
            java.lang.StringBuilder r8 = G3.f.c(r8)
            java.lang.String r10 = java.io.File.pathSeparator
            java.lang.String r8 = J3.B.a(r8, r10, r9)
            goto L215
        L20e:
            int r10 = r9.length()
            if (r10 <= 0) goto L215
            r8 = r9
        L215:
            int r9 = r8.length()
            if (r9 <= 0) goto L232
            if (r26 != 0) goto L225
            boolean r9 = isLoadLibraries()
            if (r9 == 0) goto L225
            if (r19 == 0) goto L232
        L225:
            java.lang.String r9 = java.io.File.pathSeparator
            java.lang.String[] r8 = r8.split(r9)
            java.util.List r8 = java.util.Arrays.asList(r8)
            r2.addAll(r8)
        L232:
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r3.length
            int r10 = r2.size()
            r18 = 1
            int r10 = r10 + 1
            int r10 = r10 * r9
            r8.<init>(r10)
            r9 = r6
        L242:
            java.lang.String r10 = "ref"
            java.lang.Class<java.net.URL> r14 = java.net.URL.class
            if (r0 == 0) goto L32b
            int r15 = r3.length
            if (r9 >= r15) goto L32b
            int r15 = r13.length
            int r15 = r15 + (-1)
        L24e:
            r6 = -1
            if (r15 < r6) goto L31e
            if (r15 < 0) goto L256
            r6 = r13[r15]
            goto L257
        L256:
            r6 = r12
        L257:
            java.util.Iterator r17 = r5.iterator()
        L25b:
            boolean r20 = r17.hasNext()
            if (r20 == 0) goto L314
            java.lang.Object r20 = r17.next()
            r25 = r2
            r2 = r20
            java.lang.String r2 = (java.lang.String) r2
            r20 = r4
            java.lang.String r4 = "/"
            if (r2 == 0) goto L27b
            boolean r21 = r2.endsWith(r4)
            if (r21 != 0) goto L27b
            java.lang.String r2 = r2.concat(r4)
        L27b:
            int r21 = r1.length()
            if (r21 <= 0) goto L28e
            boolean r21 = r1.equals(r2)
            if (r21 == 0) goto L28e
            java.lang.String r2 = r4.concat(r1)
            r24 = r1
            goto L2af
        L28e:
            r24 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            if (r2 != 0) goto L299
            r2 = r12
            goto L29d
        L299:
            java.lang.String r2 = r4.concat(r2)
        L29d:
            r1.append(r2)
            r1.append(r11)
            if (r6 != 0) goto L2a7
            r2 = r12
            goto L2a8
        L2a7:
            r2 = r6
        L2a8:
            r1.append(r2)
            java.lang.String r2 = r1.toString()
        L2af:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30d
            r1.<init>()     // Catch: java.lang.Throwable -> L30d
            r1.append(r2)     // Catch: java.lang.Throwable -> L30d
            r1.append(r4)     // Catch: java.lang.Throwable -> L30d
            r2 = r3[r9]     // Catch: java.lang.Throwable -> L30d
            r1.append(r2)     // Catch: java.lang.Throwable -> L30d
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L30d
            java.net.URL r1 = findResource(r0, r1)     // Catch: java.lang.Throwable -> L30d
            if (r1 == 0) goto L305
            if (r19 == 0) goto L2fc
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> L30d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L30d
            r4.<init>()     // Catch: java.lang.Throwable -> L30d
            r4.append(r1)     // Catch: java.lang.Throwable -> L30d
            r4.append(r7)     // Catch: java.lang.Throwable -> L30d
            r1 = r20[r9]     // Catch: java.lang.Throwable -> L30d
            r4.append(r1)     // Catch: java.lang.Throwable -> L30d
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L30d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L30d
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Throwable -> L30d
            boolean r1 = r1.contains(r7)     // Catch: java.lang.Throwable -> L30d
            if (r1 != 0) goto L2fb
            java.lang.reflect.Field r1 = r14.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L30d
            r4 = 1
            r1.setAccessible(r4)     // Catch: java.lang.Throwable -> L30d
            r4 = r20[r9]     // Catch: java.lang.Throwable -> L30d
            r1.set(r2, r4)     // Catch: java.lang.Throwable -> L30d
        L2fb:
            r1 = r2
        L2fc:
            boolean r2 = r8.contains(r1)     // Catch: java.lang.Throwable -> L30d
            if (r2 != 0) goto L305
            r8.add(r1)     // Catch: java.lang.Throwable -> L30d
        L305:
            r1 = r24
            r2 = r25
            r4 = r20
            goto L25b
        L30d:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L314:
            r24 = r1
            r25 = r2
            r20 = r4
            int r15 = r15 + (-1)
            goto L24e
        L31e:
            r24 = r1
            r25 = r2
            r20 = r4
            int r9 = r9 + 1
            r6 = 0
            r18 = 1
            goto L242
        L32b:
            r25 = r2
            r20 = r4
            if (r26 == 0) goto L333
            r6 = 0
            goto L337
        L333:
            int r6 = r8.size()
        L337:
            r0 = r6
            r6 = 0
        L339:
            int r1 = r25.size()
            if (r1 <= 0) goto L3b8
            int r1 = r3.length
            if (r6 >= r1) goto L3b8
            java.util.Iterator r1 = r25.iterator()
        L346:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3b4
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.io.File r4 = new java.io.File
            r5 = r3[r6]
            r4.<init>(r2, r5)
            boolean r2 = r4.exists()
            if (r2 == 0) goto L3b2
            java.net.URI r2 = r4.toURI()     // Catch: java.lang.Throwable -> L3ab
            java.net.URL r2 = r2.toURL()     // Catch: java.lang.Throwable -> L3ab
            if (r19 == 0) goto L39d
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> L3ab
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3ab
            r5.<init>()     // Catch: java.lang.Throwable -> L3ab
            r5.append(r2)     // Catch: java.lang.Throwable -> L3ab
            r5.append(r7)     // Catch: java.lang.Throwable -> L3ab
            r2 = r20[r6]     // Catch: java.lang.Throwable -> L3ab
            r5.append(r2)     // Catch: java.lang.Throwable -> L3ab
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L3ab
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L3ab
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> L3ab
            boolean r2 = r2.contains(r7)     // Catch: java.lang.Throwable -> L3ab
            if (r2 != 0) goto L39a
            java.lang.reflect.Field r2 = r14.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L3ab
            r15 = 1
            r2.setAccessible(r15)     // Catch: java.lang.Throwable -> L3ab
            r5 = r20[r6]     // Catch: java.lang.Throwable -> L3ab
            r2.set(r4, r5)     // Catch: java.lang.Throwable -> L3ab
            goto L39b
        L39a:
            r15 = 1
        L39b:
            r2 = r4
            goto L39e
        L39d:
            r15 = 1
        L39e:
            boolean r4 = r8.contains(r2)     // Catch: java.lang.Throwable -> L3ab
            if (r4 != 0) goto L346
            int r4 = r0 + 1
            r8.add(r0, r2)     // Catch: java.lang.Throwable -> L3ab
            r0 = r4
            goto L346
        L3ab:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L3b2:
            r15 = 1
            goto L346
        L3b4:
            r15 = 1
            int r6 = r6 + 1
            goto L339
        L3b8:
            int r0 = r8.size()
            java.net.URL[] r0 = new java.net.URL[r0]
            java.lang.Object[] r0 = r8.toArray(r0)
            java.net.URL[] r0 = (java.net.URL[]) r0
            return r0
    }

    public static java.net.URL findResource(java.lang.Class r1, java.lang.String r2) throws java.io.IOException {
            r0 = 1
            java.net.URL[] r1 = findResources(r1, r2, r0)
            int r2 = r1.length
            if (r2 <= 0) goto Lc
            r2 = 0
            r1 = r1[r2]
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public static java.net.URL[] findResources(java.lang.Class r1, java.lang.String r2) throws java.io.IOException {
            r0 = -1
            java.net.URL[] r1 = findResources(r1, r2, r0)
            return r1
    }

    public static java.net.URL[] findResources(java.lang.Class r8, java.lang.String r9, int r10) throws java.io.IOException {
            r0 = 0
            if (r10 != 0) goto L6
            java.net.URL[] r8 = new java.net.URL[r0]
            return r8
        L6:
            java.lang.String r1 = "//"
            boolean r2 = r9.contains(r1)
            java.lang.String r3 = "/"
            if (r2 == 0) goto L15
            java.lang.String r9 = r9.replace(r1, r3)
            goto L6
        L15:
            java.net.URL r1 = r8.getResource(r9)
            r2 = 1
            if (r1 == 0) goto L23
            if (r10 != r2) goto L23
            java.net.URL[] r8 = new java.net.URL[]{r1}
            return r8
        L23:
            boolean r3 = r9.startsWith(r3)
            java.lang.String r4 = ""
            r5 = 47
            if (r3 != 0) goto L43
            java.lang.String r3 = r8.getName()
            r6 = 46
            java.lang.String r3 = r3.replace(r6, r5)
            int r6 = r3.lastIndexOf(r5)
            if (r6 < 0) goto L47
            int r6 = r6 + r2
            java.lang.String r2 = r3.substring(r0, r6)
            goto L48
        L43:
            java.lang.String r9 = r9.substring(r2)
        L47:
            r2 = r4
        L48:
            java.lang.ClassLoader r8 = r8.getClassLoader()
            if (r8 != 0) goto L52
            java.lang.ClassLoader r8 = java.lang.ClassLoader.getSystemClassLoader()
        L52:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            java.util.Enumeration r3 = r8.getResources(r3)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r1 == 0) goto L6f
            r6.add(r1)
        L6f:
            if (r1 != 0) goto La5
            boolean r7 = r3.hasMoreElements()
            if (r7 != 0) goto La5
            int r7 = r2.length()
            if (r7 <= 0) goto La5
            int r3 = r2.length()
            int r3 = r3 + (-2)
            int r3 = r2.lastIndexOf(r5, r3)
            if (r3 < 0) goto L90
            int r3 = r3 + 1
            java.lang.String r2 = r2.substring(r0, r3)
            goto L91
        L90:
            r2 = r4
        L91:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            java.util.Enumeration r3 = r8.getResources(r3)
            goto L6f
        La5:
            boolean r8 = r3.hasMoreElements()
            if (r8 == 0) goto Lc3
            if (r10 < 0) goto Lb3
            int r8 = r6.size()
            if (r8 >= r10) goto Lc3
        Lb3:
            java.lang.Object r8 = r3.nextElement()
            java.net.URL r8 = (java.net.URL) r8
            boolean r9 = r6.contains(r8)
            if (r9 != 0) goto La5
            r6.add(r8)
            goto La5
        Lc3:
            int r8 = r6.size()
            java.net.URL[] r8 = new java.net.URL[r8]
            java.lang.Object[] r8 = r6.toArray(r8)
            java.net.URL[] r8 = (java.net.URL[]) r8
            return r8
    }

    public static java.io.File getCacheDir() throws java.io.IOException {
            java.io.File r0 = org.bytedeco.javacpp.Loader.cacheDir
            if (r0 != 0) goto La7
            java.lang.String r0 = "org.bytedeco.javacpp.cachedir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "org.bytedeco.javacpp.cacheDir"
            java.lang.String r1 = java.lang.System.getProperty(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "user.home"
            java.lang.String r3 = java.lang.System.getProperty(r3)
            r2.append(r3)
            java.lang.String r3 = "/.javacpp/cache/"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "java.io.tmpdir"
            java.lang.String r4 = java.lang.System.getProperty(r4)
            r3.append(r4)
            java.lang.String r4 = "/.javacpp-"
            r3.append(r4)
            java.lang.String r4 = "user.name"
            java.lang.String r4 = java.lang.System.getProperty(r4)
            r3.append(r4)
            java.lang.String r4 = "/cache/"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3}
            r1 = 0
        L51:
            r2 = 4
            if (r1 >= r2) goto La7
            r2 = r0[r1]
            if (r2 == 0) goto La4
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            boolean r2 = r3.exists()     // Catch: java.lang.SecurityException -> L6a
            if (r2 != 0) goto L6c
            boolean r2 = r3.mkdirs()     // Catch: java.lang.SecurityException -> L6a
            if (r2 == 0) goto La4
            goto L6c
        L6a:
            r2 = move-exception
            goto L85
        L6c:
            boolean r2 = r3.canRead()     // Catch: java.lang.SecurityException -> L6a
            if (r2 == 0) goto La4
            boolean r2 = r3.canWrite()     // Catch: java.lang.SecurityException -> L6a
            if (r2 == 0) goto La4
            boolean r2 = r3.canExecute()     // Catch: java.lang.SecurityException -> L6a
            if (r2 == 0) goto La4
            java.io.File r2 = getCanonicalFile(r3)     // Catch: java.lang.SecurityException -> L6a
            org.bytedeco.javacpp.Loader.cacheDir = r2     // Catch: java.lang.SecurityException -> L6a
            goto La7
        L85:
            org.bytedeco.javacpp.tools.Logger r4 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Could not access "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r3 = ": "
            r5.append(r3)
            java.lang.String r2 = r2.getMessage()
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.warn(r2)
        La4:
            int r1 = r1 + 1
            goto L51
        La7:
            java.io.File r0 = org.bytedeco.javacpp.Loader.cacheDir
            if (r0 == 0) goto Lac
            return r0
        Lac:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Could not create the cache: Set the \"org.bytedeco.javacpp.cachedir\" system property."
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.Class getCallerClass(int r5) {
            r0 = 0
            org.bytedeco.javacpp.Loader$2 r1 = new org.bytedeco.javacpp.Loader$2     // Catch: java.lang.Throwable -> Lb
            r1.<init>()     // Catch: java.lang.Throwable -> Lb
            java.lang.Class[] r1 = r1.getClassContext()     // Catch: java.lang.Throwable -> Lb
            goto L24
        Lb:
            r1 = move-exception
            org.bytedeco.javacpp.tools.Logger r2 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Could not create an instance of SecurityManager: "
            r3.<init>(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.warn(r1)
            r1 = r0
        L24:
            java.lang.Class<org.bytedeco.javacpp.Loader> r2 = org.bytedeco.javacpp.Loader.class
            r3 = 0
            if (r1 == 0) goto L37
        L29:
            int r4 = r1.length
            if (r3 >= r4) goto L76
            r4 = r1[r3]
            if (r4 != r2) goto L34
            int r5 = r5 + r3
            r5 = r1[r5]
            return r5
        L34:
            int r3 = r3 + 1
            goto L29
        L37:
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.ClassNotFoundException -> L5a
            java.lang.StackTraceElement[] r1 = r1.getStackTrace()     // Catch: java.lang.ClassNotFoundException -> L5a
        L3f:
            int r4 = r1.length     // Catch: java.lang.ClassNotFoundException -> L5a
            if (r3 >= r4) goto L76
            r4 = r1[r3]     // Catch: java.lang.ClassNotFoundException -> L5a
            java.lang.String r4 = r4.getClassName()     // Catch: java.lang.ClassNotFoundException -> L5a
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.ClassNotFoundException -> L5a
            if (r4 != r2) goto L5c
            int r5 = r5 + r3
            r5 = r1[r5]     // Catch: java.lang.ClassNotFoundException -> L5a
            java.lang.String r5 = r5.getClassName()     // Catch: java.lang.ClassNotFoundException -> L5a
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.ClassNotFoundException -> L5a
            return r5
        L5a:
            r5 = move-exception
            goto L5f
        L5c:
            int r3 = r3 + 1
            goto L3f
        L5f:
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "No definition for the class found : "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r1.error(r5)
        L76:
            return r0
    }

    public static java.io.File getCanonicalFile(java.io.File r1) throws java.io.IOException {
            boolean r0 = org.bytedeco.javacpp.Loader.WINDOWS
            if (r0 == 0) goto L1a
            boolean r0 = r1.exists()
            if (r0 == 0) goto L1a
            java.nio.file.Path r1 = r1.toPath()
            r0 = 0
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r1 = r1.toRealPath(r0)
            java.io.File r1 = r1.toFile()
            return r1
        L1a:
            java.io.File r1 = r1.getCanonicalFile()
            return r1
    }

    public static java.lang.String getCanonicalPath(java.io.File r1) throws java.io.IOException {
            boolean r0 = org.bytedeco.javacpp.Loader.WINDOWS
            if (r0 == 0) goto L1a
            boolean r0 = r1.exists()
            if (r0 == 0) goto L1a
            java.nio.file.Path r1 = r1.toPath()
            r0 = 0
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r1 = r1.toRealPath(r0)
            java.lang.String r1 = r1.toString()
            return r1
        L1a:
            java.lang.String r1 = r1.getCanonicalPath()
            return r1
    }

    public static java.lang.Class getEnclosingClass(java.lang.Class r2) {
        L0:
            java.lang.Class r0 = r2.getEnclosingClass()
            if (r0 == 0) goto Lad
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r0 = org.bytedeco.javacpp.annotation.Properties.class
            boolean r0 = r2.isAnnotationPresent(r0)
            if (r0 == 0) goto L10
            goto Lad
        L10:
            java.lang.Class<org.bytedeco.javacpp.annotation.Platform> r0 = org.bytedeco.javacpp.annotation.Platform.class
            boolean r1 = r2.isAnnotationPresent(r0)
            if (r1 == 0) goto La7
            java.lang.annotation.Annotation r0 = r2.getAnnotation(r0)
            org.bytedeco.javacpp.annotation.Platform r0 = (org.bytedeco.javacpp.annotation.Platform) r0
            java.lang.String[] r1 = r0.pragma()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.define()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.exclude()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.include()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.cinclude()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.includepath()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.includeresource()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.compiler()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.linkpath()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.linkresource()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.link()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.frameworkpath()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.framework()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.preloadresource()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.preloadpath()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.preload()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.resourcepath()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String[] r1 = r0.resource()
            int r1 = r1.length
            if (r1 > 0) goto Lad
            java.lang.String r0 = r0.library()
            int r0 = r0.length()
            if (r0 <= 0) goto La7
            goto Lad
        La7:
            java.lang.Class r2 = r2.getEnclosingClass()
            goto L0
        Lad:
            return r2
    }

    public static org.bytedeco.javacpp.Pointer getJavaVM() {
            org.bytedeco.javacpp.Pointer r0 = org.bytedeco.javacpp.Loader.Helper.getJavaVM()
            return r0
    }

    public static synchronized java.util.Map<java.lang.String, java.lang.String> getLoadedLibraries() {
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            monitor-enter(r0)
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lc
            java.util.Map<java.lang.String, java.lang.String> r2 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> Lc
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r0)
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
    }

    public static java.lang.String getPlatform() {
            java.lang.String r0 = org.bytedeco.javacpp.Loader.PLATFORM
            return r0
    }

    public static java.io.File getTempDir() {
            java.io.File r0 = org.bytedeco.javacpp.Loader.tempDir
            if (r0 != 0) goto L3a
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "java.io.tmpdir"
            java.lang.String r1 = java.lang.System.getProperty(r1)
            r0.<init>(r1)
            r1 = 0
        L10:
            r2 = 1000(0x3e8, float:1.401E-42)
            if (r1 >= r2) goto L3a
            java.io.File r2 = new java.io.File
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "javacpp"
            r3.<init>(r4)
            long r4 = java.lang.System.nanoTime()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r0, r3)
            boolean r3 = r2.mkdir()
            if (r3 == 0) goto L37
            org.bytedeco.javacpp.Loader.tempDir = r2
            r2.deleteOnExit()
            goto L3a
        L37:
            int r1 = r1 + 1
            goto L10
        L3a:
            java.io.File r0 = org.bytedeco.javacpp.Loader.tempDir
            return r0
    }

    public static java.lang.String getVersion() throws java.io.IOException {
            java.lang.String r0 = "org.bytedeco"
            java.lang.String r1 = "javacpp"
            java.lang.String r0 = getVersion(r0, r1)
            return r0
    }

    public static java.lang.String getVersion(java.lang.String r1, java.lang.String r2) throws java.io.IOException {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.lang.String r1 = getVersion(r1, r2, r0)
            return r1
    }

    public static java.lang.String getVersion(java.lang.String r5, java.lang.String r6, java.lang.Class r7) throws java.io.IOException {
            java.lang.String r0 = "Unable to close resource : "
            java.util.Properties r1 = new java.util.Properties
            r1.<init>()
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.String r2 = "META-INF/maven/"
            java.lang.String r3 = "/"
            java.lang.String r4 = "/pom.properties"
            java.lang.String r5 = J3.C1344j.e(r2, r5, r3, r6, r4)
            java.io.InputStream r5 = r7.getResourceAsStream(r5)
            if (r5 != 0) goto L1d
            r5 = 0
            return r5
        L1d:
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L26 java.lang.NoSuchMethodError -> L28
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L26 java.lang.NoSuchMethodError -> L28
            r1.load(r6)     // Catch: java.lang.Throwable -> L26 java.lang.NoSuchMethodError -> L28
            goto L2b
        L26:
            r6 = move-exception
            goto L4c
        L28:
            r1.load(r5)     // Catch: java.lang.Throwable -> L26
        L2b:
            java.lang.String r6 = "version"
            java.lang.String r6 = r1.getProperty(r6)     // Catch: java.lang.Throwable -> L26
            r5.close()     // Catch: java.io.IOException -> L35
            goto L4b
        L35:
            r5 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r5 = r5.getMessage()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r7.error(r5)
        L4b:
            return r6
        L4c:
            r5.close()     // Catch: java.io.IOException -> L50
            goto L66
        L50:
            r5 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r5 = r5.getMessage()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            r7.error(r5)
        L66:
            throw r6
    }

    public static boolean isLoadLibraries() {
            java.lang.String r0 = "org.bytedeco.javacpp.loadlibraries"
            java.lang.String r1 = "true"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r2 = "org.bytedeco.javacpp.loadLibraries"
            java.lang.String r0 = java.lang.System.getProperty(r2, r0)
            java.lang.String r0 = r0.toLowerCase()
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L2f
            java.lang.String r1 = "t"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L2f
            java.lang.String r1 = ""
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            r0 = 0
            return r0
        L2f:
            r0 = 1
            return r0
    }

    public static java.lang.String load() {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.util.Properties r1 = loadProperties()
            boolean r2 = org.bytedeco.javacpp.Loader.pathsFirst
            java.lang.String r0 = load(r0, r1, r2)
            return r0
    }

    public static java.lang.String load(java.lang.Class r2) {
            java.util.Properties r0 = loadProperties()
            boolean r1 = org.bytedeco.javacpp.Loader.pathsFirst
            java.lang.String r2 = load(r2, r0, r1)
            return r2
    }

    public static java.lang.String load(java.lang.Class r2, java.lang.String r3) {
            java.util.Properties r0 = loadProperties()
            boolean r1 = org.bytedeco.javacpp.Loader.pathsFirst
            java.lang.String r2 = load(r2, r0, r1, r3)
            return r2
    }

    public static java.lang.String load(java.lang.Class r1, java.util.Properties r2, boolean r3) {
            r0 = 0
            java.lang.String r1 = load(r1, r2, r3, r0)
            return r1
    }

    public static java.lang.String load(java.lang.Class r22, java.util.Properties r23, boolean r24, java.lang.String r25) {
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            boolean r4 = isLoadLibraries()
            if (r4 == 0) goto L10
            if (r0 != 0) goto L14
        L10:
            r17 = 0
            goto L45f
        L14:
            java.lang.String r4 = "platform.extension"
            java.lang.String r6 = r1.getProperty(r4)
            r7 = 0
            r8 = 1
            if (r6 != 0) goto L20
            r6 = r8
            goto L21
        L20:
            r6 = r7
        L21:
            boolean r6 = checkPlatform(r0, r1, r6)
            java.lang.String r9 = "platform"
            if (r6 == 0) goto L43f
            java.lang.Class r6 = getEnclosingClass(r0)
            org.bytedeco.javacpp.ClassProperties r10 = loadProperties(r6, r1, r8)
            java.lang.String r11 = "global"
            java.util.List r11 = r10.get(r11)
            boolean r12 = r11.isEmpty()
            if (r12 == 0) goto L66
            java.util.List r12 = r10.getInheritedClasses()
            if (r12 == 0) goto L5f
            java.util.List r12 = r10.getInheritedClasses()
            java.util.Iterator r12 = r12.iterator()
        L4b:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L5f
            java.lang.Object r13 = r12.next()
            java.lang.Class r13 = (java.lang.Class) r13
            java.lang.String r13 = r13.getName()
            r11.add(r13)
            goto L4b
        L5f:
            java.lang.String r12 = r6.getName()
            r11.add(r12)
        L66:
            java.lang.String r12 = r0.getName()
            boolean r12 = r11.contains(r12)
            if (r12 != 0) goto L77
            java.lang.String r0 = r0.getName()
            r11.add(r0)
        L77:
            java.util.Iterator r0 = r11.iterator()
        L7b:
            boolean r11 = r0.hasNext()
            java.lang.String r12 = ": "
            if (r11 == 0) goto Ldc
            java.lang.Object r11 = r0.next()
            java.lang.String r11 = (java.lang.String) r11
            org.bytedeco.javacpp.tools.Logger r13 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.ClassNotFoundException -> La6
            boolean r14 = r13.isDebugEnabled()     // Catch: java.lang.ClassNotFoundException -> La6
            if (r14 == 0) goto La8
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> La6
            r14.<init>()     // Catch: java.lang.ClassNotFoundException -> La6
            java.lang.String r15 = "Loading class "
            r14.append(r15)     // Catch: java.lang.ClassNotFoundException -> La6
            r14.append(r11)     // Catch: java.lang.ClassNotFoundException -> La6
            java.lang.String r14 = r14.toString()     // Catch: java.lang.ClassNotFoundException -> La6
            r13.debug(r14)     // Catch: java.lang.ClassNotFoundException -> La6
            goto La8
        La6:
            r0 = move-exception
            goto Lb0
        La8:
            java.lang.ClassLoader r13 = r6.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> La6
            java.lang.Class.forName(r11, r8, r13)     // Catch: java.lang.ClassNotFoundException -> La6
            goto L7b
        Lb0:
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger
            boolean r2 = r1.isDebugEnabled()
            if (r2 == 0) goto Lcf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to load class "
            r2.<init>(r3)
            r2.append(r11)
            r2.append(r12)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.debug(r2)
        Lcf:
            java.lang.NoClassDefFoundError r1 = new java.lang.NoClassDefFoundError
            java.lang.String r2 = r0.toString()
            r1.<init>(r2)
            r1.initCause(r0)
            throw r1
        Ldc:
            boolean r0 = org.bytedeco.javacpp.Loader.cacheLibraries     // Catch: java.io.IOException -> Lf0
            if (r0 == 0) goto Led
            boolean r0 = org.bytedeco.javacpp.Loader.findLibraries     // Catch: java.io.IOException -> Lf0
            if (r0 == 0) goto Led
            java.io.File r0 = getCacheDir()     // Catch: java.io.IOException -> Lf0
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> Lf0
            goto Lee
        Led:
            r0 = 0
        Lee:
            r11 = r0
            goto Lf1
        Lf0:
            r11 = 0
        Lf1:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.String r0 = "platform.preload"
            java.util.List r0 = r10.get(r0)
            r13.addAll(r0)
            java.lang.String r0 = "platform.link"
            java.util.List r0 = r10.get(r0)
            r13.addAll(r0)
            java.util.Iterator r16 = r13.iterator()
            r5 = 0
            r17 = 0
        L119:
            boolean r0 = r16.hasNext()
            if (r0 == 0) goto L1b5
            java.lang.Object r0 = r16.next()
            java.lang.String r0 = (java.lang.String) r0
            r18 = r8
            java.lang.String r8 = "!"
            boolean r8 = r0.endsWith(r8)     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            if (r8 == 0) goto L140
            int r8 = r0.length()     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            int r8 = r8 + (-1)
            java.lang.String r0 = r0.substring(r7, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            r8 = r18
            goto L141
        L13c:
            r0 = move-exception
            r5 = r0
            goto L1a7
        L140:
            r8 = r7
        L141:
            java.util.Map<java.lang.String, java.net.URL[]> r7 = org.bytedeco.javacpp.Loader.foundLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.lang.Object r7 = r7.get(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.net.URL[] r7 = (java.net.URL[]) r7     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            if (r7 != 0) goto L15d
            boolean r20 = org.bytedeco.javacpp.Loader.findLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            if (r20 == 0) goto L15d
            r22 = r7
            java.util.Map<java.lang.String, java.net.URL[]> r7 = org.bytedeco.javacpp.Loader.foundLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            r20 = r8
            java.net.URL[] r8 = findLibrary(r6, r10, r0, r2)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            r7.put(r0, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            goto L163
        L15d:
            r22 = r7
            r20 = r8
            r8 = r22
        L163:
            if (r22 == 0) goto L16c
            int r7 = r8.length     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            if (r7 <= 0) goto L169
            goto L16c
        L169:
            r7 = r17
            goto L17c
        L16c:
            int r7 = r14.size()     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.lang.String[] r7 = new java.lang.String[r7]     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.lang.Object[] r7 = r14.toArray(r7)     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.lang.String[] r7 = (java.lang.String[]) r7     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            java.lang.String r7 = loadLibrary(r6, r8, r0, r7)     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
        L17c:
            if (r7 == 0) goto L191
            java.io.File r8 = new java.io.File     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            r8.<init>(r7)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            boolean r8 = r8.exists()     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            if (r8 == 0) goto L191
            r14.add(r7)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
            if (r20 == 0) goto L191
            r15.add(r7)     // Catch: java.lang.UnsatisfiedLinkError -> L13c
        L191:
            if (r11 == 0) goto L1a7
            if (r7 == 0) goto L1a7
            boolean r8 = r7.startsWith(r11)     // Catch: java.lang.UnsatisfiedLinkError -> L1aa
            if (r8 == 0) goto L1a7
            r22 = r13
            r8 = 0
            java.lang.String[] r13 = new java.lang.String[r8]     // Catch: java.lang.UnsatisfiedLinkError -> L1a4
            createLibraryLink(r7, r10, r0, r13)     // Catch: java.lang.UnsatisfiedLinkError -> L1a4
            goto L1ae
        L1a4:
            r0 = move-exception
        L1a5:
            r5 = r0
            goto L1ae
        L1a7:
            r22 = r13
            goto L1ae
        L1aa:
            r0 = move-exception
            r22 = r13
            goto L1a5
        L1ae:
            r13 = r22
            r8 = r18
            r7 = 0
            goto L119
        L1b5:
            r18 = r8
            r22 = r13
            java.lang.String r0 = "platform.executable"
            java.util.List r0 = r10.get(r0)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            int r8 = r0.size()
            if (r8 != 0) goto L1d5
            if (r3 != 0) goto L1cd
            goto L1d5
        L1cd:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "executable specified for class which does not have any executables"
            r0.<init>(r1)
            throw r0
        L1d5:
            int r8 = r0.size()
            java.lang.String r13 = "#"
            if (r8 <= 0) goto L38b
            java.lang.String r1 = r10.getProperty(r9)
            java.util.List r2 = r10.get(r4)
            r8 = 0
            java.lang.String[] r4 = new java.lang.String[r8]
            java.lang.Object[] r2 = r2.toArray(r4)
            java.lang.String[] r2 = (java.lang.String[]) r2
            java.lang.String r4 = "platform.executable.prefix"
            java.lang.String r5 = ""
            java.lang.String r4 = r10.getProperty(r4, r5)
            java.lang.String r9 = "platform.executable.suffix"
            java.lang.String r9 = r10.getProperty(r9, r5)
            java.lang.StringBuilder r11 = G3.f.c(r4)
            java.lang.Object r14 = r0.get(r8)
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r8 = J3.B.a(r11, r14, r9)
            java.lang.String r11 = "platform.library.path"
            java.lang.String r11 = r10.getProperty(r11, r5)
            int r14 = r11.length()     // Catch: java.lang.Throwable -> L243
            if (r14 <= 0) goto L252
            java.util.Iterator r14 = r22.iterator()     // Catch: java.lang.Throwable -> L243
        L21a:
            boolean r15 = r14.hasNext()     // Catch: java.lang.Throwable -> L243
            if (r15 == 0) goto L252
            java.lang.Object r15 = r14.next()     // Catch: java.lang.Throwable -> L243
            java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L243
            r22 = r5
            r5 = r18
            java.net.URL[] r15 = findLibrary(r6, r10, r15, r5)     // Catch: java.lang.Throwable -> L243
            int r5 = r15.length     // Catch: java.lang.Throwable -> L243
            r20 = r0
            r0 = 0
        L232:
            if (r0 >= r5) goto L24b
            r21 = r15[r0]     // Catch: java.lang.Throwable -> L243
            r23 = r0
            java.io.File r0 = cacheResource(r21)     // Catch: java.lang.Throwable -> L243
            if (r0 == 0) goto L246
            r5 = 1
            r0.setExecutable(r5)     // Catch: java.lang.Throwable -> L243
            goto L24b
        L243:
            r0 = move-exception
            goto L34f
        L246:
            r21 = r5
            int r0 = r23 + 1
            goto L232
        L24b:
            r5 = r22
            r0 = r20
            r18 = 1
            goto L21a
        L252:
            r20 = r0
            r22 = r5
            java.util.Iterator r0 = r20.iterator()     // Catch: java.lang.Throwable -> L243
        L25a:
            boolean r5 = r0.hasNext()     // Catch: java.lang.Throwable -> L243
            if (r5 == 0) goto L368
            java.lang.Object r5 = r0.next()     // Catch: java.lang.Throwable -> L243
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L243
            java.lang.String[] r10 = r5.split(r13)     // Catch: java.lang.Throwable -> L243
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243
            r14.<init>()     // Catch: java.lang.Throwable -> L243
            r14.append(r4)     // Catch: java.lang.Throwable -> L243
            r19 = 0
            r15 = r10[r19]     // Catch: java.lang.Throwable -> L243
            r14.append(r15)     // Catch: java.lang.Throwable -> L243
            r14.append(r9)     // Catch: java.lang.Throwable -> L243
            java.lang.String r8 = r14.toString()     // Catch: java.lang.Throwable -> L243
            int r14 = r10.length     // Catch: java.lang.Throwable -> L243
            r15 = 1
            if (r14 <= r15) goto L299
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243
            r14.<init>()     // Catch: java.lang.Throwable -> L243
            r14.append(r4)     // Catch: java.lang.Throwable -> L243
            r10 = r10[r15]     // Catch: java.lang.Throwable -> L243
            r14.append(r10)     // Catch: java.lang.Throwable -> L243
            r14.append(r9)     // Catch: java.lang.Throwable -> L243
            java.lang.String r10 = r14.toString()     // Catch: java.lang.Throwable -> L243
            goto L29b
        L299:
            r10 = r17
        L29b:
            int r14 = r2.length     // Catch: java.lang.Throwable -> L243
            r18 = 1
            int r14 = r14 + (-1)
        L2a0:
            r15 = -1
            if (r14 < r15) goto L344
            if (r14 < 0) goto L2a8
            r16 = r2[r14]     // Catch: java.lang.Throwable -> L243
            goto L2aa
        L2a8:
            r16 = r22
        L2aa:
            int r20 = r11.length()     // Catch: java.lang.Throwable -> L243
            java.lang.String r15 = "/"
            r23 = r0
            if (r20 <= 0) goto L2c6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.<init>()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.append(r15)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.append(r11)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r24 = r1
            goto L2de
        L2c6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.<init>()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.append(r1)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r24 = r1
            if (r16 != 0) goto L2d5
            r1 = r22
            goto L2d7
        L2d5:
            r1 = r16
        L2d7:
            r0.append(r1)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
        L2de:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r1.<init>()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r1.append(r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r1.append(r15)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r1.append(r8)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.net.URL r0 = findResource(r6, r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            if (r0 == 0) goto L33b
            if (r10 == 0) goto L329
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r15.<init>()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r15.append(r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r15.append(r13)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r15.append(r10)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r15.toString()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            boolean r0 = r0.contains(r13)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            if (r0 != 0) goto L328
            java.lang.Class<java.net.URL> r0 = java.net.URL.class
            java.lang.String r15 = "ref"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r15)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r15 = 1
            r0.setAccessible(r15)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r0.set(r1, r10)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
        L328:
            r0 = r1
        L329:
            java.io.File r0 = cacheResource(r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            if (r0 == 0) goto L33b
            r15 = 1
            r0.setExecutable(r15)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            r7.put(r5, r0)     // Catch: java.lang.Throwable -> L243 java.lang.Throwable -> L243 java.lang.Throwable -> L243
            goto L349
        L33b:
            r15 = 1
            int r14 = r14 + (-1)
            r0 = r23
            r1 = r24
            goto L2a0
        L344:
            r23 = r0
            r24 = r1
            r15 = 1
        L349:
            r0 = r23
            r1 = r24
            goto L25a
        L34f:
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Could not extract executable "
            r2.<init>(r4)
            r2.append(r8)
            r2.append(r12)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.error(r0)
        L368:
            if (r3 == 0) goto L372
            java.lang.Object r0 = r7.get(r3)
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            goto L38a
        L372:
            int r0 = r7.size()
            if (r0 <= 0) goto L388
            java.util.Collection r0 = r7.values()
            java.util.Iterator r0 = r0.iterator()
            java.lang.Object r0 = r0.next()
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            goto L38a
        L388:
            r5 = r17
        L38a:
            return r5
        L38b:
            r16 = -1
            r3 = r16
        L38f:
            java.lang.String r0 = "platform.library"
            java.lang.String r0 = r10.getProperty(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r3 < 0) goto L3af
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r4.<init>()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r4.append(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r4.append(r13)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r4.append(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r4.append(r3)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.String r0 = r4.toString()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            goto L3af
        L3ad:
            r0 = move-exception
            goto L406
        L3af:
            java.util.Map<java.lang.String, java.net.URL[]> r4 = org.bytedeco.javacpp.Loader.foundLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.net.URL[] r4 = (java.net.URL[]) r4     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r4 != 0) goto L3c7
            boolean r7 = org.bytedeco.javacpp.Loader.findLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r7 == 0) goto L3c7
            java.util.Map<java.lang.String, java.net.URL[]> r7 = org.bytedeco.javacpp.Loader.foundLibraries     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.net.URL[] r8 = findLibrary(r6, r10, r0, r2)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            r7.put(r0, r8)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            goto L3c8
        L3c7:
            r8 = r4
        L3c8:
            if (r4 == 0) goto L3d1
            int r4 = r8.length     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r4 <= 0) goto L3ce
            goto L3d1
        L3ce:
            r4 = r17
            goto L3e1
        L3d1:
            int r4 = r14.size()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.Object[] r4 = r14.toArray(r4)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.String r4 = loadLibrary(r6, r8, r0, r4)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
        L3e1:
            if (r11 == 0) goto L3f1
            if (r4 == 0) goto L3f1
            boolean r7 = r4.startsWith(r11)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r7 == 0) goto L3f1
            r8 = 0
            java.lang.String[] r7 = new java.lang.String[r8]     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            createLibraryLink(r4, r10, r0, r7)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
        L3f1:
            java.util.Iterator r0 = r15.iterator()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
        L3f5:
            boolean r7 = r0.hasNext()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            if (r7 == 0) goto L405
            java.lang.Object r7 = r0.next()     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            loadGlobal(r7)     // Catch: java.lang.UnsatisfiedLinkError -> L3ad
            goto L3f5
        L405:
            return r4
        L406:
            r4 = r0
        L407:
            if (r4 == 0) goto L42b
            boolean r7 = r4 instanceof java.lang.UnsatisfiedLinkError
            if (r7 == 0) goto L41d
            java.lang.String r7 = r4.getMessage()
            java.lang.String r8 = "already loaded in another classloader"
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L41d
            int r3 = r3 + 1
            goto L38f
        L41d:
            java.lang.Throwable r7 = r4.getCause()
            if (r7 == r4) goto L428
            java.lang.Throwable r4 = r4.getCause()
            goto L407
        L428:
            r4 = r17
            goto L407
        L42b:
            if (r5 == 0) goto L436
            java.lang.Throwable r2 = r0.getCause()
            if (r2 != 0) goto L436
            r0.initCause(r5)
        L436:
            r8 = 0
            boolean r1 = checkPlatform(r6, r1, r8)
            if (r1 != 0) goto L43e
            return r17
        L43e:
            throw r0
        L43f:
            java.lang.UnsatisfiedLinkError r2 = new java.lang.UnsatisfiedLinkError
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Platform \""
            r3.<init>(r4)
            java.lang.String r1 = r1.getProperty(r9)
            r3.append(r1)
            java.lang.String r1 = "\" not supported by "
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L45f:
            return r17
    }

    public static java.lang.String load(boolean r2) {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.util.Properties r1 = loadProperties()
            java.lang.String r2 = load(r0, r1, r2)
            return r2
    }

    public static java.lang.String[] load(java.lang.Class... r1) {
            r0 = 1
            java.lang.String[] r1 = load(r1, r0)
            return r1
    }

    public static java.lang.String[] load(java.lang.Class[] r9, boolean r10) {
            int r0 = r9.length
            java.lang.String[] r0 = new java.lang.String[r0]
            java.util.Properties r1 = loadProperties()
            r2 = 0
            r3 = r2
        L9:
            int r4 = r9.length
            if (r3 >= r4) goto L83
            r4 = r9[r3]
            java.lang.Class r5 = getEnclosingClass(r4)
            if (r5 == r4) goto L15
            goto L80
        L15:
            org.bytedeco.javacpp.ClassProperties r5 = loadProperties(r4, r1, r2)
            boolean r5 = r5.isLoaded()
            if (r5 != 0) goto L20
            goto L80
        L20:
            r5 = 1
            org.bytedeco.javacpp.ClassProperties r5 = loadProperties(r4, r1, r5)
            boolean r5 = r5.isLoaded()
            if (r5 != 0) goto L41
            if (r10 == 0) goto L80
            org.bytedeco.javacpp.tools.Logger r5 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Could not load platform properties for "
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.warn(r4)
            goto L80
        L41:
            if (r10 == 0) goto L5c
            org.bytedeco.javacpp.tools.Logger r5 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Loading "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            r6.append(r4)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r5.info(r6)     // Catch: java.lang.Throwable -> L5a
            goto L5c
        L5a:
            r5 = move-exception
            goto L63
        L5c:
            java.lang.String r5 = load(r4)     // Catch: java.lang.Throwable -> L5a
            r0[r3] = r5     // Catch: java.lang.Throwable -> L5a
            goto L80
        L63:
            if (r10 == 0) goto L80
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Could not load "
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = ": "
            r7.append(r4)
            r7.append(r5)
            java.lang.String r4 = r7.toString()
            r6.warn(r4)
        L80:
            int r3 = r3 + 1
            goto L9
        L83:
            return r0
    }

    public static void loadGlobal(java.lang.String r0) {
            org.bytedeco.javacpp.Loader.Helper.loadGlobal(r0)
            return
    }

    public static java.lang.String loadLibrary(java.lang.Class<?> r0, java.lang.String r1, java.lang.String... r2) {
            java.net.URL[] r0 = findResources(r0, r1)     // Catch: java.io.IOException -> L9
            java.lang.String r0 = loadLibrary(r0, r1, r2)     // Catch: java.io.IOException -> L9
            return r0
        L9:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public static synchronized java.lang.String loadLibrary(java.lang.Class<?> r22, java.net.URL[] r23, java.lang.String r24, java.lang.String... r25) {
            r1 = r22
            r0 = r24
            r2 = r25
            java.lang.Class<org.bytedeco.javacpp.Loader> r3 = org.bytedeco.javacpp.Loader.class
            monitor-enter(r3)
            boolean r4 = isLoadLibraries()     // Catch: java.lang.Throwable -> L21
            r5 = 0
            if (r4 != 0) goto L12
            monitor-exit(r3)
            return r5
        L12:
            java.lang.String r4 = ":"
            boolean r4 = r0.startsWith(r4)     // Catch: java.lang.Throwable -> L21
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L24
            java.lang.String r0 = r0.substring(r6)     // Catch: java.lang.Throwable -> L21
            goto L36
        L21:
            r0 = move-exception
            goto L500
        L24:
            java.lang.String r4 = ":"
            boolean r4 = r0.contains(r4)     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L36
            java.lang.String r4 = ":"
            int r4 = r0.indexOf(r4)     // Catch: java.lang.Throwable -> L21
            java.lang.String r0 = r0.substring(r7, r4)     // Catch: java.lang.Throwable -> L21
        L36:
            java.lang.String r4 = "!"
            boolean r4 = r0.endsWith(r4)     // Catch: java.lang.Throwable -> L21
            if (r4 == 0) goto L4a
            int r4 = r0.length()     // Catch: java.lang.Throwable -> L21
            int r4 = r4 - r6
            java.lang.String r0 = r0.substring(r7, r4)     // Catch: java.lang.Throwable -> L21
            r8 = r6
        L48:
            r4 = r0
            goto L4c
        L4a:
            r8 = r7
            goto L48
        L4c:
            java.lang.String r0 = "#"
            java.lang.String[] r0 = r4.split(r0)     // Catch: java.lang.Throwable -> L21
            r9 = r0[r7]     // Catch: java.lang.Throwable -> L21
            int r10 = r0.length     // Catch: java.lang.Throwable -> L21
            if (r10 <= r6) goto L61
            r10 = r0[r6]     // Catch: java.lang.Throwable -> L21
            int r10 = r10.length()     // Catch: java.lang.Throwable -> L21
            if (r10 <= 0) goto L61
            r9 = r0[r6]     // Catch: java.lang.Throwable -> L21
        L61:
            java.util.Map<java.lang.String, java.lang.String> r0 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get(r9)     // Catch: java.lang.Throwable -> L21
            r10 = r0
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Throwable -> L21
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.push(r1)     // Catch: java.lang.Throwable -> L21
            if (r23 == 0) goto L7a
            r11 = r23
            goto L7d
        L7a:
            java.net.URL[] r0 = new java.net.URL[r7]     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L476 java.lang.UnsatisfiedLinkError -> L47a
            r11 = r0
        L7d:
            int r12 = r11.length     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L476 java.lang.UnsatisfiedLinkError -> L47a
            r14 = r5
            r13 = r7
        L80:
            if (r13 >= r12) goto L341
            r0 = r11[r13]     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5
            java.net.URI r15 = r0.toURI()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5
            r16 = r5
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> L9c
            r5.<init>(r15)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> L9c
            r20 = r8
            r21 = r10
            goto L229
        L95:
            r0 = move-exception
            goto L4f4
        L98:
            r0 = move-exception
            r5 = r14
            goto L4bf
        L9c:
            boolean r5 = org.bytedeco.javacpp.Loader.cacheLibraries     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r5 == 0) goto La9
            java.io.File r0 = cacheResource(r0, r10)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            goto Lab
        La5:
            r0 = move-exception
            r5 = r14
            goto L47e
        La9:
            r0 = r16
        Lab:
            if (r0 == 0) goto Lb0
            r18 = r7
            goto Le3
        Lb0:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lcb java.lang.Throwable -> Lcf
            java.net.URI r5 = new java.net.URI     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lcb java.lang.Throwable -> Lcf
            java.lang.String r6 = r15.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lcb java.lang.Throwable -> Lcf
            r18 = r7
            java.lang.String r7 = "#"
            java.lang.String[] r6 = r6.split(r7)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9 java.lang.Throwable -> Ld1
            r6 = r6[r18]     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9 java.lang.Throwable -> Ld1
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9 java.lang.Throwable -> Ld1
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9 java.lang.Throwable -> Ld1
            goto Le3
        Lc9:
            r0 = move-exception
            goto Le5
        Lcb:
            r0 = move-exception
            r18 = r7
            goto Le5
        Lcf:
            r18 = r7
        Ld1:
            java.lang.String r0 = r15.getPath()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9
            if (r0 == 0) goto Le1
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9
            java.lang.String r5 = r15.getPath()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Exception -> Lc9
            goto Le3
        Le1:
            r0 = r16
        Le3:
            r5 = r0
            goto L10b
        Le5:
            org.bytedeco.javacpp.tools.Logger r5 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            boolean r6 = r5.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r6 == 0) goto L109
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r6.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r7 = "Failed to access "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r6.append(r15)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r7 = ": "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r6.append(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5.debug(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
        L109:
            r5 = r16
        L10b:
            if (r5 == 0) goto L221
            if (r2 == 0) goto L221
            java.io.File r6 = r5.getParentFile()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            int r7 = r2.length     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r15 = r18
        L116:
            if (r15 >= r7) goto L221
            r0 = r2[r15]     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.io.File r0 = r2.getParentFile()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            boolean r19 = org.bytedeco.javacpp.Loader.canCreateSymbolicLink     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r19 == 0) goto L205
            if (r0 == 0) goto L205
            boolean r0 = r0.equals(r6)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r0 != 0) goto L205
            r23 = r5
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r0 = r2.getName()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5.<init>(r6, r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.nio.file.Path r0 = r5.toPath()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1d2
            java.nio.file.Path r0 = r0.normalize()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1d2
            java.nio.file.Path r19 = r2.toPath()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1d2
            r24 = r6
            java.nio.file.Path r6 = r19.normalize()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ce
            boolean r19 = r5.exists()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ce
            if (r19 == 0) goto L16c
            boolean r19 = java.nio.file.Files.isSymbolicLink(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L16f
            if (r19 == 0) goto L16c
            r19 = r7
            java.nio.file.Path r7 = java.nio.file.Files.readSymbolicLink(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L165
            boolean r7 = r7.equals(r6)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L165
            if (r7 != 0) goto L20b
            goto L173
        L165:
            r0 = move-exception
        L166:
            r20 = r8
            r21 = r10
            goto L1d6
        L16c:
            r19 = r7
            goto L173
        L16f:
            r0 = move-exception
            r19 = r7
            goto L166
        L173:
            boolean r7 = r6.isAbsolute()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ca
            if (r7 == 0) goto L20b
            boolean r7 = r6.equals(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ca
            if (r7 != 0) goto L20b
            r20 = r8
            r7 = r18
            java.nio.file.LinkOption[] r8 = new java.nio.file.LinkOption[r7]     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            java.nio.file.Path r7 = r6.toRealPath(r8)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            boolean r7 = r7.equals(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            if (r7 != 0) goto L20d
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            boolean r8 = r7.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            if (r8 == 0) goto L1be
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            r8.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1ba
            r21 = r10
            java.lang.String r10 = "Creating symbolic link "
            r8.append(r10)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            r8.append(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            java.lang.String r10 = " to "
            r8.append(r10)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            r8.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            r7.debug(r8)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            goto L1c0
        L1b6:
            r0 = move-exception
        L1b7:
            r18 = 0
            goto L1d6
        L1ba:
            r0 = move-exception
        L1bb:
            r21 = r10
            goto L1b7
        L1be:
            r21 = r10
        L1c0:
            r5.delete()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            r7 = 0
            java.nio.file.attribute.FileAttribute[] r8 = new java.nio.file.attribute.FileAttribute[r7]     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            java.nio.file.Files.createSymbolicLink(r0, r6, r8)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> L1b6
            goto L20f
        L1ca:
            r0 = move-exception
        L1cb:
            r20 = r8
            goto L1bb
        L1ce:
            r0 = move-exception
        L1cf:
            r19 = r7
            goto L1cb
        L1d2:
            r0 = move-exception
            r24 = r6
            goto L1cf
        L1d6:
            org.bytedeco.javacpp.Loader.canCreateSymbolicLink = r18     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            boolean r7 = r6.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r7 == 0) goto L20f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r7.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r8 = "Failed to create symbolic link "
            r7.append(r8)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r7.append(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r5 = " to "
            r7.append(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r7.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r2 = ": "
            r7.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r7.append(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r6.debug(r0)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            goto L20f
        L205:
            r23 = r5
            r24 = r6
            r19 = r7
        L20b:
            r20 = r8
        L20d:
            r21 = r10
        L20f:
            int r15 = r15 + 1
            r5 = r23
            r6 = r24
            r2 = r25
            r7 = r19
            r8 = r20
            r10 = r21
            r18 = 0
            goto L116
        L221:
            r23 = r5
            r20 = r8
            r21 = r10
            r5 = r23
        L229:
            if (r21 == 0) goto L238
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.pop()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return r21
        L238:
            if (r5 == 0) goto L333
            boolean r0 = r5.exists()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r0 == 0) goto L333
            java.lang.String r2 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            boolean r5 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            if (r5 == 0) goto L265
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r6 = "Loading "
            r5.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r0.debug(r5)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            goto L265
        L261:
            r0 = move-exception
            r14 = r0
            goto L30a
        L265:
            java.util.Map<java.lang.String, java.lang.String> r0 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r0.put(r9, r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            if (r1 == 0) goto L2f5
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.ClassLoader r5 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            if (r0 == r5) goto L2f5
            java.lang.Class<java.lang.Runtime> r0 = java.lang.Runtime.class
            java.lang.String r5 = "load0"
            java.lang.Class<java.lang.Class> r6 = java.lang.Class.class
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            java.lang.Class[] r6 = new java.lang.Class[]{r6, r7}     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r5, r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            r5 = 1
            r0.setAccessible(r5)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            java.lang.Object[] r6 = new java.lang.Object[]{r1, r2}     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            r0.invoke(r5, r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261 java.lang.reflect.InvocationTargetException -> L298 java.lang.Throwable -> L2d3
            goto L2f8
        L298:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getTargetException()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            boolean r5 = r0 instanceof java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            if (r5 != 0) goto L2d0
            org.bytedeco.javacpp.tools.Logger r5 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r6.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r7 = "Unable to load the library "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r6.append(r9)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r7 = " within the ClassLoader scope of "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r7 = r1.getName()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r7 = " because: "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r6.append(r0)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.warn(r0)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            goto L2f5
        L2d0:
            java.lang.UnsatisfiedLinkError r0 = (java.lang.UnsatisfiedLinkError) r0     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            throw r0     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
        L2d3:
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r6 = "Unable to load the library "
            r5.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.append(r9)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r6 = " within the ClassLoader scope of "
            r5.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r6 = r1.getName()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r5.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
            r0.warn(r5)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
        L2f5:
            java.lang.System.load(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
        L2f8:
            if (r20 == 0) goto L2fd
            loadGlobal(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.UnsatisfiedLinkError -> L261
        L2fd:
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.pop()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return r2
        L30a:
            java.util.Map<java.lang.String, java.lang.String> r0 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r0.remove(r9)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            boolean r5 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r5 == 0) goto L333
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r6 = "Failed to load "
            r5.append(r6)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r2 = ": "
            r5.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5.append(r14)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r0.debug(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
        L333:
            int r13 = r13 + 1
            r2 = r25
            r5 = r16
            r8 = r20
            r10 = r21
            r6 = 1
            r7 = 0
            goto L80
        L341:
            r16 = r5
            r21 = r10
            if (r21 == 0) goto L354
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.pop()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return r21
        L354:
            java.lang.String r0 = r4.trim()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r2 = "#"
            boolean r0 = r0.endsWith(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            if (r0 != 0) goto L469
            if (r14 != 0) goto L37f
            java.lang.UnsatisfiedLinkError r0 = new java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r2.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r5 = "Could not find "
            r2.append(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r2.append(r4)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r5 = " in class, module, and library paths."
            r2.append(r5)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L95 java.lang.UnsatisfiedLinkError -> L98 java.lang.Throwable -> La5 java.lang.Throwable -> La5
            r5 = r0
            goto L380
        L37f:
            r5 = r14
        L380:
            java.lang.String r0 = "#"
            java.lang.String[] r0 = r4.split(r0)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r7 = 0
            r0 = r0[r7]     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r2 = "@"
            java.lang.String[] r0 = r0.split(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r0 = r0[r7]     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r2 = "!"
            boolean r2 = r0.endsWith(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            if (r2 == 0) goto L3a5
            int r2 = r0.length()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r17 = 1
            int r2 = r2 + (-1)
            java.lang.String r0 = r0.substring(r7, r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
        L3a5:
            r2 = r0
            goto L3ad
        L3a7:
            r0 = move-exception
            goto L47e
        L3aa:
            r0 = move-exception
            goto L4bf
        L3ad:
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            boolean r6 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            if (r6 == 0) goto L3c9
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r7 = "Loading library "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r0.debug(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
        L3c9:
            java.util.Map<java.lang.String, java.lang.String> r0 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r0.put(r9, r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            if (r1 == 0) goto L459
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.ClassLoader r6 = r1.getClassLoader()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            if (r0 == r6) goto L459
            java.lang.Class<java.lang.Runtime> r0 = java.lang.Runtime.class
            java.lang.String r6 = "loadLibrary0"
            java.lang.Class<java.lang.Class> r7 = java.lang.Class.class
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            java.lang.Class[] r7 = new java.lang.Class[]{r7, r8}     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r6, r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            r6 = 1
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2}     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            r0.invoke(r6, r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa java.lang.reflect.InvocationTargetException -> L3fc java.lang.Throwable -> L437
            goto L45c
        L3fc:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getTargetException()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            boolean r6 = r0 instanceof java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            if (r6 != 0) goto L434
            org.bytedeco.javacpp.tools.Logger r6 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r7.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r8 = "Unable to load the library "
            r7.append(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r7.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r8 = " within the ClassLoader scope of "
            r7.append(r8)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r7.append(r1)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r1 = " because: "
            r7.append(r1)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r7.append(r0)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.warn(r0)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            goto L459
        L434:
            java.lang.UnsatisfiedLinkError r0 = (java.lang.UnsatisfiedLinkError) r0     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            throw r0     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
        L437:
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.<init>()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r7 = "Unable to load the library "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.append(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r7 = " within the ClassLoader scope of "
            r6.append(r7)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r6.append(r1)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
            r0.warn(r1)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
        L459:
            java.lang.System.loadLibrary(r2)     // Catch: java.lang.Throwable -> L95 java.lang.Throwable -> L3a7 java.lang.Throwable -> L3a7 java.lang.UnsatisfiedLinkError -> L3aa
        L45c:
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.pop()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return r2
        L469:
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.Throwable -> L21
            r0.pop()     // Catch: java.lang.Throwable -> L21
            monitor-exit(r3)
            return r16
        L476:
            r0 = move-exception
            r16 = r5
            goto L47e
        L47a:
            r0 = move-exception
            r16 = r5
            goto L4bf
        L47e:
            java.util.Map<java.lang.String, java.lang.String> r1 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L95
            r1.remove(r9)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L48e
            java.lang.Throwable r1 = r0.getCause()     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L48e
            r0.initCause(r5)     // Catch: java.lang.Throwable -> L95
        L48e:
            java.lang.UnsatisfiedLinkError r1 = new java.lang.UnsatisfiedLinkError     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Throwable -> L95
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L95
            r1.initCause(r0)     // Catch: java.lang.Throwable -> L95
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95
            boolean r2 = r0.isDebugEnabled()     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L4be
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r2.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.String r5 = "Failed to extract for "
            r2.append(r5)     // Catch: java.lang.Throwable -> L95
            r2.append(r4)     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = ": "
            r2.append(r4)     // Catch: java.lang.Throwable -> L95
            r2.append(r1)     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L95
            r0.debug(r2)     // Catch: java.lang.Throwable -> L95
        L4be:
            throw r1     // Catch: java.lang.Throwable -> L95
        L4bf:
            java.util.Map<java.lang.String, java.lang.String> r1 = org.bytedeco.javacpp.Loader.loadedLibraries     // Catch: java.lang.Throwable -> L95
            r1.remove(r9)     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L4cf
            java.lang.Throwable r1 = r0.getCause()     // Catch: java.lang.Throwable -> L95
            if (r1 != 0) goto L4cf
            r0.initCause(r5)     // Catch: java.lang.Throwable -> L95
        L4cf:
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L95
            boolean r2 = r1.isDebugEnabled()     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L4f3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L95
            r2.<init>()     // Catch: java.lang.Throwable -> L95
            java.lang.String r5 = "Failed to load for "
            r2.append(r5)     // Catch: java.lang.Throwable -> L95
            r2.append(r4)     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = ": "
            r2.append(r4)     // Catch: java.lang.Throwable -> L95
            r2.append(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L95
            r1.debug(r2)     // Catch: java.lang.Throwable -> L95
        L4f3:
            throw r0     // Catch: java.lang.Throwable -> L95
        L4f4:
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r1 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.Throwable -> L21
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L21
            java.util.Deque r1 = (java.util.Deque) r1     // Catch: java.lang.Throwable -> L21
            r1.pop()     // Catch: java.lang.Throwable -> L21
            throw r0     // Catch: java.lang.Throwable -> L21
        L500:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L21
            throw r0
    }

    public static java.lang.String loadLibrary(java.lang.String r1, java.lang.String... r2) {
            r0 = 2
            java.lang.Class r0 = getCallerClass(r0)
            java.lang.String r1 = loadLibrary(r0, r1, r2)
            return r1
    }

    public static java.lang.String loadLibrary(java.net.URL[] r1, java.lang.String r2, java.lang.String... r3) {
            r0 = 0
            java.lang.String r1 = loadLibrary(r0, r1, r2, r3)
            return r1
    }

    public static java.util.Properties loadProperties() {
            r0 = 0
            java.util.Properties r0 = loadProperties(r0)
            return r0
    }

    public static java.util.Properties loadProperties(java.lang.String r6, java.lang.String r7) {
            java.lang.String r0 = "Unable to close resource : "
            if (r7 != 0) goto L6
            java.lang.String r7 = "generic"
        L6:
            java.util.Properties r1 = new java.util.Properties
            r1.<init>()
            java.lang.String r2 = "platform"
            r1.put(r2, r6)
            java.lang.String r2 = "platform.path.separator"
            java.lang.String r3 = java.io.File.pathSeparator
            r1.put(r2, r3)
            java.lang.String r2 = "/"
            java.lang.String r2 = java.lang.System.mapLibraryName(r2)
            r3 = 47
            int r3 = r2.indexOf(r3)
            r4 = 0
            java.lang.String r4 = r2.substring(r4, r3)
            java.lang.String r5 = "platform.library.prefix"
            r1.put(r5, r4)
            int r3 = r3 + 1
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = "platform.library.suffix"
            r1.put(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "properties/"
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = ".properties"
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.Class<org.bytedeco.javacpp.Loader> r4 = org.bytedeco.javacpp.Loader.class
            java.io.InputStream r2 = r4.getResourceAsStream(r2)
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L5a java.lang.NoSuchMethodError -> L5d java.lang.Exception -> L7f
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L5a java.lang.NoSuchMethodError -> L5d java.lang.Exception -> L7f
            r1.load(r5)     // Catch: java.lang.Throwable -> L5a java.lang.NoSuchMethodError -> L5d java.lang.Exception -> L7f
            goto L60
        L5a:
            r6 = move-exception
            goto L153
        L5d:
            r1.load(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L7f
        L60:
            if (r2 == 0) goto L104
            r2.close()     // Catch: java.io.IOException -> L67
            goto L104
        L67:
            r6 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
        L6f:
            java.lang.String r6 = r6.getMessage()
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r7.error(r6)
            goto L104
        L7f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L5a
            r5.append(r7)     // Catch: java.lang.Throwable -> L5a
            r5.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r5.toString()     // Catch: java.lang.Throwable -> L5a
            java.io.InputStream r6 = r4.getResourceAsStream(r6)     // Catch: java.lang.Throwable -> L5a
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L9b java.lang.NoSuchMethodError -> L9d java.lang.Exception -> Lda
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L9b java.lang.NoSuchMethodError -> L9d java.lang.Exception -> Lda
            r1.load(r7)     // Catch: java.lang.Throwable -> L9b java.lang.NoSuchMethodError -> L9d java.lang.Exception -> Lda
            goto La0
        L9b:
            r7 = move-exception
            goto Lbd
        L9d:
            r1.load(r6)     // Catch: java.lang.Throwable -> L9b java.lang.Exception -> Lda
        La0:
            if (r6 == 0) goto Lf4
            r6.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> La6
            goto Lf4
        La6:
            r6 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L5a
            r3.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L5a
        Lb9:
            r7.error(r6)     // Catch: java.lang.Throwable -> L5a
            goto Lf4
        Lbd:
            if (r6 == 0) goto Ld9
            r6.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> Lc3
            goto Ld9
        Lc3:
            r6 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L5a
            r3.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L5a
            r1.error(r6)     // Catch: java.lang.Throwable -> L5a
        Ld9:
            throw r7     // Catch: java.lang.Throwable -> L5a
        Lda:
            if (r6 == 0) goto Lf4
            r6.close()     // Catch: java.lang.Throwable -> L5a java.io.IOException -> Le0
            goto Lf4
        Le0:
            r6 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.getMessage()     // Catch: java.lang.Throwable -> L5a
            r3.append(r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L5a
            goto Lb9
        Lf4:
            if (r2 == 0) goto L104
            r2.close()     // Catch: java.io.IOException -> Lfa
            goto L104
        Lfa:
            r6 = move-exception
            org.bytedeco.javacpp.tools.Logger r7 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            goto L6f
        L104:
            java.util.Properties r6 = java.lang.System.getProperties()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L110:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L152
            java.lang.Object r7 = r6.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r0 = r7.getKey()
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto L110
            java.lang.Object r0 = r7.getValue()
            boolean r0 = r0 instanceof java.lang.String
            if (r0 == 0) goto L110
            java.lang.Object r0 = r7.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r0 == 0) goto L110
            if (r7 == 0) goto L110
            java.lang.String r2 = "org.bytedeco.javacpp.platform."
            boolean r2 = r0.startsWith(r2)
            if (r2 == 0) goto L110
            java.lang.String r2 = "platform."
            int r2 = r0.indexOf(r2)
            java.lang.String r0 = r0.substring(r2)
            r1.put(r0, r7)
            goto L110
        L152:
            return r1
        L153:
            if (r2 == 0) goto L16f
            r2.close()     // Catch: java.io.IOException -> L159
            goto L16f
        L159:
            r7 = move-exception
            org.bytedeco.javacpp.tools.Logger r1 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.String r7 = r7.getMessage()
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r1.error(r7)
        L16f:
            throw r6
    }

    public static java.util.Properties loadProperties(boolean r2) {
            java.lang.String r0 = getPlatform()
            if (r2 != 0) goto L19
            java.util.Properties r2 = org.bytedeco.javacpp.Loader.platformProperties
            if (r2 == 0) goto L19
            java.lang.String r1 = "platform"
            java.lang.String r2 = r2.getProperty(r1)
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L19
            java.util.Properties r2 = org.bytedeco.javacpp.Loader.platformProperties
            return r2
        L19:
            r2 = 0
            java.util.Properties r2 = loadProperties(r0, r2)
            org.bytedeco.javacpp.Loader.platformProperties = r2
            return r2
    }

    public static org.bytedeco.javacpp.ClassProperties loadProperties(java.lang.Class r1, java.util.Properties r2, boolean r3) {
            org.bytedeco.javacpp.ClassProperties r0 = new org.bytedeco.javacpp.ClassProperties
            r0.<init>(r2)
            if (r1 == 0) goto La
            r0.load(r1, r3)
        La:
            return r0
    }

    public static org.bytedeco.javacpp.ClassProperties loadProperties(java.lang.Class[] r3, java.util.Properties r4, boolean r5) {
            org.bytedeco.javacpp.ClassProperties r0 = new org.bytedeco.javacpp.ClassProperties
            r0.<init>(r4)
            if (r3 == 0) goto L13
            int r4 = r3.length
            r1 = 0
        L9:
            if (r1 >= r4) goto L13
            r2 = r3[r1]
            r0.load(r2, r5)
            int r1 = r1 + 1
            goto L9
        L13:
            return r0
    }

    public static org.bytedeco.javacpp.Pointer newGlobalRef(java.lang.Object r0) {
            org.bytedeco.javacpp.Pointer r0 = org.bytedeco.javacpp.Loader.Helper.newGlobalRef(r0)
            return r0
    }

    public static int offsetof(java.lang.Class<? extends org.bytedeco.javacpp.Pointer> r2, java.lang.String r3) {
            java.util.WeakHashMap<java.lang.Class<? extends org.bytedeco.javacpp.Pointer>, java.util.HashMap<java.lang.String, java.lang.Integer>> r0 = org.bytedeco.javacpp.Loader.memberOffsets
            java.lang.Object r0 = r0.get(r2)
            java.util.HashMap r0 = (java.util.HashMap) r0
        L8:
            if (r0 != 0) goto L23
            java.lang.Class r1 = r2.getSuperclass()
            if (r1 == 0) goto L23
            java.lang.Class r2 = r2.getSuperclass()
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            java.lang.Class r2 = r2.asSubclass(r0)
            java.util.WeakHashMap<java.lang.Class<? extends org.bytedeco.javacpp.Pointer>, java.util.HashMap<java.lang.String, java.lang.Integer>> r0 = org.bytedeco.javacpp.Loader.memberOffsets
            java.lang.Object r0 = r0.get(r2)
            java.util.HashMap r0 = (java.util.HashMap) r0
            goto L8
        L23:
            java.lang.Object r2 = r0.get(r3)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
    }

    public static java.lang.Class putMemberOffset(java.lang.String r3, java.lang.String r4, int r5) throws java.lang.ClassNotFoundException {
            java.lang.ThreadLocal<java.util.Deque<java.lang.Class<?>>> r0 = org.bytedeco.javacpp.Loader.classStack     // Catch: java.lang.ClassNotFoundException -> L31
            java.lang.Object r0 = r0.get()     // Catch: java.lang.ClassNotFoundException -> L31
            java.util.Deque r0 = (java.util.Deque) r0     // Catch: java.lang.ClassNotFoundException -> L31
            java.lang.Object r0 = r0.peek()     // Catch: java.lang.ClassNotFoundException -> L31
            java.lang.Class r0 = (java.lang.Class) r0     // Catch: java.lang.ClassNotFoundException -> L31
            r1 = 47
            r2 = 46
            java.lang.String r3 = r3.replace(r1, r2)     // Catch: java.lang.ClassNotFoundException -> L31
            if (r0 == 0) goto L1d
        L18:
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L31
            goto L20
        L1d:
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            goto L18
        L20:
            r1 = 0
            java.lang.Class r3 = java.lang.Class.forName(r3, r1, r0)     // Catch: java.lang.ClassNotFoundException -> L31
            if (r4 == 0) goto L30
            java.lang.Class<org.bytedeco.javacpp.Pointer> r0 = org.bytedeco.javacpp.Pointer.class
            java.lang.Class r0 = r3.asSubclass(r0)     // Catch: java.lang.ClassNotFoundException -> L31
            putMemberOffset(r0, r4, r5)     // Catch: java.lang.ClassNotFoundException -> L31
        L30:
            return r3
        L31:
            r3 = move-exception
            org.bytedeco.javacpp.tools.Logger r4 = org.bytedeco.javacpp.Loader.logger
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Loader.putMemberOffset(): "
            r5.<init>(r0)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.warn(r3)
            r3 = 0
            return r3
    }

    public static synchronized void putMemberOffset(java.lang.Class<? extends org.bytedeco.javacpp.Pointer> r3, java.lang.String r4, int r5) {
            java.lang.Class<org.bytedeco.javacpp.Loader> r0 = org.bytedeco.javacpp.Loader.class
            monitor-enter(r0)
            java.util.WeakHashMap<java.lang.Class<? extends org.bytedeco.javacpp.Pointer>, java.util.HashMap<java.lang.String, java.lang.Integer>> r1 = org.bytedeco.javacpp.Loader.memberOffsets     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L19
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L1b
            java.util.WeakHashMap<java.lang.Class<? extends org.bytedeco.javacpp.Pointer>, java.util.HashMap<java.lang.String, java.lang.Integer>> r1 = org.bytedeco.javacpp.Loader.memberOffsets     // Catch: java.lang.Throwable -> L19
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L19
            r2.<init>()     // Catch: java.lang.Throwable -> L19
            r1.put(r3, r2)     // Catch: java.lang.Throwable -> L19
            r1 = r2
            goto L1b
        L19:
            r3 = move-exception
            goto L24
        L1b:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L19
            r1.put(r4, r3)     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)
            return
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
    }

    public static int sizeof(java.lang.Class<? extends org.bytedeco.javacpp.Pointer> r1) {
            java.lang.String r0 = "sizeof"
            int r1 = offsetof(r1, r0)
            return r1
    }

    public static int totalChips() {
            int r0 = org.bytedeco.javacpp.Loader.Helper.totalChips()
            return r0
    }

    public static int totalCores() {
            int r0 = org.bytedeco.javacpp.Loader.Helper.totalCores()
            return r0
    }

    public static int totalProcessors() {
            int r0 = org.bytedeco.javacpp.Loader.Helper.totalProcessors()
            return r0
    }
}
