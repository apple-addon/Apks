package com.apple.android.music.utils;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.utils.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.StoreAppLocUtil", m24904f = "StoreAppLocUtil.kt", m24905l = {C13449BR.isDarkArtwork}, m24906m = "getLocKey")
public final class C15487D0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f52449a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C15500I0 f52451c;

    /* JADX INFO: renamed from: d */
    public int f52452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15487D0(C15500I0 c15500i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52451c = c15500i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52450b = obj;
        this.f52452d |= Integer.MIN_VALUE;
        return this.f52451c.m19350h(null, this);
    }
}
