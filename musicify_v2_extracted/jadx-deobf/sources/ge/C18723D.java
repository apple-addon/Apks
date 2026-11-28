package ge;

/* JADX INFO: renamed from: ge.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18723D {

    /* JADX INFO: renamed from: a */
    public final int f60283a;

    public C18723D(int i10) {
        this.f60283a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24841a(int i10) {
        return (this.f60283a & i10) == i10;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m24842b() {
        return !(!m24841a(32) || m24841a(64) || m24841a(128)) || m24841a(64);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24843c() {
        return m24842b() || m24841a(128);
    }
}
