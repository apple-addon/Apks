package O4;

import F.c0;
import F.e0;
import H.C1151a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.C3148l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f14631f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.o f14633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f14634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f14635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0<C1807q> f14636e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static String a(R4.e context, int i10) {
            kotlin.jvm.internal.l.g(context, "context");
            if (i10 <= 16777215) {
                return String.valueOf(i10);
            }
            try {
                String resourceName = context.f16866a.getResources().getResourceName(i10);
                kotlin.jvm.internal.l.d(resourceName);
                return resourceName;
            } catch (Resources.NotFoundException unused) {
                return String.valueOf(i10);
            }
        }

        public static Fj.i b(G g10) {
            kotlin.jvm.internal.l.g(g10, "<this>");
            return Fj.p.x(new Aa.g(3), g10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final G f14637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f14638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f14641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f14642f;

        public b(G destination, Bundle bundle, boolean z10, int i10, boolean z11, int i11) {
            kotlin.jvm.internal.l.g(destination, "destination");
            this.f14637a = destination;
            this.f14638b = bundle;
            this.f14639c = z10;
            this.f14640d = i10;
            this.f14641e = z11;
            this.f14642f = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(b other) {
            kotlin.jvm.internal.l.g(other, "other");
            boolean z10 = other.f14639c;
            boolean z11 = this.f14639c;
            if (z11 && !z10) {
                return 1;
            }
            if (!z11 && z10) {
                return -1;
            }
            int i10 = this.f14640d - other.f14640d;
            if (i10 > 0) {
                return 1;
            }
            if (i10 < 0) {
                return -1;
            }
            Bundle bundle = other.f14638b;
            Bundle source = this.f14638b;
            if (source != null && bundle == null) {
                return 1;
            }
            if (source == null && bundle != null) {
                return -1;
            }
            if (source != null) {
                kotlin.jvm.internal.l.g(source, "source");
                int size = source.size();
                kotlin.jvm.internal.l.d(bundle);
                int size2 = size - bundle.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z12 = other.f14641e;
            boolean z13 = this.f14641e;
            if (z13 && !z12) {
                return 1;
            }
            if (z13 || !z12) {
                return this.f14642f - other.f14642f;
            }
            return -1;
        }
    }

    static {
        new LinkedHashMap();
    }

    public G(S<? extends G> navigator) {
        kotlin.jvm.internal.l.g(navigator, "navigator");
        LinkedHashMap linkedHashMap = T.f14696b;
        this.f14632a = T.a.a(navigator.getClass());
        this.f14633b = new R4.o(this);
        this.f14636e = new c0<>(0);
    }

    public final Bundle d(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f14633b.f16918d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String name = (String) entry.getKey();
            r rVar = (r) entry.getValue();
            rVar.getClass();
            kotlin.jvm.internal.l.g(name, "name");
            if (rVar.f14718c && (obj = rVar.f14719d) != null) {
                rVar.f14716a.e(bundleA, name, obj);
            }
        }
        if (bundle != null) {
            bundleA.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String name2 = (String) entry2.getKey();
                r rVar2 = (r) entry2.getValue();
                rVar2.getClass();
                kotlin.jvm.internal.l.g(name2, "name");
                N<Object> n10 = rVar2.f14716a;
                if (rVar2.f14717b || !bundleA.containsKey(name2) || !p218k5.b.d(name2, bundleA)) {
                    try {
                        n10.a(name2, bundleA);
                    } catch (IllegalStateException unused) {
                    }
                }
                StringBuilder sbH = C1151a.h("Wrong argument type for '", name2, "' in argument savedState. ");
                sbH.append(n10.b());
                sbH.append(" expected.");
                throw new IllegalArgumentException(sbH.toString().toString());
            }
        }
        return bundleA;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    public final int[] e(G g10) {
        C3148l c3148l = new C3148l();
        while (true) {
            H h3 = this.f14634c;
            H h10 = g10 != null ? g10.f14634c : null;
            R4.o oVar = this.f14633b;
            if (h10 != null) {
                H h11 = g10.f14634c;
                kotlin.jvm.internal.l.d(h11);
                if (h11.y(oVar.f16919e) != this) {
                    if (h3 != null || h3.f14644g.f16926c != oVar.f16919e) {
                        c3148l.addFirst(this);
                    }
                    if (!kotlin.jvm.internal.l.c(h3, g10) || h3 == null) {
                        break;
                    }
                    this = h3;
                } else {
                    c3148l.addFirst(this);
                    break;
                }
            } else {
                if (h3 != null) {
                    c3148l.addFirst(this);
                } else {
                    c3148l.addFirst(this);
                }
                if (!kotlin.jvm.internal.l.c(h3, g10)) {
                    break;
                }
                this = h3;
            }
        }
        List listM0 = p042bi.v.M0(c3148l);
        ArrayList arrayList = new ArrayList(p042bi.p.A(listM0, 10));
        Iterator it = listM0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((G) it.next()).f14633b.f16919e));
        }
        return p042bi.v.L0(arrayList);
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this != obj) {
            if (obj != null && (obj instanceof G)) {
                R4.o oVar = this.f14633b;
                ArrayList arrayList = oVar.f16917c;
                G g10 = (G) obj;
                R4.o oVar2 = g10.f14633b;
                boolean zC = kotlin.jvm.internal.l.c(arrayList, oVar2.f16917c);
                c0<C1807q> c0Var = this.f14636e;
                int iH = c0Var.h();
                c0<C1807q> c0Var2 = g10.f14636e;
                if (iH != c0Var2.h()) {
                    z10 = false;
                    break;
                }
                Iterator it = ((Fj.a) Fj.p.t(new e0(c0Var))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!kotlin.jvm.internal.l.c(c0Var.e(iIntValue), c0Var2.e(iIntValue))) {
                        z10 = false;
                        break;
                    }
                }
                if (g().size() != g10.g().size()) {
                    z11 = false;
                    break;
                }
                Iterator it2 = p042bi.v.Q(g().entrySet()).f36256b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!g10.g().containsKey(entry.getKey()) || !kotlin.jvm.internal.l.c(g10.g().get(entry.getKey()), entry.getValue())) {
                        z11 = false;
                        break;
                    }
                }
                if (oVar.f16919e != oVar2.f16919e || !kotlin.jvm.internal.l.c(oVar.f16920f, oVar2.f16920f) || !zC || !z10 || !z11) {
                }
            }
            return false;
        }
        return true;
    }

    public final C1807q f(int i10) {
        c0<C1807q> c0Var = this.f14636e;
        C1807q c1807qE = c0Var.h() == 0 ? null : c0Var.e(i10);
        if (c1807qE != null) {
            return c1807qE;
        }
        H h3 = this.f14634c;
        if (h3 != null) {
            return h3.f(i10);
        }
        return null;
    }

    public final Map<String, r> g() {
        return p042bi.H.z(this.f14633b.f16918d);
    }

    public int hashCode() {
        R4.o oVar = this.f14633b;
        int i10 = oVar.f16919e * 31;
        String str = oVar.f16920f;
        int iHashCode = i10 + (str != null ? str.hashCode() : 0);
        for (E e10 : oVar.f16917c) {
            int i11 = iHashCode * 31;
            String str2 = e10.f14607a;
            int iHashCode2 = (i11 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = e10.f14608b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = e10.f14609c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        c0<C1807q> c0Var = this.f14636e;
        kotlin.jvm.internal.l.g(c0Var, "<this>");
        int i12 = 0;
        while (true) {
            if (!(i12 < c0Var.h())) {
                break;
            }
            int i13 = i12 + 1;
            C1807q c1807qI = c0Var.i(i12);
            int i14 = ((iHashCode * 31) + c1807qI.f14713a) * 31;
            L l = c1807qI.f14714b;
            iHashCode = i14 + (l != null ? l.hashCode() : 0);
            Bundle bundle = c1807qI.f14715c;
            if (bundle != null) {
                iHashCode = Bf.d.b(bundle) + (iHashCode * 31);
            }
            i12 = i13;
        }
        for (String str5 : g().keySet()) {
            int iA = J3.C.a(iHashCode * 31, 31, str5);
            r rVar = g().get(str5);
            iHashCode = iA + (rVar != null ? rVar.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x027d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0280  */
    /* JADX WARN: Code duplicated, block: B:127:0x0284  */
    /* JADX WARN: Code duplicated, block: B:130:0x0299  */
    /* JADX WARN: Code duplicated, block: B:137:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c0  */
    /* JADX WARN: Type inference failed for: r8v8, types: [ai.k, java.lang.Object] */
    public b q(Ei.S s10) {
        boolean zE;
        boolean z10;
        Iterator it;
        p020ai.t tVar;
        boolean z11;
        Bundle bundle;
        int size;
        int i10;
        boolean z12;
        int i11;
        b bVar;
        Bundle bundleA;
        Gj.n nVar;
        Gj.k kVarD;
        List listG0;
        int i12;
        Gj.k kVarD2;
        String strDecode;
        boolean zEquals;
        boolean zE2;
        s10 = s10;
        R4.o oVar = this.f14633b;
        oVar.getClass();
        ArrayList arrayList = oVar.f16917c;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        b bVar2 = null;
        while (it2.hasNext()) {
            E e10 = (E) it2.next();
            e10.getClass();
            p020ai.t tVar2 = e10.f14612f;
            Gj.n nVar2 = (Gj.n) tVar2.getValue();
            Uri deepLink = (Uri) s10.f3420b;
            if (nVar2 == null) {
                zE = true;
            } else if (deepLink == null) {
                zE = false;
            } else {
                Gj.n nVar3 = (Gj.n) tVar2.getValue();
                kotlin.jvm.internal.l.d(nVar3);
                zE = nVar3.e(deepLink.toString());
            }
            p020ai.t tVar3 = e10.f14620o;
            String str = (String) s10.f3422d;
            Object obj = (String) s10.f3421c;
            String str2 = e10.f14609c;
            String str3 = e10.f14608b;
            if (zE) {
                if (str3 == null) {
                    zEquals = true;
                } else {
                    zEquals = obj == null ? false : str3.equals(obj);
                }
                if (zEquals) {
                    if (str2 == null) {
                        zE2 = true;
                    } else if (str == null) {
                        zE2 = false;
                    } else {
                        Gj.n nVar4 = (Gj.n) tVar3.getValue();
                        kotlin.jvm.internal.l.d(nVar4);
                        zE2 = nVar4.e(str);
                    }
                    if (zE2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (z10) {
                LinkedHashMap arguments = oVar.f16918d;
                if (deepLink != null) {
                    e10.getClass();
                    kotlin.jvm.internal.l.g(deepLink, "deepLink");
                    kotlin.jvm.internal.l.g(arguments, "arguments");
                    Gj.n nVar5 = (Gj.n) e10.f14612f.getValue();
                    Bundle bundle2 = null;
                    if (nVar5 != null) {
                        z11 = true;
                        Gj.k kVarD3 = nVar5.d(deepLink.toString());
                        if (kVarD3 == null) {
                            it = it2;
                            tVar = tVar2;
                        } else {
                            Bundle bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            if (e10.c(kVarD3, bundleA2, arguments) && (!((Boolean) e10.f14613g.getValue()).booleanValue() || e10.d(deepLink, bundleA2, arguments))) {
                                String fragment = deepLink.getFragment();
                                Gj.n nVar6 = (Gj.n) e10.f14618m.getValue();
                                if (nVar6 == null || (kVarD2 = nVar6.d(String.valueOf(fragment))) == null) {
                                    it = it2;
                                } else {
                                    List list = (List) e10.f14617k.getValue();
                                    it = it2;
                                    ArrayList arrayList2 = new ArrayList(p042bi.p.A(list, 10));
                                    Iterator it3 = list.iterator();
                                    int i13 = 0;
                                    while (it3.hasNext()) {
                                        Object next = it3.next();
                                        Iterator it4 = it3;
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            p042bi.o.z();
                                            throw null;
                                        }
                                        String str4 = (String) next;
                                        tVar = tVar2;
                                        Gj.h hVarE = kVarD2.f5557c.e(i14);
                                        if (hVarE != null) {
                                            strDecode = Uri.decode(hVarE.f5553a);
                                            kotlin.jvm.internal.l.f(strDecode, "decode(...)");
                                        } else {
                                            strDecode = null;
                                        }
                                        if (strDecode == null) {
                                            strDecode = "";
                                        }
                                        try {
                                            E.e(bundleA2, str4, strDecode, (r) arguments.get(str4));
                                            arrayList2.add(Unit.f62964a);
                                            tVar2 = tVar;
                                            it3 = it4;
                                            i13 = i14;
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }
                                }
                                tVar = tVar2;
                                if (Bi.e.j(arguments, new D(bundleA2, 0)).isEmpty()) {
                                    bundle2 = bundleA2;
                                }
                            } else {
                                it = it2;
                                tVar = tVar2;
                            }
                        }
                    } else {
                        it = it2;
                        tVar = tVar2;
                        z11 = true;
                    }
                    bundle = bundle2;
                } else {
                    it = it2;
                    tVar = tVar2;
                    z11 = true;
                    bundle = null;
                }
                if (deepLink != null) {
                    String str5 = e10.f14607a;
                    if (str5 != null) {
                        List<String> pathSegments = deepLink.getPathSegments();
                        Uri uri = Uri.parse(str5);
                        kotlin.jvm.internal.l.f(uri, "parse(...)");
                        size = p042bi.v.f0(pathSegments, uri.getPathSegments()).size();
                    }
                    i10 = size;
                    if (obj == null && obj.equals(str3)) {
                        z12 = z11;
                    } else {
                        z12 = false;
                    }
                    if (str != null || str2 == null) {
                        i11 = -1;
                    } else {
                        Gj.n nVar7 = (Gj.n) tVar3.getValue();
                        kotlin.jvm.internal.l.d(nVar7);
                        if (nVar7.e(str)) {
                            List listH = new Gj.n("/").h(0, str2);
                            boolean zIsEmpty = listH.isEmpty();
                            List listG1 = p042bi.x.f36258a;
                            if (!zIsEmpty) {
                                ListIterator listIterator = listH.listIterator(listH.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        listG0 = listG1;
                                        break;
                                    }
                                    if (((String) listIterator.previous()).length() != 0) {
                                        listG0 = p042bi.v.G0(listH, listIterator.nextIndex() + 1);
                                        break;
                                    }
                                }
                            } else {
                                listG0 = listG1;
                                break;
                            }
                            String str6 = (String) listG0.get(0);
                            String str7 = (String) listG0.get(z11 ? 1 : 0);
                            List listH2 = new Gj.n("/").h(0, str);
                            if (!listH2.isEmpty()) {
                                ListIterator listIterator2 = listH2.listIterator(listH2.size());
                                while (true) {
                                    if (!listIterator2.hasPrevious()) {
                                        i12 = 1;
                                        break;
                                    }
                                    if (((String) listIterator2.previous()).length() != 0) {
                                        i12 = 1;
                                        listG1 = p042bi.v.G0(listH2, listIterator2.nextIndex() + 1);
                                        break;
                                    }
                                }
                            } else {
                                i12 = 1;
                                break;
                            }
                            String str8 = (String) listG1.get(0);
                            String str9 = (String) listG1.get(i12);
                            i11 = kotlin.jvm.internal.l.c(str6, str8) ? 2 : 0;
                            if (kotlin.jvm.internal.l.c(str7, str9)) {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                        }
                    }
                    if (bundle != null) {
                        bVar = new b(oVar.f16915a, bundle, e10.f14621p, i10, z12, i11);
                        if (bVar2 != null || bVar.compareTo(bVar2) > 0) {
                            bVar2 = bVar;
                            it2 = it;
                        }
                    } else if (z12 || i11 > -1) {
                        kotlin.jvm.internal.l.g(arguments, "arguments");
                        bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        if (deepLink != null && (nVar = (Gj.n) tVar.getValue()) != null && (kVarD = nVar.d(deepLink.toString())) != null) {
                            e10.c(kVarD, bundleA, arguments);
                            if (((Boolean) e10.f14613g.getValue()).booleanValue()) {
                                e10.d(deepLink, bundleA, arguments);
                            }
                        }
                        if (Bi.e.j(arguments, new Ba.X(bundleA, 1)).isEmpty()) {
                            bVar = new b(oVar.f16915a, bundle, e10.f14621p, i10, z12, i11);
                            if (bVar2 != null) {
                            }
                            bVar2 = bVar;
                            it2 = it;
                        }
                    }
                } else {
                    e10.getClass();
                }
                size = 0;
                i10 = size;
                if (obj == null) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (str != null) {
                    i11 = -1;
                } else {
                    i11 = -1;
                }
                if (bundle != null) {
                    bVar = new b(oVar.f16915a, bundle, e10.f14621p, i10, z12, i11);
                    if (bVar2 != null) {
                    }
                    bVar2 = bVar;
                    it2 = it;
                } else if (z12) {
                    kotlin.jvm.internal.l.g(arguments, "arguments");
                    bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (deepLink != null) {
                        e10.c(kVarD, bundleA, arguments);
                        if (((Boolean) e10.f14613g.getValue()).booleanValue()) {
                            e10.d(deepLink, bundleA, arguments);
                        }
                    }
                    if (Bi.e.j(arguments, new Ba.X(bundleA, 1)).isEmpty()) {
                        bVar = new b(oVar.f16915a, bundle, e10.f14621p, i10, z12, i11);
                        if (bVar2 != null) {
                        }
                        bVar2 = bVar;
                        it2 = it;
                    }
                } else {
                    kotlin.jvm.internal.l.g(arguments, "arguments");
                    bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (deepLink != null) {
                        e10.c(kVarD, bundleA, arguments);
                        if (((Boolean) e10.f14613g.getValue()).booleanValue()) {
                            e10.d(deepLink, bundleA, arguments);
                        }
                    }
                    if (Bi.e.j(arguments, new Ba.X(bundleA, 1)).isEmpty()) {
                        bVar = new b(oVar.f16915a, bundle, e10.f14621p, i10, z12, i11);
                        if (bVar2 != null) {
                        }
                        bVar2 = bVar;
                        it2 = it;
                    }
                }
            } else {
                it = it2;
            }
            it2 = it;
        }
        return bVar2;
    }

    public void s(Context context, AttributeSet attributeSet) {
        int i10 = 1;
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, P4.a.f15299e);
        kotlin.jvm.internal.l.f(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(2);
        R4.o oVar = this.f14633b;
        if (string == null) {
            oVar.f16919e = 0;
            oVar.f16916b = null;
        } else {
            oVar.getClass();
            if (Gj.A.Q(string)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String uriPattern = "android-app://androidx.navigation/".concat(string);
            kotlin.jvm.internal.l.g(uriPattern, "uriPattern");
            ArrayList arrayListJ = Bi.e.j(oVar.f16918d, new Ac.a(new E(uriPattern, null, null), i10));
            if (!arrayListJ.isEmpty()) {
                StringBuilder sbH = C1151a.h("Cannot set route \"", string, "\" for destination ");
                sbH.append(oVar.f16915a);
                sbH.append(". Following required arguments are missing: ");
                sbH.append(arrayListJ);
                throw new IllegalArgumentException(sbH.toString().toString());
            }
            p020ai.l.b(new Ck.C(uriPattern, 3));
            oVar.f16919e = uriPattern.hashCode();
            oVar.f16916b = null;
        }
        oVar.f16920f = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            oVar.f16919e = typedArrayObtainAttributes.getResourceId(1, 0);
            oVar.f16916b = null;
            oVar.f16916b = a.a(new R4.e(context), oVar.f16919e);
        }
        this.f14635d = typedArrayObtainAttributes.getText(0);
        Unit unit = Unit.f62964a;
        typedArrayObtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        R4.o oVar = this.f14633b;
        String str = oVar.f16916b;
        if (str == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(oVar.f16919e));
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        String str2 = oVar.f16920f;
        if (str2 != null && !Gj.A.Q(str2)) {
            sb2.append(" route=");
            sb2.append(oVar.f16920f);
        }
        if (this.f14635d != null) {
            sb2.append(" label=");
            sb2.append(this.f14635d);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
