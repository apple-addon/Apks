package p252m1;

import O0.h;
import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f64843a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f64844b = new Object();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final String toString() {
            return "ReusedSlotId";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f64845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p<N0, O1.a, InterfaceC5436b0> f64846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f64847c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f64848d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(i iVar, p<? super N0, ? super O1.a, ? extends InterfaceC5436b0> pVar, int i10, int i11) {
            super(2);
            this.f64845a = iVar;
            this.f64846b = pVar;
            this.f64847c = i10;
            this.f64848d = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = o.m(this.f64847c | 1);
            p<N0, O1.a, InterfaceC5436b0> pVar = this.f64846b;
            int i10 = this.f64848d;
            K0.a(this.f64845a, pVar, interfaceC6988n, iM, i10);
            return Unit.f62964a;
        }
    }

    public static final void a(i iVar, p<? super N0, ? super O1.a, ? extends InterfaceC5436b0> pVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(pVar) ? 32 : 16;
        }
        if (c6994qI.s(i12 & 1, (i12 & 19) != 18)) {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new M0();
                c6994qI.t(objA);
            }
            b((M0) objA, iVar, pVar, c6994qI, (i12 << 3) & 1008);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new b(iVar, pVar, i10, i11);
        }
    }

    public static final void b(M0 m10, i iVar, p pVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        int i12 = 1;
        C6994q c6994qI = interfaceC6988n.i(-511989831);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(m10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(pVar) ? 256 : 128;
        }
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            C6994q.b bVarL = c6994qI.L();
            i iVarC = h.c(iVar, c6994qI);
            J0 j0T = c6994qI.T();
            E.a aVar = E.f66464v0;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(m10, m10.f64855c, c6994qI);
            H1.c(bVarL, m10.f64856d, c6994qI);
            H1.c(pVar, m10.f64857e, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            c6994qI.Y(true);
            if (c6994qI.j()) {
                c6994qI.P(-1266202711);
            } else {
                c6994qI.P(-1259244916);
                boolean zC = c6994qI.C(m10);
                Object objA = c6994qI.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p041bh.a(m10, i12);
                    c6994qI.t(objA);
                }
                S s10 = V.f85954a;
                c6994qI.D((p308oi.a) objA);
            }
            c6994qI.Y(false);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new L0(m10, iVar, pVar, i10);
        }
    }
}
