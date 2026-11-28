package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p252m1.U0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f64930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p252m1.B0 f64931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p252m1.B0 f64932d;

    public V0(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            r1.f64930b = r2
            m1.B0 r0 = new m1.B0
            r0.<init>(r2)
            r1.f64931c = r0
            java.lang.String r0 = " maximum"
            java.lang.String r2 = r2.concat(r0)
            m1.B0 r0 = new m1.B0
            r0.<init>(r2)
            r1.f64932d = r0
            return
    }

    @Override // p252m1.U0
    public final p252m1.A0 b() {
            r0 = this;
            m1.B0 r0 = r0.f64931c
            return r0
    }

    @Override // p252m1.U0
    public final p252m1.A0 c() {
            r0 = this;
            m1.B0 r0 = r0.f64932d
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f64930b
            return r0
    }
}
