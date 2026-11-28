package com.apple.android.music.common.fragment;

import O4.H;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicContentFragment f41588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f41589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41590c;

    public r(MusicContentFragment musicContentFragment, H h3, F7.p pVar) {
        this.f41588a = musicContentFragment;
        this.f41589b = h3;
        this.f41590c = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f41588a.h1(this.f41589b, this.f41590c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
