package p082de;

/* JADX INFO: renamed from: de.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4922a extends p304oe.a {
    public static final android.os.Parcelable.Creator<p082de.C4922a> CREATOR = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p146ge.C4993b f56769g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f56771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p082de.J f56772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p082de.C4928g f56773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f56774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56775f;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastMediaOptions"
            r0.<init>(r2, r1)
            p082de.C4922a.f56769g = r0
            de.i r0 = new de.i
            r0.<init>()
            p082de.C4922a.CREATOR = r0
            return
    }

    public C4922a(java.lang.String r2, java.lang.String r3, android.os.IBinder r4, p082de.C4928g r5, boolean r6, boolean r7) {
            r1 = this;
            r1.<init>()
            r1.f56770a = r2
            r1.f56771b = r3
            if (r4 != 0) goto Lb
            r2 = 0
            goto L1f
        Lb:
            java.lang.String r2 = "com.google.android.gms.cast.framework.media.IImagePicker"
            android.os.IInterface r3 = r4.queryLocalInterface(r2)
            boolean r0 = r3 instanceof p082de.J
            if (r0 == 0) goto L19
            r2 = r3
            de.J r2 = (p082de.J) r2
            goto L1f
        L19:
            de.A r3 = new de.A
            r3.<init>(r4, r2)
            r2 = r3
        L1f:
            r1.f56772c = r2
            r1.f56773d = r5
            r1.f56774e = r6
            r1.f56775f = r7
            return
    }

    public final p082de.C4924c a0() {
            r2 = this;
            de.J r2 = r2.f56772c
            if (r2 == 0) goto L22
            ve.a r2 = r2.e()     // Catch: android.os.RemoteException -> Lf
            java.lang.Object r2 = p441ve.b.j1(r2)     // Catch: android.os.RemoteException -> Lf
            de.c r2 = (p082de.C4924c) r2     // Catch: android.os.RemoteException -> Lf
            return r2
        Lf:
            java.lang.Class<de.J> r2 = p082de.J.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "getWrappedClientObject"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = p082de.C4922a.f56769g
            r1.b(r0, r2)
        L22:
            r2 = 0
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 2
            java.lang.String r2 = r4.f56770a
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            r1 = 3
            java.lang.String r2 = r4.f56771b
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r2)
            de.J r1 = r4.f56772c
            if (r1 != 0) goto L18
            r1 = 0
            goto L1c
        L18:
            android.os.IBinder r1 = r1.asBinder()
        L1c:
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r2, r1)
            r1 = 5
            de.g r3 = r4.f56773d
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            r6 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r6 = r4.f56774e
            r5.writeInt(r6)
            r6 = 7
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r4 = r4.f56775f
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
