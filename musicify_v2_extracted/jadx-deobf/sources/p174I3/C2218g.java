package p174I3;

import com.google.android.exoplayer2.C16311C;

/* JADX INFO: renamed from: I3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2218g {

    /* JADX INFO: renamed from: a */
    public final long f7134a;

    /* JADX INFO: renamed from: b */
    public final long f7135b;

    /* JADX INFO: renamed from: c */
    public long f7136c = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: d */
    public long f7137d = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: f */
    public long f7139f = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: g */
    public long f7140g = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    public float f7143j = 0.97f;

    /* JADX INFO: renamed from: i */
    public float f7142i = 1.03f;

    /* JADX INFO: renamed from: k */
    public float f7144k = 1.0f;

    /* JADX INFO: renamed from: l */
    public long f7145l = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: e */
    public long f7138e = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: h */
    public long f7141h = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: m */
    public long f7146m = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: n */
    public long f7147n = C16311C.TIME_UNSET;

    public C2218g(long j10, long j11) {
        this.f7134a = j10;
        this.f7135b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final void m3594a() {
        long j10;
        long j11 = this.f7136c;
        if (j11 != C16311C.TIME_UNSET) {
            j10 = this.f7137d;
            if (j10 == C16311C.TIME_UNSET) {
                long j12 = this.f7139f;
                if (j12 != C16311C.TIME_UNSET && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f7140g;
                if (j10 == C16311C.TIME_UNSET || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f7138e == j10) {
            return;
        }
        this.f7138e = j10;
        this.f7141h = j10;
        this.f7146m = C16311C.TIME_UNSET;
        this.f7147n = C16311C.TIME_UNSET;
        this.f7145l = C16311C.TIME_UNSET;
    }
}
