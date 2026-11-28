package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p304oe.a {
    public static final android.os.Parcelable.Creator<Le.s> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Le.q f11715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Pe.t f11716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.app.PendingIntent f11717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pe.q f11718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Le.f f11719f;

    static {
            Le.t r0 = new Le.t
            r0.<init>()
            Le.s.CREATOR = r0
            return
    }

    public s(int r3, Le.q r4, android.os.IBinder r5, android.app.PendingIntent r6, android.os.IBinder r7, android.os.IBinder r8) {
            r2 = this;
            r2.<init>()
            r2.f11714a = r3
            r2.f11715b = r4
            r3 = 0
            if (r5 != 0) goto Lc
            r0 = r3
            goto L20
        Lc:
            int r4 = Pe.s.f15427f
            java.lang.String r4 = "com.google.android.gms.location.ILocationListener"
            android.os.IInterface r0 = r5.queryLocalInterface(r4)
            boolean r1 = r0 instanceof Pe.t
            if (r1 == 0) goto L1b
            Pe.t r0 = (Pe.t) r0
            goto L20
        L1b:
            Pe.r r0 = new Pe.r
            r0.<init>(r5, r4)
        L20:
            r2.f11716c = r0
            r2.f11717d = r6
            if (r7 != 0) goto L28
            r5 = r3
            goto L3c
        L28:
            int r4 = Pe.p.f15426f
            java.lang.String r4 = "com.google.android.gms.location.ILocationCallback"
            android.os.IInterface r5 = r7.queryLocalInterface(r4)
            boolean r6 = r5 instanceof Pe.q
            if (r6 == 0) goto L37
            Pe.q r5 = (Pe.q) r5
            goto L3c
        L37:
            Pe.o r5 = new Pe.o
            r5.<init>(r7, r4)
        L3c:
            r2.f11718e = r5
            if (r8 != 0) goto L41
            goto L53
        L41:
            java.lang.String r3 = "com.google.android.gms.location.internal.IFusedLocationProviderCallback"
            android.os.IInterface r3 = r8.queryLocalInterface(r3)
            boolean r4 = r3 instanceof Le.f
            if (r4 == 0) goto L4e
            Le.f r3 = (Le.f) r3
            goto L53
        L4e:
            Le.d r3 = new Le.d
            r3.<init>(r8)
        L53:
            r2.f11719f = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r6, int r7) {
            r5 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r6, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r6, r1, r2)
            int r1 = r5.f11714a
            r6.writeInt(r1)
            r1 = 2
            Le.q r3 = r5.f11715b
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r1, r3, r7)
            r1 = 0
            Pe.t r3 = r5.f11716c
            if (r3 != 0) goto L1d
            r3 = r1
            goto L21
        L1d:
            android.os.IBinder r3 = r3.asBinder()
        L21:
            r4 = 3
            com.google.android.gms.internal.measurement.C4609h0.m(r6, r4, r3)
            android.app.PendingIntent r3 = r5.f11717d
            com.google.android.gms.internal.measurement.C4609h0.r(r6, r2, r3, r7)
            Pe.q r7 = r5.f11718e
            if (r7 != 0) goto L30
            r7 = r1
            goto L34
        L30:
            android.os.IBinder r7 = r7.asBinder()
        L34:
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.m(r6, r2, r7)
            Le.f r5 = r5.f11719f
            if (r5 != 0) goto L3d
            goto L41
        L3d:
            android.os.IBinder r1 = r5.asBinder()
        L41:
            r5 = 6
            com.google.android.gms.internal.measurement.C4609h0.m(r6, r5, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r6, r0)
            return
    }
}
