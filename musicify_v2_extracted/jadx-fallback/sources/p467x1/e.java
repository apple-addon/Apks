package p467x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f82762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f82765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final W.C2633c.a f82766g;

    public e(long r1, long r3, long r5, long r7, long r9, float[] r11, W.C2633c.a r12) {
            r0 = this;
            r0.<init>()
            r0.f82760a = r1
            r0.f82761b = r3
            r0.f82762c = r5
            r0.f82763d = r7
            r0.f82764e = r9
            r0.f82765f = r11
            r0.f82766g = r12
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L5
            goto L65
        L5:
            r1 = 0
            if (r7 == 0) goto L66
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<x1.e> r3 = p467x1.e.class
            if (r3 == r2) goto L11
            goto L66
        L11:
            x1.e r7 = (p467x1.e) r7
            long r2 = r6.f82760a
            long r4 = r7.f82760a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1c
            goto L66
        L1c:
            long r2 = r6.f82761b
            long r4 = r7.f82761b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L25
            goto L66
        L25:
            long r2 = r6.f82764e
            long r4 = r7.f82764e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2e
            goto L66
        L2e:
            long r2 = r6.f82762c
            long r4 = r7.f82762c
            boolean r2 = O1.j.b(r2, r4)
            if (r2 != 0) goto L39
            goto L66
        L39:
            long r2 = r6.f82763d
            long r4 = r7.f82763d
            boolean r2 = O1.j.b(r2, r4)
            if (r2 != 0) goto L44
            goto L66
        L44:
            float[] r2 = r6.f82765f
            float[] r3 = r7.f82765f
            if (r2 != 0) goto L50
            if (r3 != 0) goto L4e
            r2 = r0
            goto L57
        L4e:
            r2 = r1
            goto L57
        L50:
            if (r3 != 0) goto L53
            goto L4e
        L53:
            boolean r2 = r2.equals(r3)
        L57:
            if (r2 != 0) goto L5a
            goto L66
        L5a:
            W.c$a r6 = r6.f82766g
            W.c$a r7 = r7.f82766g
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L65
            goto L66
        L65:
            return r0
        L66:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f82760a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f82761b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f82764e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f82762c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f82763d
            int r0 = F9.h.b(r0, r1, r2)
            float[] r2 = r4.f82765f
            if (r2 == 0) goto L2a
            int r2 = java.util.Arrays.hashCode(r2)
            goto L2b
        L2a:
            r2 = 0
        L2b:
            int r0 = r0 + r2
            int r0 = r0 * r1
            W.c$a r4 = r4.f82766g
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }
}
