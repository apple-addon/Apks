package com.apple.android.music.library2;

import p292Nj.InterfaceC4046D;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: com.apple.android.music.library2.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12846S extends AbstractC18306a implements InterfaceC4046D {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12784J f45450a;

    /* JADX WARN: Illegal instructions before constructor call */
    public C12846S(InterfaceC12784J interfaceC12784J) {
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.f45450a = interfaceC12784J;
        super(aVar);
    }

    @Override // p292Nj.InterfaceC4046D
    public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        InterfaceC12784J interfaceC12784J = this.f45450a;
        interfaceC12784J.getClass();
        interfaceC12784J.mo16579g0();
        interfaceC12784J.m16548K(!interfaceC12784J.canLoadContent());
    }
}
