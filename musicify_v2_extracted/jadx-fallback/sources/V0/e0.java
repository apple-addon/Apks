package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V0.e0 f23245d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23248c;

    static {
            V0.e0 r0 = new V0.e0
            r0.<init>()
            V0.e0.f23245d = r0
            return
    }

    public /* synthetic */ e0() {
            r8 = this;
            r0 = 4278190080(0xff000000, double:2.113706745E-314)
            long r3 = F3.m.e(r0)
            r7 = 0
            r5 = 0
            r2 = r8
            r2.<init>(r3, r5, r7)
            return
    }

    public e0(long r1, long r3, float r5) {
            r0 = this;
            r0.<init>()
            r0.f23246a = r1
            r0.f23247b = r3
            r0.f23248c = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L28
        L3:
            boolean r0 = r5 instanceof V0.e0
            if (r0 != 0) goto L8
            goto L2a
        L8:
            V0.e0 r5 = (V0.e0) r5
            long r0 = r5.f23246a
            long r2 = r4.f23246a
            boolean r0 = V0.C2558y.c(r2, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            long r0 = r4.f23247b
            long r2 = r5.f23247b
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            float r4 = r4.f23248c
            float r5 = r5.f23248c
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L2a
        L28:
            r4 = 1
            return r4
        L2a:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f23246a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f23247b
            int r0 = F9.h.b(r0, r1, r2)
            float r4 = r4.f23248c
            int r4 = java.lang.Float.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shadow(color="
            r0.<init>(r1)
            long r1 = r4.f23246a
            java.lang.String r3 = ", offset="
            G4.C1135c.f(r1, r3, r0)
            long r1 = r4.f23247b
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", blurRadius="
            r0.append(r1)
            float r4 = r4.f23248c
            r1 = 41
            java.lang.String r4 = H.C1151a.e(r0, r4, r1)
            return r4
    }
}
