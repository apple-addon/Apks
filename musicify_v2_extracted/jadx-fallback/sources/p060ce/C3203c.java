package p060ce;

/* JADX INFO: renamed from: ce.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3203c extends p304oe.a {
    public static final android.os.Parcelable.Creator<p060ce.C3203c> CREATOR = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final p060ce.O f37236U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final p060ce.Q f37237V = null;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final p082de.C4922a f37238W = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f37239H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p060ce.O f37240L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p060ce.Q f37241M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f37242Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final boolean f37243T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f37244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f37245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p038be.C3119h f37247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p082de.C4922a f37249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f37251h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f37253k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.ArrayList f37254x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f37255y;

    static {
            ce.O r0 = new ce.O
            r1 = 0
            r0.<init>(r1)
            p060ce.C3203c.f37236U = r0
            ce.Q r0 = new ce.Q
            r0.<init>(r1)
            p060ce.C3203c.f37237V = r0
            com.google.android.gms.internal.cast.m1 r3 = p082de.C4928g.f56796k0
            int[] r4 = p082de.C4928g.f56797l0
            java.lang.String r0 = "smallIconDrawableResId"
            int r8 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "stopLiveStreamDrawableResId"
            int r9 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "pauseDrawableResId"
            int r10 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "playDrawableResId"
            int r11 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "skipNextDrawableResId"
            int r12 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "skipPrevDrawableResId"
            int r13 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forwardDrawableResId"
            int r14 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forward10DrawableResId"
            int r15 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forward30DrawableResId"
            int r16 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewindDrawableResId"
            int r17 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewind10DrawableResId"
            int r18 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewind30DrawableResId"
            int r19 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "disconnectDrawableResId"
            int r20 = p082de.C4928g.a.a(r0)
            de.g r2 = new de.g
            java.lang.String r0 = "notificationImageSizeDimenResId"
            int r21 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "castingToDeviceStringResId"
            int r22 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "stopLiveStreamStringResId"
            int r23 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "pauseStringResId"
            int r24 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "playStringResId"
            int r25 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "skipNextStringResId"
            int r26 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "skipPrevStringResId"
            int r27 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forwardStringResId"
            int r28 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forward10StringResId"
            int r29 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "forward30StringResId"
            int r30 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewindStringResId"
            int r31 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewind10StringResId"
            int r32 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "rewind30StringResId"
            int r33 = p082de.C4928g.a.a(r0)
            java.lang.String r0 = "disconnectStringResId"
            int r34 = p082de.C4928g.a.a(r0)
            r7 = 0
            r35 = 0
            r5 = 10000(0x2710, double:4.9407E-320)
            r36 = 0
            r37 = 0
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37)
            de.a r38 = new de.a
            r43 = 0
            r44 = 0
            java.lang.String r39 = "com.google.android.gms.cast.framework.media.MediaIntentReceiver"
            r40 = 0
            r41 = 0
            r42 = 0
            r38.<init>(r39, r40, r41, r42, r43, r44)
            p060ce.C3203c.f37238W = r38
            ce.T r0 = new ce.T
            r0.<init>()
            p060ce.C3203c.CREATOR = r0
            return
    }

    public C3203c(java.lang.String r3, java.util.ArrayList r4, boolean r5, p038be.C3119h r6, boolean r7, p082de.C4922a r8, boolean r9, double r10, boolean r12, boolean r13, boolean r14, java.util.ArrayList r15, boolean r16, boolean r17, p060ce.O r18, p060ce.Q r19, boolean r20, boolean r21) {
            r2 = this;
            r2.<init>()
            r0 = 1
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r0 != r1) goto Lc
            java.lang.String r3 = ""
        Lc:
            r2.f37244a = r3
            if (r4 != 0) goto L12
            r3 = 0
            goto L16
        L12:
            int r3 = r4.size()
        L16:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r3)
            r2.f37245b = r0
            if (r3 <= 0) goto L22
            r0.addAll(r4)
        L22:
            r2.f37246c = r5
            if (r6 != 0) goto L2b
            be.h r6 = new be.h
            r6.<init>()
        L2b:
            r2.f37247d = r6
            r2.f37248e = r7
            r2.f37249f = r8
            r2.f37250g = r9
            r2.f37251h = r10
            r2.f37252j = r12
            r2.f37253k = r13
            r2.l = r14
            r2.f37254x = r15
            r3 = r16
            r2.f37255y = r3
            r3 = r17
            r2.f37239H = r3
            r3 = r18
            r2.f37240L = r3
            r3 = r19
            r2.f37241M = r3
            r3 = r20
            r2.f37242Q = r3
            r3 = r21
            r2.f37243T = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            java.lang.String r1 = r4.f37244a
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r1)
            java.util.ArrayList r1 = r4.f37245b
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r2 = 3
            com.google.android.gms.internal.measurement.C4609h0.t(r5, r2, r1)
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r1)
            boolean r2 = r4.f37246c
            r5.writeInt(r2)
            r2 = 5
            be.h r3 = r4.f37247d
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r2 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f37248e
            r5.writeInt(r2)
            r2 = 7
            de.a r3 = r4.f37249f
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r2 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r3 = r4.f37250g
            r5.writeInt(r3)
            r3 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r3, r2)
            double r2 = r4.f37251h
            r5.writeDouble(r2)
            r2 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f37252j
            r5.writeInt(r2)
            r2 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f37253k
            r5.writeInt(r2)
            r2 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.l
            r5.writeInt(r2)
            java.util.ArrayList r2 = r4.f37254x
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r3 = 13
            com.google.android.gms.internal.measurement.C4609h0.t(r5, r3, r2)
            r2 = 14
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f37255y
            r5.writeInt(r2)
            r2 = 15
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            r2 = 0
            r5.writeInt(r2)
            r2 = 16
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r1)
            boolean r2 = r4.f37239H
            r5.writeInt(r2)
            r2 = 17
            ce.O r3 = r4.f37240L
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r2 = 18
            ce.Q r3 = r4.f37241M
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r3, r6)
            r6 = 19
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            boolean r6 = r4.f37242Q
            r5.writeInt(r6)
            r6 = 20
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r1)
            boolean r4 = r4.f37243T
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
