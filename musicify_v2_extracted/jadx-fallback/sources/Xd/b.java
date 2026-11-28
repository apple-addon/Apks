package Xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class b extends p304oe.a {
    public static final android.os.Parcelable.Creator<Xd.b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.PendingIntent f26341a;

    static {
            Xd.i r0 = new Xd.i
            r0.<init>()
            Xd.b.CREATOR = r0
            return
    }

    public b(android.app.PendingIntent r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f26341a = r1
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r0)
            r1 = 1
            android.app.PendingIntent r2 = r2.f26341a
            com.google.android.gms.internal.measurement.C4609h0.r(r3, r1, r2, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r0)
            return
    }
}
