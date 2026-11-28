package Yf;

import F3.m;
import com.google.android.exoplayer2.util.Log;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractList<Integer> implements RandomAccess, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f26978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26980c;

        public a(int i10, int i11, int[] iArr) {
            this.f26978a = iArr;
            this.f26979b = i10;
            this.f26980c = i11;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            return (obj instanceof Integer) && b.l1(((Integer) obj).intValue(), this.f26978a, this.f26979b, this.f26980c) != -1;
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
                if (this.f26978a[this.f26979b + i10] != aVar.f26978a[aVar.f26979b + i10]) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i10) {
            m.s(i10, size());
            return Integer.valueOf(this.f26978a[this.f26979b + i10]);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
            int i10 = 1;
            for (int i11 = this.f26979b; i11 < this.f26980c; i11++) {
                i10 = (i10 * 31) + this.f26978a[i11];
            }
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            int iIntValue = ((Integer) obj).intValue();
            int[] iArr = this.f26978a;
            int i10 = this.f26979b;
            int iL1 = b.l1(iIntValue, iArr, i10, this.f26980c);
            if (iL1 >= 0) {
                return iL1 - i10;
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
                int i11 = this.f26980c;
                do {
                    i11--;
                    i10 = this.f26979b;
                    if (i11 < i10) {
                        i11 = -1;
                        break;
                    }
                } while (this.f26978a[i11] != iIntValue);
                if (i11 >= 0) {
                    return i11 - i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public final Object set(int i10, Object obj) {
            Integer num = (Integer) obj;
            m.s(i10, size());
            int i11 = this.f26979b + i10;
            int[] iArr = this.f26978a;
            int i12 = iArr[i11];
            num.getClass();
            iArr[i11] = num.intValue();
            return Integer.valueOf(i12);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f26980c - this.f26979b;
        }

        @Override // java.util.AbstractList, java.util.List
        public final List<Integer> subList(int i10, int i11) {
            m.w(i10, i11, size());
            if (i10 == i11) {
                return Collections.EMPTY_LIST;
            }
            int i12 = this.f26979b;
            return new a(i10 + i12, i12 + i11, this.f26978a);
        }

        @Override // java.util.AbstractCollection
        public final String toString() {
            StringBuilder sb2 = new StringBuilder(size() * 5);
            sb2.append('[');
            int[] iArr = this.f26978a;
            int i10 = this.f26979b;
            sb2.append(iArr[i10]);
            while (true) {
                i10++;
                if (i10 >= this.f26980c) {
                    sb2.append(']');
                    return sb2.toString();
                }
                sb2.append(", ");
                sb2.append(iArr[i10]);
            }
        }
    }

    public static List<Integer> h1(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new a(0, iArr.length, iArr);
    }

    public static int i1(long j10) {
        int i10 = (int) j10;
        m.o(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    public static int j1(int i10, int i11) {
        m.l("min (%s) must be less than or equal to max (%s)", i11, 1073741823, i11 <= 1073741823);
        return Math.min(Math.max(i10, i11), 1073741823);
    }

    public static int k1(byte b10, byte b11, byte b12, byte b13) {
        return (b10 << 24) | ((b11 & 255) << 16) | ((b12 & 255) << 8) | (b13 & 255);
    }

    public static int l1(int i10, int[] iArr, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static int m1(long j10) {
        if (j10 > 2147483647L) {
            return Log.LOG_LEVEL_OFF;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    public static int[] n1(Collection<? extends Number> collection) {
        if (collection instanceof a) {
            a aVar = (a) collection;
            return Arrays.copyOfRange(aVar.f26978a, aVar.f26979b, aVar.f26980c);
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
    public static Integer o1(String str) {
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
                    b10 = c.a.f26981a[cCharAt];
                } else {
                    byte[] bArr = c.a.f26981a;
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
                            b11 = c.a.f26981a[cCharAt2];
                        } else {
                            byte[] bArr2 = c.a.f26981a;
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
