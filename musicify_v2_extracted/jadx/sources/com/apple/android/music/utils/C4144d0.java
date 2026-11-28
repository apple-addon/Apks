package com.apple.android.music.utils;

import Sb.C2223k0;
import kotlin.Pair;
import p252m1.InterfaceC5440d0;

/* JADX INFO: renamed from: com.apple.android.music.utils.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4144d0 implements p308oi.q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
        p252m1.Z measurable = (p252m1.Z) obj2;
        kotlin.jvm.internal.l.g(layout, "$this$layout");
        kotlin.jvm.internal.l.g(measurable, "measurable");
        p252m1.y0 y0VarZ = measurable.z(((O1.a) obj3).f14391a);
        int i10 = y0VarZ.f65019a;
        int i11 = y0VarZ.f65020b;
        return layout.G0(i10, i11, p042bi.G.o(new Pair(ExtensionsKt.f51081a, Integer.valueOf(i11 / 2))), new C2223k0(y0VarZ, 6));
    }
}
