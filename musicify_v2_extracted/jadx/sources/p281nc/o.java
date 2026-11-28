package p281nc;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p263mc.InterfaceC5482a;
import p302oc.b;
import p308oi.q;
import p322pc.O;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f65854a = new h(471786904, a.f65855a, false);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC5482a, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65855a = new a();

        @Override // p308oi.q
        public final Unit invoke(InterfaceC5482a interfaceC5482a, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC5482a item = interfaceC5482a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "item");
            if ((iIntValue & 6) == 0) {
                iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(item) : interfaceC6988n2.C(item) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O.a(item, b.f67353x, false, interfaceC6988n2, (iIntValue & 14) | 48, 4);
            }
            return Unit.f62964a;
        }
    }
}
