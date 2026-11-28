package com.apple.android.music;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver", m24904f = "AMApplicationObserver.kt", m24905l = {C13449BR.topImage}, m24906m = "initiateAMLogging")
public final class C10607a extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AMApplicationObserver f39439a;

    /* JADX INFO: renamed from: b */
    public StringBuilder f39440b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f39441c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AMApplicationObserver f39442d;

    /* JADX INFO: renamed from: e */
    public int f39443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10607a(AMApplicationObserver aMApplicationObserver, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f39442d = aMApplicationObserver;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f39441c = obj;
        this.f39443e |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f38454h;
        return this.f39442d.m15177b(this);
    }
}
