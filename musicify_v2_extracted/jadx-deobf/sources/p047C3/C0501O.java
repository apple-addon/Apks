package p047C3;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.exoplayer.C9200c;
import com.google.android.exoplayer2.C16311C;
import java.util.Objects;
import p174I3.C2226k;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: C3.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0501O {

    /* JADX INFO: renamed from: a */
    public final C9200c f1639a;

    /* JADX INFO: renamed from: b */
    public final C0500N f1640b;

    /* JADX INFO: renamed from: c */
    public final a f1641c;

    /* JADX INFO: renamed from: d */
    public final C0503Q f1642d;

    /* JADX INFO: renamed from: e */
    public final AbstractC25712M.b f1643e = new AbstractC25712M.b();

    /* JADX INFO: renamed from: f */
    public final InterfaceC0546t f1644f;

    /* JADX INFO: renamed from: g */
    public final b f1645g;

    /* JADX INFO: renamed from: h */
    public final c f1646h;

    /* JADX INFO: renamed from: i */
    public final d f1647i;

    /* JADX INFO: renamed from: j */
    public final e f1648j;

    /* JADX INFO: renamed from: C3.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: C3.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b {

        /* JADX INFO: renamed from: a */
        public final int f1649a;

        /* JADX INFO: renamed from: b */
        public Object f1650b;

        /* JADX INFO: renamed from: c */
        public int f1651c;

        /* JADX INFO: renamed from: d */
        public int f1652d;

        /* JADX INFO: renamed from: e */
        public long f1653e;

        /* JADX INFO: renamed from: f */
        public long f1654f;

        /* JADX INFO: renamed from: g */
        public boolean f1655g;

        /* JADX INFO: renamed from: h */
        public long f1656h;

        public b(int i10) {
            this.f1649a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m908a() {
            InterfaceC0546t interfaceC0546t;
            C0501O c0501o = C0501O.this;
            int playbackState = c0501o.f1639a.getPlaybackState();
            InterfaceC0546t interfaceC0546t2 = c0501o.f1644f;
            if (playbackState == 2) {
                C9200c c9200c = c0501o.f1639a;
                if (c9200c.getPlayWhenReady() && c9200c.getPlaybackSuppressionReason() == 0) {
                    AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
                    Object objMo3570l = currentTimeline.m32091p() ? null : currentTimeline.mo3570l(c9200c.getCurrentPeriodIndex());
                    int currentAdGroupIndex = c9200c.getCurrentAdGroupIndex();
                    int currentAdIndexInAdGroup = c9200c.getCurrentAdIndexInAdGroup();
                    long bufferedPosition = c9200c.getBufferedPosition();
                    long jMax = Math.max(0L, c9200c.getTotalBufferedDuration() - Math.max(0L, bufferedPosition - c9200c.getCurrentPosition()));
                    if (objMo3570l != null && currentAdGroupIndex == -1) {
                        bufferedPosition -= C0519d0.m991e0(currentTimeline.mo3568g(objMo3570l, c0501o.f1643e).f88428e);
                    }
                    c0501o.f1642d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    boolean z10 = this.f1655g;
                    int i10 = this.f1649a;
                    if (z10 && Objects.equals(objMo3570l, this.f1650b) && currentAdGroupIndex == this.f1651c && currentAdIndexInAdGroup == this.f1652d) {
                        interfaceC0546t = interfaceC0546t2;
                        if (bufferedPosition == this.f1653e && jMax == this.f1654f) {
                            if (jElapsedRealtime - this.f1656h >= i10) {
                                C0502P c0502p = new C0502P(1, i10);
                                C9200c.b bVar = (C9200c.b) c0501o.f1641c;
                                bVar.getClass();
                                C9200c.this.m12859H0(new C2226k(2, c0502p, 1003));
                                return;
                            }
                            return;
                        }
                    } else {
                        interfaceC0546t = interfaceC0546t2;
                    }
                    this.f1655g = true;
                    this.f1656h = jElapsedRealtime;
                    this.f1650b = objMo3570l;
                    this.f1651c = currentAdGroupIndex;
                    this.f1652d = currentAdIndexInAdGroup;
                    this.f1653e = bufferedPosition;
                    this.f1654f = jMax;
                    InterfaceC0546t interfaceC0546t3 = interfaceC0546t;
                    interfaceC0546t3.removeMessages(1);
                    interfaceC0546t3.mo913a(1, i10);
                    return;
                }
            }
            if (this.f1655g) {
                interfaceC0546t2.removeMessages(1);
            }
            this.f1655g = false;
        }
    }

    /* JADX INFO: renamed from: C3.O$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final int f1658a;

        /* JADX INFO: renamed from: b */
        public Object f1659b;

        /* JADX INFO: renamed from: c */
        public int f1660c;

        /* JADX INFO: renamed from: d */
        public int f1661d;

        /* JADX INFO: renamed from: e */
        public long f1662e;

        /* JADX INFO: renamed from: f */
        public boolean f1663f;

        /* JADX INFO: renamed from: g */
        public long f1664g;

        public c(int i10) {
            this.f1658a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m909a() {
            C0501O c0501o = C0501O.this;
            boolean zIsPlaying = c0501o.f1639a.isPlaying();
            InterfaceC0546t interfaceC0546t = c0501o.f1644f;
            if (!zIsPlaying) {
                if (this.f1663f) {
                    interfaceC0546t.removeMessages(2);
                }
                this.f1663f = false;
                return;
            }
            C9200c c9200c = c0501o.f1639a;
            AbstractC25712M currentTimeline = c9200c.getCurrentTimeline();
            Object objMo3570l = currentTimeline.m32091p() ? null : currentTimeline.mo3570l(c9200c.getCurrentPeriodIndex());
            int currentAdGroupIndex = c9200c.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = c9200c.getCurrentAdIndexInAdGroup();
            long currentPosition = c9200c.getCurrentPosition();
            if (objMo3570l != null && currentAdGroupIndex == -1) {
                currentPosition -= C0519d0.m991e0(currentTimeline.mo3568g(objMo3570l, c0501o.f1643e).f88428e);
            }
            c0501o.f1642d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1663f;
            int i10 = this.f1658a;
            if (z10 && Objects.equals(objMo3570l, this.f1659b) && currentAdGroupIndex == this.f1660c && currentAdIndexInAdGroup == this.f1661d && currentPosition == this.f1662e) {
                if (jElapsedRealtime - this.f1664g >= i10) {
                    C0502P c0502p = new C0502P(2, i10);
                    C9200c.b bVar = (C9200c.b) c0501o.f1641c;
                    bVar.getClass();
                    C9200c.this.m12859H0(new C2226k(2, c0502p, 1003));
                    return;
                }
                return;
            }
            this.f1663f = true;
            this.f1664g = jElapsedRealtime;
            this.f1659b = objMo3570l;
            this.f1660c = currentAdGroupIndex;
            this.f1661d = currentAdIndexInAdGroup;
            this.f1662e = currentPosition;
            interfaceC0546t.removeMessages(2);
            interfaceC0546t.mo913a(2, i10);
        }
    }

    /* JADX INFO: renamed from: C3.O$d */
    /* JADX INFO: compiled from: MusicApp */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final int f1666a;

        /* JADX INFO: renamed from: b */
        public Object f1667b;

        /* JADX INFO: renamed from: c */
        public int f1668c;

        /* JADX INFO: renamed from: d */
        public int f1669d;

        /* JADX INFO: renamed from: e */
        public boolean f1670e;

        /* JADX INFO: renamed from: f */
        public long f1671f;

        public d(int i10) {
            this.f1666a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m910a() {
            long duration;
            C0501O c0501o = C0501O.this;
            AbstractC25712M currentTimeline = c0501o.f1639a.getCurrentTimeline();
            boolean zM32091p = currentTimeline.m32091p();
            C9200c c9200c = c0501o.f1639a;
            Object objMo3570l = zM32091p ? null : currentTimeline.mo3570l(c9200c.getCurrentPeriodIndex());
            int currentAdGroupIndex = c9200c.getCurrentAdGroupIndex();
            int currentAdIndexInAdGroup = c9200c.getCurrentAdIndexInAdGroup();
            long currentPosition = c9200c.getCurrentPosition();
            if (objMo3570l == null || currentAdGroupIndex != -1) {
                duration = currentAdGroupIndex != -1 ? c9200c.getDuration() : -9223372036854775807L;
            } else {
                AbstractC25712M.b bVar = c0501o.f1643e;
                currentTimeline.mo3568g(objMo3570l, bVar);
                currentPosition -= C0519d0.m991e0(bVar.f88428e);
                duration = C0519d0.m991e0(bVar.f88427d);
            }
            boolean zIsPlaying = c9200c.isPlaying();
            InterfaceC0546t interfaceC0546t = c0501o.f1644f;
            if (!zIsPlaying || duration == C16311C.TIME_UNSET || currentPosition < duration) {
                interfaceC0546t.removeMessages(3);
                if (zIsPlaying && duration != C16311C.TIME_UNSET) {
                    interfaceC0546t.mo913a(3, (int) Math.ceil((duration - currentPosition) / c9200c.getPlaybackParameters().f88372a));
                }
                this.f1670e = false;
                return;
            }
            c0501o.f1642d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1670e;
            int i10 = this.f1666a;
            if (z10 && Objects.equals(objMo3570l, this.f1667b) && currentAdGroupIndex == this.f1668c && currentAdIndexInAdGroup == this.f1669d) {
                if (jElapsedRealtime - this.f1671f >= i10) {
                    C0502P c0502p = new C0502P(3, i10);
                    C9200c.b bVar2 = (C9200c.b) c0501o.f1641c;
                    bVar2.getClass();
                    C9200c.this.m12859H0(new C2226k(2, c0502p, 1003));
                    return;
                }
                return;
            }
            this.f1670e = true;
            this.f1671f = jElapsedRealtime;
            this.f1667b = objMo3570l;
            this.f1668c = currentAdGroupIndex;
            this.f1669d = currentAdIndexInAdGroup;
            interfaceC0546t.removeMessages(3);
            interfaceC0546t.mo913a(3, i10);
        }
    }

    /* JADX INFO: renamed from: C3.O$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e {

        /* JADX INFO: renamed from: a */
        public final int f1673a;

        /* JADX INFO: renamed from: b */
        public int f1674b;

        /* JADX INFO: renamed from: c */
        public boolean f1675c;

        /* JADX INFO: renamed from: d */
        public long f1676d;

        public e(int i10) {
            this.f1673a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m911a() {
            C0501O c0501o = C0501O.this;
            int playbackSuppressionReason = c0501o.f1639a.getPlaybackSuppressionReason();
            C9200c c9200c = c0501o.f1639a;
            boolean playWhenReady = c9200c.getPlayWhenReady();
            InterfaceC0546t interfaceC0546t = c0501o.f1644f;
            if (!playWhenReady || c9200c.getPlaybackState() == 1 || c9200c.getPlaybackState() == 4 || playbackSuppressionReason == 0 || playbackSuppressionReason == 1) {
                if (this.f1675c) {
                    interfaceC0546t.removeMessages(4);
                }
                this.f1675c = false;
                return;
            }
            c0501o.f1642d.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z10 = this.f1675c;
            int i10 = this.f1673a;
            if (!z10 || this.f1674b != playbackSuppressionReason) {
                this.f1675c = true;
                this.f1676d = jElapsedRealtime;
                this.f1674b = playbackSuppressionReason;
                interfaceC0546t.removeMessages(4);
                interfaceC0546t.mo913a(4, i10);
                return;
            }
            if (jElapsedRealtime - this.f1676d >= i10) {
                C0502P c0502p = new C0502P(4, i10);
                C9200c.b bVar = (C9200c.b) c0501o.f1641c;
                bVar.getClass();
                C9200c.this.m12859H0(new C2226k(2, c0502p, 1003));
            }
        }
    }

    public C0501O(C9200c c9200c, a aVar, C0503Q c0503q, int i10, int i11, int i12, int i13) {
        this.f1639a = c9200c;
        this.f1641c = aVar;
        this.f1642d = c0503q;
        this.f1644f = c0503q.createHandler(c9200c.f32214t, new Handler.Callback() { // from class: C3.M
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                C0501O c0501o = this.f1637a;
                c0501o.getClass();
                int i14 = message.what;
                if (i14 == 1) {
                    c0501o.f1645g.m908a();
                    return true;
                }
                if (i14 == 2) {
                    c0501o.f1646h.m909a();
                    return true;
                }
                if (i14 == 3) {
                    c0501o.f1647i.m910a();
                    return true;
                }
                if (i14 != 4) {
                    return false;
                }
                c0501o.f1648j.m911a();
                return true;
            }
        });
        this.f1645g = new b(i10);
        this.f1646h = new c(i11);
        this.f1647i = new d(i12);
        this.f1648j = new e(i13);
        C0500N c0500n = new C0500N(this);
        this.f1640b = c0500n;
        c9200c.f32202m.m1050a(c0500n);
    }
}
