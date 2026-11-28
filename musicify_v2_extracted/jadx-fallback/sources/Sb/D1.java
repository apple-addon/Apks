package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19400c;

    public /* synthetic */ D1(int r1, int r2, O0.i r3) {
            r0 = this;
            r1 = 0
            r0.f19398a = r1
            r0.<init>()
            r0.f19400c = r3
            r0.f19399b = r2
            return
    }

    public /* synthetic */ D1(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19398a = r2
            r0.f19400c = r3
            r0.f19399b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f19398a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L18;
                default: goto L9;
            }
        L9:
            int r3 = r3.intValue()
            java.lang.Object r0 = r1.f19400c
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter) r0
            int r1 = r1.f19399b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.e(r0, r1, r2, r3)
            return r1
        L18:
            r3.intValue()
            int r3 = r1.f19399b
            r3 = r3 | 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f19400c
            java.lang.String r1 = (java.lang.String) r1
            Vb.X.b(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L2d:
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f19400c
            O0.i r0 = (O0.i) r0
            int r1 = r1.f19399b
            Sb.E1.a(r0, r2, r3, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
