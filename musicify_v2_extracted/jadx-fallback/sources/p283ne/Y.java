package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.Y> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.Bundle f65931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p206je.C5157d[] f65932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p283ne.C5530e f65934d;

    static {
            ne.Z r0 = new ne.Z
            r0.<init>()
            p283ne.Y.CREATOR = r0
            return
    }

    public Y() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 1
            android.os.Bundle r2 = r3.f65931a
            com.google.android.gms.internal.measurement.C4609h0.k(r4, r1, r2)
            r1 = 2
            je.d[] r2 = r3.f65932b
            com.google.android.gms.internal.measurement.C4609h0.u(r4, r1, r2, r5)
            r1 = 3
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            int r1 = r3.f65933c
            r4.writeInt(r1)
            ne.e r3 = r3.f65934d
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r2, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
