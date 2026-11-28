package com.apple.android.music.utils;

import bi.C10086y;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p567b9.C9899t;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.utils.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15544b0 implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC20514d0 layout = (InterfaceC20514d0) obj;
        InterfaceC20506Z measurable = (InterfaceC20506Z) obj2;
        C4287a c4287a = (C4287a) obj3;
        C19981l.m26525g(layout, "$this$layout");
        C19981l.m26525g(measurable, "measurable");
        int iMin = Math.min(C4287a.m6453h(c4287a.f14574a), C4287a.m6452g(c4287a.f14574a));
        AbstractC20556y0 abstractC20556y0Mo27057z = measurable.mo27057z(C4287a.m6446a(c4287a.f14574a, 0, iMin, 0, iMin, 5));
        int iMax = Math.max(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b);
        return layout.mo9770G0(iMax, iMax, C10086y.f36820a, new C9899t(iMax, abstractC20556y0Mo27057z));
    }
}
