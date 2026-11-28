package com.apple.android.music.player;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.controller.MediaPlayerController;

/* JADX INFO: renamed from: com.apple.android.music.player.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager", f = "MediaSessionManager.kt", l = {BR.videoAssetUrl}, m = "switchController")
public final class C3962q0 extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3946m0 f47052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayerController f47053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f47055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f47057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f47058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f47059h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47060j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3962q0(C3946m0 c3946m0, p150gi.c cVar) {
        super(cVar);
        this.f47059h = c3946m0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f47058g = obj;
        this.f47060j |= Integer.MIN_VALUE;
        return this.f47059h.h(null, false, this);
    }
}
