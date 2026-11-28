package com.apple.android.music.navigation.deeplink;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.navigation.deeplink.SdkAuthHandler", m24904f = "SdkAuthHandler.kt", m24905l = {101}, m24906m = "awaitPendingResult")
public final class C13384B extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f46814a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13383A f46815b;

    /* JADX INFO: renamed from: c */
    public int f46816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13384B(C13383A c13383a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f46815b = c13383a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f46814a = obj;
        this.f46816c |= Integer.MIN_VALUE;
        return this.f46815b.m16983a(this);
    }
}
