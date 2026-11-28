package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q1<V extends I.AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.G f6835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V f6836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f6837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f6838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6839e;

    public q1(I.G r1) {
            r0 = this;
            r0.<init>()
            r0.f6835a = r1
            float r1 = r1.b()
            r0.f6839e = r1
            return
    }

    public final float a() {
            r0 = this;
            float r0 = r0.f6839e
            return r0
    }

    public final V b(V r9, V r10) {
            r8 = this;
            V extends I.s r0 = r8.f6838d
            if (r0 != 0) goto La
            I.s r0 = r9.c()
            r8.f6838d = r0
        La:
            V extends I.s r0 = r8.f6838d
            r1 = 0
            java.lang.String r2 = "targetVector"
            if (r0 == 0) goto L3d
            int r0 = r0.b()
            r3 = 0
        L16:
            if (r3 >= r0) goto L34
            V extends I.s r4 = r8.f6838d
            if (r4 == 0) goto L30
            float r5 = r9.a(r3)
            float r6 = r10.a(r3)
            I.G r7 = r8.f6835a
            float r5 = r7.d(r5, r6)
            r4.e(r5, r3)
            int r3 = r3 + 1
            goto L16
        L30:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L34:
            V extends I.s r8 = r8.f6838d
            if (r8 == 0) goto L39
            return r8
        L39:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L3d:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    public final V c(long r8, V r10, V r11) {
            r7 = this;
            V extends I.s r0 = r7.f6837c
            if (r0 != 0) goto La
            I.s r0 = r10.c()
            r7.f6837c = r0
        La:
            V extends I.s r0 = r7.f6837c
            r1 = 0
            java.lang.String r2 = "velocityVector"
            if (r0 == 0) goto L3c
            int r0 = r0.b()
            r3 = 0
        L16:
            if (r3 >= r0) goto L33
            V extends I.s r4 = r7.f6837c
            if (r4 == 0) goto L2f
            r10.getClass()
            float r5 = r11.a(r3)
            I.G r6 = r7.f6835a
            float r5 = r6.e(r8, r5)
            r4.e(r5, r3)
            int r3 = r3 + 1
            goto L16
        L2f:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L33:
            V extends I.s r7 = r7.f6837c
            if (r7 == 0) goto L38
            return r7
        L38:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L3c:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }
}
