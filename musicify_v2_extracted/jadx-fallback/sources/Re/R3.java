package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R3 extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.R3> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f17610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Bundle f17612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f17614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f17615g;

    static {
            Re.V3 r0 = new Re.V3
            r0.<init>()
            Re.R3.CREATOR = r0
            return
    }

    public R3(long r1, byte[] r3, java.lang.String r4, android.os.Bundle r5, int r6, long r7, java.lang.String r9) {
            r0 = this;
            r0.<init>()
            r0.f17609a = r1
            r0.f17610b = r3
            r0.f17611c = r4
            r0.f17612d = r5
            r0.f17613e = r6
            r0.f17614f = r7
            r0.f17615g = r9
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 1
            r1 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r2 = r4.f17609a
            r5.writeLong(r2)
            r0 = 2
            byte[] r2 = r4.f17610b
            com.google.android.gms.internal.measurement.C4609h0.l(r5, r0, r2)
            r0 = 3
            java.lang.String r2 = r4.f17611c
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r2)
            r0 = 4
            android.os.Bundle r2 = r4.f17612d
            com.google.android.gms.internal.measurement.C4609h0.k(r5, r0, r2)
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            int r0 = r4.f17613e
            r5.writeInt(r0)
            r0 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r0 = r4.f17614f
            r5.writeLong(r0)
            r0 = 7
            java.lang.String r4 = r4.f17615g
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r0, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
