package Ba;

import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import V0.C2558y;
import android.app.Activity;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p268mh.C5511h;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f1017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f1018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f1019c;

    public D(p003a0.g gVar, l0 l0Var, H0.h hVar) {
        this.f1017a = gVar;
        this.f1018b = l0Var;
        this.f1019c = hVar;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC5563g.a.d dVar;
        S.A DropdownMenu = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(DropdownMenu, "$this$DropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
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
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            Activity activity = (Activity) interfaceC6988n2.y(p110f.g.f57458a);
            BlurTarget blurTarget = (BlurTarget) interfaceC6988n2.y(Rb.n.f17006a);
            C5525w c5525w = (C5525w) interfaceC6988n2.y(Rb.n.f17007b);
            p003a0.g gVar = this.f1017a;
            l0 l0Var = this.f1018b;
            if (activity == null || blurTarget == null) {
                dVar = dVar2;
                if (c5525w != null) {
                    interfaceC6988n2.P(-1542818512);
                    l0 l0Var2 = l0Var == null ? l0.f1160c : l0Var;
                    interfaceC6988n2.P(1197160504);
                    boolean zM = kotlin.jvm.internal.l.c(l0Var2, l0.f1160c) ? B3.h.m(interfaceC6988n2) : l0Var2.f1161a;
                    interfaceC6988n2.J();
                    C2076l.a(C5511h.b(Kf.f.f(c2086q.b(), gVar), c5525w, new p268mh.x(zM ? C2558y.f23304b : C2558y.f23307e, (p268mh.z) null, 16.0f, 0.0f, 24), null, 4), interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1541753724);
                    interfaceC6988n2.J();
                }
            } else {
                interfaceC6988n2.P(-1543836862);
                O0.i iVarF = Kf.f.f(c2086q.b(), gVar);
                interfaceC6988n2.P(1197131177);
                boolean zC = interfaceC6988n2.C(activity) | interfaceC6988n2.C(blurTarget);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new Aa.h(activity, 1, blurTarget);
                    interfaceC6988n2.t(objA);
                }
                p308oi.l lVar = (p308oi.l) objA;
                interfaceC6988n2.J();
                dVar = dVar2;
                R1.e.b(lVar, iVarF, null, interfaceC6988n2, 0, 4);
                interfaceC6988n2.J();
            }
            j0 j0Var = j0.f1143a;
            O0.i applyColorSchemeRoundRect = C2062f1.e(aVar, 1.0f);
            float fB = ExtensionsKt.B(E1.M.f(interfaceC6988n2, R.dimen.corner_radius_xxl), interfaceC6988n2);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
            kotlin.jvm.internal.l.g(applyColorSchemeRoundRect, "$this$applyColorSchemeRoundRect");
            if (l0Var != null && !l0Var.equals(l0.f1160c)) {
                applyColorSchemeRoundRect = S0.l.a(applyColorSchemeRoundRect, new h0(l0Var, jFloatToRawIntBits));
            }
            O0.i iVarD = ExtensionsKt.d(applyColorSchemeRoundRect, E1.M.f(interfaceC6988n2, R.dimen.floating_view_elevation), gVar);
            E1 e10 = Rb.n.f17009d;
            O0.i iVarH = O0.h(K.E.a(E1.M.f(interfaceC6988n2, R.dimen.apple_material_bg_stroke), ((p036bc.a) interfaceC6988n2.y(e10)).f35633T, C1565w.b(iVarD, ((p036bc.a) interfaceC6988n2.y(e10)).f35632S, gVar), gVar), 0.0f, U.f1049a, 1);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarH, interfaceC6988n2);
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
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            this.f1019c.invoke(S.B.f18549a, interfaceC6988n2, 6);
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
