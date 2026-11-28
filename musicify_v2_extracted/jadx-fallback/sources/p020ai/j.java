package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements java.lang.Comparable<p020ai.j> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p020ai.j f29105e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29109d;

    static {
            ai.j r0 = new ai.j
            r1 = 20
            r2 = 2
            r3 = 1
            r0.<init>(r2, r3, r1)
            p020ai.j.f29105e = r0
            return
    }

    public j(int r2, int r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.f29106a = r2
            r1.f29107b = r3
            r1.f29108c = r4
            if (r2 < 0) goto L20
            r0 = 256(0x100, float:3.59E-43)
            if (r2 >= r0) goto L20
            if (r3 < 0) goto L20
            if (r3 >= r0) goto L20
            if (r4 < 0) goto L20
            if (r4 >= r0) goto L20
            int r2 = r2 << 16
            int r3 = r3 << 8
            int r2 = r2 + r3
            int r2 = r2 + r4
            r1.f29109d = r2
            return
        L20:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Version components are out of range: "
            r1.<init>(r0)
            r1.append(r2)
            r2 = 46
            r1.append(r2)
            r1.append(r3)
            r1.append(r2)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // java.lang.Comparable
    public final int compareTo(p020ai.j r2) {
            r1 = this;
            ai.j r2 = (p020ai.j) r2
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            int r1 = r1.f29109d
            int r2 = r2.f29109d
            int r1 = r1 - r2
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p020ai.j
            if (r1 == 0) goto Lb
            ai.j r3 = (p020ai.j) r3
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r1 = 0
            if (r3 != 0) goto L10
            return r1
        L10:
            int r2 = r2.f29109d
            int r3 = r3.f29109d
            if (r2 != r3) goto L17
            return r0
        L17:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f29109d
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r3.f29106a
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            int r2 = r3.f29107b
            r0.append(r2)
            r0.append(r1)
            int r3 = r3.f29108c
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
