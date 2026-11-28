package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f28536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28539d;

    public q(java.lang.String r1, int r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f28536a = r1
            r0.f28537b = r2
            r0.f28538c = r3
            r0.f28539d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Zg.q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Zg.q r5 = (Zg.q) r5
            java.lang.String r1 = r5.f28536a
            java.lang.String r3 = r4.f28536a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f28537b
            int r3 = r5.f28537b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f28538c
            int r3 = r5.f28538c
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r4 = r4.f28539d
            boolean r5 = r5.f28539d
            if (r4 == r5) goto L2c
            return r2
        L2c:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f28536a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f28537b
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f28538c
            int r0 = I.W.a(r2, r0, r1)
            boolean r3 = r3.f28539d
            if (r3 == 0) goto L1a
            r3 = 1
        L1a:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProcessDetails(processName="
            r0.<init>(r1)
            java.lang.String r1 = r2.f28536a
            r0.append(r1)
            java.lang.String r1 = ", pid="
            r0.append(r1)
            int r1 = r2.f28537b
            r0.append(r1)
            java.lang.String r1 = ", importance="
            r0.append(r1)
            int r1 = r2.f28538c
            r0.append(r1)
            java.lang.String r1 = ", isDefaultProcess="
            r0.append(r1)
            boolean r2 = r2.f28539d
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
