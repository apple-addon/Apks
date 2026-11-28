package com.apple.android.music.replayinapp;

import U.InterfaceC2404d;
import kotlin.Unit;
import p456wa.B0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f48531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B0 f48532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<B0, Unit> f48533c;

    /* JADX WARN: Multi-variable type inference failed */
    public n(r rVar, B0 b10, p308oi.l<? super B0, Unit> lVar) {
        this.f48531a = rVar;
        this.f48532b = b10;
        this.f48533c = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p.a((r.c) this.f48531a, this.f48532b, this.f48533c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
