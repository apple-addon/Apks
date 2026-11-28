package p446w0;

import H0.h;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6505u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f79792a = new h(-1548712596, a.f79793a, false);

    /* JADX INFO: renamed from: w0.u0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<N4, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79793a = new a();

        @Override // p308oi.q
        public final Unit invoke(N4 n10, InterfaceC6988n interfaceC6988n, Integer num) {
            N4 n11 = n10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(n11) ? 4 : 2;
            }
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
                C6427i5.c(n11, null, null, 0L, 0L, 0L, 0L, 0L, interfaceC6988n2, iIntValue & 14);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }
}
