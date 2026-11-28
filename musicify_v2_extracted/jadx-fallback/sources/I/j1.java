package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface j1<V extends I.AbstractC1262s> {
    boolean a();

    long b(V r1, V r2, V r3);

    default V d(V r7, V r8, V r9) {
            r6 = this;
            long r1 = r6.b(r7, r8, r9)
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            I.s r6 = r0.i(r1, r3, r4, r5)
            return r6
    }

    V h(long r1, V r3, V r4, V r5);

    V i(long r1, V r3, V r4, V r5);
}
