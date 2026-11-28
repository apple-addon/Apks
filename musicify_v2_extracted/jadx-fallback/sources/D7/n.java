package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Long f2712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f2713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f2714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Long f2716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2720j;

    public n(java.lang.String r1, java.lang.Long r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Long r6, boolean r7, boolean r8, boolean r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.f2711a = r1
            r0.f2712b = r2
            r0.f2713c = r3
            r0.f2714d = r4
            r0.f2715e = r5
            r0.f2716f = r6
            r0.f2717g = r7
            r0.f2718h = r8
            r0.f2719i = r9
            r0.f2720j = r10
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L66
        L4:
            boolean r0 = r3 instanceof D7.n
            if (r0 != 0) goto L9
            goto L64
        L9:
            D7.n r3 = (D7.n) r3
            java.lang.String r0 = r3.f2711a
            java.lang.String r1 = r2.f2711a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L16
            goto L64
        L16:
            java.lang.Long r0 = r2.f2712b
            java.lang.Long r1 = r3.f2712b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L21
            goto L64
        L21:
            java.lang.String r0 = r2.f2713c
            java.lang.String r1 = r3.f2713c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2c
            goto L64
        L2c:
            java.lang.String r0 = r2.f2714d
            java.lang.String r1 = r3.f2714d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L37
            goto L64
        L37:
            int r0 = r2.f2715e
            int r1 = r3.f2715e
            if (r0 == r1) goto L3e
            goto L64
        L3e:
            java.lang.Long r0 = r2.f2716f
            java.lang.Long r1 = r3.f2716f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L49
            goto L64
        L49:
            boolean r0 = r2.f2717g
            boolean r1 = r3.f2717g
            if (r0 == r1) goto L50
            goto L64
        L50:
            boolean r0 = r2.f2718h
            boolean r1 = r3.f2718h
            if (r0 == r1) goto L57
            goto L64
        L57:
            boolean r0 = r2.f2719i
            boolean r1 = r3.f2719i
            if (r0 == r1) goto L5e
            goto L64
        L5e:
            boolean r2 = r2.f2720j
            boolean r3 = r3.f2720j
            if (r2 == r3) goto L66
        L64:
            r2 = 0
            return r2
        L66:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f2711a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.Long r3 = r4.f2712b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f2713c
            int r0 = J3.C.a(r0, r1, r3)
            java.lang.String r3 = r4.f2714d
            if (r3 != 0) goto L22
            r3 = r2
            goto L26
        L22:
            int r3 = r3.hashCode()
        L26:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f2715e
            int r0 = I.W.a(r3, r0, r1)
            java.lang.Long r3 = r4.f2716f
            if (r3 != 0) goto L33
            goto L37
        L33:
            int r2 = r3.hashCode()
        L37:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.f2717g
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.f2718h
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.f2719i
            int r0 = F9.j.b(r0, r1, r2)
            boolean r4 = r4.f2720j
            int r4 = F9.j.b(r0, r1, r4)
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackIdentity(id="
            r0.<init>(r1)
            java.lang.String r1 = r2.f2711a
            r0.append(r1)
            java.lang.String r1 = ", persistentId="
            r0.append(r1)
            java.lang.Long r1 = r2.f2712b
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f2713c
            r0.append(r1)
            java.lang.String r1 = ", subtitle="
            r0.append(r1)
            java.lang.String r1 = r2.f2714d
            r0.append(r1)
            java.lang.String r1 = ", contentType="
            r0.append(r1)
            int r1 = r2.f2715e
            r0.append(r1)
            java.lang.String r1 = ", durationMs="
            r0.append(r1)
            java.lang.Long r1 = r2.f2716f
            r0.append(r1)
            java.lang.String r1 = ", isMusicVideo="
            r0.append(r1)
            boolean r1 = r2.f2717g
            r0.append(r1)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            boolean r1 = r2.f2718h
            r0.append(r1)
            java.lang.String r1 = ", isPopular="
            r0.append(r1)
            boolean r1 = r2.f2719i
            r0.append(r1)
            java.lang.String r1 = ", isClassical="
            r0.append(r1)
            boolean r2 = r2.f2720j
            java.lang.String r1 = ", albumTitle=null)"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
