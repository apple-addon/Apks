package bi;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p064Ck.C0693h0;
import p067D1.C0748c;
import p128Fj.C1455d;
import p128Fj.InterfaceC1460i;
import p129G.C1477b;
import p149Gj.C1727r;
import p195J3.C2519q;
import p212K.C3037p;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;
import p902ui.C23535f;

/* JADX INFO: renamed from: bi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10075n extends C20236f0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bi.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Iterable<T>, InterfaceC21665a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object[] f36813a;

        public a(Object[] objArr) {
            this.f36813a = objArr;
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return C0748c.m1378s(this.f36813a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bi.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1460i<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object[] f36814a;

        public b(Object[] objArr) {
            this.f36814a = objArr;
        }

        @Override // p128Fj.InterfaceC1460i
        public final Iterator<T> iterator() {
            return C0748c.m1378s(this.f36814a);
        }
    }

    /* JADX INFO: renamed from: K */
    public static <T> Iterable<T> m14351K(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        return tArr.length == 0 ? C10085x.f36819a : new a(tArr);
    }

    /* JADX INFO: renamed from: L */
    public static <T> InterfaceC1460i<T> m14352L(T[] tArr) {
        return tArr.length == 0 ? C1455d.f4488a : new b(tArr);
    }

    /* JADX INFO: renamed from: M */
    public static boolean m14353M(int i10, int[] iArr) {
        C19981l.m26525g(iArr, "<this>");
        return m14364X(i10, iArr) >= 0;
    }

    /* JADX INFO: renamed from: N */
    public static <T> boolean m14354N(T[] tArr, T t9) {
        C19981l.m26525g(tArr, "<this>");
        return m14365Y(tArr, t9) >= 0;
    }

    /* JADX INFO: renamed from: O */
    public static List m14355O(int i10, Object[] objArr) {
        C19981l.m26525g(objArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(i10, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i10;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(C2519q.m4021d(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return C10085x.f36819a;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return m14379m0(objArr);
        }
        if (length == 1) {
            return C0354c.m568l(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = length2 - length; i11 < length2; i11++) {
            arrayList.add(objArr[i11]);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public static <T> List<T> m14356P(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t9 : tArr) {
            if (t9 != null) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public static <T> T m14357Q(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: R */
    public static Float m14358R(float[] fArr) {
        C19981l.m26525g(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    /* JADX INFO: renamed from: S */
    public static <T> T m14359S(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    /* JADX INFO: renamed from: T */
    public static C23535f m14360T(int[] iArr) {
        return new C23535f(0, iArr.length - 1, 1);
    }

    /* JADX INFO: renamed from: U */
    public static int m14361U(long[] jArr) {
        C19981l.m26525g(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: V */
    public static Integer m14362V(int i10, int[] iArr) {
        C19981l.m26525g(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    /* JADX INFO: renamed from: W */
    public static Object m14363W(int i10, Object[] objArr) {
        C19981l.m26525g(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    /* JADX INFO: renamed from: X */
    public static int m14364X(int i10, int[] iArr) {
        C19981l.m26525g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: Y */
    public static <T> int m14365Y(T[] tArr, T t9) {
        C19981l.m26525g(tArr, "<this>");
        int i10 = 0;
        if (t9 == null) {
            int length = tArr.length;
            while (i10 < length) {
                if (tArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i10 < length2) {
            if (t9.equals(tArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Z */
    public static final void m14366Z(Object[] objArr, StringBuilder sb2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(objArr, "<this>");
        sb2.append(charSequence2);
        int i10 = 0;
        for (Object obj : objArr) {
            i10++;
            if (i10 > 1) {
                sb2.append(charSequence);
            }
            C1727r.m2952b(sb2, obj, interfaceC21233l);
        }
        sb2.append(charSequence3);
    }

    /* JADX INFO: renamed from: a0 */
    public static String m14367a0(byte[] bArr, String str, C3037p c3037p, int i10) {
        String str2 = (i10 & 2) != 0 ? "" : "[";
        String str3 = (i10 & 4) == 0 ? "]" : "";
        if ((i10 & 32) != 0) {
            c3037p = null;
        }
        C19981l.m26525g(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) str);
            }
            if (c3037p != null) {
                sb2.append((CharSequence) c3037p.invoke(Byte.valueOf(b10)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b10));
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b0 */
    public static String m14368b0(Object[] objArr, String str, String str2, String str3, InterfaceC21233l interfaceC21233l, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i10 & 2) != 0 ? "" : str2;
        String str6 = (i10 & 4) != 0 ? "" : str3;
        if ((i10 & 32) != 0) {
            interfaceC21233l = null;
        }
        C19981l.m26525g(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        m14366Z(objArr, sb2, str4, str5, str6, "...", interfaceC21233l);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c0 */
    public static <T> T m14369c0(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[tArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: renamed from: d0 */
    public static Float m14370d0(float[] fArr) {
        C19981l.m26525g(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    /* JADX INFO: renamed from: e0 */
    public static char m14371e0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: f0 */
    public static <T> T m14372f0(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: g0 */
    public static <T> List<T> m14373g0(T[] tArr, C23535f indices) {
        C19981l.m26525g(indices, "indices");
        if (indices.isEmpty()) {
            return C10085x.f36819a;
        }
        return C20236f0.m26722d(C20236f0.m26732n(tArr, indices.f78732a, indices.f78733b + 1));
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m14374h0(Object[] objArr, AbstractSet abstractSet) {
        C19981l.m26525g(objArr, "<this>");
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static List<Byte> m14375i0(byte[] bArr) {
        C19981l.m26525g(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return C0354c.m568l(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j0 */
    public static List<Float> m14376j0(float[] fArr) {
        C19981l.m26525g(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return C0354c.m568l(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    public static List<Integer> m14377k0(int[] iArr) {
        C19981l.m26525g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? m14381o0(iArr) : C0354c.m568l(Integer.valueOf(iArr[0]));
        }
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: l0 */
    public static List<Long> m14378l0(long[] jArr) {
        C19981l.m26525g(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return C0354c.m568l(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    public static <T> List<T> m14379m0(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? m14382p0(tArr) : C0354c.m568l(tArr[0]);
        }
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: n0 */
    public static List<Boolean> m14380n0(boolean[] zArr) {
        C19981l.m26525g(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return C10085x.f36819a;
        }
        if (length == 1) {
            return C0354c.m568l(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z10 : zArr) {
            arrayList.add(Boolean.valueOf(z10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o0 */
    public static ArrayList m14381o0(int[] iArr) {
        C19981l.m26525g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p0 */
    public static ArrayList m14382p0(Object[] objArr) {
        C19981l.m26525g(objArr, "<this>");
        return new ArrayList(new C10072k(objArr, false));
    }

    /* JADX INFO: renamed from: q0 */
    public static <T> Set<T> m14383q0(T[] tArr) {
        C19981l.m26525g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            return C10087z.f36821a;
        }
        if (length == 1) {
            return C1477b.m2539m(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C10055G.m14317n(tArr.length));
        m14374h0(tArr, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: r0 */
    public static C10050B m14384r0(Object[] objArr) {
        C19981l.m26525g(objArr, "<this>");
        return new C10050B(new C0693h0(objArr, 3), 0);
    }

    /* JADX INFO: renamed from: s0 */
    public static ArrayList m14385s0(Object[] objArr, Object[] other) {
        C19981l.m26525g(objArr, "<this>");
        C19981l.m26525g(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(new Pair(objArr[i10], other[i10]));
        }
        return arrayList;
    }
}
