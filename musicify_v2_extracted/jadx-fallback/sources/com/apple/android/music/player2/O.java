package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47290c;

    public /* synthetic */ O(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f47288a = r2
            r0.f47289b = r3
            r0.f47290c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ O(p108ei.e[] r2, kotlin.jvm.internal.D r3) {
            r1 = this;
            r0 = 2
            r1.f47288a = r0
            r1.<init>()
            r1.f47289b = r2
            r1.f47290c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f47288a
            switch(r0) {
                case 0: goto L40;
                case 1: goto L26;
                default: goto L5;
            }
        L5:
            kotlin.Unit r3 = (kotlin.Unit) r3
            ei.e$a r4 = (ei.e.a) r4
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = "element"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.Object r3 = r2.f47290c
            kotlin.jvm.internal.D r3 = (kotlin.jvm.internal.D) r3
            int r0 = r3.f62967a
            int r1 = r0 + 1
            r3.f62967a = r1
            java.lang.Object r2 = r2.f47289b
            ei.e[] r2 = (p108ei.e[]) r2
            r2[r0] = r4
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L26:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f47289b
            O0.i r0 = (O0.i) r0
            java.lang.Object r2 = r2.f47290c
            com.apple.android.music.ui.modal.b1 r2 = (com.apple.android.music.ui.modal.b1) r2
            com.apple.android.music.ui.modal.D.b(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L40:
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            r4 = 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            java.lang.Object r0 = r2.f47289b
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r2 = r2.f47290c
            oi.a r2 = (p308oi.a) r2
            com.apple.android.music.player2.Y.a(r0, r2, r3, r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
