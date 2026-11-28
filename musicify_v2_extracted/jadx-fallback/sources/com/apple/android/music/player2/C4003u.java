package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4003u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f47470b;

    public /* synthetic */ C4003u(int r2) {
            r1 = this;
            r0 = 1
            r1.f47469a = r0
            r1.<init>()
            r1.f47470b = r2
            return
    }

    public /* synthetic */ C4003u(int r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f47469a = r2
            r0.<init>()
            r0.f47470b = r1
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f47469a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            switch(r0) {
                case 0: goto L14;
                default: goto L9;
            }
        L9:
            int r3 = r3.intValue()
            int r1 = r1.f47470b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorViewPreviewKt.a(r1, r2, r3)
            return r1
        L14:
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            int r1 = r1.f47470b
            com.apple.android.music.player2.C4004v.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
