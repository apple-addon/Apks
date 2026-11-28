package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MediaEntityViewController", f = "MediaEntityViewController.kt", l = {996}, m = "findLinkedEntity")
public final class C3481n0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f41673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3492t0 f41674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41675c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3481n0(C3492t0 c3492t0, p150gi.c cVar) {
        super(cVar);
        this.f41674b = c3492t0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f41673a = obj;
        this.f41675c |= Integer.MIN_VALUE;
        return C3492t0.w0(this.f41674b, null, this);
    }
}
