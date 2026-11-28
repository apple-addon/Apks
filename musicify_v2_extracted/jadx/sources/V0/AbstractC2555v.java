package V0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: renamed from: V0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2555v {

    /* JADX INFO: renamed from: V0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static S a(List list, float f10, float f11, int i10) {
            return new S(list, null, (((long) Float.floatToRawIntBits((i10 & 2) != 0 ? 0.0f : f10)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits((i10 & 4) != 0 ? Float.POSITIVE_INFINITY : f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 0);
        }

        public static S b(Pair[] pairArr) {
            return c((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 0);
        }

        public static S c(Pair[] pairArr, long j10, long j11, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(new C2558y(((C2558y) pair.getSecond()).f23313a));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair pair2 : pairArr) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new S(arrayList, arrayList2, j10, j11, i10);
        }

        public static /* synthetic */ S d(Pair[] pairArr, long j10, long j11, int i10) {
            if ((i10 & 2) != 0) {
                j10 = 0;
            }
            long j12 = j10;
            if ((i10 & 4) != 0) {
                j11 = 9187343241974906880L;
            }
            return c(pairArr, j12, j11, 0);
        }

        public static Z e(float f10, int i10, long j10, List list) {
            if ((i10 & 2) != 0) {
                j10 = 9205357640488583168L;
            }
            long j11 = j10;
            if ((i10 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            return new Z(f10, j11, null, list);
        }

        public static Z f(Pair[] pairArr, long j10, float f10, int i10) {
            if ((i10 & 2) != 0) {
                j10 = 9205357640488583168L;
            }
            long j11 = j10;
            if ((i10 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(new C2558y(((C2558y) pair.getSecond()).f23313a));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair pair2 : pairArr) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new Z(f11, j11, arrayList2, arrayList);
        }

        public static S g(List list, float f10, float f11, int i10) {
            return new S(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i10 & 2) != 0 ? 0.0f : f10)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i10 & 4) != 0 ? Float.POSITIVE_INFINITY : f11)) & 4294967295L), 0);
        }

        public static S h(Pair[] pairArr, float f10, float f11, int i10) {
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i10 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            return c((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (i10 & 8) != 0 ? 0 : 2);
        }
    }

    public abstract void a(float f10, long j10, W w);
}
