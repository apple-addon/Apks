package p283ne;

/* JADX INFO: renamed from: ne.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5536k extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5536k> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f66026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f66027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f66028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f66029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66030h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f66031j;

    static {
            ne.B r0 = new ne.B
            r0.<init>()
            p283ne.C5536k.CREATOR = r0
            return
    }

    public C5536k(int r1, int r2, int r3, long r4, long r6, java.lang.String r8, java.lang.String r9, int r10, int r11) {
            r0 = this;
            r0.<init>()
            r0.f66023a = r1
            r0.f66024b = r2
            r0.f66025c = r3
            r0.f66026d = r4
            r0.f66027e = r6
            r0.f66028f = r8
            r0.f66029g = r9
            r0.f66030h = r10
            r0.f66031j = r11
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r6 = 20293(0x4f45, float:2.8437E-41)
            int r6 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r6)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            int r0 = r4.f66023a
            r5.writeInt(r0)
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            int r0 = r4.f66024b
            r5.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            int r0 = r4.f66025c
            r5.writeInt(r0)
            r0 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r0)
            long r2 = r4.f66026d
            r5.writeLong(r2)
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r0)
            long r2 = r4.f66027e
            r5.writeLong(r2)
            r2 = 6
            java.lang.String r3 = r4.f66028f
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r3)
            r2 = 7
            java.lang.String r3 = r4.f66029g
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r3)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            int r0 = r4.f66030h
            r5.writeInt(r0)
            r0 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r0, r1)
            int r4 = r4.f66031j
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r6)
            return
    }
}
