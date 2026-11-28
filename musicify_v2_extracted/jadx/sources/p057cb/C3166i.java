package p057cb;

import C4.f;
import E1.M;
import J3.C;
import J3.C1344j;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import Q.k;
import Rb.n;
import S.A;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.O0;
import S.Y0;
import S.o1;
import S1.H;
import V0.i0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4116p;
import kotlin.Unit;
import p014ac.b;
import p024b0.J;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: renamed from: cb.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3166i {

    /* JADX INFO: renamed from: cb.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f37011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<String> f37012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f37013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<String, Unit> f37014d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(k kVar, InterfaceC7000t0<String> interfaceC7000t0, p308oi.a<Unit> aVar, l<? super String, Unit> lVar) {
            this.f37011a = kVar;
            this.f37012b = interfaceC7000t0;
            this.f37013c = aVar;
            this.f37014d = lVar;
        }

        @Override // p308oi.q
        public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            A AppleAlertDialog = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(AppleAlertDialog, "$this$AppleAlertDialog");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC7000t0<String> interfaceC7000t0 = this.f37012b;
                String value = interfaceC7000t0.getValue();
                X xD = ((g) interfaceC6988n2.y(n.f17010e)).l.d(interfaceC6988n2);
                E1 e10 = n.f17009d;
                X xA = X.a(xD, ((p036bc.a) interfaceC6988n2.y(e10)).f35667z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
                i0 i0Var = new i0(((p036bc.a) interfaceC6988n2.y(e10)).f35623J);
                i.a aVar = i.a.f14365a;
                i iVarE = C2062f1.e(aVar, 1.0f);
                interfaceC6988n2.P(2049079166);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new o1(interfaceC7000t0, 4);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                k kVar = this.f37011a;
                J.b(value, (l) objA, iVarE, false, xA, null, null, true, 0, 0, null, null, kVar, i0Var, H0.i.c(-1861510122, true, new C3164h(kVar, interfaceC7000t0), interfaceC6988n2), interfaceC6988n2, 100663728, 199680, 7896);
                M.c(O0.j(C2062f1.e(aVar, 1.0f), 0.0f, C3168j.f37022a, 0.0f, 0.0f, 13), interfaceC6988n2);
                i iVarE2 = C2062f1.e(aVar, 1.0f);
                C2047a1 c2047a1A = Y0.a(C2057e.f18732b, c.a.f14348j, interfaceC6988n2, 6);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarE2, interfaceC6988n2);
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
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                b.a(O1.q.s(interfaceC6988n2, R.string.cancel), this.f37013c, null, 0L, null, interfaceC6988n2, 0, 28);
                M.c(O0.h(aVar, C3168j.f37023b, 0.0f, 2), interfaceC6988n2);
                String strS = O1.q.s(interfaceC6988n2, R.string.done);
                interfaceC6988n2.P(-882570575);
                l<String, Unit> lVar = this.f37014d;
                boolean zO = interfaceC6988n2.O(lVar);
                Object objA2 = interfaceC6988n2.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new G5.k(lVar, 3, interfaceC7000t0);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                b.a(strS, (p308oi.a) objA2, null, 0L, null, interfaceC6988n2, 0, 28);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final String str, p308oi.a<Unit> onCancel, final l<? super String, Unit> onDone, InterfaceC6988n interfaceC6988n, final int i10) {
        final p308oi.a<Unit> aVar;
        kotlin.jvm.internal.l.g(onCancel, "onCancel");
        kotlin.jvm.internal.l.g(onDone, "onDone");
        C6994q c6994qI = interfaceC6988n.i(-1566893345);
        int i11 = (c6994qI.O(str) ? 4 : 2) | i10 | (c6994qI.C(onCancel) ? 32 : 16) | (c6994qI.C(onDone) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            aVar = onCancel;
        } else {
            c6994qI.P(-2096525660);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = f.h(str);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objD = C.d(-2096523453, c6994qI, false);
            if (objD == c0912a) {
                objD = C1344j.c(c6994qI);
            }
            c6994qI.Y(false);
            aVar = onCancel;
            C4116p.b(aVar, null, new H(7, false, false), C3150a.f36889a, null, H0.i.c(-291836173, true, new a((k) objD, interfaceC7000t0, onCancel, onDone), c6994qI), c6994qI, ((i11 >> 3) & 14) | 200064, 18);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, aVar, onDone, i10) { // from class: cb.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f36994a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a f36995b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ l f36996c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C3166i.a(this.f36994a, this.f36995b, this.f36996c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
