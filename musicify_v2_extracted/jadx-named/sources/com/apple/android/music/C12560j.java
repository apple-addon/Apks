package com.apple.android.music;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.spotlightSubtitle, C13449BR.statusBarHeight}, m24906m = "startDiagnostics")
public final class C12560j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AMApplicationObserver f44806a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f44807b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AMApplicationObserver f44808c;

    /* JADX INFO: renamed from: d */
    public int f44809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12560j(AMApplicationObserver aMApplicationObserver, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f44808c = aMApplicationObserver;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f44807b = obj;
        this.f44809d |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f38454h;
        return this.f44808c.m15181f(this);
    }
}
