package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W3 extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.W3> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Re.R3> f17669a;

    static {
            Re.Z3 r0 = new Re.Z3
            r0.<init>()
            Re.W3.CREATOR = r0
            return
    }

    public W3(java.util.List<Re.R3> r1) {
            r0 = this;
            r0.<init>()
            r0.f17669a = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            java.util.List<Re.R3> r1 = r1.f17669a
            r0 = 1
            com.google.android.gms.internal.measurement.C4609h0.v(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
