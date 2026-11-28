package com.apple.android.music;

/* JADX INFO: renamed from: com.apple.android.music.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AMApplicationObserver", f = "AMApplicationObserver.kt", l = {272, 276, 285, 291}, m = "initiateApp")
public final class C3255c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.AMApplicationObserver f38395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.AMApplicationObserver f38396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f38397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.AMApplicationObserver f38398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38399e;

    public C3255c(com.apple.android.music.AMApplicationObserver r1, p150gi.c r2) {
            r0 = this;
            r0.f38398d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f38397c = r2
            int r2 = r1.f38399e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f38399e = r2
            com.apple.android.music.AMApplicationObserver r2 = r1.f38398d
            java.lang.Object r1 = com.apple.android.music.AMApplicationObserver.a(r2, r1)
            return r1
    }
}
