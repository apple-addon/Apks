package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I implements F {
    @Override // Z3.F
    public final long getDurationUs() {
        return com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // Z3.F
    public final F.a getSeekPoints(long j10) {
        G g10 = new G(j10, 0L);
        return new F.a(g10, g10);
    }

    @Override // Z3.F
    public final boolean isSeekable() {
        return true;
    }
}
