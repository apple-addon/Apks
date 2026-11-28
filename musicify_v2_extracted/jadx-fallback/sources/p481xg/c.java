package p481xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f83858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f83859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.String> f83860c;

    public c(java.lang.String r2, long r3, java.util.Map<java.lang.String, java.lang.String> r5) {
            r1 = this;
            java.lang.String r0 = "additionalCustomKeys"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f83858a = r2
            r1.f83859b = r3
            r1.f83860c = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p481xg.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            xg.c r8 = (p481xg.c) r8
            java.lang.String r1 = r8.f83858a
            java.lang.String r3 = r7.f83858a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f83859b
            long r5 = r8.f83859b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            java.util.Map<java.lang.String, java.lang.String> r7 = r7.f83860c
            java.util.Map<java.lang.String, java.lang.String> r8 = r8.f83860c
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L2b
            return r2
        L2b:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f83858a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f83859b
            int r0 = F9.h.b(r0, r1, r2)
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.f83860c
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EventMetadata(sessionId="
            r0.<init>(r1)
            java.lang.String r1 = r3.f83858a
            r0.append(r1)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r1 = r3.f83859b
            r0.append(r1)
            java.lang.String r1 = ", additionalCustomKeys="
            r0.append(r1)
            java.util.Map<java.lang.String, java.lang.String> r3 = r3.f83860c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
