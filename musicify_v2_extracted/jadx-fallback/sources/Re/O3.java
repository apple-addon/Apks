package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O3 extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.O3> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17506c;

    static {
            Re.N3 r0 = new Re.N3
            r0.<init>()
            Re.O3.CREATOR = r0
            return
    }

    public O3(int r1, long r2, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f17504a = r4
            r0.f17505b = r2
            r0.f17506c = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            java.lang.String r0 = r2.f17504a
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r0)
            r0 = 8
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            long r0 = r2.f17505b
            r3.writeLong(r0)
            r0 = 4
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            int r2 = r2.f17506c
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
