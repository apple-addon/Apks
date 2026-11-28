package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p304oe.a implements java.lang.Iterable<java.lang.String> {
    public static final android.os.Parcelable.Creator<Re.F> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Bundle f17241a;

    static {
            Re.H r0 = new Re.H
            r0.<init>()
            Re.F.CREATOR = r0
            return
    }

    public F(android.os.Bundle r1) {
            r0 = this;
            r0.<init>()
            r0.f17241a = r1
            return
    }

    public final java.lang.Double a0() {
            r2 = this;
            java.lang.String r0 = "value"
            android.os.Bundle r2 = r2.f17241a
            double r0 = r2.getDouble(r0)
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    public final android.os.Bundle b0() {
            r1 = this;
            android.os.Bundle r0 = new android.os.Bundle
            android.os.Bundle r1 = r1.f17241a
            r0.<init>(r1)
            return r0
    }

    public final java.lang.String d0() {
            r1 = this;
            java.lang.String r0 = "currency"
            android.os.Bundle r1 = r1.f17241a
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            Re.E r0 = new Re.E
            r0.<init>()
            android.os.Bundle r1 = r1.f17241a
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
            r0.f17233a = r1
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            android.os.Bundle r0 = r0.f17241a
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            android.os.Bundle r1 = r1.b0()
            r0 = 2
            com.google.android.gms.internal.measurement.C4609h0.k(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
