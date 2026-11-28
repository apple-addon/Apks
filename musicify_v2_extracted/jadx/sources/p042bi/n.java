package p042bi;

import Ck.h0;
import D1.c;
import Fj.d;
import Fj.i;
import Gj.r;
import J3.C1358q;
import K.C1552p;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class n extends C5335f0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Iterable<T>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object[] f36252a;

        public a(Object[] objArr) {
            this.f36252a = objArr;
        }

        @Override // java.lang.Iterable
        public final Iterator<T> iterator() {
            return c.s(this.f36252a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object[] f36253a;

        public b(Object[] objArr) {
            this.f36253a = objArr;
        }

        @Override // Fj.i
        public final Iterator<T> iterator() {
            return c.s(this.f36253a);
        }
    }

    public static <T> Iterable<T> K(T[] tArr) {
        l.g(tArr, "<this>");
        return tArr.length == 0 ? x.f36258a : new a(tArr);
    }

    public static <T> i<T> L(T[] tArr) {
        return tArr.length == 0 ? d.f4468a : new b(tArr);
    }

    public static boolean M(int i10, int[] iArr) {
        l.g(iArr, "<this>");
        return X(i10, iArr) >= 0;
    }

    public static <T> boolean N(T[] tArr, T t9) {
        l.g(tArr, "<this>");
        return Y(tArr, t9) >= 0;
    }

    public static List O(int i10, Object[] objArr) {
        l.g(objArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C1358q.d(i10, "Requested element count ", " is less than zero.").toString());
        }
        int length = objArr.length - i10;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(C1358q.d(length, "Requested element count ", " is less than zero.").toString());
        }
        if (length == 0) {
            return x.f36258a;
        }
        int length2 = objArr.length;
        if (length >= length2) {
            return m0(objArr);
        }
        if (length == 1) {
            return Bd.c.l(objArr[length2 - 1]);
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = length2 - length; i11 < length2; i11++) {
            arrayList.add(objArr[i11]);
        }
        return arrayList;
    }

    public static <T> List<T> P(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t9 : tArr) {
            if (t9 != null) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    public static <T> T Q(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Float R(float[] fArr) {
        l.g(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[0]);
    }

    public static <T> T S(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static f T(int[] iArr) {
        return new f(0, iArr.length - 1, 1);
    }

    public static int U(long[] jArr) {
        l.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static Integer V(int i10, int[] iArr) {
        l.g(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static Object W(int i10, Object[] objArr) {
        l.g(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static int X(int i10, int[] iArr) {
        l.g(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static <T> int Y(T[] tArr, T t9) {
        l.g(tArr, "<this>");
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

    public static final void Z(Object[] objArr, StringBuilder sb2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, p308oi.l lVar) {
        l.g(objArr, "<this>");
        sb2.append(charSequence2);
        int i10 = 0;
        for (Object obj : objArr) {
            i10++;
            if (i10 > 1) {
                sb2.append(charSequence);
            }
            r.b(sb2, obj, lVar);
        }
        sb2.append(charSequence3);
    }

    public static String a0(byte[] bArr, String str, C1552p c1552p, int i10) {
        String str2 = (i10 & 2) != 0 ? "" : "[";
        String str3 = (i10 & 4) == 0 ? "]" : "";
        if ((i10 & 32) != 0) {
            c1552p = null;
        }
        l.g(bArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) str2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                sb2.append((CharSequence) str);
            }
            if (c1552p != null) {
                sb2.append((CharSequence) c1552p.invoke(Byte.valueOf(b10)));
            } else {
                sb2.append((CharSequence) String.valueOf((int) b10));
            }
        }
        sb2.append((CharSequence) str3);
        return sb2.toString();
    }

    public static String b0(Object[] objArr, String str, String str2, String str3, p308oi.l lVar, int i10) {
        if ((i10 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i10 & 2) != 0 ? "" : str2;
        String str6 = (i10 & 4) != 0 ? "" : str3;
        if ((i10 & 32) != 0) {
            lVar = null;
        }
        l.g(objArr, "<this>");
        StringBuilder sb2 = new StringBuilder();
        Z(objArr, sb2, str4, str5, str6, "...", lVar);
        return sb2.toString();
    }

    public static <T> T c0(T[] tArr) {
        l.g(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[tArr.length - 1];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Float d0(float[] fArr) {
        l.g(fArr, "<this>");
        if (fArr.length == 0) {
            return null;
        }
        return Float.valueOf(fArr[fArr.length - 1]);
    }

    public static char e0(char[] cArr) {
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T f0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> List<T> g0(T[] tArr, f indices) {
        l.g(indices, "indices");
        if (indices.isEmpty()) {
            return x.f36258a;
        }
        return C5335f0.d(C5335f0.n(tArr, indices.f76976a, indices.f76977b + 1));
    }

    public static final void h0(Object[] objArr, AbstractSet abstractSet) {
        l.g(objArr, "<this>");
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List<Byte> i0(byte[] bArr) {
        l.g(bArr, "<this>");
        int length = bArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return Bd.c.l(Byte.valueOf(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static List<Float> j0(float[] fArr) {
        l.g(fArr, "<this>");
        int length = fArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return Bd.c.l(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    public static List<Integer> k0(int[] iArr) {
        l.g(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? o0(iArr) : Bd.c.l(Integer.valueOf(iArr[0]));
        }
        return x.f36258a;
    }

    public static List<Long> l0(long[] jArr) {
        l.g(jArr, "<this>");
        int length = jArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return Bd.c.l(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static <T> List<T> m0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? p0(tArr) : Bd.c.l(tArr[0]);
        }
        return x.f36258a;
    }

    public static List<Boolean> n0(boolean[] zArr) {
        l.g(zArr, "<this>");
        int length = zArr.length;
        if (length == 0) {
            return x.f36258a;
        }
        if (length == 1) {
            return Bd.c.l(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z10 : zArr) {
            arrayList.add(Boolean.valueOf(z10));
        }
        return arrayList;
    }

    public static ArrayList o0(int[] iArr) {
        l.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static ArrayList p0(Object[] objArr) {
        l.g(objArr, "<this>");
        return new ArrayList(new C3147k(objArr, false));
    }

    public static <T> Set<T> q0(T[] tArr) {
        l.g(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            return z.f36260a;
        }
        if (length == 1) {
            return G.b.m(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(G.n(tArr.length));
        h0(tArr, linkedHashSet);
        return linkedHashSet;
    }

    public static B r0(Object[] objArr) {
        l.g(objArr, "<this>");
        return new B(new h0(objArr, 3), 0);
    }

    public static ArrayList s0(Object[] objArr, Object[] other) {
        l.g(objArr, "<this>");
        l.g(other, "other");
        int iMin = Math.min(objArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(new Pair(objArr[i10], other[i10]));
        }
        return arrayList;
    }
}
