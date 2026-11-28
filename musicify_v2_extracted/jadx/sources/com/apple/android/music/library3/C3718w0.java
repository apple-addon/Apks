package com.apple.android.music.library3;

import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.library3.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3718w0 implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f44804a;

    public C3718w0(H h3) {
        this.f44804a = h3;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 Button = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Button, "$this$Button");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            H h3 = this.f44804a;
            S5.b(h3.f44344d, null, p411u1.a.a(interfaceC6988n2, R.color.white), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 131066);
        }
        return Unit.f62964a;
    }
}
