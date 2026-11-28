package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f82560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f82561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f82562c;

    public T(java.lang.String r2, char r3) {
            r1 = this;
            r1.<init>()
            r1.f82560a = r2
            r1.f82561b = r3
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = ""
            java.lang.String r2 = Gj.w.B(r2, r3, r0)
            r1.f82562c = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p466x0.T
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.T r5 = (p466x0.T) r5
            java.lang.String r1 = r5.f82560a
            java.lang.String r3 = r4.f82560a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            char r4 = r4.f82561b
            char r5 = r5.f82561b
            if (r4 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f82560a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            char r1 = r1.f82561b
            int r1 = java.lang.Character.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DateInputFormat(patternWithDelimiters="
            r0.<init>(r1)
            java.lang.String r1 = r2.f82560a
            r0.append(r1)
            java.lang.String r1 = ", delimiter="
            r0.append(r1)
            char r2 = r2.f82561b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
