package com.apple.android.music.navigation.deeplink;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler", f = "DeepLinkHandler.kt", l = {154}, m = "handleAffiliateRedirect")
public final class C3837f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.net.Uri f45610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f45611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.navigation.deeplink.C3836e f45612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45613d;

    public C3837f(com.apple.android.music.navigation.deeplink.C3836e r1, p150gi.c r2) {
            r0 = this;
            r0.f45612c = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f45611b = r2
            int r2 = r1.f45613d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f45613d = r2
            com.apple.android.music.navigation.deeplink.e r2 = r1.f45612c
            r0 = 0
            java.lang.Comparable r1 = com.apple.android.music.navigation.deeplink.C3836e.a(r2, r0, r1)
            return r1
    }
}
