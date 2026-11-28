package p216K3;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0549w;

/* JADX INFO: renamed from: K3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3158F {

    /* JADX INFO: renamed from: A */
    public boolean f10269A;

    /* JADX INFO: renamed from: B */
    public long f10270B;

    /* JADX INFO: renamed from: a */
    public final C3199x.c f10271a;

    /* JADX INFO: renamed from: b */
    public final C0503Q f10272b;

    /* JADX INFO: renamed from: c */
    public final long[] f10273c;

    /* JADX INFO: renamed from: d */
    public final AudioTrack f10274d;

    /* JADX INFO: renamed from: e */
    public final int f10275e;

    /* JADX INFO: renamed from: f */
    public final long f10276f;

    /* JADX INFO: renamed from: g */
    public final boolean f10277g;

    /* JADX INFO: renamed from: h */
    public final C3197v f10278h;

    /* JADX INFO: renamed from: i */
    public float f10279i;

    /* JADX INFO: renamed from: j */
    public long f10280j;

    /* JADX INFO: renamed from: k */
    public long f10281k;

    /* JADX INFO: renamed from: l */
    public long f10282l;

    /* JADX INFO: renamed from: m */
    public Method f10283m;

    /* JADX INFO: renamed from: n */
    public long f10284n;

    /* JADX INFO: renamed from: o */
    public long f10285o;

    /* JADX INFO: renamed from: p */
    public long f10286p;

    /* JADX INFO: renamed from: q */
    public long f10287q;

    /* JADX INFO: renamed from: r */
    public long f10288r;

    /* JADX INFO: renamed from: s */
    public int f10289s;

    /* JADX INFO: renamed from: t */
    public int f10290t;

    /* JADX INFO: renamed from: u */
    public long f10291u;

    /* JADX INFO: renamed from: v */
    public final long f10292v;

    /* JADX INFO: renamed from: w */
    public long f10293w;

    /* JADX INFO: renamed from: x */
    public long f10294x;

    /* JADX INFO: renamed from: y */
    public long f10295y;

    /* JADX INFO: renamed from: z */
    public long f10296z;

    public C3158F(C3199x.c cVar, C0503Q c0503q, AudioTrack audioTrack, int i10, int i11, int i12) {
        this.f10271a = cVar;
        this.f10272b = c0503q;
        this.f10274d = audioTrack;
        try {
            this.f10283m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f10273c = new long[10];
        this.f10296z = C16311C.TIME_UNSET;
        this.f10295y = C16311C.TIME_UNSET;
        this.f10278h = new C3197v(audioTrack, cVar);
        int sampleRate = audioTrack.getSampleRate();
        this.f10275e = sampleRate;
        boolean zM964I = C0519d0.m964I(i10);
        this.f10277g = zM964I;
        this.f10276f = zM964I ? C0519d0.m975T(sampleRate, i12 / i11) : -9223372036854775807L;
        this.f10287q = 0L;
        this.f10288r = 0L;
        this.f10269A = false;
        this.f10270B = 0L;
        this.f10291u = C16311C.TIME_UNSET;
        this.f10292v = C16311C.TIME_UNSET;
        this.f10285o = 0L;
        this.f10284n = 0L;
        this.f10279i = 1.0f;
        this.f10280j = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    public final long m4944a() {
        if (this.f10291u != C16311C.TIME_UNSET) {
            return Math.min(this.f10294x, m4946c());
        }
        this.f10272b.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.f10286p >= 5) {
            AudioTrack audioTrack = this.f10274d;
            if (audioTrack.getPlayState() != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                long j10 = this.f10287q;
                if (j10 > playbackHeadPosition) {
                    if (this.f10269A) {
                        this.f10270B += j10;
                        this.f10269A = false;
                    } else {
                        this.f10288r++;
                    }
                }
                this.f10287q = playbackHeadPosition;
            }
            this.f10286p = jElapsedRealtime;
        }
        return this.f10287q + this.f10270B + (this.f10288r << 32);
    }

    /* JADX INFO: renamed from: b */
    public final long m4945b(long j10) {
        long jM1011y;
        int i10 = this.f10290t;
        int i11 = this.f10275e;
        if (i10 == 0) {
            jM1011y = this.f10291u != C16311C.TIME_UNSET ? C0519d0.m975T(i11, m4946c()) : C0519d0.m975T(i11, m4944a());
        } else {
            jM1011y = C0519d0.m1011y(j10 + this.f10281k, this.f10279i);
        }
        long jMax = Math.max(0L, jM1011y - this.f10284n);
        return this.f10291u != C16311C.TIME_UNSET ? Math.min(C0519d0.m975T(i11, this.f10294x), jMax) : jMax;
    }

    /* JADX INFO: renamed from: c */
    public final long m4946c() {
        if (this.f10274d.getPlayState() == 2) {
            return this.f10293w;
        }
        this.f10272b.getClass();
        return this.f10293w + C0519d0.m977V(C0519d0.m1011y(C0519d0.m969N(SystemClock.elapsedRealtime()) - this.f10291u, this.f10279i), this.f10275e, 1000000L, RoundingMode.UP);
    }

    /* JADX INFO: renamed from: d */
    public final void m4947d(long j10) {
        long j11 = this.f10280j;
        if (j11 == C16311C.TIME_UNSET || j10 < j11) {
            return;
        }
        long jM957B = C0519d0.m957B(j10 - j11, this.f10279i);
        this.f10272b.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis() - C0519d0.m991e0(jM957B);
        this.f10280j = C16311C.TIME_UNSET;
        C3199x c3199x = C3199x.this;
        C0549w<InterfaceC3183h.a> c0549w = c3199x.f10573j;
        c0549w.getClass();
        if (Thread.currentThread() == c0549w.f1813b) {
            c3199x.f10573j.m1055f(-1, new C0549w.a() { // from class: K3.z
                @Override // p047C3.C0549w.a
                public final void invoke(Object obj) {
                    ((InterfaceC3183h.a) obj).mo4976c(jCurrentTimeMillis);
                }
            });
        }
    }
}
