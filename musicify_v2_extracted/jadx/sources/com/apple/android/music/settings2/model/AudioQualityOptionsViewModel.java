package com.apple.android.music.settings2.model;

import F9.j;
import G8.m;
import I.W;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.Q;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.q;
import p020ai.r;
import p042bi.H;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p150gi.i;
import p202ja.C5143u0;
import p202ja.E0;
import p202ja.J;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u0003678B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0013\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "LSa/Q;", "buildOptions", "()Ljava/util/List;", "Lcom/apple/android/music/playback/model/AudioQuality;", "initialSelection", "()Lcom/apple/android/music/playback/model/AudioQuality;", "", "name", "parseQuality", "(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;", "quality", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;", "confirmationsFor", "(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isDownloadingOnCellular", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "applyQuality", "(Lcom/apple/android/music/playback/model/AudioQuality;)V", "onQualitySelected", "onConfirmationAccepted", "()V", "onConfirmationDismissed", "Lja/E0;", "settingsManager", "Lja/E0;", "Lcom/apple/android/music/settings2/model/a;", "audioType", "Lcom/apple/android/music/settings2/model/a;", "", "screenTitleRes", "I", "getScreenTitleRes", "()I", "LQj/j0;", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Companion", "d", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualityOptionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final j0<b> _state;
    private final com.apple.android.music.settings2.model.a audioType;
    private final int screenTitleRes;
    private final E0 settingsManager;
    private final x0<b> state;
    private static final Map<AudioQuality, Pair<Integer, Integer>> optionLabels = H.s(new Pair(AudioQuality.HIGH_EFFICIENCY, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_efficiency_title), Integer.valueOf(R.string.settings_streaming_option_high_efficiency_description))), new Pair(AudioQuality.HIGH_QUALITY, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_quality_title), Integer.valueOf(R.string.settings_streaming_option_high_quality_description))), new Pair(AudioQuality.LOSSLESS, new Pair(Integer.valueOf(R.string.settings_streaming_option_lossless_title), Integer.valueOf(R.string.settings_streaming_option_lossless_description))), new Pair(AudioQuality.HIGH_RES_LOSSLESS, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_title), Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_description))));
    private static final d LOSSLESS_STREAMING_CONFIRMATION = new d(R.string.settings_streaming_option_lossless_confirm_title, R.string.settings_streaming_option_lossless_confirm_message, R.string.settings_streaming_option_lossless_confirm_positive);
    private static final d LOSSLESS_DOWNLOAD_CONFIRMATION = new d(R.string.settings_download_option_lossless_confirm_title, R.string.settings_download_option_lossless_confirm_message, R.string.settings_download_option_lossless_confirm_positive);
    private static final d HIGH_RES_STREAMING_CONFIRMATION = new d(R.string.settings_streaming_option_high_res_lossless_confirm_title, R.string.settings_streaming_option_high_res_lossless_confirm_message, R.string.settings_streaming_option_high_res_lossless_confirm_positive);
    private static final d HIGH_RES_HARDWARE_CONFIRMATION = new d(R.string.settings_streaming_option_high_res_lossless_hardware_title, R.string.settings_streaming_option_high_res_lossless_hardware_message, R.string.ok);
    private static final d HIGH_RES_DOWNLOAD_CONFIRMATION = new d(R.string.settings_download_option_high_res_lossless_confirm_title, R.string.settings_download_option_high_res_lossless_confirm_message, R.string.settings_download_option_high_res_lossless_confirm_positive);

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1", f = "AudioQualityOptionsViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49669a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0584a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AudioQualityOptionsViewModel f49671a;

            public C0584a(AudioQualityOptionsViewModel audioQualityOptionsViewModel) {
                this.f49671a = audioQualityOptionsViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                String str = (String) obj;
                AudioQualityOptionsViewModel audioQualityOptionsViewModel = this.f49671a;
                j0 j0Var = audioQualityOptionsViewModel._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, b.a((b) value, audioQualityOptionsViewModel.parseQuality(str), null, null, 61)));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1832g f49672a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0585a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f49673a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1$invokeSuspend$$inlined$map$1$2", f = "AudioQualityOptionsViewModel.kt", l = {50}, m = "emit")
                public static final class C0586a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f49674a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49675b;

                    public C0586a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f49674a = obj;
                        this.f49675b |= Integer.MIN_VALUE;
                        return C0585a.this.emit(null, this);
                    }
                }

                public C0585a(InterfaceC1833h interfaceC1833h) {
                    this.f49673a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0586a c0586a;
                    if (continuation instanceof C0586a) {
                        c0586a = (C0586a) continuation;
                        int i10 = c0586a.f49675b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0586a.f49675b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0586a = new C0586a(continuation);
                        }
                    } else {
                        c0586a = new C0586a(continuation);
                    }
                    Object obj2 = c0586a.f49674a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0586a.f49675b;
                    if (i11 == 0) {
                        r.b(obj2);
                        C5143u0.f60961a.getClass();
                        String str = (String) ((O2.e) obj).c(C5143u0.f60963c);
                        if (str == null) {
                            str = C5143u0.f60964d;
                        }
                        c0586a.f49675b = 1;
                        if (this.f49673a.emit(str, c0586a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(InterfaceC1832g interfaceC1832g) {
                this.f49672a = interfaceC1832g;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super String> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f49672a.collect(new C0585a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualityOptionsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49669a;
            if (i10 == 0) {
                r.b(obj);
                AudioQualityOptionsViewModel audioQualityOptionsViewModel = AudioQualityOptionsViewModel.this;
                InterfaceC1832g interfaceC1832gO = Q0.o(new b(audioQualityOptionsViewModel.settingsManager.f60418a.getData()));
                C0584a c0584a = new C0584a(audioQualityOptionsViewModel);
                this.f49669a = 1;
                if (interfaceC1832gO.collect(c0584a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Q> f49677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AudioQuality f49678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AudioQuality f49681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<d> f49682f;

        public b(List<Q> options, AudioQuality selected, int i10, boolean z10, AudioQuality audioQuality, List<d> confirmations) {
            l.g(options, "options");
            l.g(selected, "selected");
            l.g(confirmations, "confirmations");
            this.f49677a = options;
            this.f49678b = selected;
            this.f49679c = i10;
            this.f49680d = z10;
            this.f49681e = audioQuality;
            this.f49682f = confirmations;
        }

        public static b a(b bVar, AudioQuality audioQuality, AudioQuality audioQuality2, List list, int i10) {
            List<Q> options = bVar.f49677a;
            if ((i10 & 2) != 0) {
                audioQuality = bVar.f49678b;
            }
            AudioQuality selected = audioQuality;
            int i11 = bVar.f49679c;
            boolean z10 = bVar.f49680d;
            if ((i10 & 16) != 0) {
                audioQuality2 = bVar.f49681e;
            }
            AudioQuality audioQuality3 = audioQuality2;
            if ((i10 & 32) != 0) {
                list = bVar.f49682f;
            }
            List confirmations = list;
            bVar.getClass();
            l.g(options, "options");
            l.g(selected, "selected");
            l.g(confirmations, "confirmations");
            return new b(options, selected, i11, z10, audioQuality3, confirmations);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f49677a, bVar.f49677a) && this.f49678b == bVar.f49678b && this.f49679c == bVar.f49679c && this.f49680d == bVar.f49680d && this.f49681e == bVar.f49681e && l.c(this.f49682f, bVar.f49682f);
        }

        public final int hashCode() {
            int iB = j.b(W.a(this.f49679c, (this.f49678b.hashCode() + (this.f49677a.hashCode() * 31)) * 31, 31), 31, this.f49680d);
            AudioQuality audioQuality = this.f49681e;
            return this.f49682f.hashCode() + ((iB + (audioQuality == null ? 0 : audioQuality.hashCode())) * 31);
        }

        public final String toString() {
            return "AudioQualityOptionsState(options=" + this.f49677a + ", selected=" + this.f49678b + ", mouseprintRes=" + this.f49679c + ", isLosslessInfoShown=" + this.f49680d + ", pendingSelection=" + this.f49681e + ", confirmations=" + this.f49682f + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49685c;

        public d(int i10, int i11, int i12) {
            this.f49683a = i10;
            this.f49684b = i11;
            this.f49685c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f49683a == dVar.f49683a && this.f49684b == dVar.f49684b && this.f49685c == dVar.f49685c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f49685c) + W.a(this.f49684b, Integer.hashCode(this.f49683a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Confirmation(titleRes=");
            sb2.append(this.f49683a);
            sb2.append(", messageRes=");
            sb2.append(this.f49684b);
            sb2.append(", positiveRes=");
            return m.b(this.f49685c, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f49687b;

        static {
            int[] iArr = new int[com.apple.android.music.settings2.model.a.values().length];
            try {
                iArr[com.apple.android.music.settings2.model.a.CELLULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.apple.android.music.settings2.model.a.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.apple.android.music.settings2.model.a.DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49686a = iArr;
            int[] iArr2 = new int[AudioQuality.values().length];
            try {
                iArr2[AudioQuality.LOSSLESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AudioQuality.HIGH_RES_LOSSLESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f49687b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel", f = "AudioQualityOptionsViewModel.kt", l = {BR.isDarkBG, 224}, m = "confirmationsFor")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f49688a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49690c;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49688a = obj;
            this.f49690c |= Integer.MIN_VALUE;
            return AudioQualityOptionsViewModel.this.confirmationsFor(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$isDownloadingOnCellular$2", f = "AudioQualityOptionsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Boolean>, Object> {
        public g() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            return Boolean.valueOf(J.d());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$onQualitySelected$1", f = "AudioQualityOptionsViewModel.kt", l = {122}, m = "invokeSuspend")
    public static final class h extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49691a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AudioQuality f49693c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(AudioQuality audioQuality, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f49693c = audioQuality;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualityOptionsViewModel.this.new h(this.f49693c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49691a;
            AudioQuality audioQuality = this.f49693c;
            AudioQualityOptionsViewModel audioQualityOptionsViewModel = AudioQualityOptionsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                this.f49691a = 1;
                obj = audioQualityOptionsViewModel.confirmationsFor(audioQuality, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                audioQualityOptionsViewModel.applyQuality(audioQuality);
            } else {
                j0 j0Var = audioQualityOptionsViewModel._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, b.a((b) value, null, audioQuality, list, 15)));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioQualityOptionsViewModel(Application application, SavedStateHandle savedStateHandle) {
        com.apple.android.music.settings2.model.a next;
        int i10;
        int i11;
        super(application);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.settingsManager = ((AppleMusicApplication) application).e();
        com.apple.android.music.settings2.model.a.C0600a c0600a = com.apple.android.music.settings2.model.a.Companion;
        String str = (String) savedStateHandle.a(com.apple.android.music.settings2.model.a.KEY_AUDIO_TYPE);
        c0600a.getClass();
        Iterator<com.apple.android.music.settings2.model.a> it = com.apple.android.music.settings2.model.a.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!l.c(next.name(), str));
        com.apple.android.music.settings2.model.a aVar = next;
        aVar = aVar == null ? com.apple.android.music.settings2.model.a.CELLULAR : aVar;
        this.audioType = aVar;
        int[] iArr = e.f49686a;
        int i12 = iArr[aVar.ordinal()];
        boolean z10 = true;
        if (i12 == 1) {
            i10 = R.string.settings_cellular_streaming_preference_title;
        } else if (i12 == 2) {
            i10 = R.string.settings_wifi_streaming_preference_title;
        } else {
            if (i12 != 3) {
                throw new n();
            }
            i10 = R.string.settings_downloads_preference_title;
        }
        this.screenTitleRes = i10;
        List<Q> listBuildOptions = buildOptions();
        AudioQuality audioQualityInitialSelection = initialSelection();
        int i13 = iArr[aVar.ordinal()];
        if (i13 == 1) {
            i11 = R.string.settings_about_lossless_cellular_mouseprint;
        } else if (i13 == 2) {
            i11 = R.string.settings_about_lossless_wifi_mouseprint;
        } else {
            if (i13 != 3) {
                throw new n();
            }
            i11 = R.string.settings_about_lossless_download_mouseprint;
        }
        int i14 = i11;
        if (aVar == com.apple.android.music.settings2.model.a.CELLULAR && !MediaPlaybackPreferences.getInstance().isLosslessEnabled()) {
            z10 = false;
        }
        y0 y0VarA = z0.a(new b(listBuildOptions, audioQualityInitialSelection, i14, z10, null, x.f36258a));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        if (aVar == com.apple.android.music.settings2.model.a.DOWNLOAD) {
            C1699g.c(c0.a(this), null, null, new a(null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyQuality(AudioQuality quality) {
        b value;
        int i10 = e.f49686a[this.audioType.ordinal()];
        if (i10 == 1) {
            MediaPlaybackPreferences.getInstance().setCellularAudioQuality(quality);
        } else if (i10 == 2) {
            MediaPlaybackPreferences.getInstance().setWifiAudioQuality(quality);
        } else {
            if (i10 != 3) {
                throw new n();
            }
            String value2 = quality.name();
            C5143u0 c5143u0 = C5143u0.f60961a;
            l.g(value2, "value");
            C5143u0.f60961a.getClass();
            C5143u0.j().h(C5143u0.f60963c, value2);
        }
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, b.a(value, quality, null, null, 61)));
    }

    private final List<Q> buildOptions() {
        List<AudioQuality> listT;
        Q q2;
        int i10 = e.f49686a[this.audioType.ordinal()];
        if (i10 == 1) {
            listT = MediaPlaybackPreferences.getInstance().isLosslessEnabled() ? o.t(AudioQuality.HIGH_EFFICIENCY, AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS) : o.t(AudioQuality.HIGH_EFFICIENCY, AudioQuality.HIGH_QUALITY);
        } else if (i10 == 2) {
            listT = o.t(AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS);
        } else {
            if (i10 != 3) {
                throw new n();
            }
            listT = o.t(AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS);
        }
        ArrayList arrayList = new ArrayList();
        for (AudioQuality audioQuality : listT) {
            Pair<Integer, Integer> pair = optionLabels.get(audioQuality);
            if (pair != null) {
                int iIntValue = pair.component1().intValue();
                int iIntValue2 = pair.component2().intValue();
                String string = getApplication().getApplicationContext().getString(iIntValue);
                l.f(string, "getString(...)");
                q2 = new Q(audioQuality, string, getApplication().getApplicationContext().getString(iIntValue2));
            } else {
                q2 = null;
            }
            if (q2 != null) {
                arrayList.add(q2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0070, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
    
        if (r8 == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object confirmationsFor(com.apple.android.music.playback.model.AudioQuality r7, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.f
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.f) r0
            int r1 = r0.f49690c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49690c = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f49688a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49690c
            bi.x r3 = p042bi.x.f36258a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p020ai.r.b(r8)
            goto L73
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r8)
            goto L9c
        L38:
            p020ai.r.b(r8)
            int[] r8 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49687b
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r5) goto L82
            if (r7 == r4) goto L48
            goto Lab
        L48:
            com.apple.android.music.settings2.model.a r7 = r6.audioType
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.CELLULAR
            if (r7 != r8) goto L5b
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_STREAMING_CONFIRMATION
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r7 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_HARDWARE_CONFIRMATION
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d[] r6 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d[]{r6, r7}
            java.util.List r6 = p042bi.o.t(r6)
            return r6
        L5b:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.WIFI
            if (r7 != r8) goto L66
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_HARDWARE_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L66:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.DOWNLOAD
            if (r7 != r8) goto Lab
            r0.f49690c = r4
            java.lang.Object r8 = r6.isDownloadingOnCellular(r0)
            if (r8 != r1) goto L73
            goto L9b
        L73:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto Lab
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_DOWNLOAD_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L82:
            com.apple.android.music.settings2.model.a r7 = r6.audioType
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.CELLULAR
            if (r7 != r8) goto L8f
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_STREAMING_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L8f:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.DOWNLOAD
            if (r7 != r8) goto Lab
            r0.f49690c = r5
            java.lang.Object r8 = r6.isDownloadingOnCellular(r0)
            if (r8 != r1) goto L9c
        L9b:
            return r1
        L9c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto Lab
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_DOWNLOAD_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        Lab:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.confirmationsFor(com.apple.android.music.playback.model.AudioQuality, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final AudioQuality initialSelection() {
        int i10 = e.f49686a[this.audioType.ordinal()];
        if (i10 == 1) {
            AudioQuality cellularAudioQuality = MediaPlaybackPreferences.getInstance().getCellularAudioQuality();
            l.f(cellularAudioQuality, "getCellularAudioQuality(...)");
            return cellularAudioQuality;
        }
        if (i10 == 2) {
            AudioQuality wifiAudioQuality = MediaPlaybackPreferences.getInstance().getWifiAudioQuality();
            l.f(wifiAudioQuality, "getWifiAudioQuality(...)");
            return wifiAudioQuality;
        }
        if (i10 != 3) {
            throw new n();
        }
        C5143u0.f60961a.getClass();
        return parseQuality(C5143u0.f60964d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isDownloadingOnCellular(Continuation<? super Boolean> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new g(2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQuality parseQuality(String name) {
        Object objA;
        try {
            objA = AudioQuality.valueOf(name);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Object obj = AudioQuality.LOSSLESS;
        if (objA instanceof q.a) {
            objA = obj;
        }
        return (AudioQuality) objA;
    }

    public final int getScreenTitleRes() {
        return this.screenTitleRes;
    }

    public final x0<b> getState() {
        return this.state;
    }

    public final void onConfirmationAccepted() {
        b value;
        b value2;
        List listV = v.V(this._state.getValue().f49682f, 1);
        if (!listV.isEmpty()) {
            j0<b> j0Var = this._state;
            do {
                value2 = j0Var.getValue();
            } while (!j0Var.compareAndSet(value2, b.a(value2, null, null, listV, 31)));
            return;
        }
        AudioQuality audioQuality = this._state.getValue().f49681e;
        j0<b> j0Var2 = this._state;
        do {
            value = j0Var2.getValue();
        } while (!j0Var2.compareAndSet(value, b.a(value, null, null, x.f36258a, 15)));
        if (audioQuality != null) {
            applyQuality(audioQuality);
        }
    }

    public final void onConfirmationDismissed() {
        b value;
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, b.a(value, null, null, x.f36258a, 15)));
    }

    public final void onQualitySelected(AudioQuality quality) {
        l.g(quality, "quality");
        if (quality == this._state.getValue().f49678b) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new h(quality, null), 3);
    }
}
