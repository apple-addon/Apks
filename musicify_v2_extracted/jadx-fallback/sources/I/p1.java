package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p1<V extends I.AbstractC1262s> implements I.o1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.InterfaceC1264t f6824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f6825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f6827d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements I.InterfaceC1264t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.F f6828a;

        public a(I.F r1) {
                r0 = this;
                r0.<init>()
                r0.f6828a = r1
                return
        }

        @Override // I.InterfaceC1264t
        public final I.F get(int r1) {
                r0 = this;
                I.F r0 = r0.f6828a
                return r0
        }
    }

    public p1(I.F r2) {
            r1 = this;
            I.p1$a r0 = new I.p1$a
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    public p1(I.InterfaceC1264t r1) {
            r0 = this;
            r0.<init>()
            r0.f6824a = r1
            return
    }

    @Override // I.j1
    public final long b(V r9, V r10, V r11) {
            r8 = this;
            int r0 = r9.b()
            r1 = 0
            r3 = 0
        L7:
            if (r3 >= r0) goto L26
            I.t r4 = r8.f6824a
            I.F r4 = r4.get(r3)
            float r5 = r9.a(r3)
            float r6 = r10.a(r3)
            float r7 = r11.a(r3)
            long r4 = r4.e(r5, r6, r7)
            long r1 = java.lang.Math.max(r1, r4)
            int r3 = r3 + 1
            goto L7
        L26:
            return r1
    }

    @Override // I.j1
    public final V d(V r10, V r11, V r12) {
            r9 = this;
            V extends I.s r0 = r9.f6827d
            if (r0 != 0) goto La
            I.s r0 = r12.c()
            r9.f6827d = r0
        La:
            V extends I.s r0 = r9.f6827d
            r1 = 0
            java.lang.String r2 = "endVelocityVector"
            if (r0 == 0) goto L45
            int r0 = r0.b()
            r3 = 0
        L16:
            if (r3 >= r0) goto L3c
            V extends I.s r4 = r9.f6827d
            if (r4 == 0) goto L38
            I.t r5 = r9.f6824a
            I.F r5 = r5.get(r3)
            float r6 = r10.a(r3)
            float r7 = r11.a(r3)
            float r8 = r12.a(r3)
            float r5 = r5.b(r6, r7, r8)
            r4.e(r5, r3)
            int r3 = r3 + 1
            goto L16
        L38:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L3c:
            V extends I.s r9 = r9.f6827d
            if (r9 == 0) goto L41
            return r9
        L41:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L45:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // I.j1
    public final V h(long r15, V r17, V r18, V r19) {
            r14 = this;
            V extends I.s r0 = r14.f6825b
            if (r0 != 0) goto La
            I.s r0 = r17.c()
            r14.f6825b = r0
        La:
            V extends I.s r0 = r14.f6825b
            r1 = 0
            java.lang.String r2 = "valueVector"
            if (r0 == 0) goto L4c
            int r0 = r0.b()
            r3 = 0
        L16:
            if (r3 >= r0) goto L43
            V extends I.s r4 = r14.f6825b
            if (r4 == 0) goto L3f
            I.t r5 = r14.f6824a
            I.F r6 = r5.get(r3)
            r5 = r17
            float r9 = r5.a(r3)
            r12 = r18
            float r10 = r12.a(r3)
            r13 = r19
            float r11 = r13.a(r3)
            r7 = r15
            float r6 = r6.c(r7, r9, r10, r11)
            r4.e(r6, r3)
            int r3 = r3 + 1
            goto L16
        L3f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L43:
            V extends I.s r14 = r14.f6825b
            if (r14 == 0) goto L48
            return r14
        L48:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L4c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // I.j1
    public final V i(long r15, V r17, V r18, V r19) {
            r14 = this;
            V extends I.s r0 = r14.f6826c
            if (r0 != 0) goto La
            I.s r0 = r19.c()
            r14.f6826c = r0
        La:
            V extends I.s r0 = r14.f6826c
            r1 = 0
            java.lang.String r2 = "velocityVector"
            if (r0 == 0) goto L4c
            int r0 = r0.b()
            r3 = 0
        L16:
            if (r3 >= r0) goto L43
            V extends I.s r4 = r14.f6826c
            if (r4 == 0) goto L3f
            I.t r5 = r14.f6824a
            I.F r6 = r5.get(r3)
            r5 = r17
            float r9 = r5.a(r3)
            r12 = r18
            float r10 = r12.a(r3)
            r13 = r19
            float r11 = r13.a(r3)
            r7 = r15
            float r6 = r6.d(r7, r9, r10, r11)
            r4.e(r6, r3)
            int r3 = r3 + 1
            goto L16
        L3f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L43:
            V extends I.s r14 = r14.f6826c
            if (r14 == 0) goto L48
            return r14
        L48:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L4c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
