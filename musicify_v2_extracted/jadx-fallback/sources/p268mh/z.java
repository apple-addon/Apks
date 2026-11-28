package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p268mh.z f65619d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f65620e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f65621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V0.AbstractC2555v f65623c;

    static {
            mh.z r0 = new mh.z
            long r1 = V0.C2558y.f23311i
            r3 = 0
            r4 = 3
            r0.<init>(r1, r4, r3)
            p268mh.z.f65619d = r0
            p268mh.z.f65620e = r4
            return
    }

    public z(long r3) {
            r2 = this;
            r0 = 0
            int r1 = p268mh.z.f65620e
            r2.<init>(r3, r1, r0)
            return
    }

    public z(long r1, int r3, V0.AbstractC2555v r4) {
            r0 = this;
            r0.<init>()
            r0.f65621a = r1
            r0.f65622b = r3
            r0.f65623c = r4
            return
    }

    public final boolean a() {
            r4 = this;
            long r0 = r4.f65621a
            r2 = 16
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L9
            goto Ld
        L9:
            V0.v r4 = r4.f65623c
            if (r4 == 0) goto Lf
        Ld:
            r4 = 1
            return r4
        Lf:
            r4 = 0
            return r4
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p268mh.z
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mh.z r8 = (p268mh.z) r8
            long r3 = r8.f65621a
            long r5 = r7.f65621a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r7.f65622b
            int r3 = r8.f65622b
            if (r1 != r3) goto L29
            V0.v r7 = r7.f65623c
            V0.v r8 = r8.f65623c
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L28
            return r2
        L28:
            return r0
        L29:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r3.f65621a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f65622b
            int r0 = I.W.a(r2, r0, r1)
            V0.v r3 = r3.f65623c
            if (r3 != 0) goto L17
            r3 = 0
            goto L1b
        L17:
            int r3 = r3.hashCode()
        L1b:
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f65621a
            java.lang.String r0 = V0.C2558y.i(r0)
            int r1 = r5.f65622b
            java.lang.String r1 = V0.C2551q.b(r1)
            java.lang.String r2 = "HazeTint(color="
            java.lang.String r3 = ", blendMode="
            java.lang.String r4 = ", brush="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            V0.v r5 = r5.f65623c
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
