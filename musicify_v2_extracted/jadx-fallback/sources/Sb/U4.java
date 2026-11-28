package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p268mh.C5525w f19858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19859b;

    public U4(p268mh.C5525w r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f19858a = r1
            r0.f19859b = r2
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof Sb.U4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.U4 r6 = (Sb.U4) r6
            mh.w r1 = r6.f19858a
            mh.w r3 = r5.f19858a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r5.f19859b
            long r5 = r6.f19859b
            boolean r5 = V0.C2558y.c(r3, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            mh.w r0 = r3.f19858a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = V0.C2558y.f23312j
            long r1 = r3.f19859b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            long r0 = r3.f19859b
            java.lang.String r0 = V0.C2558y.i(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "TooltipGlass(hazeState="
            r1.<init>(r2)
            mh.w r3 = r3.f19858a
            r1.append(r3)
            java.lang.String r3 = ", baseTint="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
