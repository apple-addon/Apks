package com.apple.android.music.utils;

import p033b9.C3105t;
import p252m1.InterfaceC5440d0;

/* JADX INFO: renamed from: com.apple.android.music.utils.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4140b0 implements p308oi.q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC5440d0 layout = (InterfaceC5440d0) obj;
        p252m1.Z measurable = (p252m1.Z) obj2;
        O1.a aVar = (O1.a) obj3;
        kotlin.jvm.internal.l.g(layout, "$this$layout");
        kotlin.jvm.internal.l.g(measurable, "measurable");
        int iMin = Math.min(O1.a.h(aVar.f14391a), O1.a.g(aVar.f14391a));
        p252m1.y0 y0VarZ = measurable.z(O1.a.a(aVar.f14391a, 0, iMin, 0, iMin, 5));
        int iMax = Math.max(y0VarZ.f65019a, y0VarZ.f65020b);
        return layout.G0(iMax, iMax, p042bi.y.f36259a, new C3105t(iMax, y0VarZ));
    }
}
