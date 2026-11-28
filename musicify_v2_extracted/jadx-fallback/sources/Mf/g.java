package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Mf.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mf.p f12491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mf.t f12492b;

    public g(Mf.p r1, Mf.t r2) {
            r0 = this;
            r0.<init>()
            r0.f12491a = r1
            r0.f12492b = r2
            return
    }

    @Override // Mf.b
    public final Ve.k a(Mf.u r9) {
            r8 = this;
            r0 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L20
            Mf.t r3 = r8.f12492b     // Catch: java.lang.NumberFormatException -> L19
            long r4 = r9.f12522a     // Catch: java.lang.NumberFormatException -> L19
            long r6 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L19
            Mf.s r2 = new Mf.s     // Catch: java.lang.NumberFormatException -> L19
            r2.<init>(r3, r4, r6)     // Catch: java.lang.NumberFormatException -> L19
            Ve.F r8 = Ve.n.e(r2)     // Catch: java.lang.NumberFormatException -> L19
            return r8
        L19:
            r0 = move-exception
            r8 = r0
            Ve.F r8 = Ve.n.d(r8)
            return r8
        L20:
            long r3 = r9.f12522a
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            Mf.p r1 = r8.f12491a
            Rf.B r2 = r1.f12511a
            java.lang.String r5 = "warmUpIntegrityToken(%s)"
            r2.b(r5, r0)
            Ve.l r2 = new Ve.l
            r2.<init>()
            Mf.j r0 = new Mf.j
            r5 = r2
            r0.<init>(r1, r2, r3, r5)
            Rf.d r1 = r1.f12515e
            r1.getClass()
            Rf.E r3 = new Rf.E
            r3.<init>(r1, r2, r2, r0)
            android.os.Handler r0 = r1.a()
            r0.post(r3)
            Mf.f r0 = new Mf.f
            r0.<init>()
            r0.f12489a = r8
            r0.f12490b = r9
            Ve.F r8 = r2.f24187a
            Ve.k r8 = r8.p(r0)
            return r8
    }
}
