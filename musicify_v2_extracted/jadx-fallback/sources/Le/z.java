package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends p304oe.a {
    public static final android.os.Parcelable.Creator<Le.z> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Le.x f11730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pe.n f11731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Le.f f11732d;

    static {
            Le.A r0 = new Le.A
            r0.<init>()
            Le.z.CREATOR = r0
            return
    }

    public z(int r3, Le.x r4, android.os.IBinder r5, android.os.IBinder r6) {
            r2 = this;
            r2.<init>()
            r2.f11729a = r3
            r2.f11730b = r4
            r3 = 0
            if (r5 != 0) goto Lc
            r0 = r3
            goto L20
        Lc:
            int r4 = Pe.m.f15425f
            java.lang.String r4 = "com.google.android.gms.location.IDeviceOrientationListener"
            android.os.IInterface r0 = r5.queryLocalInterface(r4)
            boolean r1 = r0 instanceof Pe.n
            if (r1 == 0) goto L1b
            Pe.n r0 = (Pe.n) r0
            goto L20
        L1b:
            Pe.l r0 = new Pe.l
            r0.<init>(r5, r4)
        L20:
            r2.f11731c = r0
            if (r6 != 0) goto L25
            goto L37
        L25:
            java.lang.String r3 = "com.google.android.gms.location.internal.IFusedLocationProviderCallback"
            android.os.IInterface r3 = r6.queryLocalInterface(r3)
            boolean r4 = r3 instanceof Le.f
            if (r4 == 0) goto L32
            Le.f r3 = (Le.f) r3
            goto L37
        L32:
            Le.d r3 = new Le.d
            r3.<init>(r6)
        L37:
            r2.f11732d = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f11729a
            r5.writeInt(r1)
            r1 = 2
            Le.x r3 = r4.f11730b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            r6 = 0
            Pe.n r1 = r4.f11731c
            if (r1 != 0) goto L1d
            r1 = r6
            goto L21
        L1d:
            android.os.IBinder r1 = r1.asBinder()
        L21:
            r3 = 3
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r3, r1)
            Le.f r4 = r4.f11732d
            if (r4 != 0) goto L2a
            goto L2e
        L2a:
            android.os.IBinder r6 = r4.asBinder()
        L2e:
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r2, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
