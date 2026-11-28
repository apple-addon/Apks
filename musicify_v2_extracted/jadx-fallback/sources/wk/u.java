package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends wk.t {
    public static java.lang.Long k(java.nio.file.attribute.FileTime r4) {
            long r0 = r4.toMillis()
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lf
            return r4
        Lf:
            r4 = 0
            return r4
    }

    @Override // wk.t, wk.l
    public final wk.C6721k f(wk.z r10) {
            r9 = this;
            java.lang.String r9 = "path"
            kotlin.jvm.internal.l.g(r10, r9)
            java.nio.file.Path r9 = r10.p()
            r10 = 0
            java.lang.Class<java.nio.file.attribute.BasicFileAttributes> r0 = java.nio.file.attribute.BasicFileAttributes.class
            java.nio.file.LinkOption r1 = java.nio.file.LinkOption.NOFOLLOW_LINKS     // Catch: java.lang.Throwable -> L6c
            java.nio.file.LinkOption[] r1 = new java.nio.file.LinkOption[]{r1}     // Catch: java.lang.Throwable -> L6c
            java.nio.file.attribute.BasicFileAttributes r0 = java.nio.file.Files.readAttributes(r9, r0, r1)     // Catch: java.lang.Throwable -> L6c
            boolean r1 = r0.isSymbolicLink()
            if (r1 == 0) goto L21
            java.nio.file.Path r9 = java.nio.file.Files.readSymbolicLink(r9)
            goto L22
        L21:
            r9 = r10
        L22:
            wk.k r1 = new wk.k
            boolean r2 = r0.isRegularFile()
            boolean r3 = r0.isDirectory()
            if (r9 == 0) goto L3a
            java.lang.String r4 = wk.z.f82455b
            java.lang.String r9 = r9.toString()
            wk.z r9 = wk.z.a.a(r9)
            r4 = r9
            goto L3b
        L3a:
            r4 = r10
        L3b:
            long r5 = r0.size()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.nio.file.attribute.FileTime r9 = r0.creationTime()
            if (r9 == 0) goto L4f
            java.lang.Long r9 = k(r9)
            r6 = r9
            goto L50
        L4f:
            r6 = r10
        L50:
            java.nio.file.attribute.FileTime r9 = r0.lastModifiedTime()
            if (r9 == 0) goto L5c
            java.lang.Long r9 = k(r9)
            r7 = r9
            goto L5d
        L5c:
            r7 = r10
        L5d:
            java.nio.file.attribute.FileTime r9 = r0.lastAccessTime()
            if (r9 == 0) goto L67
            java.lang.Long r10 = k(r9)
        L67:
            r8 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L6c:
            return r10
    }

    @Override // wk.t
    public final void j(wk.z r3, wk.z r4) {
            r2 = this;
            java.lang.String r2 = "source"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "target"
            kotlin.jvm.internal.l.g(r4, r2)
            java.nio.file.Path r2 = r3.p()     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            java.nio.file.Path r3 = r4.p()     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            r4 = 2
            java.nio.file.CopyOption[] r4 = new java.nio.file.CopyOption[r4]     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            java.nio.file.StandardCopyOption r0 = java.nio.file.StandardCopyOption.ATOMIC_MOVE     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            r1 = 0
            r4[r1] = r0     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            java.nio.file.StandardCopyOption r0 = java.nio.file.StandardCopyOption.REPLACE_EXISTING     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            r1 = 1
            r4[r1] = r0     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            java.nio.file.Files.move(r2, r3, r4)     // Catch: java.lang.UnsupportedOperationException -> L23 java.nio.file.NoSuchFileException -> L2b
            return
        L23:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "atomic move not supported"
            r2.<init>(r3)
            throw r2
        L2b:
            r2 = move-exception
            java.io.FileNotFoundException r3 = new java.io.FileNotFoundException
            java.lang.String r2 = r2.getMessage()
            r3.<init>(r2)
            throw r3
    }

    @Override // wk.t
    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "NioSystemFileSystem"
            return r0
    }
}
