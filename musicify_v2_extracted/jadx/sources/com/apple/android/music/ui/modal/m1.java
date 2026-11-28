package com.apple.android.music.ui.modal;

import C3.C0993k;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 TextButton = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            S5.b(C0993k.b(interfaceC6988n2, 1434972710, R.string.cancel, interfaceC6988n2), null, 0L, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2), interfaceC6988n2, 0, 0, 130046);
        }
        return Unit.f62964a;
    }
}
