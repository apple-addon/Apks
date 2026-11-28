package Z3;

import C3.d0;
import java.util.Arrays;

/* JADX INFO: renamed from: Z3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2799g implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f28075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f28076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f28077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f28078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28079f;

    public C2799g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f28075b = iArr;
        this.f28076c = jArr;
        this.f28077d = jArr2;
        this.f28078e = jArr3;
        int length = iArr.length;
        this.f28074a = length;
        if (length > 0) {
            this.f28079f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f28079f = 0L;
        }
    }

    @Override // Z3.F
    public final long getDurationUs() {
        return this.f28079f;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        long[] jArr = this.f28078e;
        int iF = d0.f(jArr, j10, true);
        long j11 = jArr[iF];
        long[] jArr2 = this.f28076c;
        G g10 = new G(j11, jArr2[iF]);
        if (j11 >= j10 || iF == this.f28074a - 1) {
            return new F.a(g10, g10);
        }
        int i10 = iF + 1;
        return new F.a(g10, new G(jArr[i10], jArr2[i10]));
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f28074a + ", sizes=" + Arrays.toString(this.f28075b) + ", offsets=" + Arrays.toString(this.f28076c) + ", timeUs=" + Arrays.toString(this.f28078e) + ", durationsUs=" + Arrays.toString(this.f28077d) + ")";
    }
}
