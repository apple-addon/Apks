package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class N<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O2.e.a<T> f19221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Boolean f19222b;

    public N(O2.e.a r2, java.lang.Boolean r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f19221a = r2
            r1.f19222b = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof Sa.N
            if (r0 != 0) goto L8
            goto L1f
        L8:
            Sa.N r3 = (Sa.N) r3
            O2.e$a<T> r0 = r3.f19221a
            O2.e$a<T> r1 = r2.f19221a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            java.lang.Boolean r2 = r2.f19222b
            java.lang.Boolean r3 = r3.f19222b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            O2.e$a<T> r0 = r1.f19221a
            java.lang.String r0 = r0.f14422a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Boolean r1 = r1.f19222b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PreferenceValue(key="
            r0.<init>(r1)
            O2.e$a<T> r1 = r2.f19221a
            r0.append(r1)
            java.lang.String r1 = ", defaultValue="
            r0.append(r1)
            java.lang.Boolean r2 = r2.f19222b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
