package com.apple.android.music.common.fragment;

import O4.H;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f41592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41593c;

    public s(MusicContentFragment musicContentFragment, H h3, F7.p pVar) {
        this.f41591a = musicContentFragment;
        this.f41592b = h3;
        this.f41593c = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, H0.i.c(-854913987, true, new r(this.f41591a, this.f41592b, this.f41593c), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
