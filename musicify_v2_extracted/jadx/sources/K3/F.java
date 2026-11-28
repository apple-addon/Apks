package K3;

import C3.C1004w;
import C3.d0;
import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f10156A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f10157B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1620x.c f10158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.Q f10159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f10160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioTrack f10161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1618v f10165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f10167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10168k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Method f10169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f10171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f10172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f10173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f10174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f10177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f10178v;
    public long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f10179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f10180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f10181z;

    public F(C1620x.c cVar, C3.Q q2, AudioTrack audioTrack, int i10, int i11, int i12) {
        this.f10158a = cVar;
        this.f10159b = q2;
        this.f10161d = audioTrack;
        try {
            this.f10169m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f10160c = new long[10];
        this.f10181z = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10180y = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10165h = new C1618v(audioTrack, cVar);
        int sampleRate = audioTrack.getSampleRate();
        this.f10162e = sampleRate;
        boolean zI = d0.I(i10);
        this.f10164g = zI;
        this.f10163f = zI ? d0.T(sampleRate, i12 / i11) : -9223372036854775807L;
        this.f10173q = 0L;
        this.f10174r = 0L;
        this.f10156A = false;
        this.f10157B = 0L;
        this.f10177u = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10178v = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f10171o = 0L;
        this.f10170n = 0L;
        this.f10166i = 1.0f;
        this.f10167j = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    public final long a() {
        if (this.f10177u != com.google.android.exoplayer2.C.TIME_UNSET) {
            return Math.min(this.f10179x, c());
        }
        this.f10159b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f10172p >= 5) {
            AudioTrack audioTrack = this.f10161d;
            if (audioTrack.getPlayState() != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                long j10 = this.f10173q;
                if (j10 > playbackHeadPosition) {
                    if (this.f10156A) {
                        this.f10157B += j10;
                        this.f10156A = false;
                    } else {
                        this.f10174r++;
                    }
                }
                this.f10173q = playbackHeadPosition;
            }
            this.f10172p = jElapsedRealtime;
        }
        return this.f10173q + this.f10157B + (this.f10174r << 32);
    }

    public final long b(long j10) {
        long jY;
        int i10 = this.f10176t;
        int i11 = this.f10162e;
        if (i10 == 0) {
            jY = this.f10177u != com.google.android.exoplayer2.C.TIME_UNSET ? d0.T(i11, c()) : d0.T(i11, a());
        } else {
            jY = d0.y(j10 + this.f10168k, this.f10166i);
        }
        long jMax = Math.max(0L, jY - this.f10170n);
        return this.f10177u != com.google.android.exoplayer2.C.TIME_UNSET ? Math.min(d0.T(i11, this.f10179x), jMax) : jMax;
    }

    public final long c() {
        if (this.f10161d.getPlayState() == 2) {
            return this.w;
        }
        this.f10159b.getClass();
        return this.w + d0.V(d0.y(d0.N(SystemClock.elapsedRealtime()) - this.f10177u, this.f10166i), this.f10162e, 1000000L, RoundingMode.UP);
    }

    public final void d(long j10) {
        long j11 = this.f10167j;
        if (j11 == com.google.android.exoplayer2.C.TIME_UNSET || j10 < j11) {
            return;
        }
        long jB = d0.B(j10 - j11, this.f10166i);
        this.f10159b.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis() - d0.e0(jB);
        this.f10167j = com.google.android.exoplayer2.C.TIME_UNSET;
        C1620x c1620x = C1620x.this;
        C1004w<InterfaceC1605h.a> c1004w = c1620x.f10454j;
        c1004w.getClass();
        if (Thread.currentThread() == c1004w.f1819b) {
            c1620x.f10454j.f(-1, new C1004w.a() { // from class: K3.z
                @Override // C3.C1004w.a
                public final void invoke(Object obj) {
                    ((InterfaceC1605h.a) obj).c(jCurrentTimeMillis);
                }
            });
        }
    }
}
