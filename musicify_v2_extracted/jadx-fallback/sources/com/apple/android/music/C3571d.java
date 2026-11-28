package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {504}, m = "isVersionUpgrade")
public final class C3571d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.AMApplicationObserver f42971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.content.pm.PackageInfo f42972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f42973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AMApplicationObserver f42974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42975e;

    public C3571d(com.apple.android.music.AMApplicationObserver r1, p150gi.c r2) {
            r0 = this;
            r0.f42974d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f42973c = r2
            int r2 = r1.f42975e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f42975e = r2
            boolean r2 = com.apple.android.music.AMApplicationObserver.f37857h
            com.apple.android.music.AMApplicationObserver r2 = r1.f42974d
            java.lang.Object r1 = r2.d(r1)
            return r1
    }
}
