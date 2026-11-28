package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B3 extends Re.AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.HandlerC4623j0 f17190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Re.J3 f17192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Re.H3 f17193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Re.C3 f17194g;

    public B3(Re.R0 r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1
            r0.f17191d = r1
            Re.J3 r1 = new Re.J3
            r1.<init>(r0)
            r0.f17192e = r1
            Re.H3 r1 = new Re.H3
            r1.<init>(r0)
            r0.f17193f = r1
            Re.C3 r1 = new Re.C3
            r1.<init>(r0)
            r0.f17194g = r1
            return
    }

    @Override // Re.AbstractC1932j0
    public final boolean m() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void p() {
            r2 = this;
            r2.g()
            com.google.android.gms.internal.measurement.j0 r0 = r2.f17190c
            if (r0 != 0) goto L12
            com.google.android.gms.internal.measurement.j0 r0 = new com.google.android.gms.internal.measurement.j0
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f17190c = r0
        L12:
            return
    }
}
