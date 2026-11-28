package p082de;

/* JADX INFO: renamed from: de.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4926e extends p304oe.a {
    public static final android.os.Parcelable.Creator<p082de.C4926e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f56794c;

    static {
            de.U r0 = new de.U
            r0.<init>()
            p082de.C4926e.CREATOR = r0
            return
    }

    public C4926e(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f56792a = r1
            r0.f56793b = r2
            r0.f56794c = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            java.lang.String r1 = r2.f56792a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 3
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f56793b
            r3.writeInt(r0)
            java.lang.String r2 = r2.f56794c
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r1, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
