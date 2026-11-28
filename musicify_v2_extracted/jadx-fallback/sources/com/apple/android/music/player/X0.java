package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC5977k9 f46291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f46292b;

    public X0(p338q8.AbstractC5977k9 r1, boolean r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f46291a = r1
            r0.f46292b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            q8.k9 r0 = r2.f46291a
            java.lang.Boolean r1 = r0.f72802c0
            boolean r2 = r2.f46292b
            if (r1 == 0) goto L10
            boolean r1 = r1.booleanValue()
            if (r1 == r2) goto Lf
            goto L10
        Lf:
            return
        L10:
            int r1 = com.apple.android.music.player.V0.f46246D
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.p0(r2)
            return
    }
}
