package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.D> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.accounts.Account f65902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount f65904d;

    static {
            ne.E r0 = new ne.E
            r0.<init>()
            p283ne.D.CREATOR = r0
            return
    }

    public D(int r1, android.accounts.Account r2, int r3, com.google.android.gms.auth.api.signin.GoogleSignInAccount r4) {
            r0 = this;
            r0.<init>()
            r0.f65901a = r1
            r0.f65902b = r2
            r0.f65903c = r3
            r0.f65904d = r4
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65901a
            r5.writeInt(r1)
            r1 = 2
            android.accounts.Account r3 = r4.f65902b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f65903c
            r5.writeInt(r1)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r4 = r4.f65904d
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r4, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
