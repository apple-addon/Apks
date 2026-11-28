package com.apple.android.music.library3;

import F7.C1124c;
import V.InterfaceC2530v;
import com.apple.android.music.library2.C3643a;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P0 implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3643a f44501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1124c f44502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.A0 f44503c;

    public P0(C1124c c1124c, I.A0 a10, C3643a c3643a) {
        this.f44501a = c3643a;
        this.f44502b = c1124c;
        this.f44503c = a10;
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
            C3716v0.c(this.f44501a, this.f44502b, this.f44503c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
