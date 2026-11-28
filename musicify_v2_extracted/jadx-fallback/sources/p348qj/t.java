package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p065cj.e f74477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p065cj.e f74478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p065cj.e f74479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p065cj.e f74480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f74481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p087dj.b f74482f;

    public t(p065cj.e r2, p065cj.e r3, p065cj.e r4, p065cj.e r5, java.lang.String r6, p087dj.b r7) {
            r1 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r7, r0)
            r1.<init>()
            r1.f74477a = r2
            r1.f74478b = r3
            r1.f74479c = r4
            r1.f74480d = r5
            r1.f74481e = r6
            r1.f74482f = r7
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4d
        L3:
            boolean r0 = r3 instanceof p348qj.t
            if (r0 != 0) goto L8
            goto L4b
        L8:
            qj.t r3 = (p348qj.t) r3
            cj.e r0 = r3.f74477a
            cj.e r1 = r2.f74477a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L4b
        L15:
            cj.e r0 = r2.f74478b
            cj.e r1 = r3.f74478b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L4b
        L20:
            cj.e r0 = r2.f74479c
            cj.e r1 = r3.f74479c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L4b
        L2b:
            cj.e r0 = r2.f74480d
            cj.e r1 = r3.f74480d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L4b
        L36:
            java.lang.String r0 = r2.f74481e
            java.lang.String r1 = r3.f74481e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L41
            goto L4b
        L41:
            dj.b r2 = r2.f74482f
            dj.b r3 = r3.f74482f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L4d
        L4b:
            r2 = 0
            return r2
        L4d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            cj.e r0 = r4.f74477a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            cj.e r3 = r4.f74478b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            cj.e r3 = r4.f74479c
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r2 = r3.hashCode()
        L1f:
            int r0 = r0 + r2
            int r0 = r0 * r1
            cj.e r2 = r4.f74480d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r4.f74481e
            int r0 = J3.C.a(r2, r1, r0)
            dj.b r4 = r4.f74482f
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IncompatibleVersionErrorData(actualVersion="
            r0.<init>(r1)
            cj.e r1 = r2.f74477a
            r0.append(r1)
            java.lang.String r1 = ", compilerVersion="
            r0.append(r1)
            cj.e r1 = r2.f74478b
            r0.append(r1)
            java.lang.String r1 = ", languageVersion="
            r0.append(r1)
            cj.e r1 = r2.f74479c
            r0.append(r1)
            java.lang.String r1 = ", expectedVersion="
            r0.append(r1)
            cj.e r1 = r2.f74480d
            r0.append(r1)
            java.lang.String r1 = ", filePath="
            r0.append(r1)
            java.lang.String r1 = r2.f74481e
            r0.append(r1)
            java.lang.String r1 = ", classId="
            r0.append(r1)
            dj.b r2 = r2.f74482f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
