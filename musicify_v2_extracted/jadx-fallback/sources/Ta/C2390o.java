package Ta;

/* JADX INFO: renamed from: Ta.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2390o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta.AbstractC2377b.d f21364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ta.AbstractC2377b.d f21365b;

    public C2390o(Ta.AbstractC2377b.d r1, Ta.AbstractC2377b.d r2) {
            r0 = this;
            r0.<init>()
            r0.f21364a = r1
            r0.f21365b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ta.C2390o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ta.o r5 = (Ta.C2390o) r5
            Ta.b$d r1 = r5.f21364a
            Ta.b$d r3 = r4.f21364a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Ta.b$d r4 = r4.f21365b
            Ta.b$d r5 = r5.f21365b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Ta.b$d r0 = r1.f21364a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ta.b$d r1 = r1.f21365b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HaloProperties(opacity="
            r0.<init>(r1)
            Ta.b$d r1 = r2.f21364a
            r0.append(r1)
            java.lang.String r1 = ", widthCounter="
            r0.append(r1)
            Ta.b$d r2 = r2.f21365b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
