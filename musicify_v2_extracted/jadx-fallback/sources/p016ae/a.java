package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p304oe.a {
    public static final android.os.Parcelable.Creator<p016ae.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f29055c;

    static {
            ae.c r0 = new ae.c
            r0.<init>()
            p016ae.a.CREATOR = r0
            return
    }

    public a(int r1, int r2, android.os.Bundle r3) {
            r0 = this;
            r0.<init>()
            r0.f29053a = r1
            r0.f29054b = r2
            r0.f29055c = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f29053a
            r3.writeInt(r0)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f29054b
            r3.writeInt(r0)
            android.os.Bundle r2 = r2.f29055c
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.k(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
