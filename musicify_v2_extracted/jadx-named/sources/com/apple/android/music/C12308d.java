package com.apple.android.music;

import android.content.pm.PackageInfo;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: com.apple.android.music.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.AMApplicationObserver", m24904f = "AMApplicationObserver.kt", m24905l = {504}, m24906m = "isVersionUpgrade")
public final class C12308d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AMApplicationObserver f44179a;

    /* JADX INFO: renamed from: b */
    public PackageInfo f44180b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f44181c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AMApplicationObserver f44182d;

    /* JADX INFO: renamed from: e */
    public int f44183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12308d(AMApplicationObserver aMApplicationObserver, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f44182d = aMApplicationObserver;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f44181c = obj;
        this.f44183e |= Integer.MIN_VALUE;
        boolean z10 = AMApplicationObserver.f38454h;
        return this.f44182d.m15179d(this);
    }
}
