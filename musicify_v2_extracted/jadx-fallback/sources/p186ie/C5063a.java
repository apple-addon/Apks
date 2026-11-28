package p186ie;

/* JADX INFO: renamed from: ie.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5063a extends p304oe.a {
    public static final android.os.Parcelable.Creator<p186ie.C5063a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Intent f59787a;

    static {
            ie.d r0 = new ie.d
            r0.<init>()
            p186ie.C5063a.CREATOR = r0
            return
    }

    public C5063a(android.content.Intent r1) {
            r0 = this;
            r0.<init>()
            r0.f59787a = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r0)
            android.content.Intent r2 = r2.f59787a
            r1 = 1
            com.google.android.gms.internal.measurement.C4609h0.r(r3, r1, r2, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r0)
            return
    }
}
