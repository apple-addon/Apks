package p782nj;

import bi.C10077p;
import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p063Cj.C0651a;
import p085Dj.C0907d;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p659gj.C18797p;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: nj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20908w extends AbstractC20886a {

    /* JADX INFO: renamed from: b */
    public final InterfaceC20897l f67812b;

    /* JADX INFO: renamed from: nj.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC20897l m27465a(String message, Collection types) {
            InterfaceC20897l c20887b;
            C19981l.m26525g(message, "message");
            C19981l.m26525g(types, "types");
            Collection collection = types;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC23607z) it.next()).mo8499l());
            }
            C0907d c0907dM1248b = C0651a.m1248b(arrayList);
            int i10 = c0907dM1248b.f2981a;
            if (i10 != 0) {
                c20887b = i10 != 1 ? new C20887b(message, (InterfaceC20897l[]) c0907dM1248b.toArray(new InterfaceC20897l[0])) : (InterfaceC20897l) c0907dM1248b.get(0);
            } else {
                c20887b = InterfaceC20897l.b.f67795b;
            }
            return c0907dM1248b.f2981a <= 1 ? c20887b : new C20908w(c20887b);
        }
    }

    public C20908w(InterfaceC20897l interfaceC20897l) {
        this.f67812b = interfaceC20897l;
    }

    @Override // p782nj.AbstractC20886a, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C18797p.m25046a(super.mo3365b(name, location), C20906u.f67810a);
    }

    @Override // p782nj.AbstractC20886a, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        Collection<InterfaceC1150k> collectionMo3318d = super.mo3318d(kindFilter, interfaceC21233l);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionMo3318d) {
            if (((InterfaceC1150k) obj) instanceof InterfaceC1130a) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.component1();
        List list2 = (List) pair.component2();
        C19981l.m26523e(list, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return C10083v.m14465u0(list2, C18797p.m25046a(list, C20907v.f67811a));
    }

    @Override // p782nj.AbstractC20886a, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C18797p.m25046a(super.mo3367f(name, location), C20905t.f67809a);
    }

    @Override // p782nj.AbstractC20886a
    /* JADX INFO: renamed from: i */
    public final InterfaceC20897l mo27457i() {
        return this.f67812b;
    }
}
