package I3;

/* JADX INFO: renamed from: I3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1290k extends p509z3.D {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f7092H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final R3.InterfaceC1871v.b f7093L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f7094M;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f7095k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f7096x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p509z3.r f7097y;

    public C1290k(int r11, java.lang.Exception r12, int r13) {
            r10 = this;
            r6 = 0
            r7 = 4
            r4 = 0
            r5 = -1
            r8 = 0
            r9 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public C1290k(int r14, java.lang.Exception r15, int r16, java.lang.String r17, int r18, p509z3.r r19, int r20, R3.InterfaceC1871v.b r21, boolean r22) {
            r13 = this;
            r8 = r20
            if (r14 == 0) goto L63
            r0 = 3
            r1 = 1
            if (r14 == r1) goto L16
            if (r14 == r0) goto L13
            java.lang.String r0 = "Unexpected runtime error"
        Lc:
            r5 = r17
            r6 = r18
            r7 = r19
            goto L6b
        L13:
            java.lang.String r0 = "Remote error"
            goto Lc
        L16:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = r17
            r2.append(r5)
            java.lang.String r3 = " error, index="
            r2.append(r3)
            r6 = r18
            r2.append(r6)
            java.lang.String r3 = ", format="
            r2.append(r3)
            r7 = r19
            r2.append(r7)
            java.lang.String r3 = ", format_supported="
            r2.append(r3)
            int r3 = C3.d0.f1720a
            if (r8 == 0) goto L59
            if (r8 == r1) goto L56
            r1 = 2
            if (r8 == r1) goto L53
            if (r8 == r0) goto L50
            r0 = 4
            if (r8 != r0) goto L4a
            java.lang.String r0 = "YES"
            goto L5b
        L4a:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>()
            throw r13
        L50:
            java.lang.String r0 = "NO_EXCEEDS_CAPABILITIES"
            goto L5b
        L53:
            java.lang.String r0 = "NO_UNSUPPORTED_DRM"
            goto L5b
        L56:
            java.lang.String r0 = "NO_UNSUPPORTED_SUBTYPE"
            goto L5b
        L59:
            java.lang.String r0 = "NO"
        L5b:
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L6b
        L63:
            r5 = r17
            r6 = r18
            r7 = r19
            java.lang.String r0 = "Source error"
        L6b:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L78
            java.lang.String r1 = ": null"
            java.lang.String r0 = A.c.d(r0, r1)
        L78:
            r1 = r0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r4 = r14
            r2 = r15
            r3 = r16
            r9 = r21
            r12 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
    }

    public C1290k(java.lang.String r9, java.lang.Throwable r10, int r11, int r12, java.lang.String r13, int r14, p509z3.r r15, int r16, R3.InterfaceC1871v.b r17, long r18, boolean r20) {
            r8 = this;
            r0 = r20
            android.os.Bundle r5 = android.os.Bundle.EMPTY
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r18
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 0
            r11 = 1
            if (r0 == 0) goto L16
            if (r12 != r11) goto L14
            goto L16
        L14:
            r2 = r9
            goto L17
        L16:
            r2 = r11
        L17:
            F3.m.n(r2)
            if (r10 != 0) goto L1f
            r10 = 3
            if (r12 != r10) goto L20
        L1f:
            r9 = r11
        L20:
            F3.m.n(r9)
            r8.f7095k = r12
            r8.l = r13
            r8.f7096x = r14
            r8.f7097y = r15
            r9 = r16
            r8.f7092H = r9
            r9 = r17
            r8.f7093L = r9
            r8.f7094M = r0
            return
    }

    @Override // p509z3.D
    public final boolean a(p509z3.D r3) {
            r2 = this;
            boolean r0 = super.a(r3)
            if (r0 != 0) goto L7
            goto L43
        L7:
            int r0 = C3.d0.f1720a
            I3.k r3 = (I3.C1290k) r3
            int r0 = r3.f7095k
            int r1 = r2.f7095k
            if (r1 != r0) goto L43
            java.lang.String r0 = r2.l
            java.lang.String r1 = r3.l
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L43
            int r0 = r2.f7096x
            int r1 = r3.f7096x
            if (r0 != r1) goto L43
            z3.r r0 = r2.f7097y
            z3.r r1 = r3.f7097y
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L43
            int r0 = r2.f7092H
            int r1 = r3.f7092H
            if (r0 != r1) goto L43
            R3.v$b r0 = r2.f7093L
            R3.v$b r1 = r3.f7093L
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L43
            boolean r2 = r2.f7094M
            boolean r3 = r3.f7094M
            if (r2 != r3) goto L43
            r2 = 1
            return r2
        L43:
            r2 = 0
            return r2
    }

    public final I3.C1290k b(R3.InterfaceC1871v.b r14) {
            r13 = this;
            I3.k r0 = new I3.k
            java.lang.String r1 = r13.getMessage()
            int r2 = C3.d0.f1720a
            java.lang.Throwable r2 = r13.getCause()
            z3.r r7 = r13.f7097y
            int r8 = r13.f7092H
            int r3 = r13.f86448a
            int r4 = r13.f7095k
            java.lang.String r5 = r13.l
            int r6 = r13.f7096x
            long r10 = r13.f86449b
            boolean r12 = r13.f7094M
            r9 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return r0
    }
}
