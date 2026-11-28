package com.google.android.gms.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CastDevice extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.cast.CastDevice> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f52741H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final byte[] f52742L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final java.lang.String f52743M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final boolean f52744Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p146ge.C4995d f52745T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.lang.Integer f52746U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final java.lang.Boolean f52747V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final android.net.Network f52748W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f52750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.net.InetAddress f52751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f52752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f52753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f52754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f52755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.List f52756h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p146ge.D f52757j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f52758k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.String f52759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f52760y;

    static {
            be.l0 r0 = new be.l0
            r0.<init>()
            com.google.android.gms.cast.CastDevice.CREATOR = r0
            return
    }

    public CastDevice(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, java.util.ArrayList r9, int r10, int r11, java.lang.String r12, java.lang.String r13, int r14, java.lang.String r15, byte[] r16, java.lang.String r17, boolean r18, p146ge.C4995d r19, java.lang.Integer r20, java.lang.Boolean r21, android.net.Network r22) {
            r2 = this;
            r2.<init>()
            java.lang.String r1 = ""
            if (r3 != 0) goto L8
            r3 = r1
        L8:
            r2.f52749a = r3
            if (r4 != 0) goto Ld
            r4 = r1
        Ld:
            r2.f52750b = r4
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L3c
            java.net.InetAddress r3 = java.net.InetAddress.getByName(r4)     // Catch: java.net.UnknownHostException -> L1c
            r2.f52751c = r3     // Catch: java.net.UnknownHostException -> L1c
            goto L3c
        L1c:
            r0 = move-exception
            r3 = r0
            java.lang.String r4 = r2.f52750b
            java.lang.String r3 = r3.getMessage()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            int r4 = r4.length()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            int r4 = r4 + 48
            int r3 = r3.length()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r4 = r4 + r3
            r0.<init>(r4)
        L3c:
            if (r5 != 0) goto L3f
            r5 = r1
        L3f:
            r2.f52752d = r5
            if (r6 != 0) goto L44
            r6 = r1
        L44:
            r2.f52753e = r6
            if (r7 != 0) goto L49
            r7 = r1
        L49:
            r2.f52754f = r7
            r2.f52755g = r8
            if (r9 != 0) goto L54
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
        L54:
            r2.f52756h = r9
            r2.f52758k = r11
            if (r12 != 0) goto L5b
            r12 = r1
        L5b:
            r2.l = r12
            r2.f52759x = r13
            r2.f52760y = r14
            r2.f52741H = r15
            r3 = r16
            r2.f52742L = r3
            r3 = r17
            r2.f52743M = r3
            r3 = r18
            r2.f52744Q = r3
            r3 = r19
            r2.f52745T = r3
            r3 = r20
            r2.f52746U = r3
            r3 = r21
            r2.f52747V = r3
            r3 = r22
            r2.f52748W = r3
            ge.D r3 = new ge.D
            r3.<init>(r10)
            r2.f52757j = r3
            return
    }

    public static com.google.android.gms.cast.CastDevice a0(android.os.Bundle r1) {
            if (r1 != 0) goto L3
            goto L17
        L3:
            java.lang.Class<com.google.android.gms.cast.CastDevice> r0 = com.google.android.gms.cast.CastDevice.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            if (r0 == 0) goto L17
            r1.setClassLoader(r0)
            java.lang.String r0 = "com.google.android.gms.cast.EXTRA_CAST_DEVICE"
            android.os.Parcelable r1 = r1.getParcelable(r0)
            com.google.android.gms.cast.CastDevice r1 = (com.google.android.gms.cast.CastDevice) r1
            return r1
        L17:
            r1 = 0
            return r1
    }

    public final p146ge.C4995d b0() {
            r12 = this;
            ge.d r0 = r12.f52745T
            if (r0 != 0) goto L1c
            ge.D r12 = r12.f52757j
            boolean r12 = r12.c()
            if (r12 == 0) goto L1c
            ge.d r1 = new ge.d
            r8 = 0
            r9 = 0
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 0
            r11 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r1
        L1c:
            return r0
    }

    public final int d0() {
            r1 = this;
            r0 = 64
            ge.D r1 = r1.f52757j
            boolean r0 = r1.a(r0)
            if (r0 != 0) goto L24
            boolean r0 = r1.b()
            if (r0 != 0) goto L22
            boolean r0 = r1.c()
            if (r0 == 0) goto L18
            r1 = 5
            return r1
        L18:
            r0 = 1
            boolean r1 = r1.a(r0)
            if (r1 == 0) goto L21
            r1 = 2
            return r1
        L21:
            return r0
        L22:
            r1 = 3
            return r1
        L24:
            r1 = 4
            return r1
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r9 != r8) goto L4
            return r0
        L4:
            boolean r1 = r9 instanceof com.google.android.gms.cast.CastDevice
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.gms.cast.CastDevice r9 = (com.google.android.gms.cast.CastDevice) r9
            java.lang.String r1 = r8.f52749a
            if (r1 != 0) goto L16
            java.lang.String r8 = r9.f52749a
            if (r8 != 0) goto L15
            return r0
        L15:
            return r2
        L16:
            java.lang.String r3 = r9.f52749a
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            java.net.InetAddress r1 = r8.f52751c
            java.net.InetAddress r3 = r9.f52751c
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            java.lang.String r1 = r8.f52753e
            java.lang.String r3 = r9.f52753e
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            java.lang.String r1 = r8.f52752d
            java.lang.String r3 = r9.f52752d
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            java.lang.String r1 = r8.f52754f
            java.lang.String r3 = r9.f52754f
            boolean r4 = p146ge.C4992a.d(r1, r3)
            if (r4 == 0) goto Lf0
            int r4 = r9.f52755g
            int r5 = r8.f52755g
            if (r5 != r4) goto Lf0
            java.util.List r6 = r8.f52756h
            java.util.List r7 = r9.f52756h
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            ge.D r6 = r8.f52757j
            int r6 = r6.f58725a
            ge.D r7 = r9.f52757j
            int r7 = r7.f58725a
            if (r6 != r7) goto Lf0
            int r6 = r8.f52758k
            int r7 = r9.f52758k
            if (r6 != r7) goto Lf0
            java.lang.String r6 = r8.l
            java.lang.String r7 = r9.l
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            int r6 = r8.f52760y
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r7 = r9.f52760y
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            java.lang.String r6 = r8.f52741H
            java.lang.String r7 = r9.f52741H
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            java.lang.String r6 = r8.f52759x
            java.lang.String r7 = r9.f52759x
            boolean r6 = p146ge.C4992a.d(r6, r7)
            if (r6 == 0) goto Lf0
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            if (r5 != r4) goto Lf0
            byte[] r1 = r9.f52742L
            byte[] r3 = r8.f52742L
            if (r3 != 0) goto La6
            if (r1 == 0) goto Lac
        La6:
            boolean r1 = java.util.Arrays.equals(r3, r1)
            if (r1 == 0) goto Lf0
        Lac:
            java.lang.String r1 = r8.f52743M
            java.lang.String r3 = r9.f52743M
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            boolean r1 = r8.f52744Q
            boolean r3 = r9.f52744Q
            if (r1 != r3) goto Lf0
            ge.d r1 = r8.b0()
            ge.d r3 = r9.b0()
            boolean r1 = p146ge.C4992a.d(r1, r3)
            if (r1 == 0) goto Lf0
            boolean r1 = r8.f0()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            boolean r3 = r9.f0()
            if (r3 == 0) goto Le4
            android.net.Network r8 = r8.f52748W
            android.net.Network r9 = r9.f52748W
            boolean r8 = p146ge.C4992a.d(r8, r9)
            if (r8 == 0) goto Le4
            r8 = r0
            goto Le5
        Le4:
            r8 = r2
        Le5:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            boolean r8 = p146ge.C4992a.d(r1, r8)
            if (r8 == 0) goto Lf0
            return r0
        Lf0:
            return r2
    }

    public final boolean f0() {
            r1 = this;
            java.lang.Boolean r0 = r1.f52747V
            if (r0 == 0) goto L9
            boolean r1 = r0.booleanValue()
            return r1
        L9:
            r0 = -1
            int r1 = r1.f52758k
            if (r1 == r0) goto L14
            r1 = r1 & 2
            if (r1 <= 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f52749a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            r0 = 64
            ge.D r1 = r6.f52757j
            boolean r0 = r1.a(r0)
            if (r0 == 0) goto Ld
            java.lang.String r0 = "[dynamic group]"
            goto L21
        Ld:
            boolean r0 = r1.b()
            if (r0 == 0) goto L16
            java.lang.String r0 = "[static group]"
            goto L21
        L16:
            boolean r0 = r1.c()
            if (r0 == 0) goto L1f
            java.lang.String r0 = "[speaker pair]"
            goto L21
        L1f:
            java.lang.String r0 = ""
        L21:
            r2 = 262144(0x40000, float:3.67342E-40)
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L2f
            java.lang.String r1 = "[cast connect]"
            java.lang.String r0 = r0.concat(r1)
        L2f:
            java.util.Locale r1 = java.util.Locale.ROOT
            java.util.regex.Pattern r2 = p146ge.C4992a.f58768a
            java.lang.String r2 = r6.f52752d
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L6d
            int r3 = r2.length()
            r4 = 2
            if (r3 > r4) goto L4a
            if (r3 != r4) goto L47
            java.lang.String r2 = "xx"
            goto L6d
        L47:
            java.lang.String r2 = "x"
            goto L6d
        L4a:
            r4 = 0
            char r4 = r2.charAt(r4)
            int r5 = r3 + (-1)
            char r2 = r2.charAt(r5)
            java.lang.Character r4 = java.lang.Character.valueOf(r4)
            int r3 = r3 + (-2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r3, r2}
            java.lang.String r3 = "%c%d%c"
            java.lang.String r2 = java.lang.String.format(r1, r3, r2)
        L6d:
            java.lang.String r1 = "\""
            java.lang.String r3 = "\" ("
            java.lang.StringBuilder r1 = H.C1151a.h(r1, r2, r3)
            java.lang.String r6 = r6.f52749a
            java.lang.String r2 = ") "
            java.lang.String r6 = F9.k.c(r1, r6, r2, r0)
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 2
            java.lang.String r2 = r4.f52749a
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            r1 = 3
            java.lang.String r2 = r4.f52750b
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            java.lang.String r1 = r4.f52752d
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r1)
            r1 = 5
            java.lang.String r3 = r4.f52753e
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 6
            java.lang.String r3 = r4.f52754f
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f52755g
            r5.writeInt(r1)
            java.util.List r1 = r4.f52756h
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r3 = 8
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r3, r1)
            ge.D r1 = r4.f52757j
            int r1 = r1.f58725a
            r3 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r3, r2)
            r5.writeInt(r1)
            r1 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f52758k
            r5.writeInt(r1)
            r1 = 11
            java.lang.String r3 = r4.l
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 12
            java.lang.String r3 = r4.f52759x
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 13
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f52760y
            r5.writeInt(r1)
            r1 = 14
            java.lang.String r3 = r4.f52741H
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 15
            byte[] r3 = r4.f52742L
            com.google.android.gms.internal.measurement.C4609h0.l(r5, r1, r3)
            r1 = 16
            java.lang.String r3 = r4.f52743M
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 17
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            boolean r1 = r4.f52744Q
            r5.writeInt(r1)
            r1 = 18
            ge.d r2 = r4.b0()
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r2, r6)
            r1 = 19
            java.lang.Integer r2 = r4.f52746U
            com.google.android.gms.internal.measurement.C4609h0.p(r5, r1, r2)
            boolean r1 = r4.f0()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 20
            com.google.android.gms.internal.measurement.C4609h0.j(r5, r2, r1)
            r1 = 21
            android.net.Network r4 = r4.f52748W
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r4, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
