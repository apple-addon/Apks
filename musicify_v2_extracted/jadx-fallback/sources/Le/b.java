package Le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p304oe.a implements p227ke.k {
    public static final android.os.Parcelable.Creator<Le.b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.api.Status f11695a;

    static {
            Le.b r0 = new Le.b
            com.google.android.gms.common.api.Status r1 = com.google.android.gms.common.api.Status.f52822e
            r0.<init>(r1)
            Le.c r0 = new Le.c
            r0.<init>()
            Le.b.CREATOR = r0
            return
    }

    public b(com.google.android.gms.common.api.Status r1) {
            r0 = this;
            r0.<init>()
            r0.f11695a = r1
            return
    }

    @Override // p227ke.k
    public final com.google.android.gms.common.api.Status d() {
            r0 = this;
            com.google.android.gms.common.api.Status r0 = r0.f11695a
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r0)
            com.google.android.gms.common.api.Status r2 = r2.f11695a
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.r(r3, r1, r2, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r0)
            return
    }
}
