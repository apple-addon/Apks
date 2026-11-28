package com.apple.android.music.utils;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19964F;

/* JADX INFO: renamed from: com.apple.android.music.utils.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.utils.AppIntegrityManager", m24904f = "AppIntegrityManager.kt", m24905l = {37}, m24906m = "requestIntegrityToken")
public final class C15549d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19964F f52621a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f52622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C15546c f52623c;

    /* JADX INFO: renamed from: d */
    public int f52624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15549d(C15546c c15546c, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f52623c = c15546c;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f52622b = obj;
        this.f52624d |= Integer.MIN_VALUE;
        return this.f52623c.m19390a(this);
    }
}
