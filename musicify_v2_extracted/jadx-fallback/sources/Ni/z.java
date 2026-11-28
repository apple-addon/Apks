package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ni.F f13553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ni.F f13554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Map<p087dj.c, Ni.F> f13555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13556d;

    public z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public z(Ni.F r3, Ni.F r4) {
            r2 = this;
            bi.y r0 = p042bi.y.f36259a
            r2.<init>()
            r2.f13553a = r3
            r2.f13554b = r4
            r2.f13555c = r0
            Ni.y r0 = new Ni.y
            r1 = 0
            r0.<init>(r2, r1)
            p020ai.l.b(r0)
            Ni.F r0 = Ni.F.IGNORE
            if (r3 != r0) goto L1c
            if (r4 != r0) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            r2.f13556d = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ni.z
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ni.z r5 = (Ni.z) r5
            Ni.F r1 = r5.f13553a
            Ni.F r3 = r4.f13553a
            if (r3 == r1) goto L13
            return r2
        L13:
            Ni.F r1 = r4.f13554b
            Ni.F r3 = r5.f13554b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            java.util.Map<dj.c, Ni.F> r4 = r4.f13555c
            java.util.Map<dj.c, Ni.F> r5 = r5.f13555c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Ni.F r0 = r2.f13553a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ni.F r1 = r2.f13554b
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.Map<dj.c, Ni.F> r2 = r2.f13555c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Jsr305Settings(globalLevel="
            r0.<init>(r1)
            Ni.F r1 = r2.f13553a
            r0.append(r1)
            java.lang.String r1 = ", migrationLevel="
            r0.append(r1)
            Ni.F r1 = r2.f13554b
            r0.append(r1)
            java.lang.String r1 = ", userDefinedLevelForSpecificAnnotation="
            r0.append(r1)
            java.util.Map<dj.c, Ni.F> r2 = r2.f13555c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
