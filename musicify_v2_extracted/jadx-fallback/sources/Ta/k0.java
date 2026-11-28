package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta.AbstractC2377b.d f21327a;

    public k0(Ta.AbstractC2377b.d r1) {
            r0 = this;
            r0.<init>()
            r0.f21327a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Ta.k0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ta.k0 r4 = (Ta.k0) r4
            Ta.b$d r3 = r3.f21327a
            Ta.b$d r4 = r4.f21327a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            Ta.b$d r0 = r0.f21327a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PostProcessProperties(opacity="
            r0.<init>(r1)
            Ta.b$d r2 = r2.f21327a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
