package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClassScanner {
    final org.bytedeco.javacpp.tools.ClassFilter classFilter;
    final java.util.Collection<java.lang.Class> classes;
    final org.bytedeco.javacpp.tools.UserClassLoader loader;
    final org.bytedeco.javacpp.tools.Logger logger;

    public ClassScanner(org.bytedeco.javacpp.tools.Logger r2, java.util.Collection<java.lang.Class> r3, org.bytedeco.javacpp.tools.UserClassLoader r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public ClassScanner(org.bytedeco.javacpp.tools.Logger r1, java.util.Collection<java.lang.Class> r2, org.bytedeco.javacpp.tools.UserClassLoader r3, org.bytedeco.javacpp.tools.ClassFilter r4) {
            r0 = this;
            r0.<init>()
            r0.logger = r1
            r0.classes = r2
            r0.loader = r3
            r0.classFilter = r4
            return
    }

    public void addClass(java.lang.Class r2) {
            r1 = this;
            java.util.Collection<java.lang.Class> r0 = r1.classes
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto Ld
            java.util.Collection<java.lang.Class> r1 = r1.classes
            r1.add(r2)
        Ld:
            return
    }

    public void addClass(java.lang.String r3) throws java.lang.ClassNotFoundException, java.lang.NoClassDefFoundError {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            java.lang.String r0 = ".class"
            boolean r0 = r3.endsWith(r0)
            r1 = 0
            if (r0 == 0) goto L11
            r0 = 6
            java.lang.String r3 = J3.F.c(r0, r1, r3)
        L11:
            org.bytedeco.javacpp.tools.UserClassLoader r0 = r2.loader
            java.lang.Class r3 = java.lang.Class.forName(r3, r1, r0)
            r2.addClass(r3)
            return
    }

    public void addClassOrPackage(java.lang.String r3) throws java.io.IOException, java.lang.ClassNotFoundException, java.lang.NoClassDefFoundError {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 47
            r1 = 46
            java.lang.String r3 = r3.replace(r0, r1)
            java.lang.String r0 = ".**"
            boolean r0 = r3.endsWith(r0)
            r1 = 0
            if (r0 == 0) goto L1e
            r0 = 3
            java.lang.String r3 = J3.F.c(r0, r1, r3)
            r0 = 1
            r2.addPackage(r3, r0)
            return
        L1e:
            java.lang.String r0 = ".*"
            boolean r0 = r3.endsWith(r0)
            if (r0 == 0) goto L2f
            r0 = 2
            java.lang.String r3 = J3.F.c(r0, r1, r3)
            r2.addPackage(r3, r1)
            return
        L2f:
            r2.addClass(r3)
            return
    }

    public void addMatchingDir(java.lang.String r6, java.io.File r7, java.lang.String r8, boolean r9) throws java.lang.ClassNotFoundException, java.io.IOException, java.lang.NoClassDefFoundError {
            r5 = this;
            java.io.File[] r7 = r7.listFiles()
            java.util.Arrays.sort(r7)
            int r0 = r7.length
            r1 = 0
        L9:
            if (r1 >= r0) goto L41
            r2 = r7[r1]
            if (r6 != 0) goto L14
            java.lang.String r3 = r2.getName()
            goto L23
        L14:
            java.lang.StringBuilder r3 = G3.f.c(r6)
            java.lang.String r4 = r2.getName()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
        L23:
            boolean r4 = r2.isDirectory()
            if (r4 == 0) goto L33
            java.lang.String r4 = "/"
            java.lang.String r3 = A.c.d(r3, r4)
            r5.addMatchingDir(r3, r2, r8, r9)
            goto L3e
        L33:
            java.nio.file.Path r2 = r2.toPath()
            byte[] r2 = java.nio.file.Files.readAllBytes(r2)
            r5.addMatchingFile(r3, r8, r9, r2)
        L3e:
            int r1 = r1 + 1
            goto L9
        L41:
            return
    }

    public void addMatchingFile(java.lang.String r2, java.lang.String r3, boolean r4, byte... r5) throws java.lang.ClassNotFoundException, java.lang.NoClassDefFoundError {
            r1 = this;
            if (r2 == 0) goto L44
            java.lang.String r0 = ".class"
            boolean r0 = r2.endsWith(r0)
            if (r0 == 0) goto L44
            java.lang.String r0 = "-"
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L44
            org.bytedeco.javacpp.tools.ClassFilter r0 = r1.classFilter
            if (r0 == 0) goto L1c
            boolean r5 = r0.keep(r2, r5)
            if (r5 == 0) goto L44
        L1c:
            r5 = 47
            if (r3 == 0) goto L3b
            if (r4 == 0) goto L28
            boolean r4 = r2.startsWith(r3)
            if (r4 != 0) goto L3b
        L28:
            int r4 = r2.lastIndexOf(r5)
            int r0 = r3.lastIndexOf(r5)
            int r4 = java.lang.Math.max(r4, r0)
            r0 = 0
            boolean r3 = r2.regionMatches(r0, r3, r0, r4)
            if (r3 == 0) goto L44
        L3b:
            r3 = 46
            java.lang.String r2 = r2.replace(r5, r3)
            r1.addClass(r2)
        L44:
            return
    }

    public void addPackage(java.lang.String r18, boolean r19) throws java.io.IOException, java.lang.ClassNotFoundException, java.lang.NoClassDefFoundError {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            org.bytedeco.javacpp.tools.UserClassLoader r3 = r0.loader
            java.lang.String[] r3 = r3.getPaths()
            if (r1 == 0) goto L2e
            int r4 = r1.length()
            if (r4 <= 0) goto L2e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 46
            r6 = 47
            java.lang.String r5 = r1.replace(r5, r6)
            r4.append(r5)
            java.lang.String r5 = "/"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            goto L2f
        L2e:
            r4 = r1
        L2f:
            java.util.Collection<java.lang.Class> r5 = r0.classes
            int r5 = r5.size()
            int r6 = r3.length
            r8 = 0
        L37:
            if (r8 >= r6) goto Laf
            r9 = r3[r8]
            java.io.File r10 = new java.io.File
            r10.<init>(r9)
            boolean r9 = r10.isDirectory()
            if (r9 == 0) goto L4b
            r9 = 0
            r0.addMatchingDir(r9, r10, r4, r2)
            goto La3
        L4b:
            java.util.jar.JarFile r9 = new java.util.jar.JarFile
            r9.<init>(r10)
            java.util.Enumeration r10 = r9.entries()     // Catch: java.lang.Throwable -> L92
        L54:
            boolean r11 = r10.hasMoreElements()     // Catch: java.lang.Throwable -> L92
            if (r11 == 0) goto La0
            java.lang.Object r11 = r10.nextElement()     // Catch: java.lang.Throwable -> L92
            java.util.jar.JarEntry r11 = (java.util.jar.JarEntry) r11     // Catch: java.lang.Throwable -> L92
            java.lang.String r12 = r11.getName()     // Catch: java.lang.Throwable -> L92
            long r13 = r11.getSize()     // Catch: java.lang.Throwable -> L92
            r11.getTime()     // Catch: java.lang.Throwable -> L92
            r15 = 0
            int r15 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r15 <= 0) goto L54
            java.io.InputStream r11 = r9.getInputStream(r11)     // Catch: java.lang.Throwable -> L92
            int r13 = (int) r13
            byte[] r14 = new byte[r13]     // Catch: java.lang.Throwable -> L86
            r15 = 0
        L79:
            if (r15 >= r13) goto L89
            int r7 = r13 - r15
            int r7 = r11.read(r14, r15, r7)     // Catch: java.lang.Throwable -> L86
            if (r7 >= 0) goto L84
            goto L89
        L84:
            int r15 = r15 + r7
            goto L79
        L86:
            r0 = move-exception
            r1 = r0
            goto L95
        L89:
            r0.addMatchingFile(r12, r4, r2, r14)     // Catch: java.lang.Throwable -> L86
            if (r11 == 0) goto L54
            r11.close()     // Catch: java.lang.Throwable -> L92
            goto L54
        L92:
            r0 = move-exception
            r1 = r0
            goto La6
        L95:
            if (r11 == 0) goto L9f
            r11.close()     // Catch: java.lang.Throwable -> L9b
            goto L9f
        L9b:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch: java.lang.Throwable -> L92
        L9f:
            throw r1     // Catch: java.lang.Throwable -> L92
        La0:
            r9.close()
        La3:
            int r8 = r8 + 1
            goto L37
        La6:
            r9.close()     // Catch: java.lang.Throwable -> Laa
            goto Lae
        Laa:
            r0 = move-exception
            r1.addSuppressed(r0)
        Lae:
            throw r1
        Laf:
            java.util.Collection<java.lang.Class> r2 = r0.classes
            int r2 = r2.size()
            if (r2 != 0) goto Lc7
            if (r1 == 0) goto Lbf
            int r2 = r1.length()
            if (r2 != 0) goto Lc7
        Lbf:
            org.bytedeco.javacpp.tools.Logger r0 = r0.logger
            java.lang.String r1 = "No classes found in the unnamed package"
            r0.warn(r1)
            return
        Lc7:
            java.util.Collection<java.lang.Class> r2 = r0.classes
            int r2 = r2.size()
            if (r5 != r2) goto Ldc
            if (r1 == 0) goto Ldc
            org.bytedeco.javacpp.tools.Logger r0 = r0.logger
            java.lang.String r2 = "No classes found in package "
            java.lang.String r1 = r2.concat(r1)
            r0.warn(r1)
        Ldc:
            return
    }

    public org.bytedeco.javacpp.tools.UserClassLoader getClassLoader() {
            r0 = this;
            org.bytedeco.javacpp.tools.UserClassLoader r0 = r0.loader
            return r0
    }

    public java.util.Collection<java.lang.Class> getClasses() {
            r0 = this;
            java.util.Collection<java.lang.Class> r0 = r0.classes
            return r0
    }
}
