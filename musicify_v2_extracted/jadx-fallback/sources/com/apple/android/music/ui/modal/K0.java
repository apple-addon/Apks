package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer f50710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.Window f50711b;

    public K0(java.lang.Integer r1, android.view.Window r2) {
            r0 = this;
            r0.<init>()
            r0.f50710a = r1
            r0.f50711b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            java.lang.Integer r0 = r1.f50710a
            if (r0 == 0) goto Ld
            int r0 = r0.intValue()
            android.view.Window r1 = r1.f50711b
            r1.setSoftInputMode(r0)
        Ld:
            return
    }
}
