package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends F.AbstractC1108p {
    public D(int r1) {
            r0 = this;
            r0.<init>()
            if (r1 != 0) goto L8
            long[] r1 = F.C1111t.f3673a
            goto La
        L8:
            long[] r1 = new long[r1]
        La:
            r0.f3661a = r1
            return
    }

    public final void a(long r4) {
            r3 = this;
            int r0 = r3.f3662b
            int r0 = r0 + 1
            long[] r1 = r3.f3661a
            int r2 = r1.length
            if (r2 >= r0) goto L1d
            int r2 = r1.length
            int r2 = r2 * 3
            int r2 = r2 / 2
            int r0 = java.lang.Math.max(r0, r2)
            long[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.f3661a = r0
        L1d:
            long[] r0 = r3.f3661a
            int r1 = r3.f3662b
            r0[r1] = r4
            int r1 = r1 + 1
            r3.f3662b = r1
            return
    }
}
