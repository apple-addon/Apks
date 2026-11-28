package X;

/* JADX INFO: renamed from: X.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2679f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25300d;

    public /* synthetic */ C2679f(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f25297a = r4
            r0.f25298b = r1
            r0.f25299c = r2
            r0.f25300d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f25299c
            java.lang.Object r1 = r3.f25300d
            java.lang.Object r2 = r3.f25298b
            int r3 = r3.f25297a
            switch(r3) {
                case 0: goto L5b;
                case 1: goto L30;
                default: goto Lb;
            }
        Lb:
            w0.n4 r2 = (p446w0.C6461n4) r2
            x0.v<w0.o4> r3 = r2.f79432d
            oi.l<T, java.lang.Boolean> r3 = r3.f82712d
            w0.o4 r2 = p446w0.EnumC6468o4.Expanded
            java.lang.Object r3 = r3.invoke(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L2d
            w0.J2 r3 = new w0.J2
            w0.n4 r1 = (p446w0.C6461n4) r1
            r2 = 0
            r3.<init>(r1, r2)
            r1 = 3
            Nj.G r0 = (Nj.G) r0
            Nj.C1699g.c(r0, r2, r2, r3, r1)
        L2d:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L30:
            int r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment.f43318e
            com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment r2 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment) r2
            r2.getClass()
            com.apple.android.music.common.fragment.c r3 = new com.apple.android.music.common.fragment.c
            r3.<init>()
            java.util.Date r0 = (java.util.Date) r0
            if (r0 == 0) goto L42
            r3.f41541b = r0
        L42:
            I3.z r0 = new I3.z
            b0.D1 r1 = (p024b0.D1) r1
            r0.<init>(r1)
            r3.f41540a = r0
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            java.lang.Class<com.apple.android.music.common.fragment.c> r1 = com.apple.android.music.common.fragment.c.class
            java.lang.String r1 = r1.getSimpleName()
            r3.show(r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5b:
            X.C r3 = new X.C
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r2 = r2.getValue()
            oi.r r2 = (p308oi.r) r2
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            oi.l r0 = (p308oi.l) r0
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r3.<init>(r2, r0, r1)
            return r3
    }
}
