package K3;

/* JADX INFO: renamed from: K3.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1617u extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p509z3.r f10424c;

    public C1617u(int i10, p509z3.r rVar, boolean z10) {
        super(F9.c.a(i10, "AudioTrack write failed: "));
        this.f10423b = z10;
        this.f10422a = i10;
        this.f10424c = rVar;
    }
}
