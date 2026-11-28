package p378s7;

/* JADX INFO: renamed from: s7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6283b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f75346g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f75347h = 0.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f75352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f75353f;

    static {
            r0 = 4604930618986332160(0x3fe8000000000000, double:0.75)
            float r0 = (float) r0
            p378s7.C6283b.f75346g = r0
            r0 = 20
            float r0 = (float) r0
            p378s7.C6283b.f75347h = r0
            return
    }

    public C6283b(long r1, long r3, long r5, int r7, long r8, long r10) {
            r0 = this;
            r0.<init>()
            r0.f75348a = r1
            r0.f75349b = r3
            r0.f75350c = r5
            r0.f75351d = r7
            r0.f75352e = r8
            r0.f75353f = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L59
        L3:
            boolean r0 = r5 instanceof p378s7.C6283b
            if (r0 != 0) goto L8
            goto L5b
        L8:
            s7.b r5 = (p378s7.C6283b) r5
            long r0 = r5.f75348a
            long r2 = r4.f75348a
            boolean r0 = V0.C2558y.c(r2, r0)
            if (r0 != 0) goto L15
            goto L5b
        L15:
            long r0 = r4.f75349b
            long r2 = r5.f75349b
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L20
            goto L5b
        L20:
            long r0 = r4.f75350c
            long r2 = r5.f75350c
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L2b
            goto L5b
        L2b:
            float r0 = p378s7.C6283b.f75346g
            boolean r0 = O1.f.e(r0, r0)
            if (r0 != 0) goto L34
            goto L5b
        L34:
            int r0 = r4.f75351d
            int r1 = r5.f75351d
            if (r0 != r1) goto L5b
            float r0 = p378s7.C6283b.f75347h
            boolean r0 = O1.f.e(r0, r0)
            if (r0 != 0) goto L43
            goto L5b
        L43:
            long r0 = r4.f75352e
            long r2 = r5.f75352e
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L4e
            goto L5b
        L4e:
            long r0 = r4.f75353f
            long r4 = r5.f75353f
            boolean r4 = V0.C2558y.c(r0, r4)
            if (r4 != 0) goto L59
            goto L5b
        L59:
            r4 = 1
            return r4
        L5b:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f75348a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f75349b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f75350c
            int r0 = F9.h.b(r0, r1, r2)
            float r2 = p378s7.C6283b.f75346g
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = r4.f75351d
            int r0 = I.W.a(r2, r0, r1)
            float r2 = p378s7.C6283b.f75347h
            int r0 = F9.g.b(r2, r0, r1)
            long r2 = r4.f75352e
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f75353f
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r10 = this;
            long r0 = r10.f75348a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r10.f75349b
            java.lang.String r1 = V0.C2558y.i(r1)
            long r2 = r10.f75350c
            java.lang.String r2 = V0.C2558y.i(r2)
            float r3 = p378s7.C6283b.f75346g
            java.lang.String r3 = O1.f.g(r3)
            int r4 = r10.f75351d
            java.lang.String r4 = V0.C2551q.b(r4)
            float r5 = p378s7.C6283b.f75347h
            java.lang.String r5 = O1.f.g(r5)
            long r6 = r10.f75352e
            java.lang.String r6 = V0.C2558y.i(r6)
            long r7 = r10.f75353f
            java.lang.String r10 = V0.C2558y.i(r7)
            java.lang.String r7 = "CollectionActionButtonStyle(baseFillColor="
            java.lang.String r8 = ", topFillColor="
            java.lang.String r9 = ", strokeColor="
            java.lang.StringBuilder r0 = A6.m.b(r7, r0, r8, r1, r9)
            java.lang.String r1 = ", strokeWidth="
            java.lang.String r7 = ", blendMode="
            G4.A.c(r0, r2, r1, r3, r7)
            java.lang.String r1 = ", blurRadius="
            java.lang.String r2 = ", contentTintColor="
            G4.A.c(r0, r4, r1, r5, r2)
            java.lang.String r1 = ", contentTrackColor="
            java.lang.String r2 = ")"
            java.lang.String r10 = I3.C1283d.e(r0, r6, r1, r10, r2)
            return r10
    }
}
