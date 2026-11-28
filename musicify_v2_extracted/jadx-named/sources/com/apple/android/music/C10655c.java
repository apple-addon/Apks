package com.apple.android.music;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.lineSpacing, C13449BR.loaderMessage, C13449BR.maskShapeAppearanceOverlayResource, C13449BR.message}, m24906m = "initiateApp")
public final class C10655c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AMApplicationObserver f39562a;

    /* JADX INFO: renamed from: b */
    public AMApplicationObserver f39563b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f39564c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AMApplicationObserver f39565d;

    /* JADX INFO: renamed from: e */
    public int f39566e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10655c(AMApplicationObserver aMApplicationObserver, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f39565d = aMApplicationObserver;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f39564c = obj;
        this.f39566e |= Integer.MIN_VALUE;
        return AMApplicationObserver.m15176a(this.f39565d, this);
    }
}
