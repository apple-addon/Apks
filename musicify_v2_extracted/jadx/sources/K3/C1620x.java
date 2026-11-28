package K3;

import C3.C0984b;
import C3.C1004w;
import C3.C1005x;
import C3.a0;
import C3.d0;
import J3.R0;
import J4.RunnableC1401g1;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: K3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1620x implements InterfaceC1605h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f10442q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static ScheduledExecutorService f10443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f10444s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioTrack f10445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1606i.f f10446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f10447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f10448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f10449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F f10450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f10453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1004w<InterfaceC1605h.a> f10454j = new C1004w<>(Thread.currentThread());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10455k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f10456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f10457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10459p;

    /* JADX INFO: renamed from: K3.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: K3.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioTrack f10460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f10461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Handler f10462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public y f10463d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [K3.y, android.media.AudioRouting$OnRoutingChangedListener] */
        public b(AudioTrack audioTrack, a aVar) {
            this.f10460a = audioTrack;
            this.f10461b = aVar;
            Handler handlerP = d0.p(null);
            this.f10462c = handlerP;
            ?? r10 = new AudioRouting.OnRoutingChangedListener() { // from class: K3.y
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    C1620x.b bVar = this.f10469a;
                    if (bVar.f10463d == null) {
                        return;
                    }
                    C0984b.e().execute(new RunnableC1401g1(bVar, 1, audioRouting));
                }
            };
            this.f10463d = r10;
            audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r10, handlerP);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Handler f10465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f10466b;

        /* JADX INFO: renamed from: K3.x$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends AudioTrack.StreamEventCallback {
            public a() {
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onDataRequest(AudioTrack audioTrack, int i10) {
                C1620x.this.f10454j.f(-1, new Cg.a(1));
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onPresentationEnded(AudioTrack audioTrack) {
                C1620x.this.f10454j.f(-1, new G4.A(2));
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public final void onTearDown(AudioTrack audioTrack) {
                C1620x.this.f10454j.f(-1, new Cg.a(1));
            }
        }

        public d() {
            Handler handlerP = d0.p(null);
            this.f10465a = handlerP;
            a aVar = new a();
            this.f10466b = aVar;
            C1620x.this.f10445a.registerStreamEventCallback(new A(handlerP), aVar);
        }
    }

    public C1620x(AudioTrack audioTrack, InterfaceC1606i.f fVar, a aVar, float f10, C3.Q q2) {
        this.f10445a = audioTrack;
        this.f10446b = fVar;
        this.f10447c = f10;
        this.f10448d = aVar;
        boolean zI = d0.I(fVar.f10375a);
        this.f10451g = zI;
        if (zI) {
            this.f10452h = d0.s(fVar.f10375a) * Integer.bitCount(fVar.f10377c);
        } else {
            this.f10452h = -1;
        }
        this.f10450f = new F(new c(), q2, audioTrack, fVar.f10375a, this.f10452h, fVar.f10380f);
        if (aVar != null) {
            this.f10449e = new b(audioTrack, aVar);
        }
        this.f10453i = g() ? new d() : null;
    }

    @Override // K3.InterfaceC1605h
    public final void a(AudioDeviceInfo audioDeviceInfo) {
        this.f10445a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // K3.InterfaceC1605h
    public final void b(p509z3.E e10) {
        AudioTrack audioTrack = this.f10445a;
        try {
            audioTrack.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(d0.i(e10.f86454a, 0.1f, this.f10447c)).setPitch(d0.i(e10.f86455b, 0.1f, 8.0f)).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e11) {
            C1005x.h("Failed to set playback params", e11);
        }
        float speed = audioTrack.getPlaybackParams().getSpeed();
        F f10 = this.f10450f;
        f10.f10166i = speed;
        f10.f10165h.a(0);
        f10.f10168k = 0L;
        f10.f10176t = 0;
        f10.f10175s = 0;
        f10.l = 0L;
        f10.f10180y = com.google.android.exoplayer2.C.TIME_UNSET;
        f10.f10181z = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // K3.InterfaceC1605h
    public final boolean c() {
        long j10 = j();
        F f10 = this.f10450f;
        if (f10.f10178v == com.google.android.exoplayer2.C.TIME_UNSET || j10 <= 0) {
            return false;
        }
        f10.f10159b.getClass();
        return SystemClock.elapsedRealtime() - f10.f10178v >= 200;
    }

    @Override // K3.InterfaceC1605h
    public final void d() {
        AudioTrack audioTrack = this.f10445a;
        if (audioTrack.getPlayState() != 3) {
            return;
        }
        audioTrack.setOffloadEndOfStream();
        F f10 = this.f10450f;
        f10.f10156A = true;
        f10.f10165h.f10425a.f10439f = true;
    }

    @Override // K3.InterfaceC1605h
    public final void e(R0 r10) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = r10.a();
        LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
        if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f10445a.setLogSessionId(logSessionIdA);
    }

    @Override // K3.InterfaceC1605h
    public final void f(int i10, int i11) {
        this.f10445a.setOffloadDelayPadding(i10, i11);
    }

    @Override // K3.InterfaceC1605h
    public final boolean g() {
        return this.f10445a.isOffloadedPlayback();
    }

    @Override // K3.InterfaceC1605h
    public final int getAudioSessionId() {
        return this.f10445a.getAudioSessionId();
    }

    @Override // K3.InterfaceC1605h
    public final p509z3.E getPlaybackParameters() {
        PlaybackParams playbackParams = this.f10445a.getPlaybackParams();
        return new p509z3.E(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0289  */
    /* JADX WARN: Code duplicated, block: B:95:0x0294  */
    /* JADX WARN: Code duplicated, block: B:96:0x0299  */
    @Override // K3.InterfaceC1605h
    public final long getPositionUs() {
        F f10;
        AudioTrack audioTrack;
        long j10;
        long j11;
        boolean z10;
        C3.Q q2;
        F f11;
        long jB;
        int i10;
        long j12;
        long j13;
        long j14;
        boolean z11;
        long j15;
        AudioTimestamp audioTimestamp;
        boolean z12;
        Method method;
        F f12 = this.f10450f;
        AudioTrack audioTrack2 = f12.f10161d;
        int playState = audioTrack2.getPlayState();
        C1618v c1618v = f12.f10165h;
        C3.Q q10 = f12.f10159b;
        if (playState == 3) {
            q10.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            if (jNanoTime - f12.l >= 30000) {
                long jT = d0.T(f12.f10162e, f12.a());
                if (jT != 0) {
                    int i11 = f12.f10175s;
                    long jB2 = d0.B(jT, f12.f10166i) - jNanoTime;
                    long[] jArr = f12.f10160c;
                    jArr[i11] = jB2;
                    f12.f10175s = (f12.f10175s + 1) % 10;
                    int i12 = f12.f10176t;
                    if (i12 < 10) {
                        f12.f10176t = i12 + 1;
                    }
                    f12.l = jNanoTime;
                    f12.f10168k = 0L;
                    int i13 = 0;
                    while (true) {
                        int i14 = f12.f10176t;
                        j12 = jNanoTime;
                        if (i13 >= i14) {
                            break;
                        }
                        f12.f10168k = (jArr[i13] / ((long) i14)) + f12.f10168k;
                        i13++;
                        jNanoTime = j12;
                    }
                } else {
                    f10 = f12;
                    audioTrack = audioTrack2;
                    j11 = 0;
                    z10 = false;
                    q2 = q10;
                    j10 = 1000;
                }
            } else {
                j12 = jNanoTime;
            }
            long j16 = f12.f10170n;
            if (!f12.f10164g || (method = f12.f10169m) == null || j12 - f12.f10171o < 500000) {
                j13 = 500000;
                j14 = j12;
            } else {
                try {
                    Integer num = (Integer) method.invoke(audioTrack2, new Object[0]);
                    int i15 = d0.f1720a;
                    j13 = 500000;
                    try {
                        long jIntValue = (((long) num.intValue()) * 1000) - f12.f10163f;
                        f12.f10170n = jIntValue;
                        long jMax = Math.max(jIntValue, 0L);
                        f12.f10170n = jMax;
                        if (jMax > 10000000) {
                            C1005x.g("Ignoring impossibly large audio latency: " + jMax);
                            f12.f10170n = 0L;
                        }
                    } catch (Exception unused) {
                        f12.f10169m = null;
                    }
                } catch (Exception unused2) {
                    j13 = 500000;
                }
                j14 = j12;
                f12.f10171o = j14;
            }
            j11 = 0;
            boolean z13 = j16 != f12.f10170n;
            float f13 = f12.f10166i;
            long jB3 = f12.b(j14);
            if (z13 || j14 - c1618v.f10431g >= c1618v.f10430f) {
                c1618v.f10431g = j14;
                C1618v.a aVar = c1618v.f10425a;
                AudioTrack audioTrack3 = aVar.f10434a;
                AudioTimestamp audioTimestamp2 = aVar.f10435b;
                boolean timestamp = audioTrack3.getTimestamp(audioTimestamp2);
                if (timestamp) {
                    long j17 = audioTimestamp2.framePosition;
                    long j18 = aVar.f10437d;
                    if (j18 > j17) {
                        if (aVar.f10439f) {
                            aVar.f10440g += j18;
                            aVar.f10439f = false;
                        } else {
                            aVar.f10436c++;
                        }
                    }
                    aVar.f10437d = j17;
                    aVar.f10438e = j17 + aVar.f10440g + (aVar.f10436c << 32);
                } else {
                    j11 = 0;
                }
                int i16 = c1618v.f10426b;
                if (timestamp) {
                    long j19 = audioTimestamp2.nanoTime / j10;
                    q2 = q10;
                    long jY = d0.y(j14 - (aVar.f10435b.nanoTime / j10), f13) + d0.T(i16, aVar.f10438e);
                    long jAbs = Math.abs(j19 - j14);
                    c cVar = c1618v.f10427c;
                    if (jAbs > 5000000) {
                        long j20 = aVar.f10438e;
                        cVar.getClass();
                        StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                        sb2.append(j20);
                        sb2.append(", ");
                        sb2.append(j19);
                        long j21 = j14;
                        J3.B.c(sb2, ", ", j21, ", ");
                        sb2.append(jB3);
                        sb2.append(", ");
                        sb2.append(C1620x.this.j());
                        C1005x.g(sb2.toString());
                        c1618v.a(4);
                        z11 = timestamp;
                        audioTrack = audioTrack2;
                        f10 = f12;
                        audioTimestamp = audioTimestamp2;
                        j15 = j21;
                    } else {
                        z11 = timestamp;
                        audioTrack = audioTrack2;
                        j15 = j14;
                        if (Math.abs(jY - jB3) > 5000000) {
                            audioTimestamp = audioTimestamp2;
                            long j22 = aVar.f10438e;
                            cVar.getClass();
                            f10 = f12;
                            StringBuilder sb3 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb3.append(j22);
                            sb3.append(", ");
                            sb3.append(j19);
                            J3.B.c(sb3, ", ", j15, ", ");
                            sb3.append(jB3);
                            sb3.append(", ");
                            sb3.append(C1620x.this.j());
                            C1005x.g(sb3.toString());
                            c1618v.a(4);
                        } else {
                            f10 = f12;
                            audioTimestamp = audioTimestamp2;
                            if (c1618v.f10428d == 4) {
                                c1618v.a(0);
                            }
                        }
                    }
                } else {
                    z11 = timestamp;
                    audioTrack = audioTrack2;
                    q2 = q10;
                    j15 = j14;
                    f10 = f12;
                    audioTimestamp = audioTimestamp2;
                }
                int i17 = c1618v.f10428d;
                if (i17 == 0) {
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z10 = false;
                    if (z11) {
                        long j23 = audioTimestamp3.nanoTime;
                        if (j23 / j10 >= c1618v.f10429e) {
                            c1618v.f10432h = aVar.f10438e;
                            c1618v.f10433i = j23 / j10;
                            c1618v.a(1);
                        }
                    } else if (j15 - c1618v.f10429e > j13) {
                        c1618v.a(3);
                    }
                } else if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 != 4) {
                                throw new IllegalStateException();
                            }
                        } else if (z11) {
                            z12 = false;
                            c1618v.a(0);
                        }
                        z10 = false;
                    } else {
                        z12 = false;
                        if (!z11) {
                            c1618v.a(0);
                        }
                    }
                    z10 = z12;
                } else if (z11) {
                    long j24 = aVar.f10438e;
                    long j25 = c1618v.f10432h;
                    if (j24 > j25) {
                        if (Math.abs((d0.y(j15 - (aVar.f10435b.nanoTime / j10), f13) + d0.T(i16, aVar.f10438e)) - (d0.y(j15 - c1618v.f10433i, f13) + d0.T(i16, j25))) < j10) {
                            c1618v.a(2);
                        } else if (j15 - c1618v.f10429e > 2000000) {
                            c1618v.a(3);
                        } else {
                            c1618v.f10432h = aVar.f10438e;
                            c1618v.f10433i = audioTimestamp.nanoTime / j10;
                        }
                    } else if (j15 - c1618v.f10429e > 2000000) {
                        c1618v.a(3);
                    } else {
                        c1618v.f10432h = aVar.f10438e;
                        c1618v.f10433i = audioTimestamp.nanoTime / j10;
                    }
                    z10 = false;
                } else {
                    z10 = false;
                    c1618v.a(0);
                }
            } else {
                audioTrack = audioTrack2;
                f10 = f12;
                z10 = false;
                q2 = q10;
                j11 = 0;
            }
        } else {
            f10 = f12;
            audioTrack = audioTrack2;
            j10 = 1000;
            j11 = 0;
            z10 = false;
            q2 = q10;
        }
        q2.getClass();
        long jNanoTime2 = System.nanoTime() / j10;
        boolean z14 = c1618v.f10428d == 2 ? true : z10;
        if (z14) {
            f11 = f10;
            float f14 = f11.f10166i;
            C1618v.a aVar2 = c1618v.f10425a;
            jB = d0.y(jNanoTime2 - (aVar2.f10435b.nanoTime / j10), f14) + d0.T(c1618v.f10426b, aVar2.f10438e);
        } else {
            f11 = f10;
            jB = f11.b(jNanoTime2);
        }
        long jK = jB;
        int playState2 = audioTrack.getPlayState();
        if (playState2 == 3) {
            if (z14 || ((i10 = c1618v.f10428d) != 0 && i10 != 1)) {
                f11.d(jK);
            }
            long j26 = f11.f10181z;
            if (j26 != com.google.android.exoplayer2.C.TIME_UNSET) {
                long j27 = jK - f11.f10180y;
                long jY2 = d0.y(jNanoTime2 - j26, f11.f10166i);
                long j28 = f11.f10180y + jY2;
                long jAbs2 = Math.abs(j28 - jK);
                if (j27 != j11 && jAbs2 < 1000000) {
                    long j29 = (jY2 * 10) / 100;
                    jK = d0.k(jK, j28 - j29, j28 + j29);
                }
            }
            f11.f10181z = jNanoTime2;
            f11.f10180y = jK;
        } else if (playState2 == 1) {
            f11.d(jK);
        }
        return jK;
    }

    @Override // K3.InterfaceC1605h
    public final int getSampleRate() {
        return this.f10445a.getSampleRate();
    }

    @Override // K3.InterfaceC1605h
    public final boolean h(long j10, int i10, ByteBuffer byteBuffer) throws InterfaceC1605h.b {
        int iWrite;
        boolean z10;
        a aVar;
        E e10;
        C1600c c1600c;
        InterfaceC1606i.f fVar = this.f10446b;
        boolean z11 = this.f10451g;
        if (!z11 && this.f10458o == 0) {
            this.f10458o = M.i(fVar.f10375a, byteBuffer);
        }
        C1004w<InterfaceC1605h.a> c1004w = this.f10454j;
        c1004w.getClass();
        boolean z12 = Thread.currentThread() == c1004w.f1819b;
        AudioTrack audioTrack = this.f10445a;
        if (z12) {
            j();
            int underrunCount = audioTrack.getUnderrunCount();
            boolean z13 = underrunCount > this.f10459p;
            this.f10459p = underrunCount;
            if (z13) {
                c1004w.f(-1, new Hd.b(3));
            }
        }
        int iRemaining = byteBuffer.remaining();
        if (fVar.f10378d) {
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f10457n;
            } else {
                this.f10457n = j10;
            }
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j10 * 1000);
        } else {
            iWrite = audioTrack.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite >= 0) {
            z10 = iWrite == iRemaining;
            if (z11) {
                this.l += (long) iWrite;
                return z10;
            }
            if (z10) {
                this.f10456m = (((long) this.f10458o) * ((long) i10)) + this.f10456m;
            }
            return z10;
        }
        z10 = iWrite == -6 || iWrite == -32;
        if (z10 && (aVar = this.f10448d) != null && (c1600c = (e10 = E.this).f10147i) != null) {
            C1598a c1598a = C1598a.f10313f;
            e10.f10146h = c1598a;
            c1600c.b(c1598a);
        }
        throw new InterfaceC1605h.b(iWrite, z10);
    }

    @Override // K3.InterfaceC1605h
    public final long i() {
        return this.f10445a.getBufferSizeInFrames();
    }

    public final long j() {
        if (!this.f10451g) {
            return this.f10456m;
        }
        long j10 = this.l;
        long j11 = this.f10452h;
        int i10 = d0.f1720a;
        return ((j10 + j11) - 1) / j11;
    }

    @Override // K3.InterfaceC1605h
    public final void pause() {
        F f10 = this.f10450f;
        f10.f10168k = 0L;
        f10.f10176t = 0;
        f10.f10175s = 0;
        f10.l = 0L;
        f10.f10180y = com.google.android.exoplayer2.C.TIME_UNSET;
        f10.f10181z = com.google.android.exoplayer2.C.TIME_UNSET;
        if (f10.f10177u == com.google.android.exoplayer2.C.TIME_UNSET) {
            f10.f10165h.a(0);
        }
        f10.w = f10.a();
        if (!this.f10455k || g()) {
            this.f10445a.pause();
        }
    }

    @Override // K3.InterfaceC1605h
    public final void play() {
        F f10 = this.f10450f;
        if (f10.f10177u != com.google.android.exoplayer2.C.TIME_UNSET) {
            f10.f10159b.getClass();
            f10.f10177u = d0.N(SystemClock.elapsedRealtime());
        }
        f10.f10167j = d0.T(f10.f10162e, f10.a());
        f10.f10165h.a(0);
        if (!this.f10455k || g()) {
            this.f10445a.play();
        }
    }

    @Override // K3.InterfaceC1605h
    public final void release() {
        if (this.f10450f.f10161d.getPlayState() == 3) {
            this.f10445a.pause();
        }
        if (g()) {
            d dVar = this.f10453i;
            dVar.getClass();
            C1620x.this.f10445a.unregisterStreamEventCallback(dVar.f10466b);
            dVar.f10465a.removeCallbacksAndMessages(null);
        }
        b bVar = this.f10449e;
        if (bVar != null) {
            y yVar = bVar.f10463d;
            yVar.getClass();
            bVar.f10460a.removeOnRoutingChangedListener(yVar);
            bVar.f10463d = null;
            this.f10449e = null;
        }
        AudioTrack audioTrack = this.f10445a;
        C1004w<InterfaceC1605h.a> c1004w = this.f10454j;
        Handler handlerP = d0.p(null);
        synchronized (f10442q) {
            try {
                if (f10443r == null) {
                    f10443r = Executors.newSingleThreadScheduledExecutor(new a0());
                }
                f10444s++;
                f10443r.schedule(new J6.m(audioTrack, handlerP, c1004w, 1), 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // K3.InterfaceC1605h
    public final void setVolume(float f10) {
        this.f10445a.setVolume(f10);
    }

    @Override // K3.InterfaceC1605h
    public final void stop() {
        if (this.f10455k) {
            return;
        }
        this.f10455k = true;
        long j10 = j();
        F f10 = this.f10450f;
        f10.w = f10.a();
        f10.f10159b.getClass();
        f10.f10177u = d0.N(SystemClock.elapsedRealtime());
        f10.f10179x = j10;
        this.f10445a.stop();
    }
}
