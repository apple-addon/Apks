package p298O4;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import bi.C10056H;
import bi.C10073l;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0101g;
import p012Ac.C0114a;
import p032Ba.C0300X;
import p037Bf.C0382d;
import p040Bi.C0414e;
import p064Ck.C0655C;
import p106Ei.C1122S;
import p108F.C1204c0;
import p108F.C1208e0;
import p128Fj.C1452a;
import p128Fj.C1467p;
import p128Fj.InterfaceC1460i;
import p149Gj.C1708A;
import p149Gj.C1717h;
import p149Gj.C1720k;
import p149Gj.C1723n;
import p150H.C1787a;
import p195J3.C2448C;
import p319P4.C4579a;
import p361R4.C5008e;
import p361R4.C5018o;
import p728k5.C19676b;
import p843r2.C22902c;

/* JADX INFO: renamed from: O4.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4350G {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f14818f = 0;

    /* JADX INFO: renamed from: a */
    public final String f14819a;

    /* JADX INFO: renamed from: b */
    public final C5018o f14820b;

    /* JADX INFO: renamed from: c */
    public C4351H f14821c;

    /* JADX INFO: renamed from: d */
    public CharSequence f14822d;

    /* JADX INFO: renamed from: e */
    public final C1204c0<C4384q> f14823e;

    /* JADX INFO: renamed from: O4.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static String m6668a(C5008e context, int i10) {
            C19981l.m26525g(context, "context");
            if (i10 <= 16777215) {
                return String.valueOf(i10);
            }
            try {
                String resourceName = context.f17080a.getResources().getResourceName(i10);
                C19981l.m26522d(resourceName);
                return resourceName;
            } catch (Resources.NotFoundException unused) {
                return String.valueOf(i10);
            }
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC1460i m6669b(C4350G c4350g) {
            C19981l.m26525g(c4350g, "<this>");
            return C1467p.m2508x(new C0101g(3), c4350g);
        }
    }

    /* JADX INFO: renamed from: O4.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a */
        public final C4350G f14824a;

        /* JADX INFO: renamed from: b */
        public final Bundle f14825b;

        /* JADX INFO: renamed from: c */
        public final boolean f14826c;

        /* JADX INFO: renamed from: d */
        public final int f14827d;

        /* JADX INFO: renamed from: e */
        public final boolean f14828e;

        /* JADX INFO: renamed from: f */
        public final int f14829f;

        public b(C4350G destination, Bundle bundle, boolean z10, int i10, boolean z11, int i11) {
            C19981l.m26525g(destination, "destination");
            this.f14824a = destination;
            this.f14825b = bundle;
            this.f14826c = z10;
            this.f14827d = i10;
            this.f14828e = z11;
            this.f14829f = i11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final int compareTo(b other) {
            C19981l.m26525g(other, "other");
            boolean z10 = other.f14826c;
            boolean z11 = this.f14826c;
            if (z11 && !z10) {
                return 1;
            }
            if (!z11 && z10) {
                return -1;
            }
            int i10 = this.f14827d - other.f14827d;
            if (i10 > 0) {
                return 1;
            }
            if (i10 < 0) {
                return -1;
            }
            Bundle bundle = other.f14825b;
            Bundle source = this.f14825b;
            if (source != null && bundle == null) {
                return 1;
            }
            if (source == null && bundle != null) {
                return -1;
            }
            if (source != null) {
                C19981l.m26525g(source, "source");
                int size = source.size();
                C19981l.m26522d(bundle);
                int size2 = size - bundle.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z12 = other.f14828e;
            boolean z13 = this.f14828e;
            if (z13 && !z12) {
                return 1;
            }
            if (z13 || !z12) {
                return this.f14829f - other.f14829f;
            }
            return -1;
        }
    }

    static {
        new LinkedHashMap();
    }

    public C4350G(AbstractC4361S<? extends C4350G> navigator) {
        C19981l.m26525g(navigator, "navigator");
        LinkedHashMap linkedHashMap = C4362T.f14884b;
        this.f14819a = C4362T.a.m6698a(navigator.getClass());
        this.f14820b = new C5018o(this);
        this.f14823e = new C1204c0<>(0);
    }

    /* JADX INFO: renamed from: d */
    public final Bundle m6662d(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = this.f14820b.f17134d;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String name = (String) entry.getKey();
            C4385r c4385r = (C4385r) entry.getValue();
            c4385r.getClass();
            C19981l.m26525g(name, "name");
            if (c4385r.f14906c && (obj = c4385r.f14907d) != null) {
                c4385r.f14904a.mo6684e(bundleM29230a, name, obj);
            }
        }
        if (bundle != null) {
            bundleM29230a.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String name2 = (String) entry2.getKey();
                C4385r c4385r2 = (C4385r) entry2.getValue();
                c4385r2.getClass();
                C19981l.m26525g(name2, "name");
                AbstractC4357N<Object> abstractC4357N = c4385r2.f14904a;
                if (c4385r2.f14905b || !bundleM29230a.containsKey(name2) || !C19676b.m26256d(name2, bundleM29230a)) {
                    try {
                        abstractC4357N.mo6680a(name2, bundleM29230a);
                    } catch (IllegalStateException unused) {
                    }
                }
                StringBuilder sbM3022h = C1787a.m3022h("Wrong argument type for '", name2, "' in argument savedState. ");
                sbM3022h.append(abstractC4357N.mo6681b());
                sbM3022h.append(" expected.");
                throw new IllegalArgumentException(sbM3022h.toString().toString());
            }
        }
        return bundleM29230a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX INFO: renamed from: e */
    public final int[] m6663e(C4350G c4350g) {
        C10073l c10073l = new C10073l();
        while (true) {
            C4351H c4351h = this.f14821c;
            C4351H c4351h2 = c4350g != null ? c4350g.f14821c : null;
            C5018o c5018o = this.f14820b;
            if (c4351h2 != null) {
                C4351H c4351h3 = c4350g.f14821c;
                C19981l.m26522d(c4351h3);
                if (c4351h3.m6673y(c5018o.f17135e) != this) {
                    if (c4351h != null || c4351h.f14831g.f17142c != c5018o.f17135e) {
                        c10073l.addFirst(this);
                    }
                    if (!C19981l.m26521c(c4351h, c4350g) || c4351h == null) {
                        break;
                    }
                    this = c4351h;
                } else {
                    c10073l.addFirst(this);
                    break;
                }
            } else {
                if (c4351h != null) {
                    c10073l.addFirst(this);
                } else {
                    c10073l.addFirst(this);
                }
                if (!C19981l.m26521c(c4351h, c4350g)) {
                    break;
                }
                this = c4351h;
            }
        }
        List listM14426M0 = C10083v.m14426M0(c10073l);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listM14426M0, 10));
        Iterator it = listM14426M0.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C4350G) it.next()).f14820b.f17135e));
        }
        return C10083v.m14425L0(arrayList);
    }

    public boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        if (this != obj) {
            if (obj != null && (obj instanceof C4350G)) {
                C5018o c5018o = this.f14820b;
                ArrayList arrayList = c5018o.f17133c;
                C4350G c4350g = (C4350G) obj;
                C5018o c5018o2 = c4350g.f14820b;
                boolean zM26521c = C19981l.m26521c(arrayList, c5018o2.f17133c);
                C1204c0<C4384q> c1204c0 = this.f14823e;
                int iM2107h = c1204c0.m2107h();
                C1204c0<C4384q> c1204c1 = c4350g.f14823e;
                if (iM2107h != c1204c1.m2107h()) {
                    z10 = false;
                    break;
                }
                Iterator it = ((C1452a) C1467p.m2504t(new C1208e0(c1204c0))).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                        break;
                    }
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!C19981l.m26521c(c1204c0.m2104e(iIntValue), c1204c1.m2104e(iIntValue))) {
                        z10 = false;
                        break;
                    }
                }
                if (m6665g().size() != c4350g.m6665g().size()) {
                    z11 = false;
                    break;
                }
                Iterator it2 = C10083v.m14430Q(m6665g().entrySet()).f36817b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = true;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!c4350g.m6665g().containsKey(entry.getKey()) || !C19981l.m26521c(c4350g.m6665g().get(entry.getKey()), entry.getValue())) {
                        z11 = false;
                        break;
                    }
                }
                if (c5018o.f17135e != c5018o2.f17135e || !C19981l.m26521c(c5018o.f17136f, c5018o2.f17136f) || !zM26521c || !z10 || !z11) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final C4384q m6664f(int i10) {
        C1204c0<C4384q> c1204c0 = this.f14823e;
        C4384q c4384qM2104e = c1204c0.m2107h() == 0 ? null : c1204c0.m2104e(i10);
        if (c4384qM2104e != null) {
            return c4384qM2104e;
        }
        C4351H c4351h = this.f14821c;
        if (c4351h != null) {
            return c4351h.m6664f(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Map<String, C4385r> m6665g() {
        return C10056H.m14331z(this.f14820b.f17134d);
    }

    public int hashCode() {
        C5018o c5018o = this.f14820b;
        int i10 = c5018o.f17135e * 31;
        String str = c5018o.f17136f;
        int iHashCode = i10 + (str != null ? str.hashCode() : 0);
        for (C4348E c4348e : c5018o.f17133c) {
            int i11 = iHashCode * 31;
            String str2 = c4348e.f14793a;
            int iHashCode2 = (i11 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = c4348e.f14794b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = c4348e.f14795c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        C1204c0<C4384q> c1204c0 = this.f14823e;
        C19981l.m26525g(c1204c0, "<this>");
        int i12 = 0;
        while (true) {
            if (!(i12 < c1204c0.m2107h())) {
                break;
            }
            int i13 = i12 + 1;
            C4384q c4384qM2108i = c1204c0.m2108i(i12);
            int i14 = ((iHashCode * 31) + c4384qM2108i.f14901a) * 31;
            C4355L c4355l = c4384qM2108i.f14902b;
            iHashCode = i14 + (c4355l != null ? c4355l.hashCode() : 0);
            Bundle bundle = c4384qM2108i.f14903c;
            if (bundle != null) {
                iHashCode = C0382d.m652b(bundle) + (iHashCode * 31);
            }
            i12 = i13;
        }
        for (String str5 : m6665g().keySet()) {
            int iM3853a = C2448C.m3853a(iHashCode * 31, 31, str5);
            C4385r c4385r = m6665g().get(str5);
            iHashCode = iM3853a + (c4385r != null ? c4385r.hashCode() : 0);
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
    /* JADX INFO: renamed from: q */
    public b mo6666q(C1122S c1122s) {
        boolean zM2938e;
        boolean z10;
        Iterator it;
        C8543t c8543t;
        boolean z11;
        Bundle bundle;
        int size;
        int i10;
        boolean z12;
        int i11;
        b bVar;
        Bundle bundleM29230a;
        C1723n c1723n;
        C1720k c1720kM2937d;
        List listM14420G0;
        int i12;
        C1720k c1720kM2937d2;
        String strDecode;
        boolean zEquals;
        boolean zM2938e2;
        c1122s = c1122s;
        C5018o c5018o = this.f14820b;
        c5018o.getClass();
        ArrayList arrayList = c5018o.f17133c;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        b bVar2 = null;
        while (it2.hasNext()) {
            C4348E c4348e = (C4348E) it2.next();
            c4348e.getClass();
            C8543t c8543t2 = c4348e.f14798f;
            C1723n c1723n2 = (C1723n) c8543t2.getValue();
            Uri deepLink = (Uri) c1122s.f3428b;
            if (c1723n2 == null) {
                zM2938e = true;
            } else if (deepLink == null) {
                zM2938e = false;
            } else {
                C1723n c1723n3 = (C1723n) c8543t2.getValue();
                C19981l.m26522d(c1723n3);
                zM2938e = c1723n3.m2938e(deepLink.toString());
            }
            C8543t c8543t3 = c4348e.f14807o;
            String str = (String) c1122s.f3430d;
            Object obj = (String) c1122s.f3429c;
            String str2 = c4348e.f14795c;
            String str3 = c4348e.f14794b;
            if (zM2938e) {
                if (str3 == null) {
                    zEquals = true;
                } else {
                    zEquals = obj == null ? false : str3.equals(obj);
                }
                if (zEquals) {
                    if (str2 == null) {
                        zM2938e2 = true;
                    } else if (str == null) {
                        zM2938e2 = false;
                    } else {
                        C1723n c1723n4 = (C1723n) c8543t3.getValue();
                        C19981l.m26522d(c1723n4);
                        zM2938e2 = c1723n4.m2938e(str);
                    }
                    if (zM2938e2) {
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
                LinkedHashMap arguments = c5018o.f17134d;
                if (deepLink != null) {
                    c4348e.getClass();
                    C19981l.m26525g(deepLink, "deepLink");
                    C19981l.m26525g(arguments, "arguments");
                    C1723n c1723n5 = (C1723n) c4348e.f14798f.getValue();
                    Bundle bundle2 = null;
                    if (c1723n5 != null) {
                        z11 = true;
                        C1720k c1720kM2937d3 = c1723n5.m2937d(deepLink.toString());
                        if (c1720kM2937d3 == null) {
                            it = it2;
                            c8543t = c8543t2;
                        } else {
                            Bundle bundleM29230a2 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                            if (c4348e.m6657c(c1720kM2937d3, bundleM29230a2, arguments) && (!((Boolean) c4348e.f14799g.getValue()).booleanValue() || c4348e.m6658d(deepLink, bundleM29230a2, arguments))) {
                                String fragment = deepLink.getFragment();
                                C1723n c1723n6 = (C1723n) c4348e.f14805m.getValue();
                                if (c1723n6 == null || (c1720kM2937d2 = c1723n6.m2937d(String.valueOf(fragment))) == null) {
                                    it = it2;
                                } else {
                                    List list = (List) c4348e.f14803k.getValue();
                                    it = it2;
                                    ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list, 10));
                                    Iterator it3 = list.iterator();
                                    int i13 = 0;
                                    while (it3.hasNext()) {
                                        Object next = it3.next();
                                        Iterator it4 = it3;
                                        int i14 = i13 + 1;
                                        if (i13 < 0) {
                                            C10076o.m14396z();
                                            throw null;
                                        }
                                        String str4 = (String) next;
                                        c8543t = c8543t2;
                                        C1717h c1717hM2933e = c1720kM2937d2.f5603c.m2933e(i14);
                                        if (c1717hM2933e != null) {
                                            strDecode = Uri.decode(c1717hM2933e.f5599a);
                                            C19981l.m26524f(strDecode, "decode(...)");
                                        } else {
                                            strDecode = null;
                                        }
                                        if (strDecode == null) {
                                            strDecode = "";
                                        }
                                        try {
                                            C4348E.m6654e(bundleM29230a2, str4, strDecode, (C4385r) arguments.get(str4));
                                            arrayList2.add(Unit.f64582a);
                                            c8543t2 = c8543t;
                                            it3 = it4;
                                            i13 = i14;
                                        } catch (IllegalArgumentException unused) {
                                        }
                                    }
                                }
                                c8543t = c8543t2;
                                if (C0414e.m741j(arguments, new C4347D(bundleM29230a2, 0)).isEmpty()) {
                                    bundle2 = bundleM29230a2;
                                }
                            } else {
                                it = it2;
                                c8543t = c8543t2;
                            }
                        }
                    } else {
                        it = it2;
                        c8543t = c8543t2;
                        z11 = true;
                    }
                    bundle = bundle2;
                } else {
                    it = it2;
                    c8543t = c8543t2;
                    z11 = true;
                    bundle = null;
                }
                if (deepLink != null) {
                    String str5 = c4348e.f14793a;
                    if (str5 != null) {
                        List<String> pathSegments = deepLink.getPathSegments();
                        Uri uri = Uri.parse(str5);
                        C19981l.m26524f(uri, "parse(...)");
                        size = C10083v.m14450f0(pathSegments, uri.getPathSegments()).size();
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
                        C1723n c1723n7 = (C1723n) c8543t3.getValue();
                        C19981l.m26522d(c1723n7);
                        if (c1723n7.m2938e(str)) {
                            List listM2941h = new C1723n("/").m2941h(0, str2);
                            boolean zIsEmpty = listM2941h.isEmpty();
                            List listM14420G1 = C10085x.f36819a;
                            if (!zIsEmpty) {
                                ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        listM14420G0 = listM14420G1;
                                        break;
                                    }
                                    if (((String) listIterator.previous()).length() != 0) {
                                        listM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                                        break;
                                    }
                                }
                            } else {
                                listM14420G0 = listM14420G1;
                                break;
                            }
                            String str6 = (String) listM14420G0.get(0);
                            String str7 = (String) listM14420G0.get(z11 ? 1 : 0);
                            List listM2941h2 = new C1723n("/").m2941h(0, str);
                            if (!listM2941h2.isEmpty()) {
                                ListIterator listIterator2 = listM2941h2.listIterator(listM2941h2.size());
                                while (true) {
                                    if (!listIterator2.hasPrevious()) {
                                        i12 = 1;
                                        break;
                                    }
                                    if (((String) listIterator2.previous()).length() != 0) {
                                        i12 = 1;
                                        listM14420G1 = C10083v.m14420G0(listM2941h2, listIterator2.nextIndex() + 1);
                                        break;
                                    }
                                }
                            } else {
                                i12 = 1;
                                break;
                            }
                            String str8 = (String) listM14420G1.get(0);
                            String str9 = (String) listM14420G1.get(i12);
                            i11 = C19981l.m26521c(str6, str8) ? 2 : 0;
                            if (C19981l.m26521c(str7, str9)) {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                        }
                    }
                    if (bundle != null) {
                        bVar = new b(c5018o.f17131a, bundle, c4348e.f14808p, i10, z12, i11);
                        if (bVar2 != null || bVar.compareTo(bVar2) > 0) {
                            bVar2 = bVar;
                            it2 = it;
                        }
                    } else if (z12 || i11 > -1) {
                        C19981l.m26525g(arguments, "arguments");
                        bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        if (deepLink != null && (c1723n = (C1723n) c8543t.getValue()) != null && (c1720kM2937d = c1723n.m2937d(deepLink.toString())) != null) {
                            c4348e.m6657c(c1720kM2937d, bundleM29230a, arguments);
                            if (((Boolean) c4348e.f14799g.getValue()).booleanValue()) {
                                c4348e.m6658d(deepLink, bundleM29230a, arguments);
                            }
                        }
                        if (C0414e.m741j(arguments, new C0300X(bundleM29230a, 1)).isEmpty()) {
                            bVar = new b(c5018o.f17131a, bundle, c4348e.f14808p, i10, z12, i11);
                            if (bVar2 != null) {
                            }
                            bVar2 = bVar;
                            it2 = it;
                        }
                    }
                } else {
                    c4348e.getClass();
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
                    bVar = new b(c5018o.f17131a, bundle, c4348e.f14808p, i10, z12, i11);
                    if (bVar2 != null) {
                    }
                    bVar2 = bVar;
                    it2 = it;
                } else if (z12) {
                    C19981l.m26525g(arguments, "arguments");
                    bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (deepLink != null) {
                        c4348e.m6657c(c1720kM2937d, bundleM29230a, arguments);
                        if (((Boolean) c4348e.f14799g.getValue()).booleanValue()) {
                            c4348e.m6658d(deepLink, bundleM29230a, arguments);
                        }
                    }
                    if (C0414e.m741j(arguments, new C0300X(bundleM29230a, 1)).isEmpty()) {
                        bVar = new b(c5018o.f17131a, bundle, c4348e.f14808p, i10, z12, i11);
                        if (bVar2 != null) {
                        }
                        bVar2 = bVar;
                        it2 = it;
                    }
                } else {
                    C19981l.m26525g(arguments, "arguments");
                    bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (deepLink != null) {
                        c4348e.m6657c(c1720kM2937d, bundleM29230a, arguments);
                        if (((Boolean) c4348e.f14799g.getValue()).booleanValue()) {
                            c4348e.m6658d(deepLink, bundleM29230a, arguments);
                        }
                    }
                    if (C0414e.m741j(arguments, new C0300X(bundleM29230a, 1)).isEmpty()) {
                        bVar = new b(c5018o.f17131a, bundle, c4348e.f14808p, i10, z12, i11);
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

    /* JADX INFO: renamed from: s */
    public void mo6667s(Context context, AttributeSet attributeSet) {
        int i10 = 1;
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, C4579a.f15488e);
        C19981l.m26524f(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(2);
        C5018o c5018o = this.f14820b;
        if (string == null) {
            c5018o.f17135e = 0;
            c5018o.f17132b = null;
        } else {
            c5018o.getClass();
            if (C1708A.m2860Q(string)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String uriPattern = "android-app://androidx.navigation/".concat(string);
            C19981l.m26525g(uriPattern, "uriPattern");
            ArrayList arrayListM741j = C0414e.m741j(c5018o.f17134d, new C0114a(new C4348E(uriPattern, null, null), i10));
            if (!arrayListM741j.isEmpty()) {
                StringBuilder sbM3022h = C1787a.m3022h("Cannot set route \"", string, "\" for destination ");
                sbM3022h.append(c5018o.f17131a);
                sbM3022h.append(". Following required arguments are missing: ");
                sbM3022h.append(arrayListM741j);
                throw new IllegalArgumentException(sbM3022h.toString().toString());
            }
            C8535l.m11031b(new C0655C(uriPattern, 3));
            c5018o.f17135e = uriPattern.hashCode();
            c5018o.f17132b = null;
        }
        c5018o.f17136f = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            c5018o.f17135e = typedArrayObtainAttributes.getResourceId(1, 0);
            c5018o.f17132b = null;
            c5018o.f17132b = a.m6668a(new C5008e(context), c5018o.f17135e);
        }
        this.f14822d = typedArrayObtainAttributes.getText(0);
        Unit unit = Unit.f64582a;
        typedArrayObtainAttributes.recycle();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        C5018o c5018o = this.f14820b;
        String str = c5018o.f17132b;
        if (str == null) {
            sb2.append("0x");
            sb2.append(Integer.toHexString(c5018o.f17135e));
        } else {
            sb2.append(str);
        }
        sb2.append(")");
        String str2 = c5018o.f17136f;
        if (str2 != null && !C1708A.m2860Q(str2)) {
            sb2.append(" route=");
            sb2.append(c5018o.f17136f);
        }
        if (this.f14822d != null) {
            sb2.append(" label=");
            sb2.append(this.f14822d);
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
