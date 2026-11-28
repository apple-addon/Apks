package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4346c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f52272b;

    public /* synthetic */ C4346c(int r1, p308oi.a r2) {
            r0 = this;
            r0.f52271a = r1
            r0.f52272b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f52271a
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            oi.a r1 = r1.f52272b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Ld:
            oi.a r1 = r1.f52272b
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.ui.components.AppleDialogKt.j(r1)
            return r1
    }
}
