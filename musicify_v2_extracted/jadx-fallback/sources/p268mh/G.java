package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f65483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f65484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f65485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f65486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f65487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.List<p268mh.z> f65488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f65489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0.AbstractC2555v f65490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p268mh.InterfaceC5520q f65491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f65492j;

    public G() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public G(float r1, float r2, float r3, long r4, long r6, java.util.List r8, float r9, V0.AbstractC2555v r10, p268mh.InterfaceC5520q r11, int r12) {
            r0 = this;
            r0.<init>()
            r0.f65483a = r1
            r0.f65484b = r2
            r0.f65485c = r3
            r0.f65486d = r4
            r0.f65487e = r6
            r0.f65488f = r8
            r0.f65489g = r9
            r0.f65490h = r10
            r0.f65491i = r11
            r0.f65492j = r12
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            goto L75
        L4:
            boolean r0 = r5 instanceof p268mh.G
            if (r0 != 0) goto La
            goto L77
        La:
            mh.G r5 = (p268mh.G) r5
            float r0 = r5.f65483a
            float r1 = r4.f65483a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L17
            goto L77
        L17:
            float r0 = r4.f65484b
            float r1 = r5.f65484b
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L22
            goto L77
        L22:
            float r0 = r4.f65485c
            float r1 = r5.f65485c
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L2d
            goto L77
        L2d:
            long r0 = r4.f65486d
            long r2 = r5.f65486d
            boolean r0 = U0.f.a(r0, r2)
            if (r0 != 0) goto L38
            goto L77
        L38:
            long r0 = r4.f65487e
            long r2 = r5.f65487e
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L43
            goto L77
        L43:
            java.util.List<mh.z> r0 = r4.f65488f
            java.util.List<mh.z> r1 = r5.f65488f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4e
            goto L77
        L4e:
            float r0 = r4.f65489g
            float r1 = r5.f65489g
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L59
            goto L77
        L59:
            V0.v r0 = r4.f65490h
            V0.v r1 = r5.f65490h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L64
            goto L77
        L64:
            mh.q r0 = r4.f65491i
            mh.q r1 = r5.f65491i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L6f
            goto L77
        L6f:
            int r4 = r4.f65492j
            int r5 = r5.f65492j
            if (r4 != r5) goto L77
        L75:
            r4 = 1
            return r4
        L77:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f65483a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f65484b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r4.f65485c
            int r0 = F9.g.b(r2, r0, r1)
            long r2 = r4.f65486d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f65487e
            int r0 = F9.h.b(r0, r1, r2)
            java.util.List<mh.z> r2 = r4.f65488f
            int r0 = F9.i.d(r0, r1, r2)
            float r2 = r4.f65489g
            int r0 = F9.g.b(r2, r0, r1)
            r2 = 0
            V0.v r3 = r4.f65490h
            if (r3 != 0) goto L34
            r3 = r2
            goto L38
        L34:
            int r3 = r3.hashCode()
        L38:
            int r0 = r0 + r3
            int r0 = r0 * r1
            mh.q r3 = r4.f65491i
            if (r3 != 0) goto L3f
            goto L43
        L3f:
            int r2 = r3.hashCode()
        L43:
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r4 = r4.f65492j
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r6 = this;
            float r0 = r6.f65483a
            java.lang.String r0 = O1.f.g(r0)
            long r1 = r6.f65486d
            java.lang.String r1 = U0.f.g(r1)
            long r2 = r6.f65487e
            java.lang.String r2 = U0.c.h(r2)
            int r3 = r6.f65492j
            java.lang.String r3 = V0.k0.a(r3)
            java.lang.String r4 = "RenderEffectParams(blurRadius="
            java.lang.String r5 = ", noiseFactor="
            java.lang.StringBuilder r0 = H.C1151a.h(r4, r0, r5)
            float r4 = r6.f65484b
            r0.append(r4)
            java.lang.String r4 = ", scale="
            r0.append(r4)
            float r4 = r6.f65485c
            r0.append(r4)
            java.lang.String r4 = ", contentSize="
            r0.append(r4)
            r0.append(r1)
            java.lang.String r1 = ", contentOffset="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", tints="
            r0.append(r1)
            java.util.List<mh.z> r1 = r6.f65488f
            r0.append(r1)
            java.lang.String r1 = ", tintAlphaModulate="
            r0.append(r1)
            float r1 = r6.f65489g
            r0.append(r1)
            java.lang.String r1 = ", mask="
            r0.append(r1)
            V0.v r1 = r6.f65490h
            r0.append(r1)
            java.lang.String r1 = ", progressive="
            r0.append(r1)
            mh.q r6 = r6.f65491i
            r0.append(r6)
            java.lang.String r6 = ", blurTileMode="
            r0.append(r6)
            r0.append(r3)
            java.lang.String r6 = ")"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
