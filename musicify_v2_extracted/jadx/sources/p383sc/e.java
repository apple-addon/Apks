package p383sc;

import E1.M;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2095v;
import S.Y0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p302oc.b;
import p308oi.q;
import p425ui.j;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f75605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<k> f75606b;

    public e(float f10, List list) {
        float f11 = b.f67331a;
        this.f75605a = f10;
        this.f75606b = list;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2095v BoxWithConstraints = interfaceC2095v;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float fD = BoxWithConstraints.d();
            float f10 = this.f75605a;
            int iH = j.h((int) (fD / f10), 1, 3);
            ArrayList<List> arrayListS = v.S(this.f75606b, iH);
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            float f11 = b.f67331a;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarE, interfaceC6988n2);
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
            interfaceC6988n2.P(-1155528903);
            for (List list : arrayListS) {
                i iVarE2 = C2062f1.e(aVar, 1.0f);
                C2047a1 c2047a1A = Y0.a(C2057e.f18735e, c.a.f14348j, interfaceC6988n2, 6);
                int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q2 = interfaceC6988n2.q();
                i iVarC2 = h.c(iVarE2, interfaceC6988n2);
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
                H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(1111753569);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    y.c((k) it.next(), interfaceC6988n2, BR.textColorOverride);
                }
                interfaceC6988n2.J();
                int size = iH - list.size();
                interfaceC6988n2.P(1111767566);
                for (int i10 = 0; i10 < size; i10++) {
                    M.c(C2062f1.s(aVar, f10), interfaceC6988n2);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
