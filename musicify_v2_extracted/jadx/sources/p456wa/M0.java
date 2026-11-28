package p456wa;

import E1.M;
import F9.k;
import K.U;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import R6.b;
import Rb.n;
import S.A;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import U5.C2442p;
import android.graphics.Bitmap;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p042bi.o;
import p042bi.v;
import p221k8.C5234v1;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.q;
import p411u1.f;
import p446w0.R1;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M0 implements q<A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<Bitmap> f81952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f81953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f81954d;

    public M0(int i10, List list, a aVar, ArrayList arrayList) {
        this.f81951a = i10;
        this.f81952b = list;
        this.f81953c = aVar;
        this.f81954d = arrayList;
    }

    @Override // p308oi.q
    public final Unit invoke(A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        i.a aVar;
        A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar2 = i.a.f14365a;
            e eVar = c.a.f14339a;
            boolean z10 = false;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(aVar2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar2, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            i iVarD = C2062f1.d(aVar2, 1.0f);
            List<Bitmap> list = this.f81952b;
            int i10 = this.f81951a;
            J0.a(iVarD, i10, list, interfaceC6988n2, 6);
            i iVarA = c2086q.a(aVar2, eVar);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = h.c(iVarA, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar2, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            int i11 = 5;
            List listG0 = v.G0(this.f81954d, 5);
            interfaceC6988n2.P(2002748858);
            int i12 = 0;
            for (Object obj : listG0) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    o.z();
                    throw null;
                }
                String str = (String) obj;
                interfaceC6988n2.P(2002749651);
                if (i12 == 0) {
                    M.c(C2062f1.f(aVar2, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35817b), interfaceC6988n2);
                }
                interfaceC6988n2.J();
                E1 e10 = n.f17008c;
                InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                C2086q c2086q2 = c2086q;
                int i14 = i10;
                int i15 = i12;
                int i16 = i11;
                i.a aVar4 = aVar2;
                S5.b(str, C2062f1.e(b.d(O0.h(aVar2, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, 0.0f, 2), O0.f81965c.get(i12).floatValue()), 1.0f), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(i11), 0L, 0, false, 2, 0, null, ((g) interfaceC6988n2.y(n.f17010e)).f35699b.d(interfaceC6988n2), interfaceC6988n3, 0, 24576, 113656);
                interfaceC6988n2 = interfaceC6988n3;
                interfaceC6988n2.P(2002775717);
                if (i15 == o.s(listG0)) {
                    aVar = aVar4;
                    M.c(C2062f1.f(aVar, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b), interfaceC6988n2);
                } else {
                    aVar = aVar4;
                }
                interfaceC6988n2.J();
                aVar2 = aVar;
                i12 = i13;
                i10 = i14;
                c2086q = c2086q2;
                i11 = i16;
                z10 = false;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            String strR = O1.q.r(R.string.replay_share_top_genres_context_description, new Object[]{String.valueOf(i10)}, interfaceC6988n2);
            i iVarA2 = c2086q.a(C2062f1.n(O0.j(aVar2, 0.0f, 0.0f, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35817b, O0.f81964b, 3), O0.f81963a), c.a.f14347i);
            interfaceC6988n2.P(-2142918483);
            a<Unit> aVar5 = this.f81953c;
            boolean zO = interfaceC6988n2.O(aVar5);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new C5234v1(1, aVar5);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarC3 = U.c(iVarA2, false, null, null, (a) objA, 15);
            interfaceC6988n2.P(-2142915159);
            boolean zO2 = interfaceC6988n2.O(strR);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C2442p(strR, 3);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            R1.c(f.b(R.drawable.ic_actionsheet_share, interfaceC6988n2, 54), null, p447w1.v.b(iVarC3, false, (p308oi.l) objA2), ((p036bc.a) interfaceC6988n2.y(n.f17009d)).f35667z, interfaceC6988n2, 48, 0);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
