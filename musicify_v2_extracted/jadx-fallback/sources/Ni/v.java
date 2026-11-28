package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ni.v f13541d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ni.F f13542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.j f13543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ni.F f13544c;

    static {
            Ni.v r0 = new Ni.v
            Ni.F r1 = Ni.F.STRICT
            r2 = 6
            r0.<init>(r1, r2)
            Ni.v.f13541d = r0
            return
    }

    public v(Ni.F r3, int r4) {
            r2 = this;
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            ai.j r4 = new ai.j
            r0 = 1
            r1 = 0
            r4.<init>(r0, r1, r1)
            goto Ld
        Lc:
            r4 = 0
        Ld:
            r2.<init>(r3, r4, r3)
            return
    }

    public v(Ni.F r2, p020ai.j r3, Ni.F r4) {
            r1 = this;
            java.lang.String r0 = "reportLevelBefore"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "reportLevelAfter"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f13542a = r2
            r1.f13543b = r3
            r1.f13544c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ni.v
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ni.v r5 = (Ni.v) r5
            Ni.F r1 = r5.f13542a
            Ni.F r3 = r4.f13542a
            if (r3 == r1) goto L13
            return r2
        L13:
            ai.j r1 = r4.f13543b
            ai.j r3 = r5.f13543b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            Ni.F r4 = r4.f13544c
            Ni.F r5 = r5.f13544c
            if (r4 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Ni.F r0 = r2.f13542a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            ai.j r1 = r2.f13543b
            if (r1 != 0) goto Le
            r1 = 0
            goto L10
        Le:
            int r1 = r1.f29109d
        L10:
            int r0 = r0 + r1
            int r0 = r0 * 31
            Ni.F r2 = r2.f13544c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JavaNullabilityAnnotationsStatus(reportLevelBefore="
            r0.<init>(r1)
            Ni.F r1 = r2.f13542a
            r0.append(r1)
            java.lang.String r1 = ", sinceVersion="
            r0.append(r1)
            ai.j r1 = r2.f13543b
            r0.append(r1)
            java.lang.String r1 = ", reportLevelAfter="
            r0.append(r1)
            Ni.F r2 = r2.f13544c
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
