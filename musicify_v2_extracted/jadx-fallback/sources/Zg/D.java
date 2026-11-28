package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f28454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zg.C2818j f28457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f28458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f28459g;

    public D(java.lang.String r2, java.lang.String r3, int r4, long r5, Zg.C2818j r7, java.lang.String r8, java.lang.String r9) {
            r1 = this;
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "firstSessionId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "firebaseAuthenticationToken"
            kotlin.jvm.internal.l.g(r9, r0)
            r1.<init>()
            r1.f28453a = r2
            r1.f28454b = r3
            r1.f28455c = r4
            r1.f28456d = r5
            r1.f28457e = r7
            r1.f28458f = r8
            r1.f28459g = r9
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Zg.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Zg.D r8 = (Zg.D) r8
            java.lang.String r1 = r8.f28453a
            java.lang.String r3 = r7.f28453a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.f28454b
            java.lang.String r3 = r8.f28454b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r7.f28455c
            int r3 = r8.f28455c
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.f28456d
            long r5 = r8.f28456d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L32
            return r2
        L32:
            Zg.j r1 = r7.f28457e
            Zg.j r3 = r8.f28457e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3d
            return r2
        L3d:
            java.lang.String r1 = r7.f28458f
            java.lang.String r3 = r8.f28458f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L48
            return r2
        L48:
            java.lang.String r7 = r7.f28459g
            java.lang.String r8 = r8.f28459g
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L53
            return r2
        L53:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f28453a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f28454b
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r4.f28455c
            int r0 = I.W.a(r2, r0, r1)
            long r2 = r4.f28456d
            int r0 = F9.h.b(r0, r1, r2)
            Zg.j r2 = r4.f28457e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r4.f28458f
            int r0 = J3.C.a(r2, r1, r0)
            java.lang.String r4 = r4.f28459g
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionInfo(sessionId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f28453a
            r0.append(r1)
            java.lang.String r1 = ", firstSessionId="
            r0.append(r1)
            java.lang.String r1 = r3.f28454b
            r0.append(r1)
            java.lang.String r1 = ", sessionIndex="
            r0.append(r1)
            int r1 = r3.f28455c
            r0.append(r1)
            java.lang.String r1 = ", eventTimestampUs="
            r0.append(r1)
            long r1 = r3.f28456d
            r0.append(r1)
            java.lang.String r1 = ", dataCollectionStatus="
            r0.append(r1)
            Zg.j r1 = r3.f28457e
            r0.append(r1)
            java.lang.String r1 = ", firebaseInstallationId="
            r0.append(r1)
            java.lang.String r1 = r3.f28458f
            r0.append(r1)
            java.lang.String r1 = ", firebaseAuthenticationToken="
            r0.append(r1)
            java.lang.String r3 = r3.f28459g
            r1 = 41
            java.lang.String r3 = H.C1151a.f(r0, r3, r1)
            return r3
    }
}
