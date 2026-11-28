package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Boolean f36176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Double f36177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f36178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Integer f36179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Long f36180e;

    public e(java.lang.Boolean r1, java.lang.Double r2, java.lang.Integer r3, java.lang.Integer r4, java.lang.Long r5) {
            r0 = this;
            r0.<init>()
            r0.f36176a = r1
            r0.f36177b = r2
            r0.f36178c = r3
            r0.f36179d = r4
            r0.f36180e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p041bh.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            bh.e r5 = (p041bh.e) r5
            java.lang.Boolean r1 = r5.f36176a
            java.lang.Boolean r3 = r4.f36176a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Double r1 = r4.f36177b
            java.lang.Double r3 = r5.f36177b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.Integer r1 = r4.f36178c
            java.lang.Integer r3 = r5.f36178c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Integer r1 = r4.f36179d
            java.lang.Integer r3 = r5.f36179d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Long r4 = r4.f36180e
            java.lang.Long r5 = r5.f36180e
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Boolean r1 = r3.f36176a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.Double r2 = r3.f36177b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Integer r2 = r3.f36178c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Integer r2 = r3.f36179d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Long r3 = r3.f36180e
            if (r3 != 0) goto L39
            goto L3d
        L39:
            int r0 = r3.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionConfigs(sessionEnabled="
            r0.<init>(r1)
            java.lang.Boolean r1 = r2.f36176a
            r0.append(r1)
            java.lang.String r1 = ", sessionSamplingRate="
            r0.append(r1)
            java.lang.Double r1 = r2.f36177b
            r0.append(r1)
            java.lang.String r1 = ", sessionRestartTimeout="
            r0.append(r1)
            java.lang.Integer r1 = r2.f36178c
            r0.append(r1)
            java.lang.String r1 = ", cacheDuration="
            r0.append(r1)
            java.lang.Integer r1 = r2.f36179d
            r0.append(r1)
            java.lang.String r1 = ", cacheUpdatedTime="
            r0.append(r1)
            java.lang.Long r2 = r2.f36180e
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
