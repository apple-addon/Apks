package C3;

import J3.C1334e;
import java.util.Arrays;

/* JADX INFO: renamed from: C3.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1006y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f1834b;

    public C1006y(int i10) {
        this.f1834b = new long[i10];
    }

    public final void a(long j10) {
        int i10 = this.f1833a;
        long[] jArr = this.f1834b;
        if (i10 == jArr.length) {
            this.f1834b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f1834b;
        int i11 = this.f1833a;
        this.f1833a = i11 + 1;
        jArr2[i11] = j10;
    }

    public final void b(long[] jArr) {
        int length = this.f1833a + jArr.length;
        long[] jArr2 = this.f1834b;
        if (length > jArr2.length) {
            this.f1834b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f1834b, this.f1833a, jArr.length);
        this.f1833a = length;
    }

    public final long c(int i10) {
        if (i10 >= 0 && i10 < this.f1833a) {
            return this.f1834b[i10];
        }
        StringBuilder sbC = C1334e.c(i10, "Invalid index ", ", size is ");
        sbC.append(this.f1833a);
        throw new IndexOutOfBoundsException(sbC.toString());
    }
}
