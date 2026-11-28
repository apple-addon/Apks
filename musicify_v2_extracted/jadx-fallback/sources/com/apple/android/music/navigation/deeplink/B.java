package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.SdkAuthHandler", f = "SdkAuthHandler.kt", l = {101}, m = "awaitPendingResult")
public final class B extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f45566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.navigation.deeplink.A f45567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45568c;

    public B(com.apple.android.music.navigation.deeplink.A r1, p150gi.c r2) {
            r0 = this;
            r0.f45567b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f45566a = r2
            int r2 = r1.f45568c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f45568c = r2
            com.apple.android.music.navigation.deeplink.A r2 = r1.f45567b
            java.lang.Object r1 = r2.a(r1)
            return r1
    }
}
