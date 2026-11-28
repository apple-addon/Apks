package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends p025b1.m {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final float f34967H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f34968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f34969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0.AbstractC2555v f34971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.AbstractC2555v f34973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f34974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f34975h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f34977k;
    public final float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f34978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f34979y;

    public p() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public p(java.lang.String r1, java.util.List r2, int r3, V0.AbstractC2555v r4, float r5, V0.AbstractC2555v r6, float r7, float r8, int r9, int r10, float r11, float r12, float r13, float r14) {
            r0 = this;
            r0.<init>()
            r0.f34968a = r1
            r0.f34969b = r2
            r0.f34970c = r3
            r0.f34971d = r4
            r0.f34972e = r5
            r0.f34973f = r6
            r0.f34974g = r7
            r0.f34975h = r8
            r0.f34976j = r9
            r0.f34977k = r10
            r0.l = r11
            r0.f34978x = r12
            r0.f34979y = r13
            r0.f34967H = r14
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L89
        L4:
            if (r3 == 0) goto L8b
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<b1.p> r1 = p025b1.p.class
            if (r1 == r0) goto L10
            goto L8b
        L10:
            b1.p r3 = (p025b1.p) r3
            java.lang.String r0 = r2.f34968a
            java.lang.String r1 = r3.f34968a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1e
            goto L8b
        L1e:
            V0.v r0 = r2.f34971d
            V0.v r1 = r3.f34971d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L29
            goto L8b
        L29:
            float r0 = r2.f34972e
            float r1 = r3.f34972e
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            V0.v r0 = r2.f34973f
            V0.v r1 = r3.f34973f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3c
            goto L8b
        L3c:
            float r0 = r2.f34974g
            float r1 = r3.f34974g
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            float r0 = r2.f34975h
            float r1 = r3.f34975h
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            int r0 = r2.f34976j
            int r1 = r3.f34976j
            if (r0 != r1) goto L8b
            int r0 = r2.f34977k
            int r1 = r3.f34977k
            if (r0 != r1) goto L8b
            float r0 = r2.l
            float r1 = r3.l
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            float r0 = r2.f34978x
            float r1 = r3.f34978x
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            float r0 = r2.f34979y
            float r1 = r3.f34979y
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            float r0 = r2.f34967H
            float r1 = r3.f34967H
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L8b
            int r0 = r2.f34970c
            int r1 = r3.f34970c
            if (r0 != r1) goto L8b
            java.lang.Object r2 = r2.f34969b
            java.lang.Object r3 = r3.f34969b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L89
            goto L8b
        L89:
            r2 = 1
            return r2
        L8b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f34968a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.Object r2 = r4.f34969b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            V0.v r3 = r4.f34971d
            if (r3 == 0) goto L1b
            int r3 = r3.hashCode()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            int r2 = r2 + r3
            int r2 = r2 * r1
            float r3 = r4.f34972e
            int r2 = F9.g.b(r3, r2, r1)
            V0.v r3 = r4.f34973f
            if (r3 == 0) goto L2c
            int r0 = r3.hashCode()
        L2c:
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r4.f34974g
            int r0 = F9.g.b(r0, r2, r1)
            float r2 = r4.f34975h
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = r4.f34976j
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r4.f34977k
            int r0 = I.W.a(r2, r0, r1)
            float r2 = r4.l
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f34978x
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f34979y
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f34967H
            int r0 = F9.g.b(r2, r0, r1)
            int r4 = r4.f34970c
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }
}
