package p512Yf;

import com.google.android.exoplayer2.util.Log;
import de.AbstractC18125f;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p112F3.C1255m;

/* JADX INFO: renamed from: Yf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7992b extends AbstractC18125f {

    /* JADX INFO: renamed from: Yf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final int[] f27345a;

        /* JADX INFO: renamed from: b */
        public final int f27346b;

        /* JADX INFO: renamed from: c */
        public final int f27347c;

        public a(int i10, int i11, int[] iArr) {
            this.f27345a = iArr;
            this.f27346b = i10;
            this.f27347c = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return (obj instanceof Integer) && C7992b.m10452l1(((Integer) obj).intValue(), this.f27345a, this.f27346b, this.f27347c) != -1;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return super.equals(obj);
            }
            a aVar = (a) obj;
            int size = size();
            if (aVar.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f27345a[this.f27346b + i10] != aVar.f27345a[aVar.f27346b + i10]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            C1255m.m2205s(i10, size());
            return Integer.valueOf(this.f27345a[this.f27346b + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            int i10 = 1;
            for (int i11 = this.f27346b; i11 < this.f27347c; i11++) {
                i10 = (i10 * 31) + this.f27345a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            int iIntValue = ((Integer) obj).intValue();
            int[] iArr = this.f27345a;
            int i10 = this.f27346b;
            int iM10452l1 = C7992b.m10452l1(iIntValue, iArr, i10, this.f27347c);
            if (iM10452l1 >= 0) {
                return iM10452l1 - i10;
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            int i10;
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                int i11 = this.f27347c;
                do {
                    i11--;
                    i10 = this.f27346b;
                    if (i11 < i10) {
                        i11 = -1;
                        break;
                    }
                } while (this.f27345a[i11] != iIntValue);
                if (i11 >= 0) {
                    return i11 - i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            Integer num = (Integer) obj;
            C1255m.m2205s(i10, size());
            int i11 = this.f27346b + i10;
            int[] iArr = this.f27345a;
            int i12 = iArr[i11];
            num.getClass();
            iArr[i11] = num.intValue();
            return Integer.valueOf(i12);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f27347c - this.f27346b;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<Integer> subList(int i10, int i11) {
            C1255m.m2209w(i10, i11, size());
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            int i12 = this.f27346b;
            return new a(i10 + i12, i12 + i11, this.f27345a);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            int[] iArr = this.f27345a;
            int i10 = this.f27346b;
            sb2.append(iArr[i10]);
            while (true) {
                i10++;
                if (i10 >= this.f27347c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(iArr[i10]);
            }
        }
    }

    /* JADX INFO: renamed from: h1 */
    public static List<Integer> m10448h1(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new a(0, iArr.length, iArr);
    }

    /* JADX INFO: renamed from: i1 */
    public static int m10449i1(long j10) {
        int i10 = (int) j10;
        C1255m.m2201o(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    /* JADX INFO: renamed from: j1 */
    public static int m10450j1(int i10, int i11) {
        C1255m.m2198l("min (%s) must be less than or equal to max (%s)", i11, 1073741823, i11 <= 1073741823);
        return Math.min(Math.max(i10, i11), 1073741823);
    }

    /* JADX INFO: renamed from: k1 */
    public static int m10451k1(byte b10, byte b11, byte b12, byte b13) {
        return (b10 << 24) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    /* JADX INFO: renamed from: l1 */
    public static int m10452l1(int i10, int[] iArr, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: m1 */
    public static int m10453m1(long j10) {
        if (j10 > 2147483647L) {
            return Log.LOG_LEVEL_OFF;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: n1 */
    public static int[] m10454n1(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            a aVar = (a) collection;
            return Arrays.copyOfRange(aVar.f27345a, aVar.f27346b, aVar.f27347c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    /* JADX INFO: renamed from: o1 */
    public static Integer m10455o1(String str) {
        byte b10;
        Long lValueOf;
        byte b11;
        str.getClass();
        if (!str.isEmpty()) {
            int i10 = str.charAt(0) == '-' ? 1 : 0;
            if (i10 != str.length()) {
                int i11 = i10 + 1;
                char cCharAt = str.charAt(i10);
                if (cCharAt < 128) {
                    b10 = C7993c.a.f27348a[cCharAt];
                } else {
                    byte[] bArr = C7993c.a.f27348a;
                    b10 = -1;
                }
                if (b10 >= 0 && b10 < 10) {
                    long j10 = -b10;
                    long j11 = 10;
                    long j12 = Long.MIN_VALUE / j11;
                    while (true) {
                        if (i11 >= str.length()) {
                            if (i10 == 0) {
                                if (j10 != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j10);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j10);
                            break;
                        }
                        int i12 = i11 + 1;
                        char cCharAt2 = str.charAt(i11);
                        if (cCharAt2 < 128) {
                            b11 = C7993c.a.f27348a[cCharAt2];
                        } else {
                            byte[] bArr2 = C7993c.a.f27348a;
                            b11 = -1;
                        }
                        if (b11 >= 0 && b11 < 10 && j10 >= j12) {
                            long j13 = j10 * j11;
                            int i13 = i10;
                            long j14 = b11;
                            if (j13 >= j14 - Long.MIN_VALUE) {
                                j10 = j13 - j14;
                                i11 = i12;
                                i10 = i13;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }
}
