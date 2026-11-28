package I3;

/* JADX INFO: renamed from: I3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1286g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7066c = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7067d = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f7069f = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7070g = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f7073j = 0.97f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7072i = 1.03f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f7074k = 1.0f;
    public long l = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7068e = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7071h = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7075m = com.google.android.exoplayer2.C.TIME_UNSET;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f7076n = com.google.android.exoplayer2.C.TIME_UNSET;

    public C1286g(long j10, long j11) {
        this.f7064a = j10;
        this.f7065b = j11;
    }

    public final void a() {
        long j10;
        long j11 = this.f7066c;
        if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
            j10 = this.f7067d;
            if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
                long j12 = this.f7069f;
                if (j12 != com.google.android.exoplayer2.C.TIME_UNSET && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f7070g;
                if (j10 == com.google.android.exoplayer2.C.TIME_UNSET || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f7068e == j10) {
            return;
        }
        this.f7068e = j10;
        this.f7071h = j10;
        this.f7075m = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f7076n = com.google.android.exoplayer2.C.TIME_UNSET;
        this.l = com.google.android.exoplayer2.C.TIME_UNSET;
    }
}
