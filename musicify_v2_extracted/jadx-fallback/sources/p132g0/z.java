package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58454c;

    public /* synthetic */ z(p132g0.B r1, android.graphics.drawable.Drawable r2, int r3) {
            r0 = this;
            r3 = 0
            r0.f58452a = r3
            r0.<init>()
            r0.f58453b = r1
            r0.f58454c = r2
            return
    }

    public /* synthetic */ z(p251m0.q r2, Nj.G r3) {
            r1 = this;
            r0 = 1
            r1.f58452a = r0
            r1.<init>()
            r1.f58453b = r2
            r1.f58454c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f58452a
            switch(r0) {
                case 0: goto L38;
                default: goto L5;
            }
        L5:
            r1 = r9
            d0.a r1 = (p068d0.a) r1
            r2 = r10
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r9 = r8.f58453b
            m0.q r9 = (p251m0.q) r9
            boolean r3 = r9.m()
            l0.m1 r10 = r9.f64740a
            k0.b r0 = r10.d()
            java.lang.CharSequence r4 = r0.f61738c
            k0.b r10 = r10.d()
            long r5 = r10.f61739d
            r6 = r5
            z1.W r5 = new z1.W
            r5.<init>(r6)
            m0.F r7 = new m0.F
            java.lang.Object r8 = r8.f58454c
            Nj.G r8 = (Nj.G) r8
            r7.<init>(r9, r8, r2)
            p0.s r6 = r9.f64747h
            p311p0.C5642z.a(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L38:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            r10 = 49
            int r10 = com.apple.android.music.library3.librarypin.o.m(r10)
            java.lang.Object r0 = r8.f58454c
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            java.lang.Object r8 = r8.f58453b
            g0.B r8 = (p132g0.B) r8
            r8.a(r0, r9, r10)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
