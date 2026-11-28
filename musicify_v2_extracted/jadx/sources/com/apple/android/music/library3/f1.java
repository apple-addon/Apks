package com.apple.android.music.library3;

import Sb.T3;
import U.InterfaceC2404d;
import com.apple.android.music.R;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5525w f44623a;

    public f1(C5525w c5525w) {
        this.f44623a = c5525w;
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
            T3.a(S.O0.h(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35817b, 0.0f, 2), O1.q.s(interfaceC6988n2, R.string.setting_library), false, true, this.f44623a, interfaceC6988n2, 3456, 0);
        }
        return Unit.f62964a;
    }
}
