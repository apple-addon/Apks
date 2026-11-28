package Vb;

import C3.C0984b;
import S.C2057e;
import S.C2062f1;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import V0.AbstractC2555v;
import V0.C2558y;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p507z1.C7036y;

/* JADX INFO: renamed from: Vb.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2569d0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f23890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f23891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f23893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f23894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f23895f;

    public C2569d0(Integer num, boolean z10, String str, String str2, boolean z11, String str3) {
        this.f23890a = num;
        this.f23891b = z10;
        this.f23892c = str;
        this.f23893d = str2;
        this.f23894e = z11;
        this.f23895f = str3;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        int i10;
        O0.i.a aVar;
        C2569d0 c2569d0;
        boolean z10;
        InterfaceC6988n interfaceC6988n2;
        long j10;
        InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n3.j()) {
            interfaceC6988n3.I();
        } else {
            interfaceC6988n3.P(-260037569);
            C2086q c2086q = C2086q.f18836a;
            O0.i.a aVar2 = O0.i.a.f14365a;
            Integer num2 = this.f23890a;
            if (num2 != null) {
                long j11 = ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z;
                interfaceC6988n3.P(-260034364);
                Object objA = interfaceC6988n3.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = AbstractC2555v.a.h(new Pair[]{new Pair(Float.valueOf(0.5f), new C2558y(j11)), new Pair(Float.valueOf(1.0f), new C2558y(C2558y.b(j11, 0.2f)))}, 0.0f, 0.0f, 14);
                    interfaceC6988n3.t(objA);
                }
                AbstractC2555v abstractC2555v = (AbstractC2555v) objA;
                interfaceC6988n3.J();
                p507z1.X xD = ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).f35693F.c(interfaceC6988n3).d(interfaceC6988n3);
                p507z1.L l = xD.f86331a;
                float alpha = l.f86281a.getAlpha();
                C7036y c7036y = xD.f86332b;
                int i11 = c7036y.f86420a;
                p507z1.D d10 = xD.f86333c;
                p507z1.C c10 = d10 != null ? d10.f86239a : null;
                K1.k bVar = K1.k.a.f9880a;
                if (abstractC2555v == null) {
                    j10 = j11;
                } else if (abstractC2555v instanceof V0.i0) {
                    j10 = j11;
                    long jK = C0984b.k(((V0.i0) abstractC2555v).f23277a, alpha);
                    if (jK != 16) {
                        bVar = new K1.c(jK);
                    }
                } else {
                    j10 = j11;
                    if (!(abstractC2555v instanceof V0.d0)) {
                        throw new p020ai.n();
                    }
                    bVar = new K1.b((V0.d0) abstractC2555v, alpha);
                }
                p507z1.X x10 = new p507z1.X(new p507z1.L(bVar, l.f86282b, l.f86283c, l.f86284d, l.f86285e, l.f86286f, l.f86287g, l.f86288h, l.f86289i, l.f86290j, l.f86291k, l.l, l.f86292m, l.f86293n, c10, l.f86295p), new C7036y(i11, c7036y.f86421b, c7036y.f86422c, c7036y.f86423d, d10 != null ? d10.f86240b : null, c7036y.f86425f, c7036y.f86426g, c7036y.f86427h, c7036y.f86428i), d10);
                String str = NumberFormat.getInstance(Locale.getDefault()).format(num2);
                O0.i iVarA = c2086q.a(O0.j(aVar2, C2573f0.f23909b, C2573f0.f23908a, 0.0f, 0.0f, 12), O0.c.a.f14339a);
                kotlin.jvm.internal.l.d(str);
                aVar = aVar2;
                i10 = 2;
                S5.b(str, iVarA, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, interfaceC6988n3, 0, 0, 131064);
                interfaceC6988n3 = interfaceC6988n3;
            } else {
                i10 = 2;
                aVar = aVar2;
            }
            interfaceC6988n3.J();
            O0.i iVarA2 = c2086q.a(C2062f1.e(O0.f(aVar, C2573f0.f23909b), 1.0f), O0.c.a.f14345g);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, this.f23891b ? O0.c.a.f14351n : O0.c.a.f14350m, interfaceC6988n3, 0);
            int iHashCode = Long.hashCode(interfaceC6988n3.m());
            p506z0.J0 j0Q = interfaceC6988n3.q();
            O0.i iVarC = O0.h.c(iVarA2, interfaceC6988n3);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n3.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n3.G();
            if (interfaceC6988n3.g()) {
                interfaceC6988n3.H(aVar3);
            } else {
                interfaceC6988n3.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n3);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
            H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
            interfaceC6988n3.P(-1562856263);
            String str2 = this.f23892c;
            if (str2 != null) {
                InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
                c2569d0 = this;
                S5.b(str2, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).f35717u.d(interfaceC6988n3), interfaceC6988n4, 0, 24960, 110586);
                interfaceC6988n3 = interfaceC6988n4;
            } else {
                c2569d0 = this;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(-1562843408);
            String str3 = c2569d0.f23893d;
            boolean z11 = c2569d0.f23894e;
            if (str3 != null) {
                InterfaceC6988n interfaceC6988n5 = interfaceC6988n3;
                z10 = z11;
                S5.b(str3, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, z11 ? i10 : 1, false, z11 ? 1 : Integer.MAX_VALUE, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).w.d(interfaceC6988n3), interfaceC6988n5, 0, 0, 110586);
                interfaceC6988n3 = interfaceC6988n5;
            } else {
                z10 = z11;
            }
            interfaceC6988n3.J();
            interfaceC6988n3.P(-1562827856);
            String str4 = c2569d0.f23895f;
            if (str4 != null) {
                InterfaceC6988n interfaceC6988n6 = interfaceC6988n3;
                S5.b(str4, null, ((p036bc.a) interfaceC6988n3.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, z10 ? i10 : 1, false, z10 ? 1 : Integer.MAX_VALUE, 0, null, ((p036bc.g) interfaceC6988n3.y(Rb.n.f17010e)).w.d(interfaceC6988n3), interfaceC6988n6, 0, 0, 110586);
                interfaceC6988n2 = interfaceC6988n6;
            } else {
                interfaceC6988n2 = interfaceC6988n3;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
