package Re;

/* JADX INFO: renamed from: Re.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1946m extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.C1946m> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f17986a;

    static {
            Re.p r0 = new Re.p
            r0.<init>()
            Re.C1946m.CREATOR = r0
            return
    }

    public C1946m(android.os.Bundle r1) {
            r0 = this;
            r0.<init>()
            r0.f17986a = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            android.os.Bundle r1 = r1.f17986a
            r0 = 1
            com.google.android.gms.internal.measurement.C4609h0.k(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
