package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class t extends wk.l {
    public t() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // wk.l
    public final void a(wk.z r3) {
            r2 = this;
            java.lang.String r2 = "path"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = java.lang.Thread.interrupted()
            if (r2 != 0) goto L31
            java.io.File r2 = r3.o()
            boolean r0 = r2.delete()
            if (r0 != 0) goto L30
            boolean r2 = r2.exists()
            if (r2 != 0) goto L1c
            goto L30
        L1c:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to delete "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
        L30:
            return
        L31:
            java.io.InterruptedIOException r2 = new java.io.InterruptedIOException
            java.lang.String r3 = "interrupted"
            r2.<init>(r3)
            throw r2
    }

    @Override // wk.l
    public final java.util.List<wk.z> d(wk.z r5) {
            r4 = this;
            java.lang.String r4 = "dir"
            kotlin.jvm.internal.l.g(r5, r4)
            java.io.File r4 = r5.o()
            java.lang.String[] r0 = r4.list()
            if (r0 != 0) goto L3d
            boolean r4 = r4.exists()
            if (r4 != 0) goto L29
            java.io.FileNotFoundException r4 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "no such file: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L29:
            java.io.IOException r4 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to list "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L3d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r1 = r0.length
            r2 = 0
        L44:
            if (r2 >= r1) goto L55
            r3 = r0[r2]
            kotlin.jvm.internal.l.d(r3)
            wk.z r3 = r5.n(r3)
            r4.add(r3)
            int r2 = r2 + 1
            goto L44
        L55:
            p042bi.s.O(r4)
            return r4
    }

    @Override // wk.l
    public wk.C6721k f(wk.z r10) {
            r9 = this;
            java.lang.String r9 = "path"
            kotlin.jvm.internal.l.g(r10, r9)
            java.io.File r9 = r10.o()
            boolean r1 = r9.isFile()
            boolean r2 = r9.isDirectory()
            long r3 = r9.lastModified()
            long r5 = r9.length()
            if (r1 != 0) goto L2f
            if (r2 != 0) goto L2f
            r7 = 0
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 != 0) goto L2f
            int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r10 != 0) goto L2f
            boolean r9 = r9.exists()
            if (r9 != 0) goto L2f
            r9 = 0
            return r9
        L2f:
            wk.k r0 = new wk.k
            java.lang.Long r9 = java.lang.Long.valueOf(r5)
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            r5 = 0
            r7 = 0
            r3 = 0
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // wk.l
    public final wk.AbstractC6720j g(wk.z r3) {
            r2 = this;
            java.lang.String r2 = "file"
            kotlin.jvm.internal.l.g(r3, r2)
            wk.s r2 = new wk.s
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile
            java.io.File r3 = r3.o()
            java.lang.String r1 = "r"
            r0.<init>(r3, r1)
            r2.<init>(r0)
            return r2
    }

    @Override // wk.l
    public final wk.G h(wk.z r2) {
            r1 = this;
            java.lang.String r1 = "file"
            kotlin.jvm.internal.l.g(r2, r1)
            java.io.File r1 = r2.o()
            java.util.logging.Logger r2 = wk.w.f82450a
            java.io.FileOutputStream r2 = new java.io.FileOutputStream
            r0 = 0
            r2.<init>(r1, r0)
            wk.y r1 = new wk.y
            wk.J r0 = new wk.J
            r0.<init>()
            r1.<init>(r2, r0)
            return r1
    }

    @Override // wk.l
    public final wk.I i(wk.z r2) {
            r1 = this;
            java.lang.String r1 = "file"
            kotlin.jvm.internal.l.g(r2, r1)
            java.io.File r1 = r2.o()
            java.util.logging.Logger r2 = wk.w.f82450a
            wk.r r2 = new wk.r
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r1)
            wk.J$a r1 = wk.J.f82393d
            r2.<init>(r0, r1)
            return r2
    }

    public void j(wk.z r3, wk.z r4) {
            r2 = this;
            java.lang.String r2 = "source"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "target"
            kotlin.jvm.internal.l.g(r4, r2)
            java.io.File r2 = r3.o()
            java.io.File r0 = r4.o()
            boolean r2 = r2.renameTo(r0)
            if (r2 == 0) goto L19
            return
        L19:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to move "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " to "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "JvmSystemFileSystem"
            return r0
    }
}
