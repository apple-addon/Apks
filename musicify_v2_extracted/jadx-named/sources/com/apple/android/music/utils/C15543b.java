package com.apple.android.music.utils;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.utils.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AffiliateProcessor", m24904f = "AffiliateProcessor.kt", m24905l = {83}, m24906m = "handleAffiliatePramsRedirect")
public final class C15543b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f52612a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C15540a f52613b;

    /* JADX INFO: renamed from: c */
    public int f52614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15543b(C15540a c15540a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52613b = c15540a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52612a = obj;
        this.f52614c |= Integer.MIN_VALUE;
        return this.f52613b.m19385a(null, this);
    }
}
