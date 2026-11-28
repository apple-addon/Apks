package Hi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.k0;
import p426uj.p0;
import p503yi.C6951y;

/* JADX INFO: renamed from: Hi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1208g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6497b;

    public /* synthetic */ C1208g(Object obj, int i10) {
        this.f6496a = i10;
        this.f6497b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC1071d interfaceC1071dB;
        List list;
        p388sj.w wVar;
        b0 b0Var;
        Object obj = this.f6497b;
        switch (this.f6496a) {
            case 0:
                AbstractC1211j abstractC1211j = (AbstractC1211j) obj;
                abstractC1211j.getClass();
                p388sj.w wVar2 = (p388sj.w) abstractC1211j;
                InterfaceC1072e interfaceC1072eR = wVar2.r();
                p042bi.x xVar = p042bi.x.f36258a;
                if (interfaceC1072eR == null) {
                    return xVar;
                }
                Collection<InterfaceC1071d> collectionF = interfaceC1072eR.f();
                kotlin.jvm.internal.l.f(collectionF, "getConstructors(...)");
                ArrayList arrayList = new ArrayList();
                for (InterfaceC1071d interfaceC1071d : collectionF) {
                    b0.a aVar = b0.f6474k0;
                    kotlin.jvm.internal.l.d(interfaceC1071d);
                    aVar.getClass();
                    p408tj.c storageManager = abstractC1211j.f6505e;
                    kotlin.jvm.internal.l.g(storageManager, "storageManager");
                    k0 k0VarD = wVar2.r() == null ? null : k0.d(wVar2.H());
                    if (k0VarD == null || (interfaceC1071dB = interfaceC1071d.b(k0VarD)) == null) {
                        wVar = wVar2;
                        b0Var = null;
                    } else {
                        Fi.g annotations = interfaceC1071d.getAnnotations();
                        InterfaceC1069b.a kind = interfaceC1071d.getKind();
                        kotlin.jvm.internal.l.f(kind, "getKind(...)");
                        Ei.b0 b0VarH = abstractC1211j.h();
                        kotlin.jvm.internal.l.f(b0VarH, "getSource(...)");
                        b0 b0Var2 = new b0(storageManager, abstractC1211j, interfaceC1071dB, null, annotations, kind, b0VarH);
                        List<n0> listG = interfaceC1071d.g();
                        if (listG == null) {
                            D.I0(28);
                            throw null;
                        }
                        k0 k0Var = k0VarD;
                        ArrayList arrayListP0 = D.P0(b0Var2, listG, k0Var, false, false, null);
                        if (arrayListP0 == null) {
                            wVar = wVar2;
                            b0Var = null;
                        } else {
                            p426uj.H hC = p426uj.L.c(L0.a.r(interfaceC1071dB.getReturnType().K0()), wVar2.m());
                            Ei.X xL = interfaceC1071d.L();
                            Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
                            W wH = xL != null ? p151gj.g.h(b0Var2, k0Var.h(xL.getType(), p0.INVARIANT), c0051a) : null;
                            InterfaceC1072e interfaceC1072eR2 = wVar2.r();
                            if (interfaceC1072eR2 != null) {
                                List<Ei.X> listW0 = interfaceC1071d.w0();
                                kotlin.jvm.internal.l.f(listW0, "getContextReceiverParameters(...)");
                                List<Ei.X> list2 = listW0;
                                ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
                                int i10 = 0;
                                for (Object obj2 : list2) {
                                    int i11 = i10 + 1;
                                    if (i10 < 0) {
                                        p042bi.o.z();
                                        throw null;
                                    }
                                    Ei.X x10 = (Ei.X) obj2;
                                    AbstractC6333z abstractC6333zH = k0Var.h(x10.getType(), p0.INVARIANT);
                                    p309oj.f value = x10.getValue();
                                    kotlin.jvm.internal.l.e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                                    p388sj.w wVar3 = wVar2;
                                    p309oj.a aVar2 = new p309oj.a(interfaceC1072eR2, abstractC6333zH, ((p309oj.e) value).a());
                                    Gj.n nVar = p087dj.g.f56907a;
                                    arrayList2.add(new W(interfaceC1072eR2, aVar2, c0051a, p087dj.f.o(p087dj.g.f56908b + '_' + i10)));
                                    i10 = i11;
                                    wVar2 = wVar3;
                                }
                                list = arrayList2;
                            } else {
                                list = xVar;
                            }
                            wVar = wVar2;
                            b0Var2.Q0(wH, null, list, abstractC1211j.n(), arrayListP0, hC, Ei.B.FINAL, abstractC1211j.f6506f);
                            b0Var = b0Var2;
                        }
                    }
                    if (b0Var != null) {
                        arrayList.add(b0Var);
                    }
                    wVar2 = wVar;
                }
                return arrayList;
            default:
                C6951y c6951y = (C6951y) obj;
                p288nj.l lVarJ0 = c6951y.getDescriptor().j0();
                kotlin.jvm.internal.l.f(lVarJ0, "getStaticScope(...)");
                return c6951y.r(lVarJ0, yi.E.c.INHERITED);
        }
    }
}
