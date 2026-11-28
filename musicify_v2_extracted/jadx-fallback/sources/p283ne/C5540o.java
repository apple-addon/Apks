package p283ne;

/* JADX INFO: renamed from: ne.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5540o extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5540o> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f66038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66041e;

    static {
            ne.O r0 = new ne.O
            r0.<init>()
            p283ne.C5540o.CREATOR = r0
            return
    }

    public C5540o(int r1, int r2, int r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f66037a = r1
            r0.f66038b = r4
            r0.f66039c = r5
            r0.f66040d = r2
            r0.f66041e = r3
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
            int r0 = r2.f66037a
            r3.writeInt(r0)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f66038b
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            boolean r0 = r2.f66039c
            r3.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            int r0 = r2.f66040d
            r3.writeInt(r0)
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r2 = r2.f66041e
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
