package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X2.s f27687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X2.s f27688b;

    public V() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r1)
            return
    }

    public /* synthetic */ V(X2.s r2, int r3) {
            r1 = this;
            X2.s$a r0 = X2.s.a.f25535a
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = r0
        L7:
            r1.<init>(r0, r2)
            return
    }

    public V(X2.s r1, X2.s r2) {
            r0 = this;
            r0.<init>()
            r0.f27687a = r1
            r0.f27688b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Z2.V
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.V r5 = (Z2.V) r5
            X2.s r1 = r5.f27687a
            X2.s r3 = r4.f27687a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            X2.s r4 = r4.f27688b
            X2.s r5 = r5.f27688b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            X2.s r0 = r1.f27687a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            X2.s r1 = r1.f27688b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExtractedSizeAndCornerModifiers(sizeAndCornerModifiers="
            r0.<init>(r1)
            X2.s r1 = r2.f27687a
            r0.append(r1)
            java.lang.String r1 = ", nonSizeOrCornerModifiers="
            r0.append(r1)
            X2.s r2 = r2.f27688b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
