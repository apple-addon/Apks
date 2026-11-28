package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24419e;

    public /* synthetic */ J(W.L r1, java.lang.Object r2, int r3, java.lang.Object r4, int r5) {
            r0 = this;
            r5 = 0
            r0.f24415a = r5
            r0.<init>()
            r0.f24417c = r1
            r0.f24418d = r2
            r0.f24416b = r3
            r0.f24419e = r4
            return
    }

    public /* synthetic */ J(com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r2, p506z0.W r3, p308oi.l r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f24415a = r0
            r1.<init>()
            r1.f24417c = r2
            r1.f24418d = r3
            r1.f24419e = r4
            r1.f24416b = r5
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f24415a
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r6 = r9.intValue()
            java.lang.Object r8 = r7.f24417c
            r1 = r8
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar) r1
            java.lang.Object r8 = r7.f24418d
            r2 = r8
            z0.W r2 = (p506z0.W) r2
            java.lang.Object r8 = r7.f24419e
            r3 = r8
            oi.l r3 = (p308oi.l) r3
            int r4 = r7.f24416b
            kotlin.Unit r7 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.j(r1, r2, r3, r4, r5, r6)
            return r7
        L24:
            r4 = r8
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r9 = (java.lang.Integer) r9
            r9.getClass()
            r8 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r8)
            java.lang.Object r8 = r7.f24417c
            r0 = r8
            W.L r0 = (W.L) r0
            int r2 = r7.f24416b
            java.lang.Object r3 = r7.f24419e
            java.lang.Object r1 = r7.f24418d
            W.K.b(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
