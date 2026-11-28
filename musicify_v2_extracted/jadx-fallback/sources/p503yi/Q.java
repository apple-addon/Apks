package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi.U.a f85672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p503yi.U f85673b;

    public Q(yi.U.a r1, p503yi.U r2) {
            r0 = this;
            r0.<init>()
            r0.f85672a = r1
            r0.f85673b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            yi.U$a r0 = r4.f85672a
            r0.getClass()
            vi.l<java.lang.Object>[] r1 = yi.U.a.f85679g
            r2 = 0
            r1 = r1[r2]
            yi.j0$a r0 = r0.f85680c
            java.lang.Object r0 = r0.invoke()
            Ji.f r0 = (Ji.f) r0
            r1 = 0
            if (r0 == 0) goto L22
            Xi.a r0 = r0.f9413b
            if (r0 == 0) goto L22
            Xi.a$a r2 = r0.f26433a
            Xi.a$a r3 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
            if (r2 != r3) goto L22
            java.lang.String r0 = r0.f26438f
            goto L23
        L22:
            r0 = r1
        L23:
            if (r0 == 0) goto L40
            int r2 = r0.length()
            if (r2 <= 0) goto L40
            yi.U r4 = r4.f85673b
            java.lang.Class<?> r4 = r4.f85677b
            java.lang.ClassLoader r4 = r4.getClassLoader()
            r1 = 47
            r2 = 46
            java.lang.String r0 = Gj.w.C(r0, r1, r2)
            java.lang.Class r4 = r4.loadClass(r0)
            return r4
        L40:
            return r1
    }
}
