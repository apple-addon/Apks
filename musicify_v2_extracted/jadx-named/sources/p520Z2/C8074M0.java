package p520Z2;

import android.os.Build;
import bi.C10076o;
import bi.C10080s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5782T;
import p480X2.AbstractC7612o;
import p480X2.AbstractC7613p;
import p480X2.C7609l;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p500Y2.C7900e;
import p500Y2.InterfaceC7896a;
import p542a3.C8393f;
import p651g3.C18637B;
import p651g3.C18640E;
import p651g3.C18654n;
import p651g3.C18658r;
import p759m3.AbstractC20570b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8074M0 {

    /* JADX INFO: renamed from: Z2.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<C18658r, InterfaceC7616s.b, C18658r> {

        /* JADX INFO: renamed from: a */
        public static final a f28055a = new a();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.r] */
        @Override // p803oi.InterfaceC21237p
        public final C18658r invoke(C18658r c18658r, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C18658r ? bVar2 : c18658r;
        }
    }

    /* JADX INFO: renamed from: Z2.M0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<C18640E, InterfaceC7616s.b, C18640E> {

        /* JADX INFO: renamed from: a */
        public static final b f28056a = new b();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.E] */
        @Override // p803oi.InterfaceC21237p
        public final C18640E invoke(C18640E c18640e, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C18640E ? bVar2 : c18640e;
        }
    }

    /* JADX INFO: renamed from: Z2.M0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21237p<C18658r, InterfaceC7616s.b, C18658r> {

        /* JADX INFO: renamed from: a */
        public static final c f28057a = new c();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.r] */
        @Override // p803oi.InterfaceC21237p
        public final C18658r invoke(C18658r c18658r, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C18658r ? bVar2 : c18658r;
        }
    }

    /* JADX INFO: renamed from: Z2.M0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<C18640E, InterfaceC7616s.b, C18640E> {

        /* JADX INFO: renamed from: a */
        public static final d f28058a = new d();

        /* JADX WARN: Type inference failed for: r2v1, types: [X2.s$b, g3.E] */
        @Override // p803oi.InterfaceC21237p
        public final C18640E invoke(C18640E c18640e, InterfaceC7616s.b bVar) {
            InterfaceC7616s.b bVar2 = bVar;
            return bVar2 instanceof C18640E ? bVar2 : c18640e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7616s m10618a(ArrayList arrayList) {
        InterfaceC7616s interfaceC7616sMo10110d;
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC7616s interfaceC7616s = (InterfaceC7616s) it.next();
            if (interfaceC7616s != null && (interfaceC7616sMo10110d = aVar.mo10110d(interfaceC7616s)) != null) {
                aVar = interfaceC7616sMo10110d;
            }
        }
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m10619b(InterfaceC7608k interfaceC7608k) {
        if ((interfaceC7608k instanceof C8086T) || (interfaceC7608k instanceof C8081Q) || (interfaceC7608k instanceof C8073M)) {
            return true;
        }
        return (interfaceC7608k instanceof C7609l) && Build.VERSION.SDK_INT >= 31;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX INFO: renamed from: c */
    public static void m10620c(C8102a1 c8102a1) {
        boolean zIsEmpty = c8102a1.f25876c.isEmpty();
        ArrayList<InterfaceC7608k> arrayList = c8102a1.f25876c;
        if (!zIsEmpty) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!(((InterfaceC7608k) it.next()) instanceof C8084S)) {
                            if (arrayList.size() != 1) {
                                C18654n c18654n = new C18654n();
                                C10080s.m14400D(arrayList, c18654n.f25876c);
                                arrayList.clear();
                                arrayList.add(c18654n);
                            }
                        }
                    }
                }
            }
            for (InterfaceC7608k interfaceC7608k : arrayList) {
                C19981l.m26523e(interfaceC7608k, "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox");
                ArrayList arrayList2 = ((C8084S) interfaceC7608k).f25876c;
                if (arrayList2.size() != 1) {
                    C18654n c18654n2 = new C18654n();
                    C10080s.m14400D(arrayList2, c18654n2.f25876c);
                    arrayList2.clear();
                    arrayList2.add(c18654n2);
                }
            }
        } else if (arrayList.size() != 1) {
            C18654n c18654n3 = new C18654n();
            C10080s.m14400D(arrayList, c18654n3.f25876c);
            arrayList.clear();
            arrayList.add(c18654n3);
        }
        m10621d(c8102a1);
        m10622e(c8102a1, new C5782T(3));
    }

    /* JADX INFO: renamed from: d */
    public static final void m10621d(AbstractC7613p abstractC7613p) {
        AbstractC20570b abstractC20570b;
        AbstractC20570b abstractC20570b2;
        for (InterfaceC7608k interfaceC7608k : abstractC7613p.f25876c) {
            if (interfaceC7608k instanceof AbstractC7613p) {
                m10621d((AbstractC7613p) interfaceC7608k);
            }
        }
        C18658r c18658r = (C18658r) abstractC7613p.mo10106a().mo10104b(null, a.f28055a);
        if (c18658r == null || (abstractC20570b = c18658r.f60136a) == null) {
            abstractC20570b = AbstractC20570b.e.f66732a;
        }
        boolean z10 = abstractC20570b instanceof AbstractC20570b.e;
        ArrayList arrayList = abstractC7613p.f25876c;
        if (z10 && (arrayList == null || !arrayList.isEmpty())) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C18658r c18658r2 = (C18658r) ((InterfaceC7608k) it.next()).mo10106a().mo10104b(null, c.f28057a);
                if ((c18658r2 != null ? c18658r2.f60136a : null) instanceof AbstractC20570b.c) {
                    abstractC7613p.mo10108c(C18637B.m24768a(abstractC7613p.mo10106a()));
                    break;
                }
            }
        }
        C18640E c18640e = (C18640E) abstractC7613p.mo10106a().mo10104b(null, b.f28056a);
        if (c18640e == null || (abstractC20570b2 = c18640e.f60100a) == null) {
            abstractC20570b2 = AbstractC20570b.e.f66732a;
        }
        if (abstractC20570b2 instanceof AbstractC20570b.e) {
            if (arrayList == null || !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C18640E c18640e2 = (C18640E) ((InterfaceC7608k) it2.next()).mo10106a().mo10104b(null, d.f28058a);
                    if ((c18640e2 != null ? c18640e2.f60100a : null) instanceof AbstractC20570b.c) {
                        abstractC7613p.mo10108c(C18637B.m24770c(abstractC7613p.mo10106a()));
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10622e(AbstractC7613p abstractC7613p, C5782T c5782t) {
        int i10 = 0;
        for (Object obj : abstractC7613p.f25876c) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC7608k interfaceC7608k = (InterfaceC7608k) c5782t.invoke((InterfaceC7608k) obj);
            abstractC7613p.f25876c.set(i10, interfaceC7608k);
            if (interfaceC7608k instanceof AbstractC7613p) {
                m10622e((AbstractC7613p) interfaceC7608k, c5782t);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final LinkedHashMap m10623f(AbstractC7613p abstractC7613p) {
        Pair pair;
        ArrayList arrayList = abstractC7613p.f25876c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC7608k interfaceC7608k = (InterfaceC7608k) obj;
            InterfaceC7616s interfaceC7616sMo10106a = interfaceC7608k.mo10106a();
            Pair pair2 = interfaceC7616sMo10106a.mo10103a(C8070K0.f28049a) ? (Pair) interfaceC7616sMo10106a.mo10104b(new Pair(null, InterfaceC7616s.a.f25880a), C8072L0.f28053a) : new Pair(null, interfaceC7616sMo10106a);
            C7897b c7897b = (C7897b) pair2.component1();
            InterfaceC7616s interfaceC7616s = (InterfaceC7616s) pair2.component2();
            InterfaceC7896a interfaceC7896a = c7897b != null ? c7897b.f26960a : null;
            if (interfaceC7896a instanceof C7900e) {
                pair = new Pair(interfaceC7896a, interfaceC7616s);
            } else {
                if (interfaceC7896a instanceof C8393f) {
                    ((C8393f) interfaceC7896a).getClass();
                }
                pair = new Pair(null, interfaceC7616s);
            }
            C7900e c7900e = (C7900e) pair.component1();
            InterfaceC7616s interfaceC7616s2 = (InterfaceC7616s) pair.component2();
            if (c7900e != null && !(interfaceC7608k instanceof C8084S) && !(interfaceC7608k instanceof AbstractC7612o)) {
                String str = c7900e.f26962a + '+' + i10;
                C7900e c7900e2 = new C7900e(str, c7900e.f26963b);
                Object arrayList2 = linkedHashMap.get(str);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(str, arrayList2);
                }
                ((List) arrayList2).add(c7900e2);
                interfaceC7608k.mo10108c(interfaceC7616s2.mo10110d(new C7897b(c7900e2)));
            }
            if (interfaceC7608k instanceof AbstractC7613p) {
                for (Map.Entry entry : m10623f((AbstractC7613p) interfaceC7608k).entrySet()) {
                    String str2 = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    Object arrayList3 = linkedHashMap.get(str2);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(str2, arrayList3);
                    }
                    ((List) arrayList3).addAll(list);
                }
            }
            i10 = i11;
        }
        return linkedHashMap;
    }
}
