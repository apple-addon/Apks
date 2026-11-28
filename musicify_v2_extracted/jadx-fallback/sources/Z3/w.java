package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class w implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.F f28137a;

    public w(Z3.F r1) {
            r0 = this;
            r0.<init>()
            r0.f28137a = r1
            return
    }

    @Override // Z3.F
    public final boolean a() {
            r0 = this;
            Z3.F r0 = r0.f28137a
            boolean r0 = r0.a()
            return r0
    }

    @Override // Z3.F
    public long getDurationUs() {
            r2 = this;
            Z3.F r2 = r2.f28137a
            long r0 = r2.getDurationUs()
            return r0
    }

    @Override // Z3.F
    public Z3.F.a getSeekPoints(long r1) {
            r0 = this;
            Z3.F r0 = r0.f28137a
            Z3.F$a r0 = r0.getSeekPoints(r1)
            return r0
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            Z3.F r0 = r0.f28137a
            boolean r0 = r0.isSeekable()
            return r0
    }
}
