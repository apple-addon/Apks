package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f28569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f28571d;

    public v(long r2, int r4, java.lang.String r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "firstSessionId"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f28568a = r5
            r1.f28569b = r6
            r1.f28570c = r4
            r1.f28571d = r2
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof Zg.v
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Zg.v r6 = (Zg.v) r6
            java.lang.String r1 = r6.f28568a
            java.lang.String r3 = r5.f28568a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r5.f28569b
            java.lang.String r3 = r6.f28569b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r5.f28570c
            int r3 = r6.f28570c
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r5.f28571d
            long r5 = r6.f28571d
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L32
            return r2
        L32:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f28568a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f28569b
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r3.f28570c
            int r0 = I.W.a(r2, r0, r1)
            long r1 = r3.f28571d
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionDetails(sessionId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f28568a
            r0.append(r1)
            java.lang.String r1 = ", firstSessionId="
            r0.append(r1)
            java.lang.String r1 = r3.f28569b
            r0.append(r1)
            java.lang.String r1 = ", sessionIndex="
            r0.append(r1)
            int r1 = r3.f28570c
            r0.append(r1)
            java.lang.String r1 = ", sessionStartTimestampUs="
            r0.append(r1)
            long r1 = r3.f28571d
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
