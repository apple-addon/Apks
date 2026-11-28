package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends p304oe.a {
    public static final android.os.Parcelable.Creator<p206je.A> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f61119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f61120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61123g;

    static {
            je.B r0 = new je.B
            r0.<init>()
            p206je.A.CREATOR = r0
            return
    }

    public A(java.lang.String r1, boolean r2, boolean r3, android.os.IBinder r4, boolean r5, boolean r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f61117a = r1
            r0.f61118b = r2
            r0.f61119c = r3
            ve.a r1 = p441ve.a.AbstractBinderC0855a.A(r4)
            java.lang.Object r1 = p441ve.b.j1(r1)
            android.content.Context r1 = (android.content.Context) r1
            r0.f61120d = r1
            r0.f61121e = r5
            r0.f61122f = r6
            r0.f61123g = r7
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            r0 = 1
            java.lang.String r1 = r3.f61117a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r0, r1)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f61118b
            r4.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f61119c
            r4.writeInt(r0)
            ve.b r0 = new ve.b
            android.content.Context r2 = r3.f61120d
            r0.<init>(r2)
            com.google.android.gms.internal.measurement.C4609h0.m(r4, r1, r0)
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f61121e
            r4.writeInt(r0)
            r0 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r0 = r3.f61122f
            r4.writeInt(r0)
            r0 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r0, r1)
            boolean r3 = r3.f61123g
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
