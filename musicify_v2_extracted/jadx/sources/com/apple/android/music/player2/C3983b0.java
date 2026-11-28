package com.apple.android.music.player2;

import Sb.C2212i3;
import V0.C2558y;
import kotlin.Unit;
import p446w0.C6537y4;
import p446w0.M4;
import p506z0.D1;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player2.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3983b0 implements p308oi.q<M4, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f47374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D1<O1.f> f47375b;

    public C3983b0(boolean z10, D1<O1.f> d10) {
        this.f47374a = z10;
        this.f47375b = d10;
    }

    @Override // p308oi.q
    public final Unit invoke(M4 m10, InterfaceC6988n interfaceC6988n, Integer num) {
        M4 sliderState = m10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(sliderState, "sliderState");
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(sliderState) : interfaceC6988n2.C(sliderState) ? 4 : 2;
        }
        int i10 = iIntValue;
        if ((i10 & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float f10 = this.f47375b.getValue().f14397a;
            C6537y4 c6537y4 = C6537y4.f79999a;
            long j10 = C2558y.f23310h;
            E1 e10 = Rb.n.f17009d;
            C2212i3.a(f10, sliderState, null, C6537y4.e(j10, ((p036bc.a) interfaceC6988n2.y(e10)).f35667z, 0L, ((p036bc.a) interfaceC6988n2.y(e10)).f35614A, 0L, j10, ((p036bc.a) interfaceC6988n2.y(e10)).f35616C, 0L, ((p036bc.a) interfaceC6988n2.y(e10)).f35618E, 0L, interfaceC6988n2, 660), this.f47374a, interfaceC6988n2, 64 | ((i10 << 3) & 112));
        }
        return Unit.f62964a;
    }
}
