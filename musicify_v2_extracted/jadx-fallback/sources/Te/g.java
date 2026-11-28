package Te;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends p304oe.a implements p227ke.k {
    public static final android.os.Parcelable.Creator<Te.g> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f21462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f21463b;

    static {
            Te.h r0 = new Te.h
            r0.<init>()
            Te.g.CREATOR = r0
            return
    }

    public g(java.lang.String r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f21462a = r2
            r0.f21463b = r1
            return
    }

    @Override // p227ke.k
    public final com.google.android.gms.common.api.Status d() {
            r0 = this;
            java.lang.String r0 = r0.f21463b
            if (r0 == 0) goto L7
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52822e
            return r0
        L7:
            com.google.android.gms.common.api.Status r0 = com.google.android.gms.common.api.Status.f52826j
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 1
            java.util.ArrayList r1 = r2.f21462a
            com.google.android.gms.internal.measurement.C4609h0.t(r3, r0, r1)
            r0 = 2
            java.lang.String r2 = r2.f21463b
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
