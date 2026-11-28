package p482xh;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p308oi.p;
import p308oi.q;
import p446w0.A;
import p446w0.T4;
import p446w0.W4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f83990a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f83991a = new a(2);

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                A.f77935a.a(null, 0.0f, 0.0f, null, 0L, interfaceC6988n2, 196608);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements q<W4, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f83992a = new b(3);

        @Override // p308oi.q
        public final Unit invoke(W4 w10, InterfaceC6988n interfaceC6988n, Integer num) {
            W4 it = w10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(it, "it");
            if ((iIntValue & 14) == 0) {
                iIntValue |= interfaceC6988n2.O(it) ? 4 : 2;
            }
            if ((iIntValue & 91) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                T4.b(it, null, null, interfaceC6988n2, iIntValue & 14, 6);
            }
            return Unit.f62964a;
        }
    }

    static {
        new h(1260304570, a.f83991a, false);
        f83990a = new h(850949364, b.f83992a, false);
    }
}
