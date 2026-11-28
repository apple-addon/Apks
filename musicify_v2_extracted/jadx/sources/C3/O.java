package C3;

import I3.C1290k;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.c f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q f1649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z3.M.b f1650e = new z3.M.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC1001t f1651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f1652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f1654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f1655j;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1662g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1663h;

        public b(int i10) {
            this.f1656a = i10;
        }

        public final void a() {
            InterfaceC1001t interfaceC1001t;
            O o10 = O.this;
            int playbackState = o10.f1646a.getPlaybackState();
            InterfaceC1001t interfaceC1001t2 = o10.f1651f;
            if (playbackState == 2) {
                androidx.media3.exoplayer.c cVar = o10.f1646a;
                if (cVar.getPlayWhenReady() && cVar.getPlaybackSuppressionReason() == 0) {
                    p509z3.M currentTimeline = cVar.getCurrentTimeline();
                    Object objL = currentTimeline.p() ? null : currentTimeline.l(cVar.getCurrentPeriodIndex());
                    int currentAdGroupIndex = cVar.getCurrentAdGroupIndex();
                    int currentAdIndexInAdGroup = cVar.getCurrentAdIndexInAdGroup();
                    long bufferedPosition = cVar.getBufferedPosition();
                    long jMax = Math.max(0L, cVar.getTotalBufferedDuration() - Math.max(0L, bufferedPosition - cVar.getCurrentPosition()));
                    if (objL != null && currentAdGroupIndex == -1) {
                        bufferedPosition -= d0.e0(currentTimeline.g(objL, o10.f1650e).f86508e);
                    }
                    o10.f1649d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z10 = this.f1662g;
                    int i10 = this.f1656a;
                    if (z10 && Objects.equals(objL, this.f1657b) && currentAdGroupIndex == this.f1658c && currentAdIndexInAdGroup == this.f1659d) {
                        interfaceC1001t = interfaceC1001t2;
                        if (bufferedPosition == this.f1660e && jMax == this.f1661f) {
                            if (jElapsedRealtime - this.f1663h >= i10) {
                                P p8 = new P(1, i10);
                                androidx.media3.exoplayer.c.b bVar = (androidx.media3.exoplayer.c.b) o10.f1648c;
                                bVar.getClass();
                                androidx.media3.exoplayer.c.this.H0(new C1290k(2, p8, 1003));
                                return;
                            }
                            return;
                        }
                    } else {
                        interfaceC1001t = interfaceC1001t2;
                    }
                    this.f1662g = true;
                    this.f1663h = jElapsedRealtime;
                    this.f1657b = objL;
                    this.f1658c = currentAdGroupIndex;
                    this.f1659d = currentAdIndexInAdGroup;
                    this.f1660e = bufferedPosition;
                    this.f1661f = jMax;
                    InterfaceC1001t interfaceC1001t3 = interfaceC1001t;
                    interfaceC1001t3.removeMessages(1);
                    interfaceC1001t3.a(1, i10);
                    return;
                }
            }
            if (this.f1662g) {
                interfaceC1001t2.removeMessages(1);
            }
            this.f1662g = false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f1670f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1671g;

        public c(int i10) {
            this.f1665a = i10;
        }

        public final void a() {
            O o10 = O.this;
            boolean zIsPlaying = o10.f1646a.isPlaying();
            InterfaceC1001t interfaceC1001t = o10.f1651f;
            if (!zIsPlaying) {
                if (this.f1670f) {
                    interfaceC1001t.removeMessages(2);
                }
                this.f1670f = false;
                return;
            }
            androidx.media3.exoplayer.c cVar = o10.f1646a;
            p509z3.M currentTimeline = cVar.getCurrentTimeline();
            Object objL = currentTimeline.p() ? null : currentTimeline.l(cVar.getCurrentPeriodIndex());
            int currentAdGroupIndex = cVar.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = cVar.getCurrentAdIndexInAdGroup();
            long currentPosition = cVar.getCurrentPosition();
            if (objL != null && currentAdGroupIndex == -1) {
                currentPosition -= d0.e0(currentTimeline.g(objL, o10.f1650e).f86508e);
            }
            o10.f1649d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1670f;
            int i10 = this.f1665a;
            if (z10 && Objects.equals(objL, this.f1666b) && currentAdGroupIndex == this.f1667c && currentAdIndexInAdGroup == this.f1668d && currentPosition == this.f1669e) {
                if (jElapsedRealtime - this.f1671g >= i10) {
                    P p8 = new P(2, i10);
                    androidx.media3.exoplayer.c.b bVar = (androidx.media3.exoplayer.c.b) o10.f1648c;
                    bVar.getClass();
                    androidx.media3.exoplayer.c.this.H0(new C1290k(2, p8, 1003));
                    return;
                }
                return;
            }
            this.f1670f = true;
            this.f1671g = jElapsedRealtime;
            this.f1666b = objL;
            this.f1667c = currentAdGroupIndex;
            this.f1668d = currentAdIndexInAdGroup;
            this.f1669e = currentPosition;
            interfaceC1001t.removeMessages(2);
            interfaceC1001t.a(2, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f1674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1678f;

        public d(int i10) {
            this.f1673a = i10;
        }

        public final void a() {
            long duration;
            O o10 = O.this;
            p509z3.M currentTimeline = o10.f1646a.getCurrentTimeline();
            boolean zP = currentTimeline.p();
            androidx.media3.exoplayer.c cVar = o10.f1646a;
            Object objL = zP ? null : currentTimeline.l(cVar.getCurrentPeriodIndex());
            int currentAdGroupIndex = cVar.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = cVar.getCurrentAdIndexInAdGroup();
            long currentPosition = cVar.getCurrentPosition();
            if (objL == null || currentAdGroupIndex != -1) {
                duration = currentAdGroupIndex != -1 ? cVar.getDuration() : -9223372036854775807L;
            } else {
                z3.M.b bVar = o10.f1650e;
                currentTimeline.g(objL, bVar);
                currentPosition -= d0.e0(bVar.f86508e);
                duration = d0.e0(bVar.f86507d);
            }
            boolean zIsPlaying = cVar.isPlaying();
            InterfaceC1001t interfaceC1001t = o10.f1651f;
            if (!zIsPlaying || duration == com.google.android.exoplayer2.C.TIME_UNSET || currentPosition < duration) {
                interfaceC1001t.removeMessages(3);
                if (zIsPlaying && duration != com.google.android.exoplayer2.C.TIME_UNSET) {
                    interfaceC1001t.a(3, (int) Math.ceil((duration - currentPosition) / cVar.getPlaybackParameters().f86454a));
                }
                this.f1677e = false;
                return;
            }
            o10.f1649d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1677e;
            int i10 = this.f1673a;
            if (z10 && Objects.equals(objL, this.f1674b) && currentAdGroupIndex == this.f1675c && currentAdIndexInAdGroup == this.f1676d) {
                if (jElapsedRealtime - this.f1678f >= i10) {
                    P p8 = new P(3, i10);
                    androidx.media3.exoplayer.c.b bVar2 = (androidx.media3.exoplayer.c.b) o10.f1648c;
                    bVar2.getClass();
                    androidx.media3.exoplayer.c.this.H0(new C1290k(2, p8, 1003));
                    return;
                }
                return;
            }
            this.f1677e = true;
            this.f1678f = jElapsedRealtime;
            this.f1674b = objL;
            this.f1675c = currentAdGroupIndex;
            this.f1676d = currentAdIndexInAdGroup;
            interfaceC1001t.removeMessages(3);
            interfaceC1001t.a(3, i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1683d;

        public e(int i10) {
            this.f1680a = i10;
        }

        public final void a() {
            O o10 = O.this;
            int playbackSuppressionReason = o10.f1646a.getPlaybackSuppressionReason();
            androidx.media3.exoplayer.c cVar = o10.f1646a;
            boolean playWhenReady = cVar.getPlayWhenReady();
            InterfaceC1001t interfaceC1001t = o10.f1651f;
            if (!playWhenReady || cVar.getPlaybackState() == 1 || cVar.getPlaybackState() == 4 || playbackSuppressionReason == 0 || playbackSuppressionReason == 1) {
                if (this.f1682c) {
                    interfaceC1001t.removeMessages(4);
                }
                this.f1682c = false;
                return;
            }
            o10.f1649d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1682c;
            int i10 = this.f1680a;
            if (!z10 || this.f1681b != playbackSuppressionReason) {
                this.f1682c = true;
                this.f1683d = jElapsedRealtime;
                this.f1681b = playbackSuppressionReason;
                interfaceC1001t.removeMessages(4);
                interfaceC1001t.a(4, i10);
                return;
            }
            if (jElapsedRealtime - this.f1683d >= i10) {
                P p8 = new P(4, i10);
                androidx.media3.exoplayer.c.b bVar = (androidx.media3.exoplayer.c.b) o10.f1648c;
                bVar.getClass();
                androidx.media3.exoplayer.c.this.H0(new C1290k(2, p8, 1003));
            }
        }
    }

    public O(androidx.media3.exoplayer.c cVar, a aVar, Q q2, int i10, int i11, int i12, int i13) {
        this.f1646a = cVar;
        this.f1648c = aVar;
        this.f1649d = q2;
        this.f1651f = q2.createHandler(cVar.f31744t, new Handler.Callback() { // from class: C3.M
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                O o10 = this.f1644a;
                o10.getClass();
                int i14 = message.what;
                if (i14 == 1) {
                    o10.f1652g.a();
                    return true;
                }
                if (i14 == 2) {
                    o10.f1653h.a();
                    return true;
                }
                if (i14 == 3) {
                    o10.f1654i.a();
                    return true;
                }
                if (i14 != 4) {
                    return false;
                }
                o10.f1655j.a();
                return true;
            }
        });
        this.f1652g = new b(i10);
        this.f1653h = new c(i11);
        this.f1654i = new d(i12);
        this.f1655j = new e(i13);
        N n10 = new N(this);
        this.f1647b = n10;
        cVar.f31732m.a(n10);
    }
}
