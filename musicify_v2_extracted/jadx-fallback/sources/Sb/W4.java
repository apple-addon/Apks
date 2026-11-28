package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sb.C2214i5 f19923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sb.C2200g5 f19924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19925c;

    public W4(Sb.C2214i5 r4, int r5) {
            r3 = this;
            Sb.g5 r0 = new Sb.g5
            r1 = 63
            r2 = 0
            r0.<init>(r1, r2, r2)
            java.lang.String r1 = "stateHolder"
            kotlin.jvm.internal.l.g(r4, r1)
            r3.<init>()
            r3.f19923a = r4
            r3.f19924b = r0
            r3.f19925c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sb.W4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.W4 r5 = (Sb.W4) r5
            Sb.i5 r1 = r5.f19923a
            Sb.i5 r3 = r4.f19923a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Sb.g5 r1 = r4.f19924b
            Sb.g5 r3 = r5.f19924b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r4 = r4.f19925c
            int r5 = r5.f19925c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            Sb.i5 r0 = r2.f19923a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Sb.g5 r1 = r2.f19924b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r2 = r2.f19925c
            int r2 = java.lang.Integer.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackActionButtonConfig(stateHolder="
            r0.<init>(r1)
            Sb.i5 r1 = r2.f19923a
            r0.append(r1)
            java.lang.String r1 = ", mode="
            r0.append(r1)
            Sb.g5 r1 = r2.f19924b
            r0.append(r1)
            java.lang.String r1 = ", contentType="
            r0.append(r1)
            int r2 = r2.f19925c
            java.lang.String r1 = ")"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
