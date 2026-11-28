package p221k8;

import H0.i;
import O1.q;
import Rb.n;
import Vb.O;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p025b1.d;
import p036bc.f;
import p200j8.C;
import p308oi.p;
import p371s0.c;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C f61903a;

        public a(C c10) {
            this.f61903a = c10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                d dVarA = c.a();
                interfaceC6988n2.P(-1732986873);
                Object objA = interfaceC6988n2.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = new O(7);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C5220q1.a(this.f61903a, dVarA, (p308oi.a) objA, false, true, false, interfaceC6988n2, 24960, 40);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(C selectedLocationState, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(selectedLocationState, "selectedLocationState");
        C6994q c6994qI = interfaceC6988n.i(-1035726722);
        if ((((c6994qI.O(selectedLocationState) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C5243y1.a(q.s(c6994qI, R.string.selected_location), null, null, i.c(1356269035, true, new a(selectedLocationState), c6994qI), ((f) c6994qI.y(n.f17011f)).f35686k, c6994qI, 3072, 6);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new S.O(selectedLocationState, i10);
        }
    }
}
