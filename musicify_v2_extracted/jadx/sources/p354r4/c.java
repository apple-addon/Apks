package p354r4;

import C3.K;
import Z3.C2802j;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f74815a = new K(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74816b;

    public final long a(C2802j c2802j) throws IOException {
        K k10 = this.f74815a;
        int i10 = 0;
        c2802j.peekFully(k10.f1638a, 0, 1, false);
        int i11 = k10.f1638a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        c2802j.peekFully(k10.f1638a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (k10.f1638a[i10] & 255) + (i14 << 8);
        }
        this.f74816b = i13 + 1 + this.f74816b;
        return i14;
    }
}
