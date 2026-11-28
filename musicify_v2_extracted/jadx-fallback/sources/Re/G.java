package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.G> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Re.F f17260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f17261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17262d;

    static {
            Re.J r0 = new Re.J
            r0.<init>()
            Re.G.CREATOR = r0
            return
    }

    public G(Re.G r2, long r3) {
            r1 = this;
            r1.<init>()
            p283ne.C5538m.h(r2)
            java.lang.String r0 = r2.f17259a
            r1.f17259a = r0
            Re.F r0 = r2.f17260b
            r1.f17260b = r0
            java.lang.String r2 = r2.f17261c
            r1.f17261c = r2
            r1.f17262d = r3
            return
    }

    public G(java.lang.String r1, Re.F r2, java.lang.String r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.f17259a = r1
            r0.f17260b = r2
            r0.f17261c = r3
            r0.f17262d = r4
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            Re.F r0 = r3.f17260b
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "origin="
            r1.<init>(r2)
            java.lang.String r2 = r3.f17261c
            r1.append(r2)
            java.lang.String r2 = ",name="
            r1.append(r2)
            java.lang.String r3 = r3.f17259a
            java.lang.String r2 = ",params="
            java.lang.String r3 = F9.k.c(r1, r3, r2, r0)
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            java.lang.String r2 = r3.f17259a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 3
            Re.F r2 = r3.f17260b
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 4
            java.lang.String r1 = r3.f17261c
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 8
            r1 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r5)
            long r1 = r3.f17262d
            r4.writeLong(r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
