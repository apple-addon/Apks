package p146ge;

/* JADX INFO: renamed from: ge.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4995d extends p304oe.a {
    public static final android.os.Parcelable.Creator<p146ge.C4995d> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f58776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f58777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f58778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f58779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f58780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f58781h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f58782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f58783k;

    static {
            ge.e r0 = new ge.e
            r0.<init>()
            p146ge.C4995d.CREATOR = r0
            return
    }

    public C4995d(int r1, boolean r2, boolean r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, boolean r10) {
            r0 = this;
            r0.<init>()
            r0.f58774a = r1
            r0.f58775b = r2
            r0.f58776c = r3
            r0.f58777d = r4
            r0.f58778e = r5
            r0.f58779f = r6
            r0.f58780g = r7
            r0.f58781h = r8
            r0.f58782j = r9
            r0.f58783k = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p146ge.C4995d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ge.d r5 = (p146ge.C4995d) r5
            int r1 = r5.f58774a
            int r3 = r4.f58774a
            if (r3 != r1) goto L5d
            boolean r1 = r4.f58775b
            boolean r3 = r5.f58775b
            if (r1 != r3) goto L5d
            boolean r1 = r4.f58776c
            boolean r3 = r5.f58776c
            if (r1 != r3) goto L5d
            java.lang.String r1 = r4.f58777d
            java.lang.String r3 = r5.f58777d
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.f58778e
            java.lang.String r3 = r5.f58778e
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.f58779f
            java.lang.String r3 = r5.f58779f
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.f58780g
            java.lang.String r3 = r5.f58780g
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.f58781h
            java.lang.String r3 = r5.f58781h
            boolean r1 = android.text.TextUtils.equals(r1, r3)
            if (r1 == 0) goto L5d
            boolean r1 = r4.f58782j
            boolean r3 = r5.f58782j
            if (r1 != r3) goto L5d
            boolean r4 = r4.f58783k
            boolean r5 = r5.f58783k
            if (r4 != r5) goto L5d
            return r0
        L5d:
            return r2
    }

    public final int hashCode() {
            r11 = this;
            int r0 = r11.f58774a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r0 = r11.f58775b
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r11.f58776c
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r11.f58782j
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r11.f58783k
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            java.lang.String r4 = r11.f58777d
            java.lang.String r5 = r11.f58778e
            java.lang.String r6 = r11.f58779f
            java.lang.String r7 = r11.f58780g
            java.lang.String r8 = r11.f58781h
            java.lang.Object[] r11 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            int r11 = java.util.Arrays.hashCode(r11)
            return r11
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            int r0 = r3.f58774a
            r4.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f58775b
            r4.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r1)
            boolean r0 = r3.f58776c
            r4.writeInt(r0)
            r0 = 5
            java.lang.String r2 = r3.f58777d
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 6
            java.lang.String r2 = r3.f58778e
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 7
            java.lang.String r2 = r3.f58779f
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 8
            java.lang.String r2 = r3.f58780g
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 9
            java.lang.String r2 = r3.f58781h
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r2)
            r0 = 10
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f58782j
            r4.writeInt(r0)
            r0 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r3 = r3.f58783k
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
