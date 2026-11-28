package com.apple.android.music.library3;

import V.InterfaceC2530v;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements p308oi.q<InterfaceC2530v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f44569a;

    public b1(String str) {
        this.f44569a = str;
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
            O0.i iVarJ = S.O0.j(ExtensionsKt.b(O0.i.a.f14365a, "recently_added_header", interfaceC6988n2), 0.0f, E1.M.f(interfaceC6988n2, R.dimen.default_padding), 0.0f, E1.M.f(interfaceC6988n2, R.dimen.padding_14), 5);
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35703f.d(interfaceC6988n2);
            S5.b(this.f44569a, iVarJ, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131064);
        }
        return Unit.f62964a;
    }
}
