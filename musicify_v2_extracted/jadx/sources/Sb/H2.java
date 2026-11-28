package Sb;

import S.C2047a1;
import S.C2057e;
import S.InterfaceC2052c0;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H2 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<A7.b> f19537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<A7.b, Unit> f19538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f19539c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<A7.b> list, p308oi.l<? super A7.b, Unit> lVar, long j10) {
            this.f19537a = list;
            this.f19538b = lVar;
            this.f19539c = j10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2052c0 FlowRow = interfaceC2052c0;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(FlowRow, "$this$FlowRow");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                for (A7.b bVar : this.f19537a) {
                    interfaceC6988n2.F(-1598075873, bVar.f353a);
                    O0.i.a aVar = O0.i.a.f14365a;
                    interfaceC6988n2.P(-1598072430);
                    Object objA = interfaceC6988n2.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (objA == c0912a) {
                        objA = new K.D(1);
                        interfaceC6988n2.t(objA);
                    }
                    interfaceC6988n2.J();
                    O0.i iVarB = p447w1.v.b(aVar, true, (p308oi.l) objA);
                    interfaceC6988n2.P(-1598071185);
                    p308oi.l<A7.b, Unit> lVar = this.f19538b;
                    boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(bVar);
                    Object objA2 = interfaceC6988n2.A();
                    if (zO || objA2 == c0912a) {
                        objA2 = new G2(lVar, 0, bVar);
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    O0.i iVarJ = S.O0.j(K.U.c(iVarB, false, null, null, (p308oi.a) objA2, 15), 0.0f, 0.0f, D2.f19402b, 0.0f, 11);
                    O0.e.b bVar2 = O0.c.a.f14349k;
                    C2057e.k kVar = C2057e.f18731a;
                    C2047a1 c2047a1A = S.Y0.a(C2057e.g(D2.f19403c), bVar2, interfaceC6988n2, 54);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    p506z0.J0 j0Q = interfaceC6988n2.q();
                    O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        Nj.K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar2);
                    } else {
                        interfaceC6988n2.r();
                    }
                    p506z0.H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                    p506z0.H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                    p506z0.H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    p506z0.H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                    p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                    p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
                    String str = bVar.f354b;
                    long j10 = this.f19539c;
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    p446w0.S5.b(str, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n3, 0, 0, 131066);
                    interfaceC6988n2 = interfaceC6988n3;
                    p446w0.R1.b(p411u1.c.a(R.drawable.ic_asset_chevron, interfaceC6988n2, 6), null, null, j10, interfaceC6988n2, 56, 4);
                    interfaceC6988n3.u();
                    interfaceC6988n3.M();
                }
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final List<A7.b> list, final long j10, final p308oi.l<? super A7.b, Unit> onRecordLabelClicked, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        long j11;
        List<A7.b> list2;
        p308oi.l<? super A7.b, Unit> lVar;
        kotlin.jvm.internal.l.g(onRecordLabelClicked, "onRecordLabelClicked");
        C6994q c6994qI = interfaceC6988n.i(1378763498);
        int i11 = i10 | (c6994qI.C(list) ? 4 : 2) | (c6994qI.f(j10) ? 32 : 16) | (c6994qI.C(onRecordLabelClicked) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            list2 = list;
            j11 = j10;
            lVar = onRecordLabelClicked;
            c6994q = c6994qI;
        } else {
            if (list.isEmpty()) {
                p506z0.S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p(list, j10, onRecordLabelClicked, i10) { // from class: Sb.E2

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ List f19434a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ long f19435b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ p308oi.l f19436c;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(1);
                            H2.a(this.f19434a, this.f19435b, this.f19436c, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            c6994q = c6994qI;
            p446w0.S5.b(((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getQuantityString(R.plurals.recordlabel, list.size()), S.O0.j(O0.i.a.f14365a, 0.0f, 0.0f, 0.0f, D2.f19401a, 7), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35690C.d(c6994qI), c6994q, ((i11 << 3) & 896) | 48, 0, 131064);
            j11 = j10;
            list2 = list;
            lVar = onRecordLabelClicked;
            S.S.b(null, C2057e.f18731a, null, null, 0, 0, H0.i.c(-188196251, true, new a(list2, lVar, j11), c6994q), c6994q, 1572912, 61);
        }
        p506z0.S0 s0A1 = c6994q.a0();
        if (s0A1 != null) {
            final long j12 = j11;
            final List<A7.b> list3 = list2;
            final p308oi.l<? super A7.b, Unit> lVar2 = lVar;
            s0A1.f85921d = new p308oi.p(list3, j12, lVar2, i10) { // from class: Sb.F2

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ List f19471a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f19472b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f19473c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    H2.a(this.f19471a, this.f19472b, this.f19473c, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
