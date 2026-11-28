package p082de;

/* JADX INFO: renamed from: de.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4928g extends p304oe.a {
    public static final android.os.Parcelable.Creator<p082de.C4928g> CREATOR = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4450m1 f56796k0 = null;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int[] f56797l0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f56798H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f56799L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f56800M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int f56801Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f56802T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f56803U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f56804V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f56805W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int f56806X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final int f56807Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int f56808Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f56809a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f56810a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f56811b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f56812b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56813c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f56814c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f56815d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f56816d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56817e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f56818e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56819f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f56820f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f56821g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f56822g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f56823h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p082de.L f56824h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f56825i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f56826j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final boolean f56827j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f56828k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f56829x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f56830y;

    /* JADX INFO: renamed from: de.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(java.lang.String r3) {
                java.lang.Class<com.google.android.gms.cast.framework.media.internal.ResourceProvider> r0 = com.google.android.gms.cast.framework.media.internal.ResourceProvider.class
                java.util.Map r1 = com.google.android.gms.cast.framework.media.internal.ResourceProvider.f52807a     // Catch: java.lang.Throwable -> L23
                java.lang.String r1 = "findResourceByName"
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> L23
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L23
                java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L23
                r1 = 0
                java.lang.Object r3 = r0.invoke(r1, r3)     // Catch: java.lang.Throwable -> L23
                java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> L23
                if (r3 != 0) goto L1e
                goto L23
            L1e:
                int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L23
                return r3
            L23:
                r3 = 0
                return r3
        }
    }

    static {
            r0 = 1
            com.google.android.gms.internal.cast.d1 r1 = com.google.android.gms.internal.cast.AbstractC4394f1.f53123b
            java.lang.String r1 = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK"
            java.lang.String r2 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            r2 = 0
            r3 = r2
        Ld:
            r4 = 2
            if (r3 >= r4) goto L17
            r4 = r1[r3]
            com.google.android.gms.internal.cast.C4442l1.a(r3, r4)
            int r3 = r3 + r0
            goto Ld
        L17:
            com.google.android.gms.internal.cast.m1 r1 = com.google.android.gms.internal.cast.AbstractC4394f1.q(r4, r1)
            p082de.C4928g.f56796k0 = r1
            int[] r0 = new int[]{r2, r0}
            p082de.C4928g.f56797l0 = r0
            de.V r0 = new de.V
            r0.<init>()
            p082de.C4928g.CREATOR = r0
            return
    }

    public C4928g(java.util.List r3, int[] r4, long r5, java.lang.String r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28, int r29, int r30, int r31, int r32, int r33, int r34, android.os.IBinder r35, boolean r36, boolean r37) {
            r2 = this;
            r0 = r35
            r2.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r3)
            r2.f56809a = r1
            int r3 = r4.length
            int[] r3 = java.util.Arrays.copyOf(r4, r3)
            r2.f56811b = r3
            r2.f56813c = r5
            r2.f56815d = r7
            r2.f56817e = r8
            r2.f56819f = r9
            r2.f56821g = r10
            r2.f56823h = r11
            r2.f56826j = r12
            r2.f56828k = r13
            r2.l = r14
            r2.f56829x = r15
            r3 = r16
            r2.f56830y = r3
            r3 = r17
            r2.f56798H = r3
            r3 = r18
            r2.f56799L = r3
            r3 = r19
            r2.f56800M = r3
            r3 = r20
            r2.f56801Q = r3
            r3 = r21
            r2.f56802T = r3
            r3 = r22
            r2.f56803U = r3
            r3 = r23
            r2.f56804V = r3
            r3 = r24
            r2.f56805W = r3
            r3 = r25
            r2.f56806X = r3
            r3 = r26
            r2.f56807Y = r3
            r3 = r27
            r2.f56808Z = r3
            r3 = r28
            r2.f56810a0 = r3
            r3 = r29
            r2.f56812b0 = r3
            r3 = r30
            r2.f56814c0 = r3
            r3 = r31
            r2.f56816d0 = r3
            r3 = r32
            r2.f56818e0 = r3
            r3 = r33
            r2.f56820f0 = r3
            r3 = r34
            r2.f56822g0 = r3
            r3 = r36
            r2.f56825i0 = r3
            r3 = r37
            r2.f56827j0 = r3
            if (r0 != 0) goto L7f
            r3 = 0
            goto L93
        L7f:
            java.lang.String r3 = "com.google.android.gms.cast.framework.media.INotificationActionsProvider"
            android.os.IInterface r4 = r0.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p082de.L
            if (r5 == 0) goto L8d
            r3 = r4
            de.L r3 = (p082de.L) r3
            goto L93
        L8d:
            de.K r4 = new de.K
            r4.<init>(r0, r3)
            r3 = r4
        L93:
            r2.f56824h0 = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            java.util.ArrayList r0 = r4.f56809a
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.t(r5, r1, r0)
            int[] r0 = r4.f56811b
            int r1 = r0.length
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.n(r5, r1, r0)
            r0 = 4
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f56813c
            r5.writeLong(r2)
            r2 = 5
            java.lang.String r3 = r4.f56815d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r3)
            r2 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            int r2 = r4.f56817e
            r5.writeInt(r2)
            r2 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            int r2 = r4.f56819f
            r5.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56821g
            r5.writeInt(r1)
            r1 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56823h
            r5.writeInt(r1)
            r1 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56826j
            r5.writeInt(r1)
            r1 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56828k
            r5.writeInt(r1)
            r1 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.l
            r5.writeInt(r1)
            r1 = 13
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56829x
            r5.writeInt(r1)
            r1 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56830y
            r5.writeInt(r1)
            r1 = 15
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56798H
            r5.writeInt(r1)
            r1 = 16
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56799L
            r5.writeInt(r1)
            r1 = 17
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56800M
            r5.writeInt(r1)
            r1 = 18
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56801Q
            r5.writeInt(r1)
            r1 = 19
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56802T
            r5.writeInt(r1)
            r1 = 20
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56803U
            r5.writeInt(r1)
            r1 = 21
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56804V
            r5.writeInt(r1)
            r1 = 22
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56805W
            r5.writeInt(r1)
            r1 = 23
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56806X
            r5.writeInt(r1)
            r1 = 24
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56807Y
            r5.writeInt(r1)
            r1 = 25
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56808Z
            r5.writeInt(r1)
            r1 = 26
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56810a0
            r5.writeInt(r1)
            r1 = 27
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56812b0
            r5.writeInt(r1)
            r1 = 28
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56814c0
            r5.writeInt(r1)
            r1 = 29
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56816d0
            r5.writeInt(r1)
            r1 = 30
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56818e0
            r5.writeInt(r1)
            r1 = 31
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56820f0
            r5.writeInt(r1)
            r1 = 32
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            int r1 = r4.f56822g0
            r5.writeInt(r1)
            de.L r1 = r4.f56824h0
            if (r1 != 0) goto L138
            r1 = 0
            goto L13c
        L138:
            android.os.IBinder r1 = r1.asBinder()
        L13c:
            r2 = 33
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r2, r1)
            r1 = 34
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            boolean r1 = r4.f56825i0
            r5.writeInt(r1)
            r1 = 35
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            boolean r4 = r4.f56827j0
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
