package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends p304oe.a {
    public static final android.os.Parcelable.Creator<p206je.E> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p206je.v f61130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f61132d;

    static {
            je.F r0 = new je.F
            r0.<init>()
            p206je.E.CREATOR = r0
            return
    }

    public E(java.lang.String r4, android.os.IBinder r5, boolean r6, boolean r7) {
            r3 = this;
            r3.<init>()
            r3.f61129a = r4
            r4 = 0
            if (r5 != 0) goto L9
            goto L32
        L9:
            int r0 = p206je.u.f61169g     // Catch: android.os.RemoteException -> L32
            java.lang.String r0 = "com.google.android.gms.common.internal.ICertData"
            android.os.IInterface r1 = r5.queryLocalInterface(r0)     // Catch: android.os.RemoteException -> L32
            boolean r2 = r1 instanceof p283ne.k0     // Catch: android.os.RemoteException -> L32
            if (r2 == 0) goto L18
            ne.k0 r1 = (p283ne.k0) r1     // Catch: android.os.RemoteException -> L32
            goto L1d
        L18:
            ne.j0 r1 = new ne.j0     // Catch: android.os.RemoteException -> L32
            r1.<init>(r5, r0)     // Catch: android.os.RemoteException -> L32
        L1d:
            ve.a r5 = r1.f()     // Catch: android.os.RemoteException -> L32
            if (r5 != 0) goto L25
            r5 = r4
            goto L2b
        L25:
            java.lang.Object r5 = p441ve.b.j1(r5)
            byte[] r5 = (byte[]) r5
        L2b:
            if (r5 == 0) goto L32
            je.v r4 = new je.v
            r4.<init>(r5)
        L32:
            r3.f61130b = r4
            r3.f61131c = r6
            r3.f61132d = r7
            return
    }

    public E(java.lang.String r1, p206je.v r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f61129a = r1
            r0.f61130b = r2
            r0.f61131c = r3
            r0.f61132d = r4
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            java.lang.String r1 = r2.f61129a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            je.v r0 = r2.f61130b
            if (r0 != 0) goto L11
            r0 = 0
        L11:
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.m(r3, r1, r0)
            r0 = 3
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f61131c
            r3.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            boolean r2 = r2.f61132d
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
