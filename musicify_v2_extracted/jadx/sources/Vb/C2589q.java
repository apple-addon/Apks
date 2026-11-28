package Vb;

import Rb.C1872a;
import kotlin.Unit;
import p446w0.C6522w3;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Vb.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2589q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f24042a = new H0.h(-1078721264, a.f24043a, false);

    /* JADX INFO: renamed from: Vb.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24043a = new a();

        @Override // p308oi.q
        public final Unit invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
            O0.i it = iVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(it, "it");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(it) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C6522w3.a(it, C1872a.f(interfaceC6988n2), C2588p.f24034h, C1872a.h(0L, interfaceC6988n2, 1), 1, 0, interfaceC6988n2, (iIntValue & 14) | 196992, 0);
            }
            return Unit.f62964a;
        }
    }
}
