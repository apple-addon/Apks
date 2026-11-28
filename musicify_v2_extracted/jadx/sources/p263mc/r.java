package p263mc;

import Ba.C;
import E1.M;
import F9.k;
import I.E0;
import K.i1;
import K.p1;
import Nj.K;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.InterfaceC2095v;
import S.O0;
import Sb.K1;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.C5467r0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.q;
import p347qi.a;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class r implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f65409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f65410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f65411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f65412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f65413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC5499s f65414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f65415g;

    public r(float f10, p1 p1Var, InterfaceC6996r0 interfaceC6996r0, InterfaceC6996r0 interfaceC6996r1, InterfaceC6996r0 interfaceC6996r2, AbstractC5499s abstractC5499s, float f11) {
        this.f65409a = f10;
        this.f65410b = p1Var;
        this.f65411c = interfaceC6996r0;
        this.f65412d = interfaceC6996r1;
        this.f65413e = interfaceC6996r2;
        this.f65414f = abstractC5499s;
        this.f65415g = f11;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
        int iP;
        String string;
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
            int iB = a.b(ExtensionsKt.B(BoxWithConstraints.e(), interfaceC6988n2));
            int iB2 = a.b(ExtensionsKt.B(this.f65409a, interfaceC6988n2));
            InterfaceC6996r0 interfaceC6996r0 = this.f65411c;
            int iP2 = interfaceC6996r0.p();
            InterfaceC6996r0 interfaceC6996r1 = this.f65413e;
            InterfaceC6996r0 interfaceC6996r2 = this.f65412d;
            if (iP2 <= 0 || interfaceC6996r2.p() <= 0 || (iP = (((iB - iB2) - interfaceC6996r0.p()) - interfaceC6996r1.p()) - interfaceC6996r2.p()) < 0) {
                iP = 0;
            }
            int i10 = iP / 2;
            float fV = ExtensionsKt.v(interfaceC6988n2, i10);
            float fV2 = ExtensionsKt.v(interfaceC6988n2, iP - i10);
            i.a aVar = i.a.f14365a;
            i iVarC = i1.c(C2062f1.e(aVar, 1.0f), this.f65410b, true, true);
            E1 e10 = n.f17008c;
            i iVarJ = O0.j(iVarC, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, this.f65409a, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, 0.0f, 8);
            C2057e.l lVar = C2057e.f18733c;
            e.a aVar2 = c.a.f14350m;
            C2103z c2103zA = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC2 = h.c(iVarJ, interfaceC6988n2);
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
            H1.c(c2103zA, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar, interfaceC6988n2);
            interfaceC6988n2.P(424059868);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new E0(interfaceC6996r0, 8);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarA = C5467r0.a(aVar, (p308oi.l) objA);
            e eVar2 = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC3 = h.c(iVarA, interfaceC6988n2);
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
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            C c10 = C.f988a;
            AbstractC5499s abstractC5499s = this.f65414f;
            Bundle arguments = abstractC5499s.getArguments();
            if (arguments == null || (string = arguments.getString("toolbar-title")) == null) {
                string = "";
            }
            c10.d(string, 0, interfaceC6988n2, BR.showDescription, 2);
            interfaceC6988n2.u();
            M.c(C2062f1.f(aVar, fV), interfaceC6988n2);
            interfaceC6988n2.P(424067358);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new C9.k(interfaceC6996r1, 12);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            i iVarA2 = C5467r0.a(aVar, (p308oi.l) objA2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q3 = interfaceC6988n2.q();
            i iVarC4 = h.c(iVarA2, interfaceC6988n2);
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
            H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
            H1.c(j0Q3, eVar, interfaceC6988n2);
            k.e(iHashCode3, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC4, dVar, interfaceC6988n2);
            abstractC5499s.f1(interfaceC6988n2, 0);
            interfaceC6988n2.u();
            M.c(C2062f1.f(aVar, fV2), interfaceC6988n2);
            interfaceC6988n2.P(424080895);
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = new K1(interfaceC6996r2, 10);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            i iVarA3 = C5467r0.a(aVar, (p308oi.l) objA3);
            C2103z c2103zA2 = C2099x.a(lVar, aVar2, interfaceC6988n2, 0);
            int iHashCode4 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q4 = interfaceC6988n2.q();
            i iVarC5 = h.c(iVarA3, interfaceC6988n2);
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
            H1.c(c2103zA2, cVar, interfaceC6988n2);
            H1.c(j0Q4, eVar, interfaceC6988n2);
            k.e(iHashCode4, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC5, dVar, interfaceC6988n2);
            ArrayList arrayListH1 = abstractC5499s.h1(interfaceC6988n2);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            L.b(arrayListH1, AppleMusicApplication.a.c().e(), null, interfaceC6988n2, 0);
            M.c(C2062f1.f(aVar, this.f65415g), interfaceC6988n2);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
