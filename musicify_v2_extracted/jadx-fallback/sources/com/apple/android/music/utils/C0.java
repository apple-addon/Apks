package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.StoreAppLocUtil", f = "StoreAppLocUtil.kt", l = {42}, m = "fetchLoc")
public final class C0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f51065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.I0 f51066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51067c;

    public C0(com.apple.android.music.utils.I0 r1, p150gi.c r2) {
            r0 = this;
            r0.f51066b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f51065a = r2
            int r2 = r1.f51067c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f51067c = r2
            com.apple.android.music.utils.I0 r2 = com.apple.android.music.utils.I0.f51136a
            com.apple.android.music.utils.I0 r2 = r1.f51066b
            java.io.Serializable r1 = r2.a(r1)
            return r1
    }
}
