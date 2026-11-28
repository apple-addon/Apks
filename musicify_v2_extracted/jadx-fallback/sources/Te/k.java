package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends p304oe.a {
    public static final android.os.Parcelable.Creator<Te.k> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p206je.C5155b f21467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p283ne.F f21468c;

    static {
            Te.l r0 = new Te.l
            r0.<init>()
            Te.k.CREATOR = r0
            return
    }

    public k(int r1, p206je.C5155b r2, p283ne.F r3) {
            r0 = this;
            r0.<init>()
            r0.f21466a = r1
            r0.f21467b = r2
            r0.f21468c = r3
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
            int r1 = r3.f21466a
            r4.writeInt(r1)
            r1 = 2
            je.b r2 = r3.f21467b
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r1 = 3
            ne.F r3 = r3.f21468c
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
