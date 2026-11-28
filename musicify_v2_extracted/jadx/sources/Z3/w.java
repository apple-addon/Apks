package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class w implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f28137a;

    public w(F f10) {
        this.f28137a = f10;
    }

    @Override // Z3.F
    public final boolean a() {
        return this.f28137a.a();
    }

    @Override // Z3.F
    public long getDurationUs() {
        return this.f28137a.getDurationUs();
    }

    @Override // Z3.F
    public F.a getSeekPoints(long j10) {
        return this.f28137a.getSeekPoints(j10);
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return this.f28137a.isSeekable();
    }
}
