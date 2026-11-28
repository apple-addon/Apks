package p221k8;

import E1.M;
import Ei.k0;
import K.C1565w;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import O1.f;
import Rb.I;
import Rb.n;
import S.A;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S1.H;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.S;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p057cb.H0;
import p200j8.C5094c;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.s;
import p446w0.C6442l;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5202k1 {

    /* JADX INFO: renamed from: k8.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements s<A, f, p308oi.a<? extends Unit>, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5094c f62410a;

        public a(C5094c c5094c) {
            this.f62410a = c5094c;
        }

        @Override // p308oi.s
        public final Unit k(A a10, f fVar, p308oi.a<? extends Unit> aVar, InterfaceC6988n interfaceC6988n, Integer num) {
            int i10;
            A ModalBottomSheetDialog = a10;
            float f10 = fVar.f14397a;
            p308oi.a<? extends Unit> requestDismiss = aVar;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(ModalBottomSheetDialog, "$this$ModalBottomSheetDialog");
            l.g(requestDismiss, "requestDismiss");
            if ((iIntValue & 48) == 0) {
                i10 = (interfaceC6988n2.d(f10) ? 32 : 16) | iIntValue;
            } else {
                i10 = iIntValue;
            }
            if ((iIntValue & BR.showDescription) == 0) {
                i10 |= interfaceC6988n2.C(requestDismiss) ? 256 : 128;
            }
            if ((i10 & 1169) == 1168 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i11 = i10 << 3;
                W0.a(this.f62410a, false, f10, requestDismiss, interfaceC6988n2, (i11 & 896) | 48 | (i11 & 7168));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: k8.k1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5094c f62411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f62412b;

        public b(C5094c c5094c, p308oi.a<Unit> aVar) {
            this.f62411a = c5094c;
            this.f62412b = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i.a aVar = i.a.f14365a;
                i iVarB = C1565w.b(C2062f1.a(aVar, Y0.f62279a, Y0.f62280b), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(n.f17011f)).f35676a);
                C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar2);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                Configuration configuration = (Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a);
                interfaceC6988n2.P(10301498);
                boolean zO = interfaceC6988n2.O(configuration);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new f(configuration.screenHeightDp * 0.8f);
                    interfaceC6988n2.t(objA);
                }
                float f10 = ((f) objA).f14397a;
                interfaceC6988n2.J();
                W0.a(this.f62411a, true, f10, this.f62412b, interfaceC6988n2, 48);
                M.c(C2062f1.f(aVar, p014ac.c.f28974a), interfaceC6988n2);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final C5094c c5094c, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final p308oi.a<Unit> aVar3;
        final p308oi.a<Unit> aVar4;
        C6994q c6994qI = interfaceC6988n.i(-1036976511);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c5094c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar3 = aVar;
            aVar4 = aVar2;
        } else {
            int i12 = i11 >> 3;
            aVar3 = aVar;
            aVar4 = aVar2;
            k0.c(aVar3, aVar4, 0L, H0.i.c(-1847694838, true, new a(c5094c), c6994qI), c6994qI, (i12 & 14) | 3072 | (i12 & 112));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.j1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    C5202k1.a(c5094c, aVar3, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(C5094c c5094c, p308oi.a<Unit> aVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(532695881);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c5094c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar2) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(-1878937237);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new H0(aVar, 2, aVar2);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6442l.d((p308oi.a) objA, null, new H(false, false, null, false, false, 47), H0.i.c(738142927, true, new b(c5094c, aVar), c6994qI), c6994qI, 3456, 2);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new S(c5094c, aVar, aVar2, i10, 1);
        }
    }

    public static final void c(C5094c locationPickerState, p308oi.a onDismiss, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(locationPickerState, "locationPickerState");
        l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(-77271357);
        int i11 = (c6994qI.O(locationPickerState) ? 4 : 2) | i10 | (c6994qI.C(onDismiss) ? 32 : 16) | BR.showDescription;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            c6994qI.P(1910949684);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new Ba.k0(4);
                c6994qI.t(objA);
            }
            aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            if (I.a(c6994qI)) {
                c6994qI.P(-890066567);
                b(locationPickerState, onDismiss, aVar, c6994qI, i11 & 1022);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-889974156);
                a(locationPickerState, onDismiss, aVar, c6994qI, i11 & 1022);
                c6994qI.Y(false);
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection.mediaapi.fragment.J0(locationPickerState, onDismiss, aVar, i10);
        }
    }
}
