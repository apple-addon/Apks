package p987z3;

import android.os.Bundle;
import android.os.Looper;
import android.util.SparseBooleanArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p000A.C0004e;
import p025B3.C0229a;
import p025B3.C0231c;
import p047C3.C0519d0;
import p112F3.C1255m;
import p196J4.BinderC2721i4;

/* JADX INFO: renamed from: z3.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC25705F {

    /* JADX INFO: renamed from: z3.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f88375b;

        /* JADX INFO: renamed from: c */
        public static final String f88376c;

        /* JADX INFO: renamed from: a */
        public final C25738q f88377a;

        static {
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            C1255m.m2211y(!false);
            f88375b = new a(new C25738q(sparseBooleanArray));
            int i10 = C0519d0.f1713a;
            f88376c = Integer.toString(0, 36);
        }

        public a(C25738q c25738q) {
            this.f88377a = c25738q;
        }

        /* JADX INFO: renamed from: b */
        public static a m32076b(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f88376c);
            if (integerArrayList == null) {
                return f88375b;
            }
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                int iIntValue = integerArrayList.get(i10).intValue();
                C1255m.m2211y(!false);
                sparseBooleanArray.append(iIntValue, true);
            }
            C1255m.m2211y(!false);
            return new a(new C25738q(sparseBooleanArray));
        }

        /* JADX INFO: renamed from: a */
        public final boolean m32077a(int i10) {
            return this.f88377a.f88763a.get(i10);
        }

        /* JADX INFO: renamed from: c */
        public final Bundle m32078c() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            int i10 = 0;
            while (true) {
                C25738q c25738q = this.f88377a;
                if (i10 >= c25738q.f88763a.size()) {
                    bundle.putIntegerArrayList(f88376c, arrayList);
                    return bundle;
                }
                arrayList.add(Integer.valueOf(c25738q.m32149b(i10)));
                i10++;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f88377a.equals(((a) obj).f88377a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f88377a.f88763a.hashCode();
        }

        /* JADX INFO: renamed from: z3.F$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26306a {

            /* JADX INFO: renamed from: b */
            public static final int[] f88378b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a */
            public final C25738q.a f88379a;

            public C26306a() {
                this.f88379a = new C25738q.a();
            }

            /* JADX INFO: renamed from: a */
            public final void m32079a(int i10, boolean z10) {
                C25738q.a aVar = this.f88379a;
                if (z10) {
                    aVar.m32150a(i10);
                } else {
                    aVar.getClass();
                }
            }

            /* JADX INFO: renamed from: b */
            public final a m32080b() {
                return new a(this.f88379a.m32153d());
            }

            /* JADX INFO: renamed from: c */
            public final void m32081c(int i10, boolean z10) {
                C25738q.a aVar = this.f88379a;
                if (!z10) {
                    aVar.getClass();
                } else {
                    C1255m.m2211y(!aVar.f88765b);
                    aVar.f88764a.delete(i10);
                }
            }

            public C26306a(a aVar) {
                C25738q.a aVar2 = new C25738q.a();
                this.f88379a = aVar2;
                aVar2.m32151b(aVar.f88377a);
            }
        }
    }

    /* JADX INFO: renamed from: z3.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C25738q f88380a;

        public b(C25738q c25738q) {
            this.f88380a = c25738q;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f88380a.equals(((b) obj).f88380a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f88380a.f88763a.hashCode();
        }
    }

    /* JADX INFO: renamed from: z3.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        @Deprecated
        default void onCues(List<C0229a> list) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i10) {
        }

        default void onCues(C0231c c0231c) {
        }

        default void onPositionDiscontinuity(d dVar, d dVar2, int i10) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onAudioAttributesChanged(C25727f c25727f) {
        }

        default void onAudioSessionIdChanged(int i10) {
        }

        default void onAvailableCommandsChanged(a aVar) {
        }

        default void onDeviceInfoChanged(C25736o c25736o) {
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

        default void onMediaMetadataChanged(C25746y c25746y) {
        }

        default void onMetadata(C25747z c25747z) {
        }

        default void onPlaybackParametersChanged(C25704E c25704e) {
        }

        default void onPlaybackStateChanged(int i10) {
        }

        default void onPlaybackSuppressionReasonChanged(int i10) {
        }

        default void onPlayerError(C25703D c25703d) {
        }

        default void onPlayerErrorChanged(C25703D c25703d) {
        }

        default void onPlaylistMetadataChanged(C25746y c25746y) {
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

        default void onTrackSelectionParametersChanged(C25715P c25715p) {
        }

        default void onTracksChanged(C25716Q c25716q) {
        }

        default void onVideoSizeChanged(C25721W c25721w) {
        }

        default void onVolumeChanged(float f10) {
        }

        default void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        default void onEvents(InterfaceC25705F interfaceC25705F, b bVar) {
        }

        default void onMediaItemTransition(C25744w c25744w, int i10) {
        }

        default void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z10, int i10) {
        }

        default void onSurfaceSizeChanged(int i10, int i11) {
        }

        default void onTimelineChanged(AbstractC25712M abstractC25712M, int i10) {
        }
    }

    /* JADX INFO: renamed from: z3.F$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: j */
        public static final String f88381j;

        /* JADX INFO: renamed from: k */
        public static final String f88382k;

        /* JADX INFO: renamed from: l */
        public static final String f88383l;

        /* JADX INFO: renamed from: m */
        public static final String f88384m;

        /* JADX INFO: renamed from: n */
        public static final String f88385n;

        /* JADX INFO: renamed from: o */
        public static final String f88386o;

        /* JADX INFO: renamed from: p */
        public static final String f88387p;

        /* JADX INFO: renamed from: a */
        public final Object f88388a;

        /* JADX INFO: renamed from: b */
        public final int f88389b;

        /* JADX INFO: renamed from: c */
        public final C25744w f88390c;

        /* JADX INFO: renamed from: d */
        public final Object f88391d;

        /* JADX INFO: renamed from: e */
        public final int f88392e;

        /* JADX INFO: renamed from: f */
        public final long f88393f;

        /* JADX INFO: renamed from: g */
        public final long f88394g;

        /* JADX INFO: renamed from: h */
        public final int f88395h;

        /* JADX INFO: renamed from: i */
        public final int f88396i;

        static {
            int i10 = C0519d0.f1713a;
            f88381j = Integer.toString(0, 36);
            f88382k = Integer.toString(1, 36);
            f88383l = Integer.toString(2, 36);
            f88384m = Integer.toString(3, 36);
            f88385n = Integer.toString(4, 36);
            f88386o = Integer.toString(5, 36);
            f88387p = Integer.toString(6, 36);
        }

        public d(Object obj, int i10, C25744w c25744w, Object obj2, int i11, long j10, long j11, int i12, int i13) {
            C1255m.m2200n(i10 >= 0);
            C1255m.m2200n(i11 >= 0);
            this.f88388a = obj;
            this.f88389b = i10;
            this.f88390c = c25744w;
            this.f88391d = obj2;
            this.f88392e = i11;
            this.f88393f = j10;
            this.f88394g = j11;
            this.f88395h = i12;
            this.f88396i = i13;
        }

        /* JADX INFO: renamed from: c */
        public static d m32082c(int i10, Bundle bundle) {
            int iMax = Math.max(0, bundle.getInt(f88381j, 0));
            Bundle bundle2 = bundle.getBundle(f88382k);
            return new d(null, iMax, bundle2 == null ? null : C25744w.m32159b(i10, bundle2), null, Math.max(0, bundle.getInt(f88383l, 0)), bundle.getLong(f88384m, 0L), bundle.getLong(f88385n, 0L), bundle.getInt(f88386o, -1), bundle.getInt(f88387p, -1));
        }

        /* JADX INFO: renamed from: a */
        public final boolean m32083a(d dVar) {
            return this.f88389b == dVar.f88389b && this.f88392e == dVar.f88392e && this.f88393f == dVar.f88393f && this.f88394g == dVar.f88394g && this.f88395h == dVar.f88395h && this.f88396i == dVar.f88396i && Objects.equals(this.f88390c, dVar.f88390c);
        }

        /* JADX INFO: renamed from: b */
        public final d m32084b(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new d(this.f88388a, z11 ? this.f88389b : 0, z10 ? this.f88390c : null, this.f88391d, z11 ? this.f88392e : 0, z10 ? this.f88393f : 0L, z10 ? this.f88394g : 0L, z10 ? this.f88395h : -1, z10 ? this.f88396i : -1);
        }

        /* JADX INFO: renamed from: d */
        public final Bundle m32085d(int i10) {
            Bundle bundle = new Bundle();
            int i11 = this.f88389b;
            if (i10 < 3 || i11 != 0) {
                bundle.putInt(f88381j, i11);
            }
            C25744w c25744w = this.f88390c;
            if (c25744w != null) {
                bundle.putBundle(f88382k, c25744w.m32162d(i10, false));
            }
            int i12 = this.f88392e;
            if (i10 < 3 || i12 != 0) {
                bundle.putInt(f88383l, i12);
            }
            long j10 = this.f88393f;
            if (i10 < 3 || j10 != 0) {
                bundle.putLong(f88384m, j10);
            }
            long j11 = this.f88394g;
            if (i10 < 3 || j11 != 0) {
                bundle.putLong(f88385n, j11);
            }
            int i13 = this.f88395h;
            if (i13 != -1) {
                bundle.putInt(f88386o, i13);
            }
            int i14 = this.f88396i;
            if (i14 != -1) {
                bundle.putInt(f88387p, i14);
            }
            return bundle;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (m32083a(dVar) && Objects.equals(this.f88388a, dVar.f88388a) && Objects.equals(this.f88391d, dVar.f88391d)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f88388a, Integer.valueOf(this.f88389b), this.f88390c, this.f88391d, Integer.valueOf(this.f88392e), Long.valueOf(this.f88393f), Long.valueOf(this.f88394g), Integer.valueOf(this.f88395h), Integer.valueOf(this.f88396i));
        }

        public final String toString() {
            String str = "mediaItem=" + this.f88389b + ", period=" + this.f88392e + ", pos=" + this.f88393f;
            int i10 = this.f88395h;
            if (i10 == -1) {
                return str;
            }
            StringBuilder sbM32e = C0004e.m32e(str, ", contentPos=");
            sbM32e.append(this.f88394g);
            sbM32e.append(", adGroup=");
            sbM32e.append(i10);
            sbM32e.append(", ad=");
            sbM32e.append(this.f88396i);
            return sbM32e.toString();
        }
    }

    /* JADX INFO: renamed from: A */
    C25716Q mo4070A();

    /* JADX INFO: renamed from: B */
    boolean mo4071B();

    /* JADX INFO: renamed from: C */
    C0231c mo4072C();

    @Deprecated
    /* JADX INFO: renamed from: D */
    void mo4073D(boolean z10);

    /* JADX INFO: renamed from: E */
    void mo4074E(C25746y c25746y);

    /* JADX INFO: renamed from: F */
    void mo4075F();

    @Deprecated
    /* JADX INFO: renamed from: G */
    void mo4076G();

    /* JADX INFO: renamed from: H */
    C25715P mo4077H();

    /* JADX INFO: renamed from: I */
    void mo4078I();

    /* JADX INFO: renamed from: J */
    int mo4079J();

    /* JADX INFO: renamed from: K */
    long mo4080K();

    /* JADX INFO: renamed from: L */
    a mo4081L();

    /* JADX INFO: renamed from: M */
    void mo4082M(C25715P c25715p);

    /* JADX INFO: renamed from: N */
    long mo4083N();

    /* JADX INFO: renamed from: O */
    C25721W mo4084O();

    /* JADX INFO: renamed from: P */
    void mo4085P(C25744w c25744w, int i10);

    /* JADX INFO: renamed from: Q */
    C25736o mo4086Q();

    /* JADX INFO: renamed from: R */
    void mo4087R(int i10, int i11);

    /* JADX INFO: renamed from: S */
    void mo4088S(C25744w c25744w);

    /* JADX INFO: renamed from: T */
    void mo4089T(List<C25744w> list, int i10, long j10);

    /* JADX INFO: renamed from: U */
    long mo4090U();

    /* JADX INFO: renamed from: V */
    void mo4091V(int i10, List<C25744w> list);

    /* JADX INFO: renamed from: W */
    void mo4092W(C25744w c25744w, long j10);

    /* JADX INFO: renamed from: X */
    C25746y mo4093X();

    /* JADX INFO: renamed from: Y */
    void mo4094Y(c cVar);

    /* JADX INFO: renamed from: Z */
    int mo4095Z();

    /* JADX INFO: renamed from: a */
    C25703D mo4096a();

    /* JADX INFO: renamed from: a0 */
    void mo4097a0(int i10, int i11);

    /* JADX INFO: renamed from: b */
    void mo4098b(C25704E c25704e);

    /* JADX INFO: renamed from: b0 */
    void mo4099b0(int i10, int i11, int i12);

    /* JADX INFO: renamed from: c */
    C25744w mo4100c();

    /* JADX INFO: renamed from: c0 */
    void mo4101c0(List<C25744w> list);

    /* JADX INFO: renamed from: d0 */
    boolean mo4103d0();

    /* JADX INFO: renamed from: e */
    boolean mo4104e();

    @Deprecated
    /* JADX INFO: renamed from: e0 */
    void mo4105e0(int i10);

    /* JADX INFO: renamed from: f */
    int mo4106f();

    /* JADX INFO: renamed from: f0 */
    void mo4107f0(BinderC2721i4.g gVar);

    /* JADX INFO: renamed from: g0 */
    void mo4109g0();

    Looper getApplicationLooper();

    C25727f getAudioAttributes();

    int getBufferedPercentage();

    long getBufferedPosition();

    long getContentBufferedPosition();

    long getContentDuration();

    long getContentPosition();

    int getCurrentAdGroupIndex();

    int getCurrentAdIndexInAdGroup();

    int getCurrentPeriodIndex();

    long getCurrentPosition();

    AbstractC25712M getCurrentTimeline();

    long getDuration();

    boolean getPlayWhenReady();

    C25704E getPlaybackParameters();

    int getPlaybackState();

    int getPlaybackSuppressionReason();

    int getRepeatMode();

    boolean getShuffleModeEnabled();

    long getTotalBufferedDuration();

    float getVolume();

    /* JADX INFO: renamed from: h */
    boolean mo4110h(int i10);

    /* JADX INFO: renamed from: h0 */
    void mo4111h0();

    /* JADX INFO: renamed from: i */
    boolean mo4112i();

    /* JADX INFO: renamed from: i0 */
    C25746y mo4113i0();

    boolean isLoading();

    boolean isPlaying();

    boolean isPlayingAd();

    /* JADX INFO: renamed from: j */
    void mo4114j(float f10);

    /* JADX INFO: renamed from: j0 */
    void mo4115j0(List list);

    /* JADX INFO: renamed from: k */
    boolean mo4116k();

    /* JADX INFO: renamed from: k0 */
    long mo4117k0();

    /* JADX INFO: renamed from: l */
    void mo4118l();

    /* JADX INFO: renamed from: l0 */
    boolean mo4119l0();

    /* JADX INFO: renamed from: m */
    void mo4120m(c cVar);

    /* JADX INFO: renamed from: n */
    void mo4122n();

    /* JADX INFO: renamed from: o */
    void mo4124o(int i10, boolean z10);

    @Deprecated
    /* JADX INFO: renamed from: p */
    void mo4125p();

    void pause();

    void play();

    void prepare();

    /* JADX INFO: renamed from: q */
    void mo4127q(int i10);

    /* JADX INFO: renamed from: r */
    void mo4129r(C25744w c25744w);

    /* JADX INFO: renamed from: s */
    void mo4131s(int i10, int i11, List<C25744w> list);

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

    /* JADX INFO: renamed from: t */
    void mo4132t(int i10);

    /* JADX INFO: renamed from: u */
    void mo4133u(C25727f c25727f, boolean z10);

    /* JADX INFO: renamed from: v */
    void mo4134v(int i10, int i11);

    /* JADX INFO: renamed from: w */
    void mo4135w();

    /* JADX INFO: renamed from: x */
    void mo4136x();

    /* JADX INFO: renamed from: y */
    void mo4137y();

    /* JADX INFO: renamed from: z */
    void mo4138z(int i10);
}
