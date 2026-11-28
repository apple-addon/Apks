package p521Z3;

import java.util.Arrays;
import p047C3.C0519d0;

/* JADX INFO: renamed from: Z3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8193g implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final int f28471a;

    /* JADX INFO: renamed from: b */
    public final int[] f28472b;

    /* JADX INFO: renamed from: c */
    public final long[] f28473c;

    /* JADX INFO: renamed from: d */
    public final long[] f28474d;

    /* JADX INFO: renamed from: e */
    public final long[] f28475e;

    /* JADX INFO: renamed from: f */
    public final long f28476f;

    public C8193g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f28472b = iArr;
        this.f28473c = jArr;
        this.f28474d = jArr2;
        this.f28475e = jArr3;
        int length = iArr.length;
        this.f28471a = length;
        if (length > 0) {
            this.f28476f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f28476f = 0L;
        }
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f28476f;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        long[] jArr = this.f28475e;
        int iM992f = C0519d0.m992f(jArr, j10, true);
        long j11 = jArr[iM992f];
        long[] jArr2 = this.f28473c;
        C8177G c8177g = new C8177G(j11, jArr2[iM992f]);
        if (j11 >= j10 || iM992f == this.f28471a - 1) {
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int i10 = iM992f + 1;
        return new InterfaceC8176F.a(c8177g, new C8177G(jArr[i10], jArr2[i10]));
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f28471a + ", sizes=" + Arrays.toString(this.f28472b) + ", offsets=" + Arrays.toString(this.f28473c) + ", timeUs=" + Arrays.toString(this.f28475e) + ", durationsUs=" + Arrays.toString(this.f28474d) + ")";
    }
}
