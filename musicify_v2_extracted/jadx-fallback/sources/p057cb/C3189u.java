package p057cb;

/* JADX INFO: renamed from: cb.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3189u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f37145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f37146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f37148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f37151h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f37152j;

    public /* synthetic */ C3189u(java.lang.String r2, p308oi.l r3, java.lang.String r4, O0.i r5, H0.h r6, p024b0.T0 r7, int r8, int r9) {
            r1 = this;
            r0 = 0
            r1.f37144a = r0
            r1.<init>()
            r1.f37149f = r2
            r1.f37151h = r3
            r1.f37150g = r4
            r1.f37145b = r5
            r1.f37146c = r6
            r1.f37152j = r7
            r1.f37147d = r8
            r1.f37148e = r9
            return
    }

    public /* synthetic */ C3189u(p308oi.a r2, O0.i r3, S1.H r4, H0.h r5, H0.h r6, H0.h r7, int r8, int r9) {
            r1 = this;
            r0 = 1
            r1.f37144a = r0
            r1.<init>()
            r1.f37149f = r2
            r1.f37145b = r3
            r1.f37150g = r4
            r1.f37146c = r5
            r1.f37151h = r6
            r1.f37152j = r7
            r1.f37147d = r8
            r1.f37148e = r9
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            r10 = this;
            int r0 = r10.f37144a
            switch(r0) {
                case 0: goto L35;
                default: goto L5;
            }
        L5:
            r7 = r11
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            int r11 = r10.f37147d
            r11 = r11 | 1
            int r8 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r11 = r10.f37152j
            r6 = r11
            H0.h r6 = (H0.h) r6
            int r9 = r10.f37148e
            java.lang.Object r11 = r10.f37149f
            r1 = r11
            oi.a r1 = (p308oi.a) r1
            O0.i r2 = r10.f37145b
            java.lang.Object r11 = r10.f37150g
            r3 = r11
            S1.H r3 = (S1.H) r3
            H0.h r4 = r10.f37146c
            ai.f r10 = r10.f37151h
            r5 = r10
            H0.h r5 = (H0.h) r5
            com.apple.android.music.ui.modal.C4116p.b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L35:
            r6 = r11
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            int r11 = r10.f37147d
            r11 = r11 | 1
            int r7 = com.apple.android.music.library3.librarypin.o.m(r11)
            java.lang.Object r11 = r10.f37152j
            r5 = r11
            b0.T0 r5 = (p024b0.T0) r5
            int r8 = r10.f37148e
            java.lang.Object r11 = r10.f37149f
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            ai.f r11 = r10.f37151h
            r1 = r11
            oi.l r1 = (p308oi.l) r1
            java.lang.Object r11 = r10.f37150g
            r2 = r11
            java.lang.String r2 = (java.lang.String) r2
            O0.i r3 = r10.f37145b
            H0.h r4 = r10.f37146c
            p057cb.C3197y.c(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
