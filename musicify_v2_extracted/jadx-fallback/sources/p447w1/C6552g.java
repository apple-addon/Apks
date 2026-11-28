package p447w1;

/* JADX INFO: renamed from: w1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6552g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f80137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.lang.Boolean> f80138b;

    public C6552g(java.lang.String r1, p308oi.a<java.lang.Boolean> r2) {
            r0 = this;
            r0.<init>()
            r0.f80137a = r1
            r0.f80138b = r2
            return
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.f80137a
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p447w1.C6552g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w1.g r5 = (p447w1.C6552g) r5
            java.lang.String r1 = r5.f80137a
            java.lang.String r3 = r4.f80137a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            oi.a<java.lang.Boolean> r4 = r4.f80138b
            oi.a<java.lang.Boolean> r5 = r5.f80138b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f80137a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            oi.a<java.lang.Boolean> r1 = r1.f80138b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CustomAccessibilityAction(label="
            r0.<init>(r1)
            java.lang.String r1 = r2.f80137a
            r0.append(r1)
            java.lang.String r1 = ", action="
            r0.append(r1)
            oi.a<java.lang.Boolean> r2 = r2.f80138b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
