package Re;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC4681r3;
import com.google.android.gms.internal.measurement.AbstractC4695t3;
import com.google.android.gms.internal.measurement.C4587e;
import com.google.android.gms.internal.measurement.C4612h3;
import com.google.android.gms.internal.measurement.C4631k1;
import com.google.android.gms.internal.measurement.C4638l1;
import com.google.android.gms.internal.measurement.C4652n1;
import com.google.android.gms.internal.measurement.C4674q2;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.F5;
import com.google.android.gms.internal.measurement.InterfaceC4737z3;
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
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j4 extends Y3 {
    public static String A(boolean z10, boolean z11, boolean z12) {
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

    public static ArrayList B(BitSet bitSet) {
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

    public static HashMap C(Bundle bundle, boolean z10) {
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
                                arrayList.add(C((Bundle) parcelable, false));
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
                                arrayList.add(C((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(C((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static void E(int i10, Object obj, String str, StringBuilder sb2) {
        if (obj == null) {
            return;
        }
        F(i10 + 1, sb2);
        sb2.append(str);
        sb2.append(": ");
        sb2.append(obj);
        sb2.append('\n');
    }

    public static void F(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
    }

    public static void G(Uri.Builder builder, String str, String str2, Set<String> set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void H(Uri.Builder builder, String[] strArr, Bundle bundle, Set<String> set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                G(builder, str3, string, set);
            }
        }
    }

    public static void I(com.google.android.gms.internal.measurement.J1.a aVar, String str, Long l) {
        List<com.google.android.gms.internal.measurement.L1> listS = aVar.s();
        int i10 = 0;
        while (true) {
            if (i10 >= listS.size()) {
                i10 = -1;
                break;
            } else if (str.equals(listS.get(i10).J())) {
                break;
            } else {
                i10++;
            }
        }
        com.google.android.gms.internal.measurement.L1.a aVarH = com.google.android.gms.internal.measurement.L1.H();
        aVarH.n(str);
        if (l != null) {
            aVarH.m(l.longValue());
        }
        if (i10 < 0) {
            aVar.m(aVarH);
        } else {
            aVar.k();
            com.google.android.gms.internal.measurement.J1.y((com.google.android.gms.internal.measurement.J1) aVar.f53885b, i10, (com.google.android.gms.internal.measurement.L1) aVarH.i());
        }
    }

    public static void N(StringBuilder sb2, int i10, String str, C4638l1 c4638l1) {
        if (c4638l1 == null) {
            return;
        }
        F(i10, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (c4638l1.z()) {
            E(i10, c4638l1.t().name(), "comparison_type", sb2);
        }
        if (c4638l1.B()) {
            E(i10, Boolean.valueOf(c4638l1.y()), "match_as_float", sb2);
        }
        if (c4638l1.A()) {
            E(i10, c4638l1.v(), "comparison_value", sb2);
        }
        if (c4638l1.D()) {
            E(i10, c4638l1.x(), "min_comparison_value", sb2);
        }
        if (c4638l1.C()) {
            E(i10, c4638l1.w(), "max_comparison_value", sb2);
        }
        F(i10, sb2);
        sb2.append("}\n");
    }

    public static void O(StringBuilder sb2, String str, com.google.android.gms.internal.measurement.Q1 q2) {
        if (q2 == null) {
            return;
        }
        F(3, sb2);
        sb2.append(str);
        sb2.append(" {\n");
        if (q2.w() != 0) {
            F(4, sb2);
            sb2.append("results: ");
            int i10 = 0;
            for (Long l : q2.J()) {
                int i11 = i10 + 1;
                if (i10 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l);
                i10 = i11;
            }
            sb2.append('\n');
        }
        if (q2.C() != 0) {
            F(4, sb2);
            sb2.append("status: ");
            int i12 = 0;
            for (Long l10 : q2.L()) {
                int i13 = i12 + 1;
                if (i12 != 0) {
                    sb2.append(", ");
                }
                sb2.append(l10);
                i12 = i13;
            }
            sb2.append('\n');
        }
        if (q2.t() != 0) {
            F(4, sb2);
            sb2.append("dynamic_filter_timestamps: {");
            int i14 = 0;
            for (com.google.android.gms.internal.measurement.I1 i15 : q2.I()) {
                int i16 = i14 + 1;
                if (i14 != 0) {
                    sb2.append(", ");
                }
                sb2.append(i15.A() ? Integer.valueOf(i15.t()) : null);
                sb2.append(":");
                sb2.append(i15.z() ? Long.valueOf(i15.w()) : null);
                i14 = i16;
            }
            sb2.append("}\n");
        }
        if (q2.z() != 0) {
            F(4, sb2);
            sb2.append("sequence_filter_timestamps: {");
            int i17 = 0;
            for (com.google.android.gms.internal.measurement.R1 r10 : q2.K()) {
                int i18 = i17 + 1;
                if (i17 != 0) {
                    sb2.append(", ");
                }
                sb2.append(r10.B() ? Integer.valueOf(r10.x()) : null);
                sb2.append(": [");
                Iterator<Long> it = r10.A().iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i20 = i19 + 1;
                    if (i19 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(jLongValue);
                    i19 = i20;
                }
                sb2.append("]");
                i17 = i18;
            }
            sb2.append("}\n");
        }
        F(3, sb2);
        sb2.append("}\n");
    }

    public static boolean Q(InterfaceC4737z3 interfaceC4737z3, int i10) {
        if (i10 < (interfaceC4737z3.size() << 6)) {
            return ((1 << (i10 % 64)) & interfaceC4737z3.get(i10 / 64).longValue()) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable R(com.google.android.gms.internal.measurement.J1 j10, String str) {
        com.google.android.gms.internal.measurement.L1 l1X = x(j10, str);
        if (l1X == null) {
            return null;
        }
        if (l1X.Q()) {
            return l1X.K();
        }
        if (l1X.O()) {
            return Long.valueOf(l1X.F());
        }
        if (l1X.M()) {
            return Double.valueOf(l1X.t());
        }
        if (l1X.D() > 0) {
            return U((com.google.android.gms.internal.measurement.C3) l1X.L());
        }
        return null;
    }

    public static boolean S(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static Bundle[] U(com.google.android.gms.internal.measurement.C3 c10) {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = c10.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.L1 l10 = (com.google.android.gms.internal.measurement.L1) it.next();
            if (l10 != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.internal.measurement.L1 l11 : l10.L()) {
                    if (l11.Q()) {
                        bundle.putString(l11.J(), l11.K());
                    } else if (l11.O()) {
                        bundle.putLong(l11.J(), l11.F());
                    } else if (l11.M()) {
                        bundle.putDouble(l11.J(), l11.t());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static int p(com.google.android.gms.internal.measurement.O1.a aVar, String str) {
        for (int i10 = 0; i10 < ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).C1(); i10++) {
            if (str.equals(((com.google.android.gms.internal.measurement.O1) aVar.f53885b).j0(i10).H())) {
                return i10;
            }
        }
        return -1;
    }

    public static G r(C4587e c4587e) {
        Object obj;
        Bundle bundleU = u(c4587e.f53719c, true);
        String string = (!bundleU.containsKey("_o") || (obj = bundleU.get("_o")) == null) ? "app" : obj.toString();
        String strQ = P0.o.q(c4587e.f53717a, D1.f17220b, D1.f17222d);
        if (strQ == null) {
            strQ = c4587e.f53717a;
        }
        return new G(strQ, new F(bundleU), string, c4587e.f53718b);
    }

    public static Bundle t(List<com.google.android.gms.internal.measurement.L1> list) {
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.L1 l10 : list) {
            String strJ = l10.J();
            if (l10.M()) {
                bundle.putDouble(strJ, l10.t());
            } else if (l10.N()) {
                bundle.putFloat(strJ, l10.A());
            } else if (l10.Q()) {
                bundle.putString(strJ, l10.K());
            } else if (l10.O()) {
                bundle.putLong(strJ, l10.F());
            }
        }
        return bundle;
    }

    public static Bundle u(Map map, boolean z10) {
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
                    arrayList2.add(u((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static com.google.android.gms.internal.measurement.L1 x(com.google.android.gms.internal.measurement.J1 j10, String str) {
        for (com.google.android.gms.internal.measurement.L1 l10 : j10.J()) {
            if (l10.J().equals(str)) {
                return l10;
            }
        }
        return null;
    }

    public static AbstractC4695t3.b y(AbstractC4695t3.b bVar, byte[] bArr) throws com.google.android.gms.internal.measurement.B3 {
        C4612h3 c4612h3A;
        C4612h3 c4612h3 = C4612h3.f53772b;
        if (c4612h3 == null) {
            synchronized (C4612h3.class) {
                try {
                    c4612h3A = C4612h3.f53772b;
                    if (c4612h3A == null) {
                        c4612h3A = AbstractC4681r3.a();
                        C4612h3.f53772b = c4612h3A;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c4612h3 = c4612h3A;
        }
        if (c4612h3 != null) {
            bVar.getClass();
            bVar.l(bArr, bArr.length, c4612h3);
            return bVar;
        }
        bVar.getClass();
        bVar.l(bArr, bArr.length, C4612h3.f53773c);
        return bVar;
    }

    public final List D(InterfaceC4737z3 interfaceC4737z3, List list) {
        int i10;
        ArrayList arrayList = new ArrayList(interfaceC4737z3);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                j().f17994j.a(num, "Ignoring negative bit index to be cleared");
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    j().f17994j.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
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

    public final void J(com.google.android.gms.internal.measurement.L1.a aVar, Object obj) {
        aVar.k();
        com.google.android.gms.internal.measurement.L1.G((com.google.android.gms.internal.measurement.L1) aVar.f53885b);
        aVar.k();
        com.google.android.gms.internal.measurement.L1.B((com.google.android.gms.internal.measurement.L1) aVar.f53885b);
        aVar.k();
        com.google.android.gms.internal.measurement.L1.z((com.google.android.gms.internal.measurement.L1) aVar.f53885b);
        aVar.k();
        com.google.android.gms.internal.measurement.L1.E((com.google.android.gms.internal.measurement.L1) aVar.f53885b);
        if (obj instanceof String) {
            aVar.o((String) obj);
            return;
        }
        if (obj instanceof Long) {
            aVar.m(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            aVar.k();
            com.google.android.gms.internal.measurement.L1.u((com.google.android.gms.internal.measurement.L1) aVar.f53885b, dDoubleValue);
            return;
        }
        if (!(obj instanceof Bundle[])) {
            j().f17991f.a(obj, "Ignoring invalid (type) event param value");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                com.google.android.gms.internal.measurement.L1.a aVarH = com.google.android.gms.internal.measurement.L1.H();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.internal.measurement.L1.a aVarH2 = com.google.android.gms.internal.measurement.L1.H();
                    aVarH2.n(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        aVarH2.m(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        aVarH2.o((String) obj2);
                    } else if (obj2 instanceof Double) {
                        double dDoubleValue2 = ((Double) obj2).doubleValue();
                        aVarH2.k();
                        com.google.android.gms.internal.measurement.L1.u((com.google.android.gms.internal.measurement.L1) aVarH2.f53885b, dDoubleValue2);
                    }
                    aVarH.k();
                    com.google.android.gms.internal.measurement.L1.w((com.google.android.gms.internal.measurement.L1) aVarH.f53885b, (com.google.android.gms.internal.measurement.L1) aVarH2.i());
                }
                if (((com.google.android.gms.internal.measurement.L1) aVarH.f53885b).D() > 0) {
                    arrayList.add((com.google.android.gms.internal.measurement.L1) aVarH.i());
                }
            }
        }
        aVar.k();
        com.google.android.gms.internal.measurement.L1.y((com.google.android.gms.internal.measurement.L1) aVar.f53885b, arrayList);
    }

    public final void K(com.google.android.gms.internal.measurement.T1.a aVar, Object obj) {
        C5538m.h(obj);
        aVar.k();
        com.google.android.gms.internal.measurement.T1.D((com.google.android.gms.internal.measurement.T1) aVar.f53885b);
        aVar.k();
        com.google.android.gms.internal.measurement.T1.z((com.google.android.gms.internal.measurement.T1) aVar.f53885b);
        aVar.k();
        com.google.android.gms.internal.measurement.T1.x((com.google.android.gms.internal.measurement.T1) aVar.f53885b);
        if (obj instanceof String) {
            aVar.k();
            com.google.android.gms.internal.measurement.T1.B((com.google.android.gms.internal.measurement.T1) aVar.f53885b, (String) obj);
        } else if (obj instanceof Long) {
            long jLongValue = ((Long) obj).longValue();
            aVar.k();
            com.google.android.gms.internal.measurement.T1.v((com.google.android.gms.internal.measurement.T1) aVar.f53885b, jLongValue);
        } else {
            if (!(obj instanceof Double)) {
                j().f17991f.a(obj, "Ignoring invalid (type) user attribute value");
                return;
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            aVar.k();
            com.google.android.gms.internal.measurement.T1.u((com.google.android.gms.internal.measurement.T1) aVar.f53885b, dDoubleValue);
        }
    }

    public final void L(StringBuilder sb2, int i10, C4631k1 c4631k1) {
        if (c4631k1 == null) {
            return;
        }
        F(i10, sb2);
        sb2.append("filter {\n");
        if (c4631k1.A()) {
            E(i10, Boolean.valueOf(c4631k1.z()), "complement", sb2);
        }
        if (c4631k1.C()) {
            E(i10, this.f18141a.f17603y.f(c4631k1.y()), "param_name", sb2);
        }
        if (c4631k1.D()) {
            int i11 = i10 + 1;
            C4652n1 c4652n1X = c4631k1.x();
            if (c4652n1X != null) {
                F(i11, sb2);
                sb2.append("string_filter");
                sb2.append(" {\n");
                if (c4652n1X.B()) {
                    E(i11, c4652n1X.u().name(), "match_type", sb2);
                }
                if (c4652n1X.A()) {
                    E(i11, c4652n1X.w(), "expression", sb2);
                }
                if (c4652n1X.z()) {
                    E(i11, Boolean.valueOf(c4652n1X.y()), "case_sensitive", sb2);
                }
                if (c4652n1X.t() > 0) {
                    F(i10 + 2, sb2);
                    sb2.append("expression_list {\n");
                    for (String str : c4652n1X.x()) {
                        F(i10 + 3, sb2);
                        sb2.append(str);
                        sb2.append("\n");
                    }
                    sb2.append("}\n");
                }
                F(i11, sb2);
                sb2.append("}\n");
            }
        }
        if (c4631k1.B()) {
            N(sb2, i10 + 1, "number_filter", c4631k1.w());
        }
        F(i10, sb2);
        sb2.append("}\n");
    }

    public final void M(StringBuilder sb2, int i10, com.google.android.gms.internal.measurement.C3 c10) {
        if (c10 == null) {
            return;
        }
        int i11 = i10 + 1;
        Iterator<E> it = c10.iterator();
        while (it.hasNext()) {
            com.google.android.gms.internal.measurement.L1 l10 = (com.google.android.gms.internal.measurement.L1) it.next();
            if (l10 != null) {
                F(i11, sb2);
                sb2.append("param {\n");
                E(i11, l10.P() ? this.f18141a.f17603y.f(l10.J()) : null, "name", sb2);
                E(i11, l10.Q() ? l10.K() : null, "string_value", sb2);
                E(i11, l10.O() ? Long.valueOf(l10.F()) : null, "int_value", sb2);
                E(i11, l10.M() ? Double.valueOf(l10.t()) : null, "double_value", sb2);
                if (l10.D() > 0) {
                    M(sb2, i11, (com.google.android.gms.internal.measurement.C3) l10.L());
                }
                F(i11, sb2);
                sb2.append("}\n");
            }
        }
    }

    public final boolean P(long j10, long j11) {
        if (j10 == 0 || j11 <= 0) {
            return true;
        }
        this.f18141a.f17572H.getClass();
        return Math.abs(System.currentTimeMillis() - j10) > j11;
    }

    public final byte[] T(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            j().f17991f.a(e10, "Failed to gzip content");
            throw e10;
        }
    }

    public final byte[] V(byte[] bArr) throws IOException {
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
            j().f17991f.a(e10, "Failed to ungzip content");
            throw e10;
        }
    }

    public final ArrayList W() {
        Context context = this.f17645b.f17778x.f17583a;
        List<S<?>> list = I.f17348a;
        C4674q2 c4674q2A = C4674q2.a(context.getContentResolver(), com.google.android.gms.internal.measurement.D2.a("com.google.android.gms.measurement"), new K());
        Map<String, String> mapB = c4674q2A == null ? Collections.EMPTY_MAP : c4674q2A.b();
        if (mapB != null && !mapB.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int iIntValue = I.f17358d0.a(null).intValue();
            for (Map.Entry<String, String> entry : mapB.entrySet()) {
                if (entry.getKey().startsWith("measurement.id.")) {
                    try {
                        int i10 = Integer.parseInt(entry.getValue());
                        if (i10 != 0) {
                            arrayList.add(Integer.valueOf(i10));
                            if (arrayList.size() >= iIntValue) {
                                j().f17994j.a(Integer.valueOf(arrayList.size()), "Too many experiment IDs. Number of IDs");
                                break;
                            }
                            continue;
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException e10) {
                        j().f17994j.a(e10, "Experiment ID NumberFormatException");
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    public final long q(byte[] bArr) {
        C5538m.h(bArr);
        e().g();
        MessageDigest messageDigestU0 = o4.u0();
        if (messageDigestU0 != null) {
            return o4.q(messageDigestU0.digest(bArr));
        }
        j().f17991f.b("Failed to get MD5");
        return 0L;
    }

    @TargetApi(30)
    public final O3 s(String str, com.google.android.gms.internal.measurement.O1.a aVar, com.google.android.gms.internal.measurement.J1.a aVar2, String str2) {
        int iIndexOf;
        C4697t5.a();
        R0 r10 = this.f18141a;
        if (!r10.f17595g.r(str, I.f17337U0)) {
            return null;
        }
        r10.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        S<String> s10 = I.f17399s0;
        C1931j c1931j = r10.f17595g;
        String[] strArrSplit = c1931j.p(str, s10).split(",");
        HashSet hashSet = new HashSet(strArrSplit.length);
        for (String str3 : strArrSplit) {
            Objects.requireNonNull(str3);
            if (!hashSet.add(str3)) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) str3));
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        b4 b4Var = this.f17645b.f17775k;
        String strD = b4Var.l().D(str);
        Uri.Builder builder = new Uri.Builder();
        R0 r11 = b4Var.f18141a;
        builder.scheme(r11.f17595g.p(str, I.f17381l0));
        boolean zIsEmpty = TextUtils.isEmpty(strD);
        C1931j c1931j2 = r11.f17595g;
        if (zIsEmpty) {
            builder.authority(c1931j2.p(str, I.f17384m0));
        } else {
            builder.authority(strD + "." + c1931j2.p(str, I.f17384m0));
        }
        builder.path(c1931j2.p(str, I.f17387n0));
        G(builder, "gmp_app_id", ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).T(), setUnmodifiableSet);
        G(builder, "gmp_version", "118003", setUnmodifiableSet);
        String strK = ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).K();
        S<Boolean> s11 = I.f17343X0;
        if (c1931j.r(str, s11) && l().E(str)) {
            strK = "";
        }
        G(builder, "app_instance_id", strK, setUnmodifiableSet);
        G(builder, "rdid", ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).X(), setUnmodifiableSet);
        G(builder, "bundle_id", aVar.f0(), setUnmodifiableSet);
        String strR = aVar2.r();
        String strQ = P0.o.q(strR, D1.f17222d, D1.f17220b);
        if (!TextUtils.isEmpty(strQ)) {
            strR = strQ;
        }
        G(builder, "app_event_name", strR, setUnmodifiableSet);
        G(builder, "app_version", String.valueOf(((com.google.android.gms.internal.measurement.O1) aVar.f53885b).i0()), setUnmodifiableSet);
        String strV = ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).V();
        if (c1931j.r(str, s11) && l().F(str) && !TextUtils.isEmpty(strV) && (iIndexOf = strV.indexOf(".")) != -1) {
            strV = strV.substring(0, iIndexOf);
        }
        G(builder, "os_version", strV, setUnmodifiableSet);
        G(builder, "timestamp", String.valueOf(aVar2.q()), setUnmodifiableSet);
        if (((com.google.android.gms.internal.measurement.O1) aVar.f53885b).f0()) {
            G(builder, "lat", "1", setUnmodifiableSet);
        }
        G(builder, "privacy_sandbox_version", String.valueOf(((com.google.android.gms.internal.measurement.O1) aVar.f53885b).t()), setUnmodifiableSet);
        G(builder, "trigger_uri_source", "1", setUnmodifiableSet);
        G(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
        G(builder, "request_uuid", str2, setUnmodifiableSet);
        List<com.google.android.gms.internal.measurement.L1> listS = aVar2.s();
        Bundle bundle = new Bundle();
        for (com.google.android.gms.internal.measurement.L1 l10 : listS) {
            String strJ = l10.J();
            if (l10.M()) {
                bundle.putString(strJ, String.valueOf(l10.t()));
            } else if (l10.N()) {
                bundle.putString(strJ, String.valueOf(l10.A()));
            } else if (l10.Q()) {
                bundle.putString(strJ, l10.K());
            } else if (l10.O()) {
                bundle.putString(strJ, String.valueOf(l10.F()));
            }
        }
        H(builder, c1931j.p(str, I.f17397r0).split("\\|"), bundle, setUnmodifiableSet);
        List<com.google.android.gms.internal.measurement.T1> listUnmodifiableList = Collections.unmodifiableList(((com.google.android.gms.internal.measurement.O1) aVar.f53885b).c0());
        Bundle bundle2 = new Bundle();
        for (com.google.android.gms.internal.measurement.T1 t9 : listUnmodifiableList) {
            String strH = t9.H();
            if (t9.J()) {
                bundle2.putString(strH, String.valueOf(t9.t()));
            } else if (t9.K()) {
                bundle2.putString(strH, String.valueOf(t9.y()));
            } else if (t9.N()) {
                bundle2.putString(strH, t9.I());
            } else if (t9.L()) {
                bundle2.putString(strH, String.valueOf(t9.C()));
            }
        }
        H(builder, c1931j.p(str, I.f17395q0).split("\\|"), bundle2, setUnmodifiableSet);
        G(builder, "dma", ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).e0() ? "1" : "0", setUnmodifiableSet);
        if (!((com.google.android.gms.internal.measurement.O1) aVar.f53885b).P().isEmpty()) {
            G(builder, "dma_cps", ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).P(), setUnmodifiableSet);
        }
        if (c1931j.r(null, I.f17347Z0) && ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).h0()) {
            com.google.android.gms.internal.measurement.E1 e1N2 = ((com.google.android.gms.internal.measurement.O1) aVar.f53885b).n2();
            if (!e1N2.O().isEmpty()) {
                G(builder, "dl_gclid", e1N2.O(), setUnmodifiableSet);
            }
            if (!e1N2.N().isEmpty()) {
                G(builder, "dl_gbraid", e1N2.N(), setUnmodifiableSet);
            }
            if (!e1N2.K().isEmpty()) {
                G(builder, "dl_gs", e1N2.K(), setUnmodifiableSet);
            }
            if (e1N2.t() > 0) {
                G(builder, "dl_ss_ts", String.valueOf(e1N2.t()), setUnmodifiableSet);
            }
            if (!e1N2.R().isEmpty()) {
                G(builder, "mr_gclid", e1N2.R(), setUnmodifiableSet);
            }
            if (!e1N2.Q().isEmpty()) {
                G(builder, "mr_gbraid", e1N2.Q(), setUnmodifiableSet);
            }
            if (!e1N2.P().isEmpty()) {
                G(builder, "mr_gs", e1N2.P(), setUnmodifiableSet);
            }
            if (e1N2.x() > 0) {
                G(builder, "mr_click_ts", String.valueOf(e1N2.x()), setUnmodifiableSet);
            }
        }
        return new O3(1, jCurrentTimeMillis, builder.build().toString());
    }

    public final <T extends Parcelable> T v(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (oe.b.a unused) {
            j().f17991f.b("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final com.google.android.gms.internal.measurement.J1 w(D d10) {
        com.google.android.gms.internal.measurement.J1.a aVarG = com.google.android.gms.internal.measurement.J1.G();
        aVarG.k();
        com.google.android.gms.internal.measurement.J1.w(d10.f17216e, (com.google.android.gms.internal.measurement.J1) aVarG.f53885b);
        F f10 = d10.f17217f;
        f10.getClass();
        Bundle bundle = f10.f17241a;
        for (String str : bundle.keySet()) {
            com.google.android.gms.internal.measurement.L1.a aVarH = com.google.android.gms.internal.measurement.L1.H();
            aVarH.n(str);
            Object obj = bundle.get(str);
            C5538m.h(obj);
            J(aVarH, obj);
            aVarG.m(aVarH);
        }
        String str2 = d10.f17214c;
        if (!TextUtils.isEmpty(str2) && bundle.get("_o") == null) {
            com.google.android.gms.internal.measurement.L1.a aVarH2 = com.google.android.gms.internal.measurement.L1.H();
            aVarH2.n("_o");
            aVarH2.o(str2);
            aVarG.n((com.google.android.gms.internal.measurement.L1) aVarH2.i());
        }
        return (com.google.android.gms.internal.measurement.J1) aVarG.i();
    }

    public final String z(com.google.android.gms.internal.measurement.N1 n10) {
        com.google.android.gms.internal.measurement.G1 g1O2;
        if (n10 == null) {
            return "";
        }
        StringBuilder sbC = G3.f.c("\nbatch {\n");
        if (n10.I()) {
            E(0, n10.F(), "upload_subdomain", sbC);
        }
        if (n10.H()) {
            E(0, n10.E(), "sgtm_join_id", sbC);
        }
        for (com.google.android.gms.internal.measurement.O1 o10 : n10.G()) {
            if (o10 != null) {
                F(1, sbC);
                sbC.append("bundle {\n");
                if (o10.I0()) {
                    E(1, Integer.valueOf(o10.n1()), "protocol_version", sbC);
                }
                F5.f53437b.get();
                R0 r10 = this.f18141a;
                if (r10.f17595g.r(o10.J(), I.f17317K0) && o10.L0()) {
                    E(1, o10.Y(), "session_stitching_token", sbC);
                }
                E(1, o10.W(), "platform", sbC);
                if (o10.D0()) {
                    E(1, Long.valueOf(o10.a2()), "gmp_version", sbC);
                }
                if (o10.Y0()) {
                    E(1, Long.valueOf(o10.m2()), "uploading_gmp_version", sbC);
                }
                if (o10.B0()) {
                    E(1, Long.valueOf(o10.T1()), "dynamite_version", sbC);
                }
                if (o10.u0()) {
                    E(1, Long.valueOf(o10.L1()), "config_version", sbC);
                }
                E(1, o10.T(), "gmp_app_id", sbC);
                E(1, o10.I(), "admob_app_id", sbC);
                E(1, o10.J(), "app_id", sbC);
                E(1, o10.M(), "app_version", sbC);
                if (o10.q0()) {
                    E(1, Integer.valueOf(o10.i0()), "app_version_major", sbC);
                }
                E(1, o10.S(), "firebase_instance_id", sbC);
                if (o10.z0()) {
                    E(1, Long.valueOf(o10.P1()), "dev_cert_hash", sbC);
                }
                E(1, o10.L(), "app_store", sbC);
                if (o10.X0()) {
                    E(1, Long.valueOf(o10.k2()), "upload_timestamp_millis", sbC);
                }
                if (o10.N0()) {
                    E(1, Long.valueOf(o10.g2()), "start_timestamp_millis", sbC);
                }
                if (o10.C0()) {
                    E(1, Long.valueOf(o10.X1()), "end_timestamp_millis", sbC);
                }
                if (o10.H0()) {
                    E(1, Long.valueOf(o10.e2()), "previous_bundle_start_timestamp_millis", sbC);
                }
                if (o10.G0()) {
                    E(1, Long.valueOf(o10.c2()), "previous_bundle_end_timestamp_millis", sbC);
                }
                E(1, o10.K(), "app_instance_id", sbC);
                E(1, o10.X(), "resettable_device_id", sbC);
                E(1, o10.R(), "ds_id", sbC);
                if (o10.F0()) {
                    E(1, Boolean.valueOf(o10.f0()), "limited_ad_tracking", sbC);
                }
                E(1, o10.V(), "os_version", sbC);
                E(1, o10.Q(), "device_model", sbC);
                E(1, o10.Z(), "user_default_language", sbC);
                if (o10.P0()) {
                    E(1, Integer.valueOf(o10.x1()), "time_zone_offset_minutes", sbC);
                }
                if (o10.t0()) {
                    E(1, Integer.valueOf(o10.Q0()), "bundle_sequential_index", sbC);
                }
                if (o10.y0()) {
                    E(1, Integer.valueOf(o10.b1()), "delivery_index", sbC);
                }
                if (o10.K0()) {
                    E(1, Boolean.valueOf(o10.g0()), "service_upload", sbC);
                }
                E(1, o10.U(), "health_monitor", sbC);
                if (o10.J0()) {
                    E(1, Integer.valueOf(o10.s1()), "retry_counter", sbC);
                }
                if (o10.w0()) {
                    E(1, o10.O(), "consent_signals", sbC);
                }
                if (o10.E0()) {
                    E(1, Boolean.valueOf(o10.e0()), "is_dma_region", sbC);
                }
                if (o10.x0()) {
                    E(1, o10.P(), "core_platform_services", sbC);
                }
                if (o10.v0()) {
                    E(1, o10.N(), "consent_diagnostics", sbC);
                }
                if (o10.O0()) {
                    E(1, Long.valueOf(o10.i2()), "target_os_version", sbC);
                }
                C4697t5.a();
                if (r10.f17595g.r(o10.J(), I.f17337U0)) {
                    E(1, Integer.valueOf(o10.t()), "ad_services_version", sbC);
                    if (o10.r0() && (g1O2 = o10.o2()) != null) {
                        F(2, sbC);
                        sbC.append("attribution_eligibility_status {\n");
                        E(2, Boolean.valueOf(g1O2.E()), "eligible", sbC);
                        E(2, Boolean.valueOf(g1O2.H()), "no_access_adservices_attribution_permission", sbC);
                        E(2, Boolean.valueOf(g1O2.I()), "pre_r", sbC);
                        E(2, Boolean.valueOf(g1O2.J()), "r_extensions_too_old", sbC);
                        E(2, Boolean.valueOf(g1O2.C()), "adservices_extension_too_old", sbC);
                        E(2, Boolean.valueOf(g1O2.A()), "ad_storage_not_allowed", sbC);
                        E(2, Boolean.valueOf(g1O2.G()), "measurement_manager_disabled", sbC);
                        F(2, sbC);
                        sbC.append("}\n");
                    }
                }
                if (o10.h0()) {
                    com.google.android.gms.internal.measurement.E1 e1N2 = o10.n2();
                    F(2, sbC);
                    sbC.append("ad_campaign_info {\n");
                    if (e1N2.U()) {
                        E(2, e1N2.O(), "deep_link_gclid", sbC);
                    }
                    if (e1N2.T()) {
                        E(2, e1N2.N(), "deep_link_gbraid", sbC);
                    }
                    if (e1N2.S()) {
                        E(2, e1N2.K(), "deep_link_gad_source", sbC);
                    }
                    if (e1N2.V()) {
                        E(2, Long.valueOf(e1N2.t()), "deep_link_session_millis", sbC);
                    }
                    if (e1N2.Z()) {
                        E(2, e1N2.R(), "market_referrer_gclid", sbC);
                    }
                    if (e1N2.Y()) {
                        E(2, e1N2.Q(), "market_referrer_gbraid", sbC);
                    }
                    if (e1N2.X()) {
                        E(2, e1N2.P(), "market_referrer_gad_source", sbC);
                    }
                    if (e1N2.W()) {
                        E(2, Long.valueOf(e1N2.x()), "market_referrer_click_millis", sbC);
                    }
                    F(2, sbC);
                    sbC.append("}\n");
                }
                if (o10.s0()) {
                    E(1, Long.valueOf(o10.H1()), "batching_timestamp_millis", sbC);
                }
                if (o10.M0()) {
                    com.google.android.gms.internal.measurement.S1 s1R2 = o10.r2();
                    F(2, sbC);
                    sbC.append("sgtm_diagnostics {\n");
                    E(2, s1R2.z().name(), "upload_type", sbC);
                    E(2, s1R2.x().name(), "client_upload_eligibility", sbC);
                    E(2, s1R2.y().name(), "service_upload_eligibility", sbC);
                    F(2, sbC);
                    sbC.append("}\n");
                }
                com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.T1> c3C0 = o10.c0();
                if (c3C0 != null) {
                    for (com.google.android.gms.internal.measurement.T1 t9 : c3C0) {
                        if (t9 != null) {
                            F(2, sbC);
                            sbC.append("user_property {\n");
                            E(2, t9.M() ? Long.valueOf(t9.E()) : null, "set_timestamp_millis", sbC);
                            E(2, r10.f17603y.g(t9.H()), "name", sbC);
                            E(2, t9.I(), "string_value", sbC);
                            E(2, t9.L() ? Long.valueOf(t9.C()) : null, "int_value", sbC);
                            E(2, t9.J() ? Double.valueOf(t9.t()) : null, "double_value", sbC);
                            F(2, sbC);
                            sbC.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.H1> c3A0 = o10.a0();
                if (c3A0 != null) {
                    for (com.google.android.gms.internal.measurement.H1 h3 : c3A0) {
                        if (h3 != null) {
                            F(2, sbC);
                            sbC.append("audience_membership {\n");
                            if (h3.D()) {
                                E(2, Integer.valueOf(h3.t()), "audience_id", sbC);
                            }
                            if (h3.E()) {
                                E(2, Boolean.valueOf(h3.C()), "new_audience", sbC);
                            }
                            O(sbC, "current_data", h3.A());
                            if (h3.F()) {
                                O(sbC, "previous_data", h3.B());
                            }
                            F(2, sbC);
                            sbC.append("}\n");
                        }
                    }
                }
                com.google.android.gms.internal.measurement.C3<com.google.android.gms.internal.measurement.J1> c3B0 = o10.b0();
                if (c3B0 != null) {
                    for (com.google.android.gms.internal.measurement.J1 j10 : c3B0) {
                        if (j10 != null) {
                            F(2, sbC);
                            sbC.append("event {\n");
                            E(2, r10.f17603y.c(j10.I()), "name", sbC);
                            if (j10.M()) {
                                E(2, Long.valueOf(j10.F()), "timestamp_millis", sbC);
                            }
                            if (j10.L()) {
                                E(2, Long.valueOf(j10.E()), "previous_timestamp_millis", sbC);
                            }
                            if (j10.K()) {
                                E(2, Integer.valueOf(j10.t()), "count", sbC);
                            }
                            if (j10.C() != 0) {
                                M(sbC, 2, j10.J());
                            }
                            F(2, sbC);
                            sbC.append("}\n");
                        }
                    }
                }
                F(1, sbC);
                sbC.append("}\n");
            }
        }
        sbC.append("} // End-of-batch\n");
        return sbC.toString();
    }
}
