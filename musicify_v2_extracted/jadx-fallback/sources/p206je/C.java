package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends p304oe.a {
    public static final android.os.Parcelable.Creator<p206je.C> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f61125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f61128e;

    static {
            je.D r0 = new je.D
            r0.<init>()
            p206je.C.CREATOR = r0
            return
    }

    public C(boolean r1, java.lang.String r2, int r3, int r4, long r5) {
            r0 = this;
            r0.<init>()
            r0.f61124a = r1
            r0.f61125b = r2
            int r1 = Re.C1906e.f(r3)
            int r1 = r1 + (-1)
            r0.f61126c = r1
            int r1 = D1.c.z(r4)
            int r1 = r1 + (-1)
            r0.f61127d = r1
            r0.f61128e = r5
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 1
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f61124a
            r4.writeInt(r0)
            java.lang.String r0 = r3.f61125b
            r2 = 2
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r2, r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            int r0 = r3.f61126c
            r4.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r1)
            int r0 = r3.f61127d
            r4.writeInt(r0)
            r0 = 8
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r0)
            long r0 = r3.f61128e
            r4.writeLong(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
