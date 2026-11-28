package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4184y f51068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.net.Network f51070c;

    public D(com.apple.android.music.utils.C4184y r1, java.lang.String r2, android.net.Network r3) {
            r0 = this;
            r0.<init>()
            r0.f51068a = r1
            r0.f51069b = r2
            r0.f51070c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            com.apple.android.music.utils.y r0 = r5.f51068a
            android.os.Handler r1 = r0.f51468f
            r1.removeCallbacks(r5)
            android.net.Network r1 = r5.f51070c
            java.util.Objects.toString(r1)
            java.lang.String r5 = r5.f51069b
            if (r1 == 0) goto L1f
            java.lang.Thread r2 = new java.lang.Thread
            J6.g r3 = new J6.g
            r4 = 1
            r3.<init>(r1, r5, r0, r4)
            r2.<init>(r3)
            r2.start()
            return
        L1f:
            java.lang.String r1 = ""
            if (r5 != 0) goto L24
            r5 = r1
        L24:
            java.lang.String r2 = r0.f51478q
            if (r2 != 0) goto L29
            goto L2a
        L29:
            r1 = r2
        L2a:
            H7.b r2 = new H7.b
            r2.<init>(r5, r1)
            Mh.a r5 = new Mh.a
            r5.<init>(r2)
            Id.j r1 = new Id.j
            r1.<init>(r0)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            G8.w r3 = new G8.w
            r4 = 8
            r3.<init>(r0, r4)
            r2.f40435a = r3
            com.apple.android.music.common.D0$a r0 = r2.a()
            r5.j(r1, r0)
            return
    }
}
