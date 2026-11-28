package p252m1;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: m1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5451j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f64976a = new h(641200809, a.f64977a, false);

    /* JADX INFO: renamed from: m1.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f64977a = new a(2);

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (!interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }
}
