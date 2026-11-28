package com.apple.android.music.listennow;

/* JADX INFO: renamed from: com.apple.android.music.listennow.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3756f implements com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f45229b;

    public /* synthetic */ C3756f(boolean r1, int r2) {
            r0 = this;
            r0.f45228a = r2
            r0.f45229b = r1
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.g0
    public final void d(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f45228a
            com.apple.android.music.x0 r2 = (com.apple.android.music.C4193x0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            boolean r1 = r1.f45229b
            switch(r0) {
                case 0: goto Lf;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.listennow.ListenNowUnsubscribedEpoxyController.c(r1, r2, r3)
            return
        Lf:
            com.apple.android.music.listennow.ListenNowEpoxyController.t(r1, r2, r3)
            return
    }
}
