package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p450w4.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<F4.d> f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f3875c;

    public j(java.util.ArrayList r7) {
            r6 = this;
            r6.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r7)
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r6.f3873a = r0
            int r0 = r7.size()
            int r0 = r0 * 2
            long[] r0 = new long[r0]
            r6.f3874b = r0
            r0 = 0
        L19:
            int r1 = r7.size()
            if (r0 >= r1) goto L36
            java.lang.Object r1 = r7.get(r0)
            F4.d r1 = (F4.d) r1
            int r2 = r0 * 2
            long[] r3 = r6.f3874b
            long r4 = r1.f3844b
            r3[r2] = r4
            int r2 = r2 + 1
            long r4 = r1.f3845c
            r3[r2] = r4
            int r0 = r0 + 1
            goto L19
        L36:
            long[] r7 = r6.f3874b
            int r0 = r7.length
            long[] r7 = java.util.Arrays.copyOf(r7, r0)
            r6.f3875c = r7
            java.util.Arrays.sort(r7)
            return
    }

    @Override // p450w4.h
    public final java.util.List<B3.a> getCues(long r10) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = r2
        Lc:
            java.util.List<F4.d> r4 = r9.f3873a
            int r5 = r4.size()
            if (r3 >= r5) goto L41
            int r5 = r3 * 2
            long[] r6 = r9.f3874b
            r7 = r6[r5]
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 > 0) goto L3e
            int r5 = r5 + 1
            r5 = r6[r5]
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 >= 0) goto L3e
            java.lang.Object r4 = r4.get(r3)
            F4.d r4 = (F4.d) r4
            B3.a r5 = r4.f3843a
            float r6 = r5.f838e
            r7 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L3b
            r1.add(r4)
            goto L3e
        L3b:
            r0.add(r5)
        L3e:
            int r3 = r3 + 1
            goto Lc
        L41:
            F4.i r9 = new F4.i
            r9.<init>()
            java.util.Collections.sort(r1, r9)
        L49:
            int r9 = r1.size()
            if (r2 >= r9) goto L6d
            java.lang.Object r9 = r1.get(r2)
            F4.d r9 = (F4.d) r9
            B3.a r9 = r9.f3843a
            B3.a$a r9 = r9.a()
            int r10 = (-1) - r2
            float r10 = (float) r10
            r9.f855e = r10
            r10 = 1
            r9.f856f = r10
            B3.a r9 = r9.a()
            r0.add(r9)
            int r2 = r2 + 1
            goto L49
        L6d:
            return r0
    }

    @Override // p450w4.h
    public final long getEventTime(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            F3.m.n(r2)
            long[] r3 = r3.f3875c
            int r2 = r3.length
            if (r4 >= r2) goto L10
            r0 = r1
        L10:
            F3.m.n(r0)
            r3 = r3[r4]
            return r3
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
            r0 = this;
            long[] r0 = r0.f3875c
            int r0 = r0.length
            return r0
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long r2) {
            r1 = this;
            long[] r1 = r1.f3875c
            r0 = 0
            int r2 = C3.d0.b(r1, r2, r0)
            int r1 = r1.length
            if (r2 >= r1) goto Lb
            return r2
        Lb:
            r1 = -1
            return r1
    }
}
