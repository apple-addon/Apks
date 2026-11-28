package p371Re;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC17240r3;
import com.google.android.gms.internal.measurement.AbstractC17254t3;
import com.google.android.gms.internal.measurement.C16941B3;
import com.google.android.gms.internal.measurement.C16954D2;
import com.google.android.gms.internal.measurement.C16960E1;
import com.google.android.gms.internal.measurement.C16971F5;
import com.google.android.gms.internal.measurement.C16974G1;
import com.google.android.gms.internal.measurement.C16981H1;
import com.google.android.gms.internal.measurement.C16988I1;
import com.google.android.gms.internal.measurement.C16995J1;
import com.google.android.gms.internal.measurement.C17009L1;
import com.google.android.gms.internal.measurement.C17023N1;
import com.google.android.gms.internal.measurement.C17030O1;
import com.google.android.gms.internal.measurement.C17044Q1;
import com.google.android.gms.internal.measurement.C17050R1;
import com.google.android.gms.internal.measurement.C17057S1;
import com.google.android.gms.internal.measurement.C17064T1;
import com.google.android.gms.internal.measurement.C17143e;
import com.google.android.gms.internal.measurement.C17170h3;
import com.google.android.gms.internal.measurement.C17189k1;
import com.google.android.gms.internal.measurement.C17196l1;
import com.google.android.gms.internal.measurement.C17210n1;
import com.google.android.gms.internal.measurement.C17232q2;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC16948C3;
import com.google.android.gms.internal.measurement.InterfaceC17296z3;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import ne.C20856m;
import p133G3.C1491f;
import p315P0.C4569o;
import p799oe.C21207b;

