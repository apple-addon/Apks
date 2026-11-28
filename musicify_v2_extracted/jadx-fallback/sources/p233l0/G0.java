package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.p1 f63046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.p1 f63047b;

    public G0(p233l0.p1 r1, p233l0.p1 r2) {
            r0 = this;
            r0.<init>()
            r0.f63046a = r1
            r0.f63047b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p233l0.G0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l0.G0 r5 = (p233l0.G0) r5
            l0.p1 r1 = r5.f63046a
            l0.p1 r3 = r4.f63046a
            if (r3 == r1) goto L13
            return r2
        L13:
            l0.p1 r4 = r4.f63047b
            l0.p1 r5 = r5.f63047b
            if (r4 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            l0.p1 r0 = r1.f63046a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            l0.p1 r1 = r1.f63047b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionWedgeAffinity(startAffinity="
            r0.<init>(r1)
            l0.p1 r1 = r2.f63046a
            r0.append(r1)
            java.lang.String r1 = ", endAffinity="
            r0.append(r1)
            l0.p1 r2 = r2.f63047b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
