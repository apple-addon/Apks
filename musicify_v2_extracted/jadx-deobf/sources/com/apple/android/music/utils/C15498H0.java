package com.apple.android.music.utils;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.utils.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.StoreAppLocUtil", m24904f = "StoreAppLocUtil.kt", m24905l = {64}, m24906m = "needToUpdateLoc")
public final class C15498H0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f52510a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15500I0 f52511b;

    /* JADX INFO: renamed from: c */
    public int f52512c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15498H0(C15500I0 c15500i0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52511b = c15500i0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52510a = obj;
        this.f52512c |= Integer.MIN_VALUE;
        C15500I0 c15500i0 = C15500I0.f52516a;
        return this.f52511b.m19352m(this);
    }
}
