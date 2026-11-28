package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50796b;

    public /* synthetic */ U0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f50795a = r2
            r0.f50796b = r1
            r0.<init>()
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            int r0 = r1.f50795a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f50796b
            p1.r0 r1 = (p312p1.C5680r0) r1
            p1.t0 r1 = r1.f68027b
            r1.invoke()
            return
        Lf:
            java.lang.Object r1 = r1.f50796b
            p1.a1 r1 = (p312p1.InterfaceC5645a1) r1
            if (r1 == 0) goto L18
            r1.b()
        L18:
            return
    }
}
