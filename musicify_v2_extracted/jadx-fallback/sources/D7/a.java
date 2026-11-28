package D7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f2673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f2674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f2675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f2676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<java.lang.String> f2677e;

    public a(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.List<java.lang.String> r6) {
            r1 = this;
            java.lang.String r0 = "groupKey"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f2673a = r2
            r1.f2674b = r3
            r1.f2675c = r4
            r1.f2676d = r5
            r1.f2677e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D7.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D7.a r5 = (D7.a) r5
            java.lang.String r1 = r5.f2673a
            java.lang.String r3 = r4.f2673a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f2674b
            java.lang.String r3 = r5.f2674b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f2675c
            java.lang.String r3 = r5.f2675c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f2676d
            java.lang.String r3 = r5.f2676d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.List<java.lang.String> r4 = r4.f2677e
            java.util.List<java.lang.String> r5 = r5.f2677e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f2673a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f2674b
            int r0 = J3.C.a(r0, r1, r2)
            r2 = 0
            java.lang.String r3 = r4.f2675c
            if (r3 != 0) goto L16
            r3 = r2
            goto L1a
        L16:
            int r3 = r3.hashCode()
        L1a:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f2676d
            if (r3 != 0) goto L21
            goto L25
        L21:
            int r2 = r3.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.List<java.lang.String> r4 = r4.f2677e
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ClassicalWorkInfo(groupKey="
            r0.<init>(r1)
            java.lang.String r1 = r2.f2673a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f2674b
            r0.append(r1)
            java.lang.String r1 = ", composerName="
            r0.append(r1)
            java.lang.String r1 = r2.f2675c
            r0.append(r1)
            java.lang.String r1 = ", collectionArtist="
            r0.append(r1)
            java.lang.String r1 = r2.f2676d
            r0.append(r1)
            java.lang.String r1 = ", movementArtists="
            r0.append(r1)
            java.util.List<java.lang.String> r2 = r2.f2677e
            java.lang.String r1 = ")"
            java.lang.String r2 = G4.I.b(r0, r2, r1)
            return r2
    }
}
