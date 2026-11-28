package p019Aj;

import dj.C18167f;
import fj.AbstractC18496n;
import fj.C18499q;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p067D1.C0748c;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p659gj.C18791j;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Aj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0165t implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C0165t f507a = new C0165t();

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e4, code lost:
    
        if (r8.mo1853O() == null) goto L59;
     */
    @Override // p803oi.InterfaceC21233l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        boolean z10;
        AbstractC23547H abstractC23547HMo1865m;
        AbstractC23594o0 abstractC23594o0M1381v;
        AbstractC23607z returnType;
        InterfaceC1168v Checks = (InterfaceC1168v) obj;
        C0167v c0167v = C0167v.f509a;
        C19981l.m26525g(Checks, "$this$Checks");
        InterfaceC1150k interfaceC1150kMo1223d = Checks.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        if (interfaceC1150kMo1223d instanceof InterfaceC1138e) {
            C18167f c18167f = AbstractC0422m.f1448e;
            if (AbstractC0422m.m766b((InterfaceC1138e) interfaceC1150kMo1223d, C0428s.a.f1508a)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            Collection<? extends InterfaceC1132b> collectionMo1857k = Checks.mo1857k();
            C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
            Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    InterfaceC1150k interfaceC1150kMo1223d2 = ((InterfaceC1168v) it.next()).mo1223d();
                    C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
                    if (interfaceC1150kMo1223d2 instanceof InterfaceC1138e) {
                        C18167f c18167f2 = AbstractC0422m.f1448e;
                        if (AbstractC0422m.m766b((InterfaceC1138e) interfaceC1150kMo1223d2, C0428s.a.f1508a)) {
                            return null;
                        }
                    }
                }
            }
            InterfaceC1150k interfaceC1150kMo1223d3 = Checks.mo1223d();
            InterfaceC1138e interfaceC1138e = interfaceC1150kMo1223d3 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150kMo1223d3 : null;
            if (interfaceC1138e != null) {
                if (!C18791j.m24950f(interfaceC1138e)) {
                    interfaceC1138e = null;
                }
                if (interfaceC1138e != null && (abstractC23547HMo1865m = interfaceC1138e.mo1865m()) != null && (abstractC23594o0M1381v = C0748c.m1381v(abstractC23547HMo1865m)) != null && (returnType = Checks.getReturnType()) != null && C19981l.m26521c(Checks.getName(), C0168w.f516d)) {
                    C18167f c18167f3 = AbstractC0422m.f1448e;
                    if ((AbstractC0422m.m756C(returnType, C0428s.a.f1519h) || AbstractC0422m.m759F(returnType)) && Checks.mo1855g().size() == 1) {
                        AbstractC23607z type = Checks.mo1855g().get(0).getType();
                        C19981l.m26524f(type, "getType(...)");
                        if (C19981l.m26521c(C0748c.m1381v(type), abstractC23594o0M1381v)) {
                            if (Checks.mo1858w0().isEmpty()) {
                            }
                        }
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
            InterfaceC1150k interfaceC1150kMo1223d4 = Checks.mo1223d();
            C19981l.m26524f(interfaceC1150kMo1223d4, "getContainingDeclaration(...)");
            if (C18791j.m24950f(interfaceC1150kMo1223d4)) {
                C18499q c18499q = AbstractC18496n.f59738b;
                InterfaceC1150k interfaceC1150kMo1223d5 = Checks.mo1223d();
                C19981l.m26523e(interfaceC1150kMo1223d5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                AbstractC23547H abstractC23547HMo1865m2 = ((InterfaceC1138e) interfaceC1150kMo1223d5).mo1865m();
                C19981l.m26524f(abstractC23547HMo1865m2, "getDefaultType(...)");
                sb2.append(" or define ''equals(other: " + c18499q.m24665Y(C0748c.m1381v(abstractC23547HMo1865m2)) + "): Boolean''");
            }
            return sb2.toString();
        }
        return null;
    }
}
