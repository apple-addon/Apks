package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.F> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.IBinder f65906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p206je.C5155b f65907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65909e;

    static {
            ne.G r0 = new ne.G
            r0.<init>()
            p283ne.F.CREATOR = r0
            return
    }

    public F(int r1, android.os.IBinder r2, p206je.C5155b r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f65905a = r1
            r0.f65906b = r2
            r0.f65907c = r3
            r0.f65908d = r4
            r0.f65909e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != 0) goto L3
            goto L52
        L3:
            if (r4 != r5) goto L6
            goto L50
        L6:
            boolean r0 = r5 instanceof p283ne.F
            if (r0 != 0) goto Lb
            goto L52
        Lb:
            ne.F r5 = (p283ne.F) r5
            je.b r0 = r4.f65907c
            je.b r1 = r5.f65907c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L52
            java.lang.String r0 = "com.google.android.gms.common.internal.IAccountAccessor"
            r1 = 0
            android.os.IBinder r4 = r4.f65906b
            if (r4 != 0) goto L20
            r2 = r1
            goto L32
        L20:
            int r2 = p283ne.InterfaceC5534i.a.f66022f
            android.os.IInterface r2 = r4.queryLocalInterface(r0)
            boolean r3 = r2 instanceof p283ne.InterfaceC5534i
            if (r3 == 0) goto L2d
            ne.i r2 = (p283ne.InterfaceC5534i) r2
            goto L32
        L2d:
            ne.i0 r2 = new ne.i0
            r2.<init>(r4, r0)
        L32:
            android.os.IBinder r4 = r5.f65906b
            if (r4 != 0) goto L37
            goto L4a
        L37:
            int r5 = p283ne.InterfaceC5534i.a.f66022f
            android.os.IInterface r5 = r4.queryLocalInterface(r0)
            boolean r1 = r5 instanceof p283ne.InterfaceC5534i
            if (r1 == 0) goto L45
            r1 = r5
            ne.i r1 = (p283ne.InterfaceC5534i) r1
            goto L4a
        L45:
            ne.i0 r1 = new ne.i0
            r1.<init>(r4, r0)
        L4a:
            boolean r4 = p283ne.C5537l.a(r2, r1)
            if (r4 == 0) goto L52
        L50:
            r4 = 1
            return r4
        L52:
            r4 = 0
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65905a
            r5.writeInt(r1)
            r1 = 2
            android.os.IBinder r3 = r4.f65906b
            com.google.android.gms.internal.measurement.C4609h0.m(r5, r1, r3)
            r1 = 3
            je.b r3 = r4.f65907c
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r2)
            boolean r6 = r4.f65908d
            r5.writeInt(r6)
            r6 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r4 = r4.f65909e
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
