package p216K3;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p047C3.C0503Q;
import p047C3.C0514b;
import p047C3.C0519d0;
import p047C3.C0549w;
import p047C3.C0550x;
import p047C3.ThreadFactoryC0513a0;
import p060Cg.C0638a;
import p134G4.C1505A;
import p163Hd.C1939b;
import p195J3.C2446B;
import p195J3.C2478R0;
import p196J4.RunnableC2706g1;
import p198J6.RunnableC2843m;
import p987z3.C25704E;

/* JADX INFO: renamed from: K3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3199x implements InterfaceC3183h {

    /* JADX INFO: renamed from: q */
    public static final Object f10561q = new Object();

    /* JADX INFO: renamed from: r */
    public static ScheduledExecutorService f10562r;

    /* JADX INFO: renamed from: s */
    public static int f10563s;

    /* JADX INFO: renamed from: a */
    public final AudioTrack f10564a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3184i.f f10565b;

    /* JADX INFO: renamed from: c */
    public final float f10566c;

    /* JADX INFO: renamed from: d */
    public final a f10567d;

    /* JADX INFO: renamed from: e */
    public b f10568e;

    /* JADX INFO: renamed from: f */
    public final C3158F f10569f;

    /* JADX INFO: renamed from: g */
    public final boolean f10570g;

    /* JADX INFO: renamed from: h */
    public final int f10571h;

    /* JADX INFO: renamed from: i */
    public final d f10572i;

    /* JADX INFO: renamed from: j */
    public final C0549w<InterfaceC3183h.a> f10573j = new C0549w<>(Thread.currentThread());

    /* JADX INFO: renamed from: k */
    public boolean f10574k;

    /* JADX INFO: renamed from: l */
    public long f10575l;

    /* JADX INFO: renamed from: m */
    public long f10576m;

    /* JADX INFO: renamed from: n */
    public long f10577n;

    /* JADX INFO: renamed from: o */
    public int f10578o;

    /* JADX INFO: renamed from: p */
    public int f10579p;

    /* JADX INFO: renamed from: K3.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: K3.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AudioTrack f10580a;

        /* JADX INFO: renamed from: b */
        public final a f10581b;

        /* JADX INFO: renamed from: c */
        public final Handler f10582c;

        /* JADX INFO: renamed from: d */
        public C3200y f10583d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [K3.y, android.media.AudioRouting$OnRoutingChangedListener] */
        public b(AudioTrack audioTrack, a aVar) {
            this.f10580a = audioTrack;
            this.f10581b = aVar;
            Handler handlerM1002p = C0519d0.m1002p(null);
            this.f10582c = handlerM1002p;
            ?? r10 = new AudioRouting.OnRoutingChangedListener() { // from class: K3.y
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    C3199x.b bVar = this.f10589a;
                    if (bVar.f10583d == null) {
                        return;
                    }
                    C0514b.m947e().execute(new RunnableC2706g1(bVar, 1, audioRouting));
                }
            };
            this.f10583d = r10;
            audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r10, handlerM1002p);
        }
    }

    /* JADX INFO: renamed from: K3.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {
        public c() {
        }
    }

    /* JADX INFO: renamed from: K3.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final Handler f10585a;

        /* JADX INFO: renamed from: b */
        public final a f10586b;

        /* JADX INFO: renamed from: K3.x$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AudioTrack.StreamEventCallback {
            public a() {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(AudioTrack audioTrack, int i10) {
                C3199x.this.f10573j.m1055f(-1, new C0638a(1));
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onPresentationEnded(AudioTrack audioTrack) {
                C3199x.this.f10573j.m1055f(-1, new C1505A(2));
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(AudioTrack audioTrack) {
                C3199x.this.f10573j.m1055f(-1, new C0638a(1));
            }
        }

        public d() {
            Handler handlerM1002p = C0519d0.m1002p(null);
            this.f10585a = handlerM1002p;
            a aVar = new a();
            this.f10586b = aVar;
            C3199x.this.f10564a.registerStreamEventCallback(new ExecutorC3153A(handlerM1002p), aVar);
        }
    }

    public C3199x(AudioTrack audioTrack, InterfaceC3184i.f fVar, a aVar, float f10, C0503Q c0503q) {
        this.f10564a = audioTrack;
        this.f10565b = fVar;
        this.f10566c = f10;
        this.f10567d = aVar;
        boolean zM964I = C0519d0.m964I(fVar.f10494a);
        this.f10570g = zM964I;
        if (zM964I) {
            this.f10571h = C0519d0.m1005s(fVar.f10494a) * Integer.bitCount(fVar.f10496c);
        } else {
            this.f10571h = -1;
        }
        this.f10569f = new C3158F(new c(), c0503q, audioTrack, fVar.f10494a, this.f10571h, fVar.f10499f);
        if (aVar != null) {
            this.f10568e = new b(audioTrack, aVar);
        }
        this.f10572i = mo5033g() ? new d() : null;
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: a */
    public final void mo5027a(AudioDeviceInfo audioDeviceInfo) {
        this.f10564a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: b */
    public final void mo5028b(C25704E c25704e) {
        AudioTrack audioTrack = this.f10564a;
        try {
            audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(C0519d0.m995i(c25704e.f88372a, 0.1f, this.f10566c)).setPitch(C0519d0.m995i(c25704e.f88373b, 0.1f, 8.0f)).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e10) {
            C0550x.m1063h("Failed to set playback params", e10);
        }
        float speed = audioTrack.getPlaybackParams().getSpeed();
        C3158F c3158f = this.f10569f;
        c3158f.f10279i = speed;
        c3158f.f10278h.m5039a(0);
        c3158f.f10281k = 0L;
        c3158f.f10290t = 0;
        c3158f.f10289s = 0;
        c3158f.f10282l = 0L;
        c3158f.f10295y = C16311C.TIME_UNSET;
        c3158f.f10296z = C16311C.TIME_UNSET;
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: c */
    public final boolean mo5029c() {
        long jM5040j = m5040j();
        C3158F c3158f = this.f10569f;
        if (c3158f.f10292v == C16311C.TIME_UNSET || jM5040j <= 0) {
            return false;
        }
        c3158f.f10272b.getClass();
        return SystemClock.elapsedRealtime() - c3158f.f10292v >= 200;
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: d */
    public final void mo5030d() {
        AudioTrack audioTrack = this.f10564a;
        if (audioTrack.getPlayState() != 3) {
            return;
        }
        audioTrack.setOffloadEndOfStream();
        C3158F c3158f = this.f10569f;
        c3158f.f10269A = true;
        c3158f.f10278h.f10544a.f10558f = true;
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: e */
    public final void mo5031e(C2478R0 c2478r0) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdM3951a = c2478r0.m3951a();
        LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionIdM3951a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f10564a.setLogSessionId(logSessionIdM3951a);
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: f */
    public final void mo5032f(int i10, int i11) {
        this.f10564a.setOffloadDelayPadding(i10, i11);
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: g */
    public final boolean mo5033g() {
        return this.f10564a.isOffloadedPlayback();
    }

    @Override // p216K3.InterfaceC3183h
    public final int getAudioSessionId() {
        return this.f10564a.getAudioSessionId();
    }

    @Override // p216K3.InterfaceC3183h
    public final C25704E getPlaybackParameters() {
        PlaybackParams playbackParams = this.f10564a.getPlaybackParams();
        return new C25704E(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0289  */
    /* JADX WARN: Code duplicated, block: B:95:0x0294  */
    /* JADX WARN: Code duplicated, block: B:96:0x0299  */
    @Override // p216K3.InterfaceC3183h
    public final long getPositionUs() {
        C3158F c3158f;
        AudioTrack audioTrack;
        long j10;
        long j11;
        boolean z10;
        C0503Q c0503q;
        C3158F c3158f2;
        long jM4945b;
        int i10;
        long j12;
        long j13;
        long j14;
        boolean z11;
        long j15;
        AudioTimestamp audioTimestamp;
        boolean z12;
        Method method;
        C3158F c3158f3 = this.f10569f;
        AudioTrack audioTrack2 = c3158f3.f10274d;
        int playState = audioTrack2.getPlayState();
        C3197v c3197v = c3158f3.f10278h;
        C0503Q c0503q2 = c3158f3.f10272b;
        if (playState == 3) {
            c0503q2.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - c3158f3.f10282l >= 30000) {
                long jM975T = C0519d0.m975T(c3158f3.f10275e, c3158f3.m4944a());
                if (jM975T != 0) {
                    int i11 = c3158f3.f10289s;
                    long jM957B = C0519d0.m957B(jM975T, c3158f3.f10279i) - jNanoTime;
                    long[] jArr = c3158f3.f10273c;
                    jArr[i11] = jM957B;
                    c3158f3.f10289s = (c3158f3.f10289s + 1) % 10;
                    int i12 = c3158f3.f10290t;
                    if (i12 < 10) {
                        c3158f3.f10290t = i12 + 1;
                    }
                    c3158f3.f10282l = jNanoTime;
                    c3158f3.f10281k = 0L;
                    int i13 = 0;
                    while (true) {
                        int i14 = c3158f3.f10290t;
                        j12 = jNanoTime;
                        if (i13 >= i14) {
                            break;
                        }
                        c3158f3.f10281k = (jArr[i13] / ((long) i14)) + c3158f3.f10281k;
                        i13++;
                        jNanoTime = j12;
                    }
                } else {
                    c3158f = c3158f3;
                    audioTrack = audioTrack2;
                    j11 = 0;
                    z10 = false;
                    c0503q = c0503q2;
                    j10 = 1000;
                }
            } else {
                j12 = jNanoTime;
            }
            long j16 = c3158f3.f10284n;
            if (!c3158f3.f10277g || (method = c3158f3.f10283m) == null || j12 - c3158f3.f10285o < 500000) {
                j13 = 500000;
                j14 = j12;
            } else {
                try {
                    Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                    int i15 = C0519d0.f1713a;
                    j13 = 500000;
                    try {
                        long jIntValue = (((long) num.intValue()) * 1000) - c3158f3.f10276f;
                        c3158f3.f10284n = jIntValue;
                        long jMax = Math.max(jIntValue, 0L);
                        c3158f3.f10284n = jMax;
                        if (jMax > 10000000) {
                            C0550x.m1062g("Ignoring impossibly large audio latency: " + jMax);
                            c3158f3.f10284n = 0L;
                        }
                    } catch (Exception unused) {
                        c3158f3.f10283m = null;
                    }
                } catch (Exception unused2) {
                    j13 = 500000;
                }
                j14 = j12;
                c3158f3.f10285o = j14;
            }
            j11 = 0;
            boolean z13 = j16 != c3158f3.f10284n;
            float f10 = c3158f3.f10279i;
            long jM4945b2 = c3158f3.m4945b(j14);
            if (z13 || j14 - c3197v.f10550g >= c3197v.f10549f) {
                c3197v.f10550g = j14;
                C3197v.a aVar = c3197v.f10544a;
                AudioTrack audioTrack3 = aVar.f10553a;
                AudioTimestamp audioTimestamp2 = aVar.f10554b;
                boolean timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                if (timestamp) {
                    long j17 = audioTimestamp2.framePosition;
                    long j18 = aVar.f10556d;
                    if (j18 > j17) {
                        if (aVar.f10558f) {
                            aVar.f10559g += j18;
                            aVar.f10558f = false;
                        } else {
                            aVar.f10555c++;
                        }
                    }
                    aVar.f10556d = j17;
                    aVar.f10557e = j17 + aVar.f10559g + (aVar.f10555c << 32);
                } else {
                    j11 = 0;
                }
                int i16 = c3197v.f10545b;
                if (timestamp) {
                    long j19 = audioTimestamp2.nanoTime / j10;
                    c0503q = c0503q2;
                    long jM1011y = C0519d0.m1011y(j14 - (aVar.f10554b.nanoTime / j10), f10) + C0519d0.m975T(i16, aVar.f10557e);
                    long jAbs = Math.abs(j19 - j14);
                    c cVar = c3197v.f10546c;
                    if (jAbs > 5000000) {
                        long j20 = aVar.f10557e;
                        cVar.getClass();
                        StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                        sb2.append(j20);
                        sb2.append(", ");
                        sb2.append(j19);
                        long j21 = j14;
                        C2446B.m3849c(sb2, ", ", j21, ", ");
                        sb2.append(jM4945b2);
                        sb2.append(", ");
                        sb2.append(C3199x.this.m5040j());
                        C0550x.m1062g(sb2.toString());
                        c3197v.m5039a(4);
                        z11 = timestamp;
                        audioTrack = audioTrack2;
                        c3158f = c3158f3;
                        audioTimestamp = audioTimestamp2;
                        j15 = j21;
                    } else {
                        z11 = timestamp;
                        audioTrack = audioTrack2;
                        j15 = j14;
                        if (Math.abs(jM1011y - jM4945b2) > 5000000) {
                            audioTimestamp = audioTimestamp2;
                            long j22 = aVar.f10557e;
                            cVar.getClass();
                            c3158f = c3158f3;
                            StringBuilder sb3 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb3.append(j22);
                            sb3.append(", ");
                            sb3.append(j19);
                            C2446B.m3849c(sb3, ", ", j15, ", ");
                            sb3.append(jM4945b2);
                            sb3.append(", ");
                            sb3.append(C3199x.this.m5040j());
                            C0550x.m1062g(sb3.toString());
                            c3197v.m5039a(4);
                        } else {
                            c3158f = c3158f3;
                            audioTimestamp = audioTimestamp2;
                            if (c3197v.f10547d == 4) {
                                c3197v.m5039a(0);
                            }
                        }
                    }
                } else {
                    z11 = timestamp;
                    audioTrack = audioTrack2;
                    c0503q = c0503q2;
                    j15 = j14;
                    c3158f = c3158f3;
                    audioTimestamp = audioTimestamp2;
                }
                int i17 = c3197v.f10547d;
                if (i17 == 0) {
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z10 = false;
                    if (z11) {
                        long j23 = audioTimestamp3.nanoTime;
                        if (j23 / j10 >= c3197v.f10548e) {
                            c3197v.f10551h = aVar.f10557e;
                            c3197v.f10552i = j23 / j10;
                            c3197v.m5039a(1);
                        }
                    } else if (j15 - c3197v.f10548e > j13) {
                        c3197v.m5039a(3);
                    }
                } else if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 != 4) {
                                throw new IllegalStateException();
                            }
                        } else if (z11) {
                            z12 = false;
                            c3197v.m5039a(0);
                        }
                        z10 = false;
                    } else {
                        z12 = false;
                        if (!z11) {
                            c3197v.m5039a(0);
                        }
                    }
                    z10 = z12;
                } else if (z11) {
                    long j24 = aVar.f10557e;
                    long j25 = c3197v.f10551h;
                    if (j24 > j25) {
                        if (Math.abs((C0519d0.m1011y(j15 - (aVar.f10554b.nanoTime / j10), f10) + C0519d0.m975T(i16, aVar.f10557e)) - (C0519d0.m1011y(j15 - c3197v.f10552i, f10) + C0519d0.m975T(i16, j25))) < j10) {
                            c3197v.m5039a(2);
                        } else if (j15 - c3197v.f10548e > 2000000) {
                            c3197v.m5039a(3);
                        } else {
                            c3197v.f10551h = aVar.f10557e;
                            c3197v.f10552i = audioTimestamp.nanoTime / j10;
                        }
                    } else if (j15 - c3197v.f10548e > 2000000) {
                        c3197v.m5039a(3);
                    } else {
                        c3197v.f10551h = aVar.f10557e;
                        c3197v.f10552i = audioTimestamp.nanoTime / j10;
                    }
                    z10 = false;
                } else {
                    z10 = false;
                    c3197v.m5039a(0);
                }
            } else {
                audioTrack = audioTrack2;
                c3158f = c3158f3;
                z10 = false;
                c0503q = c0503q2;
                j11 = 0;
            }
        } else {
            c3158f = c3158f3;
            audioTrack = audioTrack2;
            j10 = 1000;
            j11 = 0;
            z10 = false;
            c0503q = c0503q2;
        }
        c0503q.getClass();
        long jNanoTime2 = System.nanoTime() / j10;
        boolean z14 = c3197v.f10547d == 2 ? true : z10;
        if (z14) {
            c3158f2 = c3158f;
            float f11 = c3158f2.f10279i;
            C3197v.a aVar2 = c3197v.f10544a;
            jM4945b = C0519d0.m1011y(jNanoTime2 - (aVar2.f10554b.nanoTime / j10), f11) + C0519d0.m975T(c3197v.f10545b, aVar2.f10557e);
        } else {
            c3158f2 = c3158f;
            jM4945b = c3158f2.m4945b(jNanoTime2);
        }
        long jM997k = jM4945b;
        int playState2 = audioTrack.getPlayState();
        if (playState2 == 3) {
            if (z14 || ((i10 = c3197v.f10547d) != 0 && i10 != 1)) {
                c3158f2.m4947d(jM997k);
            }
            long j26 = c3158f2.f10296z;
            if (j26 != C16311C.TIME_UNSET) {
                long j27 = jM997k - c3158f2.f10295y;
                long jM1011y2 = C0519d0.m1011y(jNanoTime2 - j26, c3158f2.f10279i);
                long j28 = c3158f2.f10295y + jM1011y2;
                long jAbs2 = Math.abs(j28 - jM997k);
                if (j27 != j11 && jAbs2 < 1000000) {
                    long j29 = (jM1011y2 * 10) / 100;
                    jM997k = C0519d0.m997k(jM997k, j28 - j29, j28 + j29);
                }
            }
            c3158f2.f10296z = jNanoTime2;
            c3158f2.f10295y = jM997k;
        } else if (playState2 == 1) {
            c3158f2.m4947d(jM997k);
        }
        return jM997k;
    }

    @Override // p216K3.InterfaceC3183h
    public final int getSampleRate() {
        return this.f10564a.getSampleRate();
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: h */
    public final boolean mo5034h(long j10, int i10, ByteBuffer byteBuffer) throws InterfaceC3183h.b {
        int iWrite;
        boolean z10;
        a aVar;
        C3157E c3157e;
        C3178c c3178c;
        InterfaceC3184i.f fVar = this.f10565b;
        boolean z11 = this.f10570g;
        if (!z11 && this.f10578o == 0) {
            this.f10578o = C3165M.m4954i(fVar.f10494a, byteBuffer);
        }
        C0549w<InterfaceC3183h.a> c0549w = this.f10573j;
        c0549w.getClass();
        boolean z12 = Thread.currentThread() == c0549w.f1813b;
        AudioTrack audioTrack = this.f10564a;
        if (z12) {
            m5040j();
            int underrunCount = audioTrack.getUnderrunCount();
            boolean z13 = underrunCount > this.f10579p;
            this.f10579p = underrunCount;
            if (z13) {
                c0549w.m1055f(-1, new C1939b(3));
            }
        }
        int iRemaining = byteBuffer.remaining();
        if (fVar.f10497d) {
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f10577n;
            } else {
                this.f10577n = j10;
            }
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j10 * 1000);
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z10 = iWrite == iRemaining;
            if (z11) {
                this.f10575l += (long) iWrite;
                return z10;
            }
            if (z10) {
                this.f10576m = (((long) this.f10578o) * ((long) i10)) + this.f10576m;
            }
            return z10;
        }
        z10 = iWrite == -6 || iWrite == -32;
        if (z10 && (aVar = this.f10567d) != null && (c3178c = (c3157e = C3157E.this).f10260i) != null) {
            C3176a c3176a = C3176a.f10432f;
            c3157e.f10259h = c3176a;
            c3178c.m5023b(c3176a);
        }
        throw new InterfaceC3183h.b(iWrite, z10);
    }

    @Override // p216K3.InterfaceC3183h
    /* JADX INFO: renamed from: i */
    public final long mo5035i() {
        return this.f10564a.getBufferSizeInFrames();
    }

    /* JADX INFO: renamed from: j */
    public final long m5040j() {
        if (!this.f10570g) {
            return this.f10576m;
        }
        long j10 = this.f10575l;
        long j11 = this.f10571h;
        int i10 = C0519d0.f1713a;
        return ((j10 + j11) - 1) / j11;
    }

    @Override // p216K3.InterfaceC3183h
    public final void pause() {
        C3158F c3158f = this.f10569f;
        c3158f.f10281k = 0L;
        c3158f.f10290t = 0;
        c3158f.f10289s = 0;
        c3158f.f10282l = 0L;
        c3158f.f10295y = C16311C.TIME_UNSET;
        c3158f.f10296z = C16311C.TIME_UNSET;
        if (c3158f.f10291u == C16311C.TIME_UNSET) {
            c3158f.f10278h.m5039a(0);
        }
        c3158f.f10293w = c3158f.m4944a();
        if (!this.f10574k || mo5033g()) {
            this.f10564a.pause();
        }
    }

    @Override // p216K3.InterfaceC3183h
    public final void play() {
        C3158F c3158f = this.f10569f;
        if (c3158f.f10291u != C16311C.TIME_UNSET) {
            c3158f.f10272b.getClass();
            c3158f.f10291u = C0519d0.m969N(SystemClock.elapsedRealtime());
        }
        c3158f.f10280j = C0519d0.m975T(c3158f.f10275e, c3158f.m4944a());
        c3158f.f10278h.m5039a(0);
        if (!this.f10574k || mo5033g()) {
            this.f10564a.play();
        }
    }

    @Override // p216K3.InterfaceC3183h
    public final void release() {
        if (this.f10569f.f10274d.getPlayState() == 3) {
            this.f10564a.pause();
        }
        if (mo5033g()) {
            d dVar = this.f10572i;
            dVar.getClass();
            C3199x.this.f10564a.unregisterStreamEventCallback(dVar.f10586b);
            dVar.f10585a.removeCallbacksAndMessages(null);
        }
        b bVar = this.f10568e;
        if (bVar != null) {
            C3200y c3200y = bVar.f10583d;
            c3200y.getClass();
            bVar.f10580a.removeOnRoutingChangedListener(c3200y);
            bVar.f10583d = null;
            this.f10568e = null;
        }
        AudioTrack audioTrack = this.f10564a;
        C0549w<InterfaceC3183h.a> c0549w = this.f10573j;
        Handler handlerM1002p = C0519d0.m1002p(null);
        synchronized (f10561q) {
            try {
                if (f10562r == null) {
                    f10562r = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC0513a0());
                }
                f10563s++;
                f10562r.schedule(new RunnableC2843m(audioTrack, handlerM1002p, c0549w, 1), 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p216K3.InterfaceC3183h
    public final void setVolume(float f10) {
        this.f10564a.setVolume(f10);
    }

    @Override // p216K3.InterfaceC3183h
    public final void stop() {
        if (this.f10574k) {
            return;
        }
        this.f10574k = true;
        long jM5040j = m5040j();
        C3158F c3158f = this.f10569f;
        c3158f.f10293w = c3158f.m4944a();
        c3158f.f10272b.getClass();
        c3158f.f10291u = C0519d0.m969N(SystemClock.elapsedRealtime());
        c3158f.f10294x = jM5040j;
        this.f10564a.stop();
    }
}
