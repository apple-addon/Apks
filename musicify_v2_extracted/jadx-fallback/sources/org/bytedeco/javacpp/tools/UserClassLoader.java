package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class UserClassLoader extends java.net.URLClassLoader {
    private java.util.List<java.lang.String> paths;

    public UserClassLoader() {
            r1 = this;
            r0 = 0
            java.net.URL[] r0 = new java.net.URL[r0]
            r1.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.paths = r0
            return
    }

    public UserClassLoader(java.lang.ClassLoader r2) {
            r1 = this;
            r0 = 0
            java.net.URL[] r0 = new java.net.URL[r0]
            r1.<init>(r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.paths = r2
            return
    }

    public void addPaths(java.lang.String... r11) {
            r10 = this;
            if (r11 != 0) goto L4
            goto L7e
        L4:
            int r0 = r11.length
            r1 = 0
            r2 = r1
        L7:
            if (r2 >= r0) goto L7e
            r3 = r11[r2]
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            java.lang.String r5 = r4.getName()
            java.lang.String r6 = "*"
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L54
            java.io.File r3 = r4.getParentFile()
            java.io.File[] r3 = r3.listFiles()
            int r4 = r3.length
            java.lang.String[] r4 = new java.lang.String[r4]
            int r5 = r3.length
            r6 = r1
            r7 = r6
        L2a:
            if (r6 >= r5) goto L4a
            r8 = r3[r6]
            java.lang.String r8 = r8.getPath()
            java.lang.String r9 = ".jar"
            boolean r9 = r8.endsWith(r9)
            if (r9 != 0) goto L42
            java.lang.String r9 = ".JAR"
            boolean r9 = r8.endsWith(r9)
            if (r9 == 0) goto L47
        L42:
            int r9 = r7 + 1
            r4[r7] = r8
            r7 = r9
        L47:
            int r6 = r6 + 1
            goto L2a
        L4a:
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r4, r7)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r10.addPaths(r3)
            goto L7b
        L54:
            java.util.List<java.lang.String> r5 = r10.paths
            boolean r5 = r5.contains(r3)
            if (r5 != 0) goto L7b
            boolean r5 = r4.exists()
            if (r5 != 0) goto L63
            goto L7b
        L63:
            java.util.List<java.lang.String> r5 = r10.paths
            r5.add(r3)
            java.net.URI r3 = r4.toURI()     // Catch: java.net.MalformedURLException -> L74
            java.net.URL r3 = r3.toURL()     // Catch: java.net.MalformedURLException -> L74
            r10.addURL(r3)     // Catch: java.net.MalformedURLException -> L74
            goto L7b
        L74:
            r10 = move-exception
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            r11.<init>(r10)
            throw r11
        L7b:
            int r2 = r2 + 1
            goto L7
        L7e:
            return
    }

    @Override // java.net.URLClassLoader, java.lang.ClassLoader
    public java.lang.Class<?> findClass(java.lang.String r2) throws java.lang.ClassNotFoundException {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.paths
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            java.lang.String r0 = "user.dir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.addPaths(r0)
        L15:
            java.lang.Class r1 = super.findClass(r2)
            return r1
    }

    public java.lang.String[] getPaths() {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.paths
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L15
            java.lang.String r0 = "user.dir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.addPaths(r0)
        L15:
            java.util.List<java.lang.String> r1 = r1.paths
            int r0 = r1.size()
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            return r1
    }
}
