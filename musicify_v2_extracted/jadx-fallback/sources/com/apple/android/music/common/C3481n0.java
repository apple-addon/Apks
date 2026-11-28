package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MediaEntityViewController", f = "MediaEntityViewController.kt", l = {996}, m = "findLinkedEntity")
public final class C3481n0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f41673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.C3492t0 f41674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41675c;

    public C3481n0(com.apple.android.music.common.C3492t0 r1, p150gi.c r2) {
            r0 = this;
            r0.f41674b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f41673a = r2
            int r2 = r1.f41675c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f41675c = r2
            com.apple.android.music.common.t0 r2 = r1.f41674b
            r0 = 0
            java.io.Serializable r1 = com.apple.android.music.common.C3492t0.w0(r2, r0, r1)
            return r1
    }
}
