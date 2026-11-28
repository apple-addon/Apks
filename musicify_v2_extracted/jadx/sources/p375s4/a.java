package p375s4;

import Z3.C2801i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends C2801i implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f75182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f75183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f75184k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f75185m;

    public a(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        super(j10, j11, i10, i11, z10, z11);
        this.f75182i = j11;
        this.f75183j = i10;
        this.f75184k = i11;
        this.l = z10;
        this.f75185m = j10 == -1 ? -1L : j10;
    }

    @Override // p375s4.f
    public final int b() {
        return this.f75183j;
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
        return this.f75185m;
    }

    @Override // p375s4.f
    public final long getTimeUs(long j10) {
        return (Math.max(0L, j10 - this.f28082b) * 8000000) / ((long) this.f28085e);
    }
}
