package Va;

/* JADX INFO: renamed from: Va.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2560a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ta.C2390o f23549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ta.k0 f23550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<Ta.C2381f> f23551c;

    public C2560a(Ta.C2390o r1, Ta.k0 r2, java.util.List<Ta.C2381f> r3) {
            r0 = this;
            r0.<init>()
            r0.f23549a = r1
            r0.f23550b = r2
            r0.f23551c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Va.C2560a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Va.a r5 = (Va.C2560a) r5
            Ta.o r1 = r5.f23549a
            Ta.o r3 = r4.f23549a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Ta.k0 r1 = r4.f23550b
            Ta.k0 r3 = r5.f23550b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<Ta.f> r4 = r4.f23551c
            java.util.List<Ta.f> r5 = r5.f23551c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Ta.o r0 = r2.f23549a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ta.k0 r1 = r2.f23550b
            Ta.b$d r1 = r1.f21327a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.util.List<Ta.f> r2 = r2.f23551c
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InputBubbleProperties(haloProperties="
            r0.<init>(r1)
            Ta.o r1 = r2.f23549a
            r0.append(r1)
            java.lang.String r1 = ", postProcessProperties="
            r0.append(r1)
            Ta.k0 r1 = r2.f23550b
            r0.append(r1)
            java.lang.String r1 = ", colorBlobs="
            r0.append(r1)
            java.util.List<Ta.f> r2 = r2.f23551c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
