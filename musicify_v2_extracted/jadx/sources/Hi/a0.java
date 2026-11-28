package Hi;

import Ei.EnumC1073f;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.n0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.k0;
import p503yi.C6945s;
import p503yi.C6946t;
import p503yi.C6951y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6471c;

    public /* synthetic */ a0(Object obj, int i10, Object obj2) {
        this.f6469a = i10;
        this.f6470b = obj;
        this.f6471c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f6471c;
        Object obj2 = this.f6470b;
        switch (this.f6469a) {
            case 0:
                b0 b0Var = (b0) obj2;
                p408tj.l lVar = b0Var.f6476g0;
                InterfaceC1071d interfaceC1071d = (InterfaceC1071d) obj;
                Fi.g annotations = interfaceC1071d.getAnnotations();
                InterfaceC1069b.a kind = interfaceC1071d.getKind();
                kotlin.jvm.internal.l.f(kind, "getKind(...)");
                Ei.f0 f0Var = b0Var.f6477h0;
                Ei.b0 b0VarH = f0Var.h();
                kotlin.jvm.internal.l.f(b0VarH, "getSource(...)");
                b0 b0Var2 = new b0(lVar, b0Var.f6477h0, interfaceC1071d, b0Var, annotations, kind, b0VarH);
                b0.f6474k0.getClass();
                k0 k0VarD = f0Var.r() == null ? null : k0.d(f0Var.H());
                if (k0VarD == null) {
                    return null;
                }
                Ei.X xL = interfaceC1071d.L();
                AbstractC1207f abstractC1207fB = xL != null ? xL.b(k0VarD) : null;
                List<Ei.X> listW0 = interfaceC1071d.w0();
                kotlin.jvm.internal.l.f(listW0, "getContextReceiverParameters(...)");
                List<Ei.X> list = listW0;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Ei.X) it.next()).b(k0VarD));
                }
                List<Ei.g0> listN = f0Var.n();
                List<n0> listG = b0Var.g();
                AbstractC6333z abstractC6333z = b0Var.f6354g;
                kotlin.jvm.internal.l.d(abstractC6333z);
                b0Var2.Q0(null, abstractC1207fB, arrayList, listN, listG, abstractC6333z, Ei.B.FINAL, f0Var.getVisibility());
                return b0Var2;
            default:
                C6951y.a aVar = (C6951y.a) obj2;
                Collection<AbstractC6333z> collectionB = aVar.b().i().b();
                kotlin.jvm.internal.l.f(collectionB, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(collectionB.size());
                for (AbstractC6333z abstractC6333z2 : collectionB) {
                    kotlin.jvm.internal.l.d(abstractC6333z2);
                    arrayList2.add(new p503yi.e0(abstractC6333z2, new C6945s(abstractC6333z2, aVar, (C6951y) obj)));
                }
                InterfaceC1072e interfaceC1072eB = aVar.b();
                p087dj.f fVar = Bi.m.f1460e;
                if (!Bi.m.b(interfaceC1072eB, Bi.s.a.f1519a) && !Bi.m.b(interfaceC1072eB, Bi.s.a.f1521b)) {
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(new p503yi.e0(p232kj.d.e(aVar.b()).e(), C6946t.f85790a));
                    } else {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            EnumC1073f kind2 = p151gj.h.c(((p503yi.e0) it2.next()).f85726a).getKind();
                            kotlin.jvm.internal.l.f(kind2, "getKind(...)");
                            if (kind2 == EnumC1073f.INTERFACE || kind2 == EnumC1073f.ANNOTATION_CLASS) {
                            }
                        }
                        arrayList2.add(new p503yi.e0(p232kj.d.e(aVar.b()).e(), C6946t.f85790a));
                    }
                }
                return B3.h.h(arrayList2);
        }
    }
}
