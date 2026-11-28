package com.apple.android.music.utils;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.utils.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.StoreAppLocUtil", m24904f = "StoreAppLocUtil.kt", m24905l = {C13449BR.isFirst, C13449BR.isFloatingSearchBarHidden, C13449BR.isLast}, m24906m = "getLocMap")
public final class C15489E0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C15500I0 f52454a;

    /* JADX INFO: renamed from: b */
    public String f52455b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f52456c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C15500I0 f52457d;

    /* JADX INFO: renamed from: e */
    public int f52458e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15489E0(C15500I0 c15500i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52457d = c15500i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52456c = obj;
        this.f52458e |= Integer.MIN_VALUE;
        return this.f52457d.m19351i(this);
    }
}
