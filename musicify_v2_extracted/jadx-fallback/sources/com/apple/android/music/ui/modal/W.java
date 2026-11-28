package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50806b;

    public /* synthetic */ W(p506z0.InterfaceC7000t0 r1, int r2) {
            r0 = this;
            r0.f50805a = r2
            r0.f50806b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f50805a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            U0.d r2 = (U0.d) r2
            z0.t0 r1 = r1.f50806b
            r1.setValue(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 == 0) goto L1a
            java.lang.Object r2 = p042bi.n.S(r2)
            java.lang.String r2 = (java.lang.String) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r2 == 0) goto L28
            int r0 = r2.length()
            if (r0 <= 0) goto L28
            z0.t0 r1 = r1.f50806b
            r1.setValue(r2)
        L28:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
