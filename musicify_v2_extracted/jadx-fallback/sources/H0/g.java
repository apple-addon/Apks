package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f5933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f5934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5939h;

    public /* synthetic */ g(H0.h r2, java.lang.String r3, java.lang.Boolean r4, N.d r5, java.lang.Object r6, java.lang.Object r7, int r8) {
            r1 = this;
            r0 = 0
            r1.f5932a = r0
            r1.<init>()
            r1.f5933b = r2
            r1.f5935d = r3
            r1.f5936e = r4
            r1.f5937f = r5
            r1.f5938g = r6
            r1.f5939h = r7
            r1.f5934c = r8
            return
    }

    public /* synthetic */ g(O0.i r2, p435v7.F r3, H0.h r4, H0.h r5, H0.h r6, H0.h r7, int r8) {
            r1 = this;
            r0 = 1
            r1.f5932a = r0
            r1.<init>()
            r1.f5935d = r2
            r1.f5936e = r3
            r1.f5933b = r4
            r1.f5937f = r5
            r1.f5938g = r6
            r1.f5939h = r7
            r1.f5934c = r8
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            int r0 = r9.f5932a
            switch(r0) {
                case 0: goto L36;
                default: goto L5;
            }
        L5:
            r7 = r10
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            int r10 = r9.f5934c
            r10 = r10 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r10)
            java.lang.Object r10 = r9.f5936e
            r2 = r10
            v7.F r2 = (p435v7.F) r2
            H0.h r3 = r9.f5933b
            java.lang.Object r10 = r9.f5937f
            r4 = r10
            H0.h r4 = (H0.h) r4
            java.lang.Object r10 = r9.f5938g
            r5 = r10
            H0.h r5 = (H0.h) r5
            java.lang.Object r10 = r9.f5939h
            r6 = r10
            H0.h r6 = (H0.h) r6
            java.lang.Object r9 = r9.f5935d
            r1 = r9
            O0.i r1 = (O0.i) r1
            p435v7.E.j(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L36:
            r6 = r10
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            int r10 = r9.f5934c
            int r10 = com.apple.android.music.library3.librarypin.o.m(r10)
            r7 = r10 | 1
            java.lang.Object r10 = r9.f5936e
            r2 = r10
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.Object r5 = r9.f5939h
            H0.h r0 = r9.f5933b
            java.lang.Object r10 = r9.f5935d
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r10 = r9.f5937f
            r3 = r10
            N.d r3 = (N.d) r3
            java.lang.Object r4 = r9.f5938g
            r0.d(r1, r2, r3, r4, r5, r6, r7)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
