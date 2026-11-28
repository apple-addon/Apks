package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zg.EnumC2819k f28572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zg.D f28573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zg.C2810b f28574c;

    public w(Zg.EnumC2819k r2, Zg.D r3, Zg.C2810b r4) {
            r1 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f28572a = r2
            r1.f28573b = r3
            r1.f28574c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Zg.w
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Zg.w r5 = (Zg.w) r5
            Zg.k r1 = r5.f28572a
            Zg.k r3 = r4.f28572a
            if (r3 == r1) goto L13
            return r2
        L13:
            Zg.D r1 = r4.f28573b
            Zg.D r3 = r5.f28573b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            Zg.b r4 = r4.f28574c
            Zg.b r5 = r5.f28574c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Zg.k r0 = r2.f28572a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Zg.D r1 = r2.f28573b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            Zg.b r2 = r2.f28574c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SessionEvent(eventType="
            r0.<init>(r1)
            Zg.k r1 = r2.f28572a
            r0.append(r1)
            java.lang.String r1 = ", sessionData="
            r0.append(r1)
            Zg.D r1 = r2.f28573b
            r0.append(r1)
            java.lang.String r1 = ", applicationInfo="
            r0.append(r1)
            Zg.b r2 = r2.f28574c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
