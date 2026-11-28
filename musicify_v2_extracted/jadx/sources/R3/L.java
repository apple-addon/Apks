package R3;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface L {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Random f16640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f16641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f16642c;

        public a() {
            this(new Random());
        }

        @Override // R3.L
        public final a cloneAndClear() {
            return new a(new Random(this.f16640a.nextLong()));
        }

        @Override // R3.L
        public final a cloneAndInsert(int i10, int i11) {
            Random random;
            int[] iArr;
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            int i12 = 0;
            while (true) {
                random = this.f16640a;
                iArr = this.f16641b;
                if (i12 >= i11) {
                    break;
                }
                iArr2[i12] = random.nextInt(iArr.length + 1);
                int i13 = i12 + 1;
                int iNextInt = random.nextInt(i13);
                iArr3[i12] = iArr3[iNextInt];
                iArr3[iNextInt] = i12 + i10;
                i12 = i13;
            }
            Arrays.sort(iArr2);
            int[] iArr4 = new int[iArr.length + i11];
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < iArr.length + i11; i16++) {
                if (i14 >= i11 || i15 != iArr2[i14]) {
                    int i17 = i15 + 1;
                    int i18 = iArr[i15];
                    iArr4[i16] = i18;
                    if (i18 >= i10) {
                        iArr4[i16] = i18 + i11;
                    }
                    i15 = i17;
                } else {
                    iArr4[i16] = iArr3[i14];
                    i14++;
                }
            }
            return new a(iArr4, new Random(random.nextLong()));
        }

        @Override // R3.L
        public final a cloneAndRemove(int i10, int i11) {
            int i12 = i11 - i10;
            int[] iArr = this.f16641b;
            int[] iArr2 = new int[iArr.length - i12];
            int i13 = 0;
            for (int i14 = 0; i14 < iArr.length; i14++) {
                int i15 = iArr[i14];
                if (i15 < i10 || i15 >= i11) {
                    int i16 = i14 - i13;
                    if (i15 >= i10) {
                        i15 -= i12;
                    }
                    iArr2[i16] = i15;
                } else {
                    i13++;
                }
            }
            return new a(iArr2, new Random(this.f16640a.nextLong()));
        }

        @Override // R3.L
        public final int getFirstIndex() {
            int[] iArr = this.f16641b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // R3.L
        public final int getLastIndex() {
            int[] iArr = this.f16641b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // R3.L
        public final int getLength() {
            return this.f16641b.length;
        }

        @Override // R3.L
        public final int getNextIndex(int i10) {
            int i11 = this.f16642c[i10] + 1;
            int[] iArr = this.f16641b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // R3.L
        public final int getPreviousIndex(int i10) {
            int i11 = this.f16642c[i10] - 1;
            if (i11 >= 0) {
                return this.f16641b[i11];
            }
            return -1;
        }

        public a(int[] iArr, Random random) {
            this.f16641b = iArr;
            this.f16640a = random;
            this.f16642c = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f16642c[iArr[i10]] = i10;
            }
        }

        public a(Random random) {
            this(new int[0], random);
        }
    }

    default L b(int i10) {
        return cloneAndClear().cloneAndInsert(0, i10);
    }

    a cloneAndClear();

    a cloneAndInsert(int i10, int i11);

    a cloneAndRemove(int i10, int i11);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int i10);

    int getPreviousIndex(int i10);

    default L a() {
        return this;
    }
}
