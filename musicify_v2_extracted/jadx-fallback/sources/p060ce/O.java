package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends p304oe.a {
    public static final android.os.Parcelable.Creator<p060ce.O> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37213a;

    static {
            ce.P r0 = new ce.P
            r0.<init>()
            p060ce.O.CREATOR = r0
            return
    }

    public O(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f37213a = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 4
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            boolean r2 = r2.f37213a
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
