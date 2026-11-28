package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p304oe.a implements p227ke.k {
    public static final android.os.Parcelable.Creator<Te.b> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Intent f21461c;

    static {
            Te.c r0 = new Te.c
            r0.<init>()
            Te.b.CREATOR = r0
            return
    }

    public b() {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 2
            r3.<init>(r2, r0, r1)
            return
    }

    public b(int r1, int r2, android.content.Intent r3) {
            r0 = this;
            r0.<init>()
            r0.f21459a = r1
            r0.f21460b = r2
            r0.f21461c = r3
            return
    }

    @Override // p227ke.k
    public final com.google.android.gms.common.api.Status d() {
            r0 = this;
            int r0 = r0.f21460b
            if (r0 != 0) goto L7
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52822e
            return r0
        L7:
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52826j
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            int r1 = r3.f21459a
            r4.writeInt(r1)
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            int r1 = r3.f21460b
            r4.writeInt(r1)
            android.content.Intent r3 = r3.f21461c
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r3, r5)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
