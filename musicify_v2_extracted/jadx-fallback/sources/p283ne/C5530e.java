package p283ne;

/* JADX INFO: renamed from: ne.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5530e extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5530e> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p283ne.C5540o f65986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f65987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f65989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f65990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f65991f;

    static {
            ne.a0 r0 = new ne.a0
            r0.<init>()
            p283ne.C5530e.CREATOR = r0
            return
    }

    public C5530e(p283ne.C5540o r1, boolean r2, boolean r3, int[] r4, int r5, int[] r6) {
            r0 = this;
            r0.<init>()
            r0.f65986a = r1
            r0.f65987b = r2
            r0.f65988c = r3
            r0.f65989d = r4
            r0.f65990e = r5
            r0.f65991f = r6
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 1
            ne.o r2 = r3.f65986a
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 2
            r1 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r5, r1)
            boolean r5 = r3.f65987b
            r4.writeInt(r5)
            r5 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r5, r1)
            boolean r5 = r3.f65988c
            r4.writeInt(r5)
            int[] r5 = r3.f65989d
            com.google.android.gms.internal.measurement.C4609h0.n(r4, r1, r5)
            r5 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r5, r1)
            int r5 = r3.f65990e
            r4.writeInt(r5)
            r5 = 6
            int[] r3 = r3.f65991f
            com.google.android.gms.internal.measurement.C4609h0.n(r4, r5, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
