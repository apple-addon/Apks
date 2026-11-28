package com.apple.android.music.common;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.common.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MediaEntityViewController", m24904f = "MediaEntityViewController.kt", m24905l = {996}, m24906m = "findLinkedEntity")
public final class C11924n0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f42866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11950t0 f42867b;

    /* JADX INFO: renamed from: c */
    public int f42868c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11924n0(C11950t0 c11950t0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f42867b = c11950t0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f42866a = obj;
        this.f42868c |= Integer.MIN_VALUE;
        return C11950t0.m16099w0(this.f42867b, null, this);
    }
}
