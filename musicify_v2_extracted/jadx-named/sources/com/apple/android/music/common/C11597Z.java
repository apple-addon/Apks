package com.apple.android.music.common;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.common.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.MainActivity", m24904f = "MainActivity.kt", m24905l = {1064, 1074}, m24906m = "showPrivacyIfNotAcknowledged")
public final class C11597Z extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public MainActivity f41907a;

    /* JADX INFO: renamed from: b */
    public int f41908b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f41909c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MainActivity f41910d;

    /* JADX INFO: renamed from: e */
    public int f41911e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11597Z(MainActivity mainActivity, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f41910d = mainActivity;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f41909c = obj;
        this.f41911e |= Integer.MIN_VALUE;
        int i10 = MainActivity.f41689n1;
        return this.f41910d.m15803m1(this);
    }
}
