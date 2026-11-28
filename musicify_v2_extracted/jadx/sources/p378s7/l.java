package p378s7;

import E8.a;
import H0.h;
import Kf.f;
import O0.i;
import Q.k;
import S.C2087q0;
import S.EnumC2088r0;
import V0.AbstractC2555v;
import V0.i0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.J;
import p024b0.R0;
import p024b0.S0;
import p024b0.T0;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p446w0.C6510u5;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f75391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f75393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f75394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ X f75395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f75396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f75397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f75398h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ AbstractC2555v f75399j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f75400k;
    public final /* synthetic */ h l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f75401x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f75402y;

    public l(i iVar, boolean z10, String str, p308oi.l lVar, X x10, C6510u5 c6510u5, p308oi.l lVar2, int i10, AbstractC2555v abstractC2555v, k kVar, h hVar, int i11, long j10) {
        this.f75391a = iVar;
        this.f75392b = z10;
        this.f75393c = str;
        this.f75394d = lVar;
        this.f75395e = x10;
        this.f75396f = c6510u5;
        this.f75397g = lVar2;
        this.f75398h = i10;
        this.f75399j = abstractC2555v;
        this.f75400k = kVar;
        this.l = hVar;
        this.f75401x = i11;
        this.f75402y = j10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) interfaceC6988n2.y(C5675o0.f67973p);
            i iVarF = f.f(this.f75391a, p003a0.h.a(n.f75405c));
            boolean z10 = this.f75392b;
            i iVarA = i.a.f14365a;
            if (z10) {
                iVarA = C2087q0.a(iVarA, EnumC2088r0.Min);
            }
            i iVarD1 = iVarF.d1(iVarA);
            interfaceC6988n2.P(308664759);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new a(this.f75399j, 7);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarA2 = S0.l.a(iVarD1, (p308oi.l) objA);
            T0 t9 = new T0(0, 1, 7, 113);
            interfaceC6988n2.P(308678758);
            final String str = this.f75393c;
            boolean zO = interfaceC6988n2.O(str);
            final p308oi.l<String, Unit> lVar = this.f75394d;
            boolean zO2 = zO | interfaceC6988n2.O(lVar) | interfaceC6988n2.O(interfaceC5645a1);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new p308oi.l() { // from class: s7.h
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        R0 KeyboardActions = (R0) obj;
                        l.g(KeyboardActions, "$this$KeyboardActions");
                        String str2 = str;
                        if (str2.length() > 0) {
                            lVar.invoke(str2);
                        }
                        InterfaceC5645a1 interfaceC5645a2 = interfaceC5645a1;
                        if (interfaceC5645a2 != null) {
                            interfaceC5645a2.b();
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            S0 s10 = new S0((p308oi.l) objA2, null, null, null, null, 62);
            C6510u5 c6510u5 = this.f75396f;
            X xA = X.a(this.f75395e, c6510u5.f79836a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            i0 i0Var = new i0(c6510u5.f79844i);
            h hVar = this.l;
            String str2 = this.f75393c;
            boolean z11 = this.f75392b;
            k kVar = this.f75400k;
            int i10 = this.f75401x;
            long j10 = this.f75402y;
            p308oi.l<String, Unit> lVar2 = this.f75397g;
            J.b(str2, lVar2, iVarA2, false, xA, t9, s10, z11, this.f75398h, 0, null, null, null, i0Var, H0.i.c(1275288579, true, new k(str2, z11, kVar, hVar, c6510u5, i10, j10, lVar2), interfaceC6988n2), interfaceC6988n2, 0, 196608, 15384);
        }
        return Unit.f62964a;
    }
}
