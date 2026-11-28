package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U3 extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.U3> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f17653a;

    static {
            Re.X3 r0 = new Re.X3
            r0.<init>()
            Re.U3.CREATOR = r0
            return
    }

    public U3(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f17653a = r1
            return
    }

    public static Re.U3 a0(Re.B2... r4) {
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.length
            r0.<init>(r1)
            int r1 = r4.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L1a
            r3 = r4[r2]
            int r3 = r3.a()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.add(r3)
            int r2 = r2 + 1
            goto L8
        L1a:
            Re.U3 r4 = new Re.U3
            r4.<init>(r0)
            return r4
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r2, int r3) {
            r1 = this;
            r3 = 20293(0x4f45, float:2.8437E-41)
            int r3 = com.google.android.gms.internal.measurement.C4609h0.x(r2, r3)
            java.util.ArrayList r1 = r1.f17653a
            r0 = 1
            com.google.android.gms.internal.measurement.C4609h0.o(r2, r0, r1)
            com.google.android.gms.internal.measurement.C4609h0.y(r2, r3)
            return
    }
}
