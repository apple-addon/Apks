package C3;

/* JADX INFO: renamed from: C3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0983a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f1705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.File f1706b;

    /* JADX INFO: renamed from: C3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0017a extends java.io.OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.FileOutputStream f1707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1708b;

        public C0017a(java.io.File r2) throws java.io.FileNotFoundException {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f1708b = r0
                java.io.FileOutputStream r0 = new java.io.FileOutputStream
                r0.<init>(r2)
                r1.f1707a = r0
                return
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws java.io.IOException {
                r2 = this;
                java.io.FileOutputStream r0 = r2.f1707a
                boolean r1 = r2.f1708b
                if (r1 == 0) goto L7
                return
            L7:
                r1 = 1
                r2.f1708b = r1
                r2.flush()
                java.io.FileDescriptor r2 = r0.getFD()     // Catch: java.io.IOException -> L15
                r2.sync()     // Catch: java.io.IOException -> L15
                goto L1b
            L15:
                r2 = move-exception
                java.lang.String r1 = "Failed to sync file descriptor:"
                C3.C1005x.h(r1, r2)
            L1b:
                r0.close()
                return
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() throws java.io.IOException {
                r0 = this;
                java.io.FileOutputStream r0 = r0.f1707a
                r0.flush()
                return
        }

        @Override // java.io.OutputStream
        public final void write(int r1) throws java.io.IOException {
                r0 = this;
                java.io.FileOutputStream r0 = r0.f1707a
                r0.write(r1)
                return
        }

        @Override // java.io.OutputStream
        public final void write(byte[] r1) throws java.io.IOException {
                r0 = this;
                java.io.FileOutputStream r0 = r0.f1707a
                r0.write(r1)
                return
        }

        @Override // java.io.OutputStream
        public final void write(byte[] r1, int r2, int r3) throws java.io.IOException {
                r0 = this;
                java.io.FileOutputStream r0 = r0.f1707a
                r0.write(r1, r2, r3)
                return
        }
    }

    public C0983a(java.io.File r3) {
            r2 = this;
            r2.<init>()
            r2.f1705a = r3
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r3.getPath()
            r1.append(r3)
            java.lang.String r3 = ".bak"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            r2.f1706b = r0
            return
    }

    public final C3.C0983a.C0017a a() throws java.io.IOException {
            r3 = this;
            java.io.File r0 = r3.f1705a
            boolean r1 = r0.exists()
            if (r1 == 0) goto L33
            java.io.File r3 = r3.f1706b
            boolean r1 = r3.exists()
            if (r1 != 0) goto L30
            boolean r1 = r0.renameTo(r3)
            if (r1 != 0) goto L33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Couldn't rename file "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = " to backup file "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            C3.C1005x.g(r3)
            goto L33
        L30:
            r0.delete()
        L33:
            C3.a$a r3 = new C3.a$a     // Catch: java.io.FileNotFoundException -> L39
            r3.<init>(r0)     // Catch: java.io.FileNotFoundException -> L39
            return r3
        L39:
            r3 = move-exception
            java.io.File r1 = r0.getParentFile()
            java.lang.String r2 = "Couldn't create "
            if (r1 == 0) goto L59
            boolean r1 = r1.mkdirs()
            if (r1 == 0) goto L59
            C3.a$a r3 = new C3.a$a     // Catch: java.io.FileNotFoundException -> L4e
            r3.<init>(r0)     // Catch: java.io.FileNotFoundException -> L4e
            return r3
        L4e:
            r3 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = J3.G.b(r0, r2)
            r1.<init>(r0, r3)
            throw r1
        L59:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = J3.G.b(r0, r2)
            r1.<init>(r0, r3)
            throw r1
    }
}
