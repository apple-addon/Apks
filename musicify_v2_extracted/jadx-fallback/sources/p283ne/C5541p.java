package p283ne;

/* JADX INFO: renamed from: ne.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5541p extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5541p> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List f66043b;

    static {
            ne.s r0 = new ne.s
            r0.<init>()
            p283ne.C5541p.CREATOR = r0
            return
    }

    public C5541p(int r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f66042a = r1
            r0.f66043b = r2
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 4
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            int r0 = r2.f66042a
            r3.writeInt(r0)
            java.util.List r2 = r2.f66043b
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.v(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