/* JADX INFO: renamed from: Re.j4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5301j4 extends AbstractC5236Y3 {
    /* JADX INFO: renamed from: A */
    public static String m7751A(boolean z10, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("Dynamic ");
        }
        if (z11) {
            sb2.append("Sequence ");
        }
        if (z12) {
            sb2.append("Session-Scoped ");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: B */
    public static ArrayList m7752B(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i10 = 0; i10 < length; i10++) {
            long j10 = 0;
            for (int i11 = 0; i11 < 64; i11++) {
                int i12 = (i10 << 6) + i11;
                if (i12 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i12)) {
                    j10 |= 1 << i11;
                }
            }
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    public static HashMap m7753C(Bundle bundle, boolean z10) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z11 = obj instanceof Parcelable[];
            if (z11 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    if (z11) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(m7753C((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(m7753C((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(m7753C((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: E */
    public static void m7754E(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj == null) {
            return;
        }
        m7755F(i10 + 1, sb2);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    /* JADX INFO: renamed from: F */
    public static void m7755F(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m7756G(Uri.Builder builder, String str, String str2, Set<String> set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* JADX INFO: renamed from: H */
    public static void m7757H(Uri.Builder builder, String[] strArr, Bundle bundle, Set<String> set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                m7756G(builder, str3, string, set);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m7758I(C16995J1.a aVar, String str, Long l) {
        List<C17009L1> listM20878s = aVar.m20878s();
        int i10 = 0;
        while (true) {
            if (i10 >= listM20878s.size()) {
                i10 = -1;
                break;
            } else if (str.equals(listM20878s.get(i10).m20973J())) {
                break;
            } else {
                i10++;
            }
        }
        C17009L1.a aVarM20962H = C17009L1.m20962H();
        aVarM20962H.m20983n(str);
        if (l != null) {
            aVarM20962H.m20982m(l.longValue());
        }
        if (i10 < 0) {
            aVar.m20872m(aVarM20962H);
        } else {
            aVar.m21727k();
            C16995J1.m20859y((C16995J1) aVar.f55330b, i10, (C17009L1) aVarM20962H.m21725i());
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m7759N(StringBuilder sb2, int i10, String str, C17196l1 c17196l1) {
        if (c17196l1 == null) {
            return;
        }
        m7755F(i10, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (c17196l1.m21583z()) {
            m7754E(i10, c17196l1.m21578t().name(), "comparison_type", sb2);
        }
        if (c17196l1.m21575B()) {
            m7754E(i10, Boolean.valueOf(c17196l1.m21582y()), "match_as_float", sb2);
        }
        if (c17196l1.m21574A()) {
            m7754E(i10, c17196l1.m21579v(), "comparison_value", sb2);
        }
        if (c17196l1.m21577D()) {
            m7754E(i10, c17196l1.m21581x(), "min_comparison_value", sb2);
        }
        if (c17196l1.m21576C()) {
            m7754E(i10, c17196l1.m21580w(), "max_comparison_value", sb2);
        }
        m7755F(i10, sb2);
        sb2.append("}\n");
    }

    /* JADX INFO: renamed from: O */
    public static void m7760O(StringBuilder sb2, String str, C17044Q1 c17044q1) {
        if (c17044q1 == null) {
            return;
        }
        m7755F(3, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (c17044q1.m21241w() != 0) {
            m7755F(4, sb2);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l : c17044q1.m21237J()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (c17044q1.m21235C() != 0) {
            m7755F(4, sb2);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l10 : c17044q1.m21239L()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (c17044q1.m21240t() != 0) {
            m7755F(4, sb2);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (C16988I1 c16988i1 : c17044q1.m21236I()) {
                int i15 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(c16988i1.m20844A() ? Integer.valueOf(c16988i1.m20845t()) : null);
                sb2.append(":");
                sb2.append(c16988i1.m20847z() ? Long.valueOf(c16988i1.m20846w()) : null);
                i14 = i15;
            }
            sb2.append("}\n");
        }
        if (c17044q1.m21242z() != 0) {
            m7755F(4, sb2);
            sb2.append("sequence_filter_timestamps: {");
            int i16 = 0;
            for (C17050R1 c17050r1 : c17044q1.m21238K()) {
                int i17 = i16 + 1;
                if (i16 != 0) {
                    sb2.append(", ");
                }
                sb2.append(c17050r1.m21260B() ? Integer.valueOf(c17050r1.m21263x()) : null);
                sb2.append(": [");
                Iterator<Long> it = c17050r1.m21259A().iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i19 = i18 + 1;
                    if (i18 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i18 = i19;
                }
                sb2.append("]");
                i16 = i17;
            }
            sb2.append("}\n");
        }
        m7755F(3, sb2);
        sb2.append("}\n");
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m7761Q(InterfaceC17296z3 interfaceC17296z3, int i10) {
        if (i10 < (interfaceC17296z3.size() << 6)) {
            return ((1 << (i10 % 64)) & interfaceC17296z3.get(i10 / 64).longValue()) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.Bundle[], java.io.Serializable] */
    /* JADX INFO: renamed from: R */
    public static Serializable m7762R(C16995J1 c16995j1, String str) {
        C17009L1 c17009l1M7769x = m7769x(c16995j1, str);
        if (c17009l1M7769x == null) {
            return null;
        }
        if (c17009l1M7769x.m20980Q()) {
            return c17009l1M7769x.m20974K();
        }
        if (c17009l1M7769x.m20978O()) {
            return Long.valueOf(c17009l1M7769x.m20972F());
        }
        if (c17009l1M7769x.m20976M()) {
            return Double.valueOf(c17009l1M7769x.m20981t());
        }
        if (c17009l1M7769x.m20971D() > 0) {
            return m7764U((InterfaceC16948C3) c17009l1M7769x.m20975L());
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static boolean m7763S(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: renamed from: U */
    public static Bundle[] m7764U(InterfaceC16948C3 interfaceC16948C3) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = interfaceC16948C3.iterator();
        while (it.hasNext()) {
            C17009L1 c17009l1 = (C17009L1) it.next();
            if (c17009l1 != null) {
                Bundle bundle = new Bundle();
                for (C17009L1 c17009l2 : c17009l1.m20975L()) {
                    if (c17009l2.m20980Q()) {
                        bundle.putString(c17009l2.m20973J(), c17009l2.m20974K());
                    } else if (c17009l2.m20978O()) {
                        bundle.putLong(c17009l2.m20973J(), c17009l2.m20972F());
                    } else if (c17009l2.m20976M()) {
                        bundle.putDouble(c17009l2.m20973J(), c17009l2.m20981t());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* JADX INFO: renamed from: p */
    public static int m7765p(C17030O1.a aVar, String str) {
        for (int i10 = 0; i10 < ((C17030O1) aVar.f55330b).m21097C1(); i10++) {
            if (str.equals(((C17030O1) aVar.f55330b).m21155j0(i10).m21304H())) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public static C5143G m7766r(C17143e c17143e) {
        Object obj;
        Bundle bundleM7768u = m7768u(c17143e.f55163c, true);
        String string = (!bundleM7768u.containsKey("_o") || (obj = bundleM7768u.get("_o")) == null) ? "app" : obj.toString();
        String strM6876q = C4569o.m6876q(c17143e.f55161a, C5130D1.f17439b, C5130D1.f17441d);
        if (strM6876q == null) {
            strM6876q = c17143e.f55161a;
        }
        return new C5143G(strM6876q, new C5138F(bundleM7768u), string, c17143e.f55162b);
    }

    /* JADX INFO: renamed from: t */
    public static Bundle m7767t(List<C17009L1> list) {
        Bundle bundle = new Bundle();
        for (C17009L1 c17009l1 : list) {
            String strM20973J = c17009l1.m20973J();
            if (c17009l1.m20976M()) {
                bundle.putDouble(strM20973J, c17009l1.m20981t());
            } else if (c17009l1.m20977N()) {
                bundle.putFloat(strM20973J, c17009l1.m20970A());
            } else if (c17009l1.m20980Q()) {
                bundle.putString(strM20973J, c17009l1.m20974K());
            } else if (c17009l1.m20978O()) {
                bundle.putLong(strM20973J, c17009l1.m20972F());
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: u */
    public static Bundle m7768u(Map map, boolean z10) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z10) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    arrayList2.add(m7768u((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: x */
    public static C17009L1 m7769x(C16995J1 c16995j1, String str) {
        for (C17009L1 c17009l1 : c16995j1.m20865J()) {
            if (c17009l1.m20973J().equals(str)) {
                return c17009l1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static AbstractC17254t3.b m7770y(AbstractC17254t3.b bVar, byte[] bArr) throws C16941B3 {
        C17170h3 c17170h3M21668a;
        C17170h3 c17170h3 = C17170h3.f55216b;
        if (c17170h3 == null) {
            synchronized (C17170h3.class) {
                try {
                    c17170h3M21668a = C17170h3.f55216b;
                    if (c17170h3M21668a == null) {
                        c17170h3M21668a = AbstractC17240r3.m21668a();
                        C17170h3.f55216b = c17170h3M21668a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c17170h3 = c17170h3M21668a;
        }
        if (c17170h3 != null) {
            bVar.getClass();
            bVar.m21728l(bArr, bArr.length, c17170h3);
            return bVar;
        }
        bVar.getClass();
        bVar.m21728l(bArr, bArr.length, C17170h3.f55217c);
        return bVar;
    }

    /* JADX INFO: renamed from: D */
    public final List m7771D(InterfaceC17296z3 interfaceC17296z3, List list) {
        int i10;
        ArrayList arrayList = new ArrayList(interfaceC17296z3);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                mo7589j().f18227j.m7867a(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    mo7589j().f18227j.m7869c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i11 = size2;
            i10 = size;
            size = i11;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i10);
    }

    /* JADX INFO: renamed from: J */
    public final void m7772J(C17009L1.a aVar, Object obj) {
        aVar.m21727k();
        C17009L1.m20961G((C17009L1) aVar.f55330b);
        aVar.m21727k();
        C17009L1.m20958B((C17009L1) aVar.f55330b);
        aVar.m21727k();
        C17009L1.m20969z((C17009L1) aVar.f55330b);
        aVar.m21727k();
        C17009L1.m20960E((C17009L1) aVar.f55330b);
        if (obj instanceof String) {
            aVar.m20984o((String) obj);
            return;
        }
        if (obj instanceof Long) {
            aVar.m20982m(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            aVar.m21727k();
            C17009L1.m20964u((C17009L1) aVar.f55330b, dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            mo7589j().f18224f.m7867a(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                C17009L1.a aVarM20962H = C17009L1.m20962H();
                for (String str : bundle.keySet()) {
                    C17009L1.a aVarM20962H2 = C17009L1.m20962H();
                    aVarM20962H2.m20983n(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        aVarM20962H2.m20982m(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        aVarM20962H2.m20984o((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        aVarM20962H2.m21727k();
                        C17009L1.m20964u((C17009L1) aVarM20962H2.f55330b, dDoubleValue2);
                    }
                    aVarM20962H.m21727k();
                    C17009L1.m20966w((C17009L1) aVarM20962H.f55330b, (C17009L1) aVarM20962H2.m21725i());
                }
                if (((C17009L1) aVarM20962H.f55330b).m20971D() > 0) {
                    arrayList.add((C17009L1) aVarM20962H.m21725i());
                }
            }
        }
        aVar.m21727k();
        C17009L1.m20968y((C17009L1) aVar.f55330b, arrayList);
    }

    /* JADX INFO: renamed from: K */
    public final void m7773K(C17064T1.a aVar, Object obj) {
        C20856m.m27427h(obj);
        aVar.m21727k();
        C17064T1.m21294D((C17064T1) aVar.f55330b);
        aVar.m21727k();
        C17064T1.m21301z((C17064T1) aVar.f55330b);
        aVar.m21727k();
        C17064T1.m21300x((C17064T1) aVar.f55330b);
        if (obj instanceof String) {
            aVar.m21727k();
            C17064T1.m21293B((C17064T1) aVar.f55330b, (String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            aVar.m21727k();
            C17064T1.m21298v((C17064T1) aVar.f55330b, jLongValue);
        } else {
            if (!(obj instanceof Double)) {
                mo7589j().f18224f.m7867a(obj, "Ignoring invalid (type) user attribute value");
                return;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            aVar.m21727k();
            C17064T1.m21297u((C17064T1) aVar.f55330b, dDoubleValue);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m7774L(StringBuilder sb2, int i10, C17189k1 c17189k1) {
        if (c17189k1 == null) {
            return;
        }
        m7755F(i10, sb2);
        sb2.append("filter {\n");
        if (c17189k1.m21561A()) {
            m7754E(i10, Boolean.valueOf(c17189k1.m21568z()), "complement", sb2);
        }
        if (c17189k1.m21563C()) {
            m7754E(i10, this.f18376a.f17832y.m7734f(c17189k1.m21567y()), "param_name", sb2);
        }
        if (c17189k1.m21564D()) {
            int i11 = i10 + 1;
            C17210n1 c17210n1M21566x = c17189k1.m21566x();
            if (c17210n1M21566x != null) {
                m7755F(i11, sb2);
                sb2.append("string_filter");
                sb2.append(" {\n");
                if (c17210n1M21566x.m21614B()) {
                    m7754E(i11, c17210n1M21566x.m21616u().name(), "match_type", sb2);
                }
                if (c17210n1M21566x.m21613A()) {
                    m7754E(i11, c17210n1M21566x.m21617w(), "expression", sb2);
                }
                if (c17210n1M21566x.m21620z()) {
                    m7754E(i11, Boolean.valueOf(c17210n1M21566x.m21619y()), "case_sensitive", sb2);
                }
                if (c17210n1M21566x.m21615t() > 0) {
                    m7755F(i10 + 2, sb2);
                    sb2.append("expression_list {\n");
                    for (String str : c17210n1M21566x.m21618x()) {
                        m7755F(i10 + 3, sb2);
                        sb2.append(str);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                m7755F(i11, sb2);
                sb2.append("}\n");
            }
        }
        if (c17189k1.m21562B()) {
            m7759N(sb2, i10 + 1, "number_filter", c17189k1.m21565w());
        }
        m7755F(i10, sb2);
        sb2.append("}\n");
    }

    /* JADX INFO: renamed from: M */
    public final void m7775M(StringBuilder sb2, int i10, InterfaceC16948C3 interfaceC16948C3) {
        if (interfaceC16948C3 == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator<E> it = interfaceC16948C3.iterator();
        while (it.hasNext()) {
            C17009L1 c17009l1 = (C17009L1) it.next();
            if (c17009l1 != null) {
                m7755F(i11, sb2);
                sb2.append("param {\n");
                m7754E(i11, c17009l1.m20979P() ? this.f18376a.f17832y.m7734f(c17009l1.m20973J()) : null, "name", sb2);
                m7754E(i11, c17009l1.m20980Q() ? c17009l1.m20974K() : null, "string_value", sb2);
                m7754E(i11, c17009l1.m20978O() ? Long.valueOf(c17009l1.m20972F()) : null, "int_value", sb2);
                m7754E(i11, c17009l1.m20976M() ? Double.valueOf(c17009l1.m20981t()) : null, "double_value", sb2);
                if (c17009l1.m20971D() > 0) {
                    m7775M(sb2, i11, (InterfaceC16948C3) c17009l1.m20975L());
                }
                m7755F(i11, sb2);
                sb2.append("}\n");
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m7776P(long j10, long j11) {
        if (j10 == 0 || j11 <= 0) {
            return true;
        }
        this.f18376a.f17800H.getClass();
        return Math.abs(System.currentTimeMillis() - j10) > j11;
    }

    /* JADX INFO: renamed from: T */
    public final byte[] m7777T(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            mo7589j().f18224f.m7867a(e10, "Failed to gzip content");
            throw e10;
        }
    }

    /* JADX INFO: renamed from: V */
    public final byte[] m7778V(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i10 = gZIPInputStream.read(bArr2);
                if (i10 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i10);
            }
        } catch (IOException e10) {
            mo7589j().f18224f.m7867a(e10, "Failed to ungzip content");
            throw e10;
        }
    }

    /* JADX INFO: renamed from: W */
    public final ArrayList m7779W() {
        Context context = this.f17874b.f18009x.f17811a;
        List<C5202S<?>> list = C5153I.f17569a;
        C17232q2 c17232q2M21643a = C17232q2.m21643a(context.getContentResolver(), C16954D2.m20761a("com.google.android.gms.measurement"), new RunnableC5163K());
        Map<String, String> mapM21645b = c17232q2M21643a == null ? Collections.EMPTY_MAP : c17232q2M21643a.m21645b();
        if (mapM21645b != null && !mapM21645b.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int iIntValue = C5153I.f17579d0.m7600a(null).intValue();
            for (Map.Entry<String, String> entry : mapM21645b.entrySet()) {
                if (entry.getKey().startsWith("measurement.id.")) {
                    try {
                        int i10 = Integer.parseInt(entry.getValue());
                        if (i10 != 0) {
                            arrayList.add(Integer.valueOf(i10));
                            if (arrayList.size() >= iIntValue) {
                                mo7589j().f18227j.m7867a(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                                break;
                            }
                            continue;
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException e10) {
                        mo7589j().f18227j.m7867a(e10, "Experiment ID NumberFormatException");
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final long m7780q(byte[] bArr) {
        C20856m.m27427h(bArr);
        m7965e().mo7517g();
        MessageDigest messageDigestM7888u0 = C5331o4.m7888u0();
        if (messageDigestM7888u0 != null) {
            return C5331o4.m7887q(messageDigestM7888u0.digest(bArr));
        }
        mo7589j().f18224f.m7868b("Failed to get MD5");
        return 0L;
    }

    @TargetApi(30)
    /* JADX INFO: renamed from: s */
    public final C5187O3 m7781s(String str, C17030O1.a aVar, C16995J1.a aVar2, String str2) {
        int iIndexOf;
        C17256t5.m21730a();
        C5198R0 c5198r0 = this.f18376a;
        if (!c5198r0.f17823g.m7745r(str, C5153I.f17558U0)) {
            return null;
        }
        c5198r0.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C5202S<String> c5202s = C5153I.f17621s0;
        C5296j c5296j = c5198r0.f17823g;
        String[] strArrSplit = c5296j.m7743p(str, c5202s).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        C5253b4 c5253b4 = this.f17874b.f18005k;
        String strM7440D = c5253b4.m7606l().m7440D(str);
        Uri.Builder builder = new Uri.Builder();
        C5198R0 c5198r1 = c5253b4.f18376a;
        builder.scheme(c5198r1.f17823g.m7743p(str, C5153I.f17603l0));
        boolean zIsEmpty = TextUtils.isEmpty(strM7440D);
        C5296j c5296j2 = c5198r1.f17823g;
        if (zIsEmpty) {
            builder.authority(c5296j2.m7743p(str, C5153I.f17606m0));
        } else {
            builder.authority(strM7440D + "." + c5296j2.m7743p(str, C5153I.f17606m0));
        }
        builder.path(c5296j2.m7743p(str, C5153I.f17609n0));
        m7756G(builder, "gmp_app_id", ((C17030O1) aVar.f55330b).m21126T(), setUnmodifiableSet);
        m7756G(builder, "gmp_version", "118003", setUnmodifiableSet);
        String strM21108K = ((C17030O1) aVar.f55330b).m21108K();
        C5202S<Boolean> c5202s2 = C5153I.f17564X0;
        if (c5296j.m7745r(str, c5202s2) && m7606l().m7441E(str)) {
            strM21108K = "";
        }
        m7756G(builder, "app_instance_id", strM21108K, setUnmodifiableSet);
        m7756G(builder, "rdid", ((C17030O1) aVar.f55330b).m21131X(), setUnmodifiableSet);
        m7756G(builder, "bundle_id", aVar.m21205f0(), setUnmodifiableSet);
        String strM20877r = aVar2.m20877r();
        String strM6876q = C4569o.m6876q(strM20877r, C5130D1.f17441d, C5130D1.f17439b);
        if (!TextUtils.isEmpty(strM6876q)) {
            strM20877r = strM6876q;
        }
        m7756G(builder, "app_event_name", strM20877r, setUnmodifiableSet);
        m7756G(builder, "app_version", String.valueOf(((C17030O1) aVar.f55330b).m21152i0()), setUnmodifiableSet);
        String strM21129V = ((C17030O1) aVar.f55330b).m21129V();
        if (c5296j.m7745r(str, c5202s2) && m7606l().m7442F(str) && !TextUtils.isEmpty(strM21129V) && (iIndexOf = strM21129V.indexOf(".")) != -1) {
            strM21129V = strM21129V.substring(0, iIndexOf);
        }
        m7756G(builder, "os_version", strM21129V, setUnmodifiableSet);
        m7756G(builder, "timestamp", String.valueOf(aVar2.m20876q()), setUnmodifiableSet);
        if (((C17030O1) aVar.f55330b).m21148f0()) {
            m7756G(builder, "lat", "1", setUnmodifiableSet);
        }
        m7756G(builder, "privacy_sandbox_version", String.valueOf(((C17030O1) aVar.f55330b).m21166t()), setUnmodifiableSet);
        m7756G(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        m7756G(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        m7756G(builder, "request_uuid", str2, setUnmodifiableSet);
        List<C17009L1> listM20878s = aVar2.m20878s();
        Bundle bundle = new Bundle();
        for (C17009L1 c17009l1 : listM20878s) {
            String strM20973J = c17009l1.m20973J();
            if (c17009l1.m20976M()) {
                bundle.putString(strM20973J, String.valueOf(c17009l1.m20981t()));
            } else if (c17009l1.m20977N()) {
                bundle.putString(strM20973J, String.valueOf(c17009l1.m20970A()));
            } else if (c17009l1.m20980Q()) {
                bundle.putString(strM20973J, c17009l1.m20974K());
            } else if (c17009l1.m20978O()) {
                bundle.putString(strM20973J, String.valueOf(c17009l1.m20972F()));
            }
        }
        m7757H(builder, c5296j.m7743p(str, C5153I.f17619r0).split("\\|"), bundle, setUnmodifiableSet);
        List<C17064T1> listUnmodifiableList = Collections.unmodifiableList(((C17030O1) aVar.f55330b).m21143c0());
        Bundle bundle2 = new Bundle();
        for (C17064T1 c17064t1 : listUnmodifiableList) {
            String strM21304H = c17064t1.m21304H();
            if (c17064t1.m21306J()) {
                bundle2.putString(strM21304H, String.valueOf(c17064t1.m21311t()));
            } else if (c17064t1.m21307K()) {
                bundle2.putString(strM21304H, String.valueOf(c17064t1.m21312y()));
            } else if (c17064t1.m21310N()) {
                bundle2.putString(strM21304H, c17064t1.m21305I());
            } else if (c17064t1.m21308L()) {
                bundle2.putString(strM21304H, String.valueOf(c17064t1.m21302C()));
            }
        }
        m7757H(builder, c5296j.m7743p(str, C5153I.f17617q0).split("\\|"), bundle2, setUnmodifiableSet);
        m7756G(builder, "dma", ((C17030O1) aVar.f55330b).m21146e0() ? "1" : "0", setUnmodifiableSet);
        if (!((C17030O1) aVar.f55330b).m21119P().isEmpty()) {
            m7756G(builder, "dma_cps", ((C17030O1) aVar.f55330b).m21119P(), setUnmodifiableSet);
        }
        if (c5296j.m7745r(null, C5153I.f17568Z0) && ((C17030O1) aVar.f55330b).m21151h0()) {
            C16960E1 c16960e1M21159n2 = ((C17030O1) aVar.f55330b).m21159n2();
            if (!c16960e1M21159n2.m20782O().isEmpty()) {
                m7756G(builder, "dl_gclid", c16960e1M21159n2.m20782O(), setUnmodifiableSet);
            }
            if (!c16960e1M21159n2.m20781N().isEmpty()) {
                m7756G(builder, "dl_gbraid", c16960e1M21159n2.m20781N(), setUnmodifiableSet);
            }
            if (!c16960e1M21159n2.m20780K().isEmpty()) {
                m7756G(builder, "dl_gs", c16960e1M21159n2.m20780K(), setUnmodifiableSet);
            }
            if (c16960e1M21159n2.m20795t() > 0) {
                m7756G(builder, "dl_ss_ts", String.valueOf(c16960e1M21159n2.m20795t()), setUnmodifiableSet);
            }
            if (!c16960e1M21159n2.m20785R().isEmpty()) {
                m7756G(builder, "mr_gclid", c16960e1M21159n2.m20785R(), setUnmodifiableSet);
            }
            if (!c16960e1M21159n2.m20784Q().isEmpty()) {
                m7756G(builder, "mr_gbraid", c16960e1M21159n2.m20784Q(), setUnmodifiableSet);
            }
            if (!c16960e1M21159n2.m20783P().isEmpty()) {
                m7756G(builder, "mr_gs", c16960e1M21159n2.m20783P(), setUnmodifiableSet);
            }
            if (c16960e1M21159n2.m20796x() > 0) {
                m7756G(builder, "mr_click_ts", String.valueOf(c16960e1M21159n2.m20796x()), setUnmodifiableSet);
            }
        }
        return new C5187O3(1, jCurrentTimeMillis, builder.build().toString());
    }

    /* JADX INFO: renamed from: v */
    public final <T extends Parcelable> T m7782v(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (C21207b.a unused) {
            mo7589j().f18224f.m7868b("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: w */
    public final C16995J1 m7783w(C5128D c5128d) {
        C16995J1.a aVarM20854G = C16995J1.m20854G();
        aVarM20854G.m21727k();
        C16995J1.m20857w(c5128d.f17435e, (C16995J1) aVarM20854G.f55330b);
        C5138F c5138f = c5128d.f17436f;
        c5138f.getClass();
        Bundle bundle = c5138f.f17460a;
        for (String str : bundle.keySet()) {
            C17009L1.a aVarM20962H = C17009L1.m20962H();
            aVarM20962H.m20983n(str);
            Object obj = bundle.get(str);
            C20856m.m27427h(obj);
            m7772J(aVarM20962H, obj);
            aVarM20854G.m20872m(aVarM20962H);
        }
        String str2 = c5128d.f17433c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            C17009L1.a aVarM20962H2 = C17009L1.m20962H();
            aVarM20962H2.m20983n("_o");
            aVarM20962H2.m20984o(str2);
            aVarM20854G.m20873n((C17009L1) aVarM20962H2.m21725i());
        }
        return (C16995J1) aVarM20854G.m21725i();
    }

    /* JADX INFO: renamed from: z */
    public final String m7784z(C17023N1 c17023n1) {
        C16974G1 c16974g1M21160o2;
        if (c17023n1 == null) {
            return "";
        }
        StringBuilder sbM2562c = C1491f.m2562c("\nbatch {\n");
        if (c17023n1.m21006I()) {
            m7754E(0, c17023n1.m21003F(), "upload_subdomain", sbM2562c);
        }
        if (c17023n1.m21005H()) {
            m7754E(0, c17023n1.m21002E(), "sgtm_join_id", sbM2562c);
        }
        for (C17030O1 c17030o1 : c17023n1.m21004G()) {
            if (c17030o1 != null) {
                m7755F(1, sbM2562c);
                sbM2562c.append("bundle {\n");
                if (c17030o1.m21105I0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21158n1()), "protocol_version", sbM2562c);
                }
                C16971F5.f54878b.get();
                C5198R0 c5198r0 = this.f18376a;
                if (c5198r0.f17823g.m7745r(c17030o1.m21106J(), C5153I.f17538K0) && c17030o1.m21111L0()) {
                    m7754E(1, c17030o1.m21134Y(), "session_stitching_token", sbM2562c);
                }
                m7754E(1, c17030o1.m21130W(), "platform", sbM2562c);
                if (c17030o1.m21098D0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21140a2()), "gmp_version", sbM2562c);
                }
                if (c17030o1.m21135Y0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21157m2()), "uploading_gmp_version", sbM2562c);
                }
                if (c17030o1.m21095B0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21127T1()), "dynamite_version", sbM2562c);
                }
                if (c17030o1.m21169u0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21112L1()), "config_version", sbM2562c);
                }
                m7754E(1, c17030o1.m21126T(), "gmp_app_id", sbM2562c);
                m7754E(1, c17030o1.m21104I(), "admob_app_id", sbM2562c);
                m7754E(1, c17030o1.m21106J(), "app_id", sbM2562c);
                m7754E(1, c17030o1.m21113M(), "app_version", sbM2562c);
                if (c17030o1.m21161q0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21152i0()), "app_version_major", sbM2562c);
                }
                m7754E(1, c17030o1.m21125S(), "firebase_instance_id", sbM2562c);
                if (c17030o1.m21175z0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21121P1()), "dev_cert_hash", sbM2562c);
                }
                m7754E(1, c17030o1.m21110L(), "app_store", sbM2562c);
                if (c17030o1.m21132X0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21156k2()), "upload_timestamp_millis", sbM2562c);
                }
                if (c17030o1.m21116N0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21150g2()), "start_timestamp_millis", sbM2562c);
                }
                if (c17030o1.m21096C0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21133X1()), "end_timestamp_millis", sbM2562c);
                }
                if (c17030o1.m21102H0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21147e2()), "previous_bundle_start_timestamp_millis", sbM2562c);
                }
                if (c17030o1.m21101G0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21144c2()), "previous_bundle_end_timestamp_millis", sbM2562c);
                }
                m7754E(1, c17030o1.m21108K(), "app_instance_id", sbM2562c);
                m7754E(1, c17030o1.m21131X(), "resettable_device_id", sbM2562c);
                m7754E(1, c17030o1.m21124R(), "ds_id", sbM2562c);
                if (c17030o1.m21100F0()) {
                    m7754E(1, Boolean.valueOf(c17030o1.m21148f0()), "limited_ad_tracking", sbM2562c);
                }
                m7754E(1, c17030o1.m21129V(), "os_version", sbM2562c);
                m7754E(1, c17030o1.m21122Q(), "device_model", sbM2562c);
                m7754E(1, c17030o1.m21136Z(), "user_default_language", sbM2562c);
                if (c17030o1.m21120P0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21173x1()), "time_zone_offset_minutes", sbM2562c);
                }
                if (c17030o1.m21167t0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21123Q0()), "bundle_sequential_index", sbM2562c);
                }
                if (c17030o1.m21174y0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21142b1()), "delivery_index", sbM2562c);
                }
                if (c17030o1.m21109K0()) {
                    m7754E(1, Boolean.valueOf(c17030o1.m21149g0()), "service_upload", sbM2562c);
                }
                m7754E(1, c17030o1.m21128U(), "health_monitor", sbM2562c);
                if (c17030o1.m21107J0()) {
                    m7754E(1, Integer.valueOf(c17030o1.m21165s1()), "retry_counter", sbM2562c);
                }
                if (c17030o1.m21171w0()) {
                    m7754E(1, c17030o1.m21117O(), "consent_signals", sbM2562c);
                }
                if (c17030o1.m21099E0()) {
                    m7754E(1, Boolean.valueOf(c17030o1.m21146e0()), "is_dma_region", sbM2562c);
                }
                if (c17030o1.m21172x0()) {
                    m7754E(1, c17030o1.m21119P(), "core_platform_services", sbM2562c);
                }
                if (c17030o1.m21170v0()) {
                    m7754E(1, c17030o1.m21115N(), "consent_diagnostics", sbM2562c);
                }
                if (c17030o1.m21118O0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21154i2()), "target_os_version", sbM2562c);
                }
                C17256t5.m21730a();
                if (c5198r0.f17823g.m7745r(c17030o1.m21106J(), C5153I.f17558U0)) {
                    m7754E(1, Integer.valueOf(c17030o1.m21166t()), "ad_services_version", sbM2562c);
                    if (c17030o1.m21162r0() && (c16974g1M21160o2 = c17030o1.m21160o2()) != null) {
                        m7755F(2, sbM2562c);
                        sbM2562c.append("attribution_eligibility_status {\n");
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20810E()), "eligible", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20812H()), "no_access_adservices_attribution_permission", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20813I()), "pre_r", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20814J()), "r_extensions_too_old", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20809C()), "adservices_extension_too_old", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20808A()), "ad_storage_not_allowed", sbM2562c);
                        m7754E(2, Boolean.valueOf(c16974g1M21160o2.m20811G()), "measurement_manager_disabled", sbM2562c);
                        m7755F(2, sbM2562c);
                        sbM2562c.append("}\n");
                    }
                }
                if (c17030o1.m21151h0()) {
                    C16960E1 c16960e1M21159n2 = c17030o1.m21159n2();
                    m7755F(2, sbM2562c);
                    sbM2562c.append("ad_campaign_info {\n");
                    if (c16960e1M21159n2.m20788U()) {
                        m7754E(2, c16960e1M21159n2.m20782O(), "deep_link_gclid", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20787T()) {
                        m7754E(2, c16960e1M21159n2.m20781N(), "deep_link_gbraid", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20786S()) {
                        m7754E(2, c16960e1M21159n2.m20780K(), "deep_link_gad_source", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20789V()) {
                        m7754E(2, Long.valueOf(c16960e1M21159n2.m20795t()), "deep_link_session_millis", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20793Z()) {
                        m7754E(2, c16960e1M21159n2.m20785R(), "market_referrer_gclid", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20792Y()) {
                        m7754E(2, c16960e1M21159n2.m20784Q(), "market_referrer_gbraid", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20791X()) {
                        m7754E(2, c16960e1M21159n2.m20783P(), "market_referrer_gad_source", sbM2562c);
                    }
                    if (c16960e1M21159n2.m20790W()) {
                        m7754E(2, Long.valueOf(c16960e1M21159n2.m20796x()), "market_referrer_click_millis", sbM2562c);
                    }
                    m7755F(2, sbM2562c);
                    sbM2562c.append("}\n");
                }
                if (c17030o1.m21164s0()) {
                    m7754E(1, Long.valueOf(c17030o1.m21103H1()), "batching_timestamp_millis", sbM2562c);
                }
                if (c17030o1.m21114M0()) {
                    C17057S1 c17057s1M21163r2 = c17030o1.m21163r2();
                    m7755F(2, sbM2562c);
                    sbM2562c.append("sgtm_diagnostics {\n");
                    m7754E(2, c17057s1M21163r2.m21277z().name(), "upload_type", sbM2562c);
                    m7754E(2, c17057s1M21163r2.m21275x().name(), "client_upload_eligibility", sbM2562c);
                    m7754E(2, c17057s1M21163r2.m21276y().name(), "service_upload_eligibility", sbM2562c);
                    m7755F(2, sbM2562c);
                    sbM2562c.append("}\n");
                }
                InterfaceC16948C3<C17064T1> interfaceC16948C3M21143c0 = c17030o1.m21143c0();
                if (interfaceC16948C3M21143c0 != null) {
                    for (C17064T1 c17064t1 : interfaceC16948C3M21143c0) {
                        if (c17064t1 != null) {
                            m7755F(2, sbM2562c);
                            sbM2562c.append("user_property {\n");
                            m7754E(2, c17064t1.m21309M() ? Long.valueOf(c17064t1.m21303E()) : null, "set_timestamp_millis", sbM2562c);
                            m7754E(2, c5198r0.f17832y.m7735g(c17064t1.m21304H()), "name", sbM2562c);
                            m7754E(2, c17064t1.m21305I(), "string_value", sbM2562c);
                            m7754E(2, c17064t1.m21308L() ? Long.valueOf(c17064t1.m21302C()) : null, "int_value", sbM2562c);
                            m7754E(2, c17064t1.m21306J() ? Double.valueOf(c17064t1.m21311t()) : null, "double_value", sbM2562c);
                            m7755F(2, sbM2562c);
                            sbM2562c.append("}\n");
                        }
                    }
                }
                InterfaceC16948C3<C16981H1> interfaceC16948C3M21138a0 = c17030o1.m21138a0();
                if (interfaceC16948C3M21138a0 != null) {
                    for (C16981H1 c16981h1 : interfaceC16948C3M21138a0) {
                        if (c16981h1 != null) {
                            m7755F(2, sbM2562c);
                            sbM2562c.append("audience_membership {\n");
                            if (c16981h1.m20832D()) {
                                m7754E(2, Integer.valueOf(c16981h1.m20835t()), "audience_id", sbM2562c);
                            }
                            if (c16981h1.m20833E()) {
                                m7754E(2, Boolean.valueOf(c16981h1.m20831C()), "new_audience", sbM2562c);
                            }
                            m7760O(sbM2562c, "current_data", c16981h1.m20829A());
                            if (c16981h1.m20834F()) {
                                m7760O(sbM2562c, "previous_data", c16981h1.m20830B());
                            }
                            m7755F(2, sbM2562c);
                            sbM2562c.append("}\n");
                        }
                    }
                }
                InterfaceC16948C3<C16995J1> interfaceC16948C3M21141b0 = c17030o1.m21141b0();
                if (interfaceC16948C3M21141b0 != null) {
                    for (C16995J1 c16995j1 : interfaceC16948C3M21141b0) {
                        if (c16995j1 != null) {
                            m7755F(2, sbM2562c);
                            sbM2562c.append("event {\n");
                            m7754E(2, c5198r0.f17832y.m7732c(c16995j1.m20864I()), "name", sbM2562c);
                            if (c16995j1.m20868M()) {
                                m7754E(2, Long.valueOf(c16995j1.m20863F()), "timestamp_millis", sbM2562c);
                            }
                            if (c16995j1.m20867L()) {
                                m7754E(2, Long.valueOf(c16995j1.m20862E()), "previous_timestamp_millis", sbM2562c);
                            }
                            if (c16995j1.m20866K()) {
                                m7754E(2, Integer.valueOf(c16995j1.m20870t()), "count", sbM2562c);
                            }
                            if (c16995j1.m20861C() != 0) {
                                m7775M(sbM2562c, 2, c16995j1.m20865J());
                            }
                            m7755F(2, sbM2562c);
                            sbM2562c.append("}\n");
                        }
                    }
                }
                m7755F(1, sbM2562c);
                sbM2562c.append("}\n");
            }
        }
        sbM2562c.append("} // End-of-batch\n");
        return sbM2562c.toString();
    }
}
