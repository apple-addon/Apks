package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f67106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f67107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f67109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f67110e;

    public f(java.lang.String r2, java.lang.String r3, int r4, long r5, int r7) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "jsonValue"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f67106a = r2
            r1.f67107b = r3
            r1.f67108c = r4
            r1.f67109d = r5
            r1.f67110e = r7
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p299o9.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            o9.f r8 = (p299o9.f) r8
            java.lang.String r1 = r8.f67106a
            java.lang.String r3 = r7.f67106a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.f67107b
            java.lang.String r3 = r8.f67107b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r7.f67108c
            int r3 = r8.f67108c
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.f67109d
            long r5 = r8.f67109d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L32
            return r2
        L32:
            int r7 = r7.f67110e
            int r8 = r8.f67110e
            if (r7 == r8) goto L39
            return r2
        L39:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f67106a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f67107b
            int r0 = J3.C.a(r0, r1, r2)
            int r2 = r4.f67108c
            int r0 = I.W.a(r2, r0, r1)
            long r2 = r4.f67109d
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f67110e
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CachedAudioAnalysis(id="
            r0.<init>(r1)
            java.lang.String r1 = r3.f67106a
            r0.append(r1)
            java.lang.String r1 = ", jsonValue="
            r0.append(r1)
            java.lang.String r1 = r3.f67107b
            r0.append(r1)
            java.lang.String r1 = ", source="
            r0.append(r1)
            int r1 = r3.f67108c
            r0.append(r1)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r1 = r3.f67109d
            r0.append(r1)
            java.lang.String r1 = ", hasFades="
            r0.append(r1)
            int r3 = r3.f67110e
            java.lang.String r1 = ")"
            java.lang.String r3 = G8.m.b(r3, r1, r0)
            return r3
    }
}
