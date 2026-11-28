package com.apple.android.music.player;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.player.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager", m24904f = "MediaSessionManager.kt", m24905l = {C13449BR.videoAssetUrl}, m24906m = "switchController")
public final class C13878q0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C13834m0 f48330a;

    /* JADX INFO: renamed from: b */
    public MediaPlayerController f48331b;

    /* JADX INFO: renamed from: c */
    public boolean f48332c;

    /* JADX INFO: renamed from: d */
    public int f48333d;

    /* JADX INFO: renamed from: e */
    public int f48334e;

    /* JADX INFO: renamed from: f */
    public long f48335f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f48336g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C13834m0 f48337h;

    /* JADX INFO: renamed from: j */
    public int f48338j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13878q0(C13834m0 c13834m0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f48337h = c13834m0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f48336g = obj;
        this.f48338j |= Integer.MIN_VALUE;
        return this.f48337h.m17472h(null, false, this);
    }
}
