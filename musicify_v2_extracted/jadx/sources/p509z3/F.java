package p509z3;

import A.e;
import C3.d0;
import F3.m;
import J4.i4;
import android.os.Bundle;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f86457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f86458c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7054q f86459a;

        static {
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            m.y(!false);
            f86457b = new a(new C7054q(sparseBooleanArray));
            int i10 = d0.f1720a;
            f86458c = Integer.toString(0, 36);
        }

        public a(C7054q c7054q) {
            this.f86459a = c7054q;
        }

        public static a b(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f86458c);
            if (integerArrayList == null) {
                return f86457b;
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                int iIntValue = integerArrayList.get(i10).intValue();
                m.y(!false);
                sparseBooleanArray.append(iIntValue, true);
            }
            m.y(!false);
            return new a(new C7054q(sparseBooleanArray));
        }

        public final boolean a(int i10) {
            return this.f86459a.f86832a.get(i10);
        }

        public final Bundle c() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            int i10 = 0;
            while (true) {
                C7054q c7054q = this.f86459a;
                if (i10 >= c7054q.f86832a.size()) {
                    bundle.putIntegerArrayList(f86458c, arrayList);
                    return bundle;
                }
                arrayList.add(Integer.valueOf(c7054q.b(i10)));
                i10++;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f86459a.equals(((a) obj).f86459a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f86459a.f86832a.hashCode();
        }

        /* JADX INFO: renamed from: z3.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0915a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int[] f86460b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C7054q.a f86461a;

            public C0915a() {
                this.f86461a = new C7054q.a();
            }

            public final void a(int i10, boolean z10) {
                C7054q.a aVar = this.f86461a;
                if (z10) {
                    aVar.a(i10);
                } else {
                    aVar.getClass();
                }
            }

            public final a b() {
                return new a(this.f86461a.d());
            }

            public final void c(int i10, boolean z10) {
                C7054q.a aVar = this.f86461a;
                if (!z10) {
                    aVar.getClass();
                } else {
                    m.y(!aVar.f86834b);
                    aVar.f86833a.delete(i10);
                }
            }

            public C0915a(a aVar) {
                C7054q.a aVar2 = new C7054q.a();
                this.f86461a = aVar2;
                aVar2.b(aVar.f86459a);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C7054q f86462a;

        public b(C7054q c7054q) {
            this.f86462a = c7054q;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f86462a.equals(((b) obj).f86462a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f86462a.f86832a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        @Deprecated
        default void onCues(List<B3.a> list) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
        }

        default void onCues(B3.c cVar) {
        }

        default void onPositionDiscontinuity(d dVar, d dVar2, int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onAudioAttributesChanged(C7043f c7043f) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(a aVar) {
        }

        default void onDeviceInfoChanged(C7052o c7052o) {
        }

        default void onIsLoadingChanged(boolean z10) {
        }

        default void onIsPlayingChanged(boolean z10) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z10) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        default void onMediaMetadataChanged(y yVar) {
        }

        default void onMetadata(z zVar) {
        }

        default void onPlaybackParametersChanged(E e10) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(D d10) {
        }

        default void onPlayerErrorChanged(D d10) {
        }

        default void onPlaylistMetadataChanged(y yVar) {
        }

        default void onRepeatModeChanged(int i10) {
        }

        default void onSeekBackIncrementChanged(long j10) {
        }

        default void onSeekForwardIncrementChanged(long j10) {
        }

        default void onShuffleModeEnabledChanged(boolean z10) {
        }

        default void onSkipSilenceEnabledChanged(boolean z10) {
        }

        default void onTrackSelectionParametersChanged(P p8) {
        }

        default void onTracksChanged(Q q2) {
        }

        default void onVideoSizeChanged(W w) {
        }

        default void onVolumeChanged(float f10) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(F f10, b bVar) {
        }

        default void onMediaItemTransition(C7059w c7059w, int i10) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(M m10, int i10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f86463j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f86464k;
        public static final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f86465m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f86466n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f86467o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f86468p;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f86469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f86470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C7059w f86471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f86472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f86473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f86474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f86475g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f86476h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f86477i;

        static {
            int i10 = d0.f1720a;
            f86463j = Integer.toString(0, 36);
            f86464k = Integer.toString(1, 36);
            l = Integer.toString(2, 36);
            f86465m = Integer.toString(3, 36);
            f86466n = Integer.toString(4, 36);
            f86467o = Integer.toString(5, 36);
            f86468p = Integer.toString(6, 36);
        }

        public d(Object obj, int i10, C7059w c7059w, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            m.n(i10 >= 0);
            m.n(i11 >= 0);
            this.f86469a = obj;
            this.f86470b = i10;
            this.f86471c = c7059w;
            this.f86472d = obj2;
            this.f86473e = i11;
            this.f86474f = j10;
            this.f86475g = j11;
            this.f86476h = i12;
            this.f86477i = i13;
        }

        public static d c(int i10, Bundle bundle) {
            int iMax = Math.max(0, bundle.getInt(f86463j, 0));
            Bundle bundle2 = bundle.getBundle(f86464k);
            return new d(null, iMax, bundle2 == null ? null : C7059w.b(i10, bundle2), null, Math.max(0, bundle.getInt(l, 0)), bundle.getLong(f86465m, 0L), bundle.getLong(f86466n, 0L), bundle.getInt(f86467o, -1), bundle.getInt(f86468p, -1));
        }

        public final boolean a(d dVar) {
            return this.f86470b == dVar.f86470b && this.f86473e == dVar.f86473e && this.f86474f == dVar.f86474f && this.f86475g == dVar.f86475g && this.f86476h == dVar.f86476h && this.f86477i == dVar.f86477i && Objects.equals(this.f86471c, dVar.f86471c);
        }

        public final d b(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new d(this.f86469a, z11 ? this.f86470b : 0, z10 ? this.f86471c : null, this.f86472d, z11 ? this.f86473e : 0, z10 ? this.f86474f : 0L, z10 ? this.f86475g : 0L, z10 ? this.f86476h : -1, z10 ? this.f86477i : -1);
        }

        public final Bundle d(int i10) {
            Bundle bundle = new Bundle();
            int i11 = this.f86470b;
            if (i10 < 3 || i11 != 0) {
                bundle.putInt(f86463j, i11);
            }
            C7059w c7059w = this.f86471c;
            if (c7059w != null) {
                bundle.putBundle(f86464k, c7059w.d(i10, false));
            }
            int i12 = this.f86473e;
            if (i10 < 3 || i12 != 0) {
                bundle.putInt(l, i12);
            }
            long j10 = this.f86474f;
            if (i10 < 3 || j10 != 0) {
                bundle.putLong(f86465m, j10);
            }
            long j11 = this.f86475g;
            if (i10 < 3 || j11 != 0) {
                bundle.putLong(f86466n, j11);
            }
            int i13 = this.f86476h;
            if (i13 != -1) {
                bundle.putInt(f86467o, i13);
            }
            int i14 = this.f86477i;
            if (i14 != -1) {
                bundle.putInt(f86468p, i14);
            }
            return bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (a(dVar) && Objects.equals(this.f86469a, dVar.f86469a) && Objects.equals(this.f86472d, dVar.f86472d)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f86469a, Integer.valueOf(this.f86470b), this.f86471c, this.f86472d, Integer.valueOf(this.f86473e), Long.valueOf(this.f86474f), Long.valueOf(this.f86475g), Integer.valueOf(this.f86476h), Integer.valueOf(this.f86477i));
        }

        public final String toString() {
            String str = "mediaItem=" + this.f86470b + ", period=" + this.f86473e + ", pos=" + this.f86474f;
            int i10 = this.f86476h;
            if (i10 == -1) {
                return str;
            }
            StringBuilder sbE = e.e(str, ", contentPos=");
            sbE.append(this.f86475g);
            sbE.append(", adGroup=");
            sbE.append(i10);
            sbE.append(", ad=");
            sbE.append(this.f86477i);
            return sbE.toString();
        }
    }

    Q A();

    boolean B();

    B3.c C();

    @Deprecated
    void D(boolean z10);

    void E(y yVar);

    void F();

    @Deprecated
    void G();

    P H();

    void I();

    int J();

    long K();

    a L();

    void M(P p8);

    long N();

    W O();

    void P(C7059w c7059w, int i10);

    C7052o Q();

    void R(int i10, int i11);

    void S(C7059w c7059w);

    void T(List<C7059w> list, int i10, long j10);

    long U();

    void V(int i10, List<C7059w> list);

    void W(C7059w c7059w, long j10);

    y X();

    void Y(c cVar);

    int Z();

    D a();

    void a0(int i10, int i11);

    void b(E e10);

    void b0(int i10, int i11, int i12);

    C7059w c();

    void c0(List<C7059w> list);

    boolean d0();

    boolean e();

    @Deprecated
    void e0(int i10);

    int f();

    void f0(i4.g gVar);

    void g0();

    Looper getApplicationLooper();

    C7043f getAudioAttributes();

    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    M getCurrentTimeline();

    long getDuration();

    boolean getPlayWhenReady();

    E getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    float getVolume();

    boolean h(int i10);

    void h0();

    boolean i();

    y i0();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    void j(float f10);

    void j0(List list);

    boolean k();

    long k0();

    void l();

    boolean l0();

    void m(c cVar);

    void n();

    void o(int i10, boolean z10);

    @Deprecated
    void p();

    void pause();

    void play();

    void prepare();

    void q(int i10);

    void r(C7059w c7059w);

    void s(int i10, int i11, List<C7059w> list);

    void seekTo(int i10, long j10);

    void seekTo(long j10);

    void seekToDefaultPosition();

    void seekToDefaultPosition(int i10);

    void setPlayWhenReady(boolean z10);

    void setRepeatMode(int i10);

    void setShuffleModeEnabled(boolean z10);

    void setVideoSurface(Surface surface);

    void setVolume(float f10);

    void stop();

    void t(int i10);

    void u(C7043f c7043f, boolean z10);

    void v(int i10, int i11);

    void w();

    void x();

    void y();

    void z(int i10);
}
