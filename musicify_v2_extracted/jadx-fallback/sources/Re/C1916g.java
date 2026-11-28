package Re;

/* JADX INFO: renamed from: Re.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1916g extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.C1916g> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17839c;

    static {
            Re.f r0 = new Re.f
            r0.<init>()
            Re.C1916g.CREATOR = r0
            return
    }

    public C1916g(long r1, int r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f17837a = r1
            r0.f17838b = r3
            r0.f17839c = r4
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
            long r2 = r4.f17837a
            r5.writeLong(r2)
            r0 = 4
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            int r0 = r4.f17838b
            r5.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            long r0 = r4.f17839c
            r5.writeLong(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
