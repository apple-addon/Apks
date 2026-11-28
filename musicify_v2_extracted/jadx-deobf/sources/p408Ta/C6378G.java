package p408Ta;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2047D;
import p170I.C2090Z;
import p170I.C2128m;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ta.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6378G {
    /* JADX INFO: renamed from: a */
    public static final C2090Z m8652a(final int i10, final int i11, final int i12, final int i13, final Object obj, final Object obj2, final Object obj3, final Object obj4) {
        return C2128m.m3506c(new InterfaceC21233l() { // from class: Ta.F
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj5) {
                C2090Z.a keyframesWithSpline = (C2090Z.a) obj5;
                C19981l.m26525g(keyframesWithSpline, "$this$keyframesWithSpline");
                keyframesWithSpline.f6754a = i13;
                keyframesWithSpline.m3474a(i10, obj).f472b = C6423n.f21618i;
                keyframesWithSpline.m3474a(i11, obj2).f472b = C2047D.f6662d;
                keyframesWithSpline.m3474a(i12, obj3).f472b = C2047D.f6660b;
                keyframesWithSpline.m3474a(keyframesWithSpline.f6754a, obj4);
                return Unit.f64582a;
            }
        });
    }
}
