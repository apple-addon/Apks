package com.apple.android.music.library3;

import U5.C2449x;
import V.InterfaceC2530v;
import X.C2680g;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O0 implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2449x f44493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C2680g f44495d;

    public O0(Q7.e eVar, C2449x c2449x, com.apple.android.music.collection.mediaapi.fragment.U0 u9, C2680g c2680g) {
        this.f44492a = eVar;
        this.f44493b = c2449x;
        this.f44494c = u9;
        this.f44495d = c2680g;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2530v interfaceC2530v, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2530v item = interfaceC2530v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C2680g c2680g = this.f44495d;
            C3716v0.b(this.f44492a, this.f44493b, this.f44494c, c2680g, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
