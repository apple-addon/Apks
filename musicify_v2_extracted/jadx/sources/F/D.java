package F;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC1108p {
    public D(int i10) {
        this.f3661a = i10 == 0 ? C1111t.f3673a : new long[i10];
    }

    public final void a(long j10) {
        int i10 = this.f3662b + 1;
        long[] jArr = this.f3661a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
            this.f3661a = jArrCopyOf;
        }
        long[] jArr2 = this.f3661a;
        int i11 = this.f3662b;
        jArr2[i11] = j10;
        this.f3662b = i11 + 1;
    }
}
