package com.apple.android.music.common.views;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.views.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.views.AwaitViewSuspendablesKt", m24904f = "AwaitViewSuspendables.kt", m24905l = {691}, m24906m = "awaitSessionEvent")
public final class C12171z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public InterfaceC21222a f43888a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f43889b;

    /* JADX INFO: renamed from: c */
    public int f43890c;

    public C12171z() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f43889b = obj;
        this.f43890c |= Integer.MIN_VALUE;
        return C12079G.m16146f(null, null, this);
    }
}
