package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3920n extends N4.m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f46852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.c f46853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46854c;

    public C3920n(com.apple.android.music.player.fragment.AbstractC3918m r1, android.content.Context r2, androidx.mediarouter.app.c r3) {
            r0 = this;
            r0.f46854c = r1
            r0.f46852a = r2
            r0.f46853b = r3
            r0.<init>()
            return
    }

    @Override // N4.m.a
    public final void onProviderChanged(N4.m r3, N4.m.f r4) {
            r2 = this;
            super.onProviderChanged(r3, r4)
            com.apple.android.music.player.fragment.m r3 = r2.f46854c
            N4.m r4 = r3.f46819d
            android.content.Context r0 = r2.f46852a
            ce.b r0 = p060ce.C3202b.e(r0)
            N4.l r0 = r0.b()
            r4.getClass()
            r4 = 0
            boolean r0 = N4.m.i(r0, r4)
            r1 = 4
            if (r0 == 0) goto L20
            boolean r3 = r3.f46809M
            if (r3 == 0) goto L21
        L20:
            r4 = r1
        L21:
            androidx.mediarouter.app.c r2 = r2.f46853b
            r2.setVisibility(r4)
            return
    }
}
