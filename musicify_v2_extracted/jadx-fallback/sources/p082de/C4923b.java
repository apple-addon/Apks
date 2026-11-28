package p082de;

/* JADX INFO: renamed from: de.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4923b extends p304oe.a {
    public static final android.os.Parcelable.Creator<p082de.C4923b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56778c;

    static {
            de.M r0 = new de.M
            r0.<init>()
            p082de.C4923b.CREATOR = r0
            return
    }

    public C4923b(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f56776a = r1
            r0.f56777b = r2
            r0.f56778c = r3
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f56776a
            r3.writeInt(r0)
            r0 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r0, r1)
            int r0 = r2.f56777b
            r3.writeInt(r0)
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r1)
            int r2 = r2.f56778c
            r3.writeInt(r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
