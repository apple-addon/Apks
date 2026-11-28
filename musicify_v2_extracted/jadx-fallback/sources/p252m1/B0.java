package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements p252m1.A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f64820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p252m1.T0 f64821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p252m1.r f64822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p252m1.T0 f64823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p252m1.r f64824e;

    public B0(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            r1.f64820a = r2
            m1.T0 r2 = new m1.T0
            r0 = 0
            r2.<init>(r0)
            r1.f64821b = r2
            m1.r r2 = new m1.r
            r2.<init>(r0)
            r1.f64822c = r2
            m1.T0 r2 = new m1.T0
            r2.<init>(r0)
            r1.f64823d = r2
            m1.r r2 = new m1.r
            r2.<init>(r0)
            r1.f64824e = r2
            return
    }

    @Override // p252m1.A0
    public final p252m1.T0 a() {
            r0 = this;
            m1.T0 r0 = r0.f64821b
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.r b() {
            r0 = this;
            m1.r r0 = r0.f64822c
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.r c() {
            r0 = this;
            m1.r r0 = r0.f64824e
            return r0
    }

    @Override // p252m1.A0
    public final p252m1.T0 d() {
            r0 = this;
            m1.T0 r0 = r0.f64823d
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.String r0 = r2.f64820a
            if (r0 == 0) goto Ld
            java.lang.String r2 = "RectRulers("
            r1 = 41
            java.lang.String r2 = J3.J.c(r1, r2, r0)
            return r2
        Ld:
            java.lang.String r2 = super.toString()
            return r2
    }
}
