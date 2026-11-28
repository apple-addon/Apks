package Re;

/* JADX INFO: renamed from: Re.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1926i extends p304oe.a {
    public static final android.os.Parcelable.Creator<Re.C1926i> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f17866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f17867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Re.i4 f17868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f17871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.G f17872g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17873h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Re.G f17874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f17875k;
    public final Re.G l;

    static {
            Re.h r0 = new Re.h
            r0.<init>()
            Re.C1926i.CREATOR = r0
            return
    }

    public C1926i(Re.C1926i r3) {
            r2 = this;
            r2.<init>()
            p283ne.C5538m.h(r3)
            java.lang.String r0 = r3.f17866a
            r2.f17866a = r0
            java.lang.String r0 = r3.f17867b
            r2.f17867b = r0
            Re.i4 r0 = r3.f17868c
            r2.f17868c = r0
            long r0 = r3.f17869d
            r2.f17869d = r0
            boolean r0 = r3.f17870e
            r2.f17870e = r0
            java.lang.String r0 = r3.f17871f
            r2.f17871f = r0
            Re.G r0 = r3.f17872g
            r2.f17872g = r0
            long r0 = r3.f17873h
            r2.f17873h = r0
            Re.G r0 = r3.f17874j
            r2.f17874j = r0
            long r0 = r3.f17875k
            r2.f17875k = r0
            Re.G r3 = r3.l
            r2.l = r3
            return
    }

    public C1926i(java.lang.String r1, java.lang.String r2, Re.i4 r3, long r4, boolean r6, java.lang.String r7, Re.G r8, long r9, Re.G r11, long r12, Re.G r14) {
            r0 = this;
            r0.<init>()
            r0.f17866a = r1
            r0.f17867b = r2
            r0.f17868c = r3
            r0.f17869d = r4
            r0.f17870e = r6
            r0.f17871f = r7
            r0.f17872g = r8
            r0.f17873h = r9
            r0.f17874j = r11
            r0.f17875k = r12
            r0.l = r14
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r7, int r8) {
            r6 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r7, r0)
            r1 = 2
            java.lang.String r2 = r6.f17866a
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r1, r2)
            r1 = 3
            java.lang.String r2 = r6.f17867b
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r1, r2)
            Re.i4 r1 = r6.f17868c
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r2, r1, r8)
            long r3 = r6.f17869d
            r1 = 5
            r5 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r1, r5)
            r7.writeLong(r3)
            boolean r1 = r6.f17870e
            r3 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r3, r2)
            r7.writeInt(r1)
            r1 = 7
            java.lang.String r2 = r6.f17871f
            com.google.android.gms.internal.measurement.C4609h0.s(r7, r1, r2)
            Re.G r1 = r6.f17872g
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r5, r1, r8)
            long r1 = r6.f17873h
            r3 = 9
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r3, r5)
            r7.writeLong(r1)
            r1 = 10
            Re.G r2 = r6.f17874j
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r1, r2, r8)
            r1 = 11
            com.google.android.gms.internal.measurement.C4609h0.w(r7, r1, r5)
            long r1 = r6.f17875k
            r7.writeLong(r1)
            r1 = 12
            Re.G r6 = r6.l
            com.google.android.gms.internal.measurement.C4609h0.r(r7, r1, r6, r8)
            com.google.android.gms.internal.measurement.C4609h0.y(r7, r0)
            return
    }
}
