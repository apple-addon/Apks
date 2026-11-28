package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends p304oe.a {
    public static final android.os.Parcelable.Creator<Te.i> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p283ne.D f21465b;

    static {
            Te.j r0 = new Te.j
            r0.<init>()
            Te.i.CREATOR = r0
            return
    }

    public i(int r1, p283ne.D r2) {
            r0 = this;
            r0.<init>()
            r0.f21464a = r1
            r0.f21465b = r2
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 4
            r2 = 1
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r2, r1)
            int r1 = r3.f21464a
            r4.writeInt(r1)
            ne.D r3 = r3.f21465b
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
