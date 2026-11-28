package p294o4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public class a implements z3.z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f66835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f66836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f66837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f66839e;

    public a(long r1, long r3, long r5, long r7, long r9) {
            r0 = this;
            r0.<init>()
            r0.f66835a = r1
            r0.f66836b = r3
            r0.f66837c = r5
            r0.f66838d = r7
            r0.f66839e = r9
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3d
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L12
            goto L3d
        L12:
            o4.a r7 = (p294o4.a) r7
            long r2 = r6.f66835a
            long r4 = r7.f66835a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long r2 = r6.f66836b
            long r4 = r7.f66836b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long r2 = r6.f66837c
            long r4 = r7.f66837c
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long r2 = r6.f66838d
            long r4 = r7.f66838d
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L3d
            long r2 = r6.f66839e
            long r6 = r7.f66839e
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L3d
            return r0
        L3d:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            long r0 = r4.f66835a
            int r0 = Yf.c.b(r0)
            int r0 = r0 + 527
            int r0 = r0 * 31
            long r1 = r4.f66836b
            int r1 = Yf.c.b(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f66837c
            int r0 = Yf.c.b(r2)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r4.f66838d
            int r1 = Yf.c.b(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            long r2 = r4.f66839e
            int r4 = Yf.c.b(r2)
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Motion photo metadata: photoStartPosition="
            r0.<init>(r1)
            long r1 = r3.f66835a
            r0.append(r1)
            java.lang.String r1 = ", photoSize="
            r0.append(r1)
            long r1 = r3.f66836b
            r0.append(r1)
            java.lang.String r1 = ", photoPresentationTimestampUs="
            r0.append(r1)
            long r1 = r3.f66837c
            r0.append(r1)
            java.lang.String r1 = ", videoStartPosition="
            r0.append(r1)
            long r1 = r3.f66838d
            r0.append(r1)
            java.lang.String r1 = ", videoSize="
            r0.append(r1)
            long r1 = r3.f66839e
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
