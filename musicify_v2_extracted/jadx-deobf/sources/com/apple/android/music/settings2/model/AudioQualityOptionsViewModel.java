package com.apple.android.music.settings2.model;

import ai.C8537n;
import ai.C8540q;
import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.SavedStateHandle;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p138G8.C1592m;
import p170I.C2084W;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5780Q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19465u0;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u0003678B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0013\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00069"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "LSa/Q;", "buildOptions", "()Ljava/util/List;", "Lcom/apple/android/music/playback/model/AudioQuality;", "initialSelection", "()Lcom/apple/android/music/playback/model/AudioQuality;", "", "name", "parseQuality", "(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;", "quality", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;", "confirmationsFor", "(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isDownloadingOnCellular", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "applyQuality", "(Lcom/apple/android/music/playback/model/AudioQuality;)V", "onQualitySelected", "onConfirmationAccepted", "()V", "onConfirmationDismissed", "Lja/E0;", "settingsManager", "Lja/E0;", "Lcom/apple/android/music/settings2/model/a;", "audioType", "Lcom/apple/android/music/settings2/model/a;", "", "screenTitleRes", "I", "getScreenTitleRes", "()I", "LQj/j0;", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Companion", "d", "b", "c", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioQualityOptionsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<C15013b> _state;
    private final EnumC15099a audioType;
    private final int screenTitleRes;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15013b> state;
    private static final Map<AudioQuality, Pair<Integer, Integer>> optionLabels = C10056H.m14324s(new Pair(AudioQuality.HIGH_EFFICIENCY, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_efficiency_title), Integer.valueOf(R.string.settings_streaming_option_high_efficiency_description))), new Pair(AudioQuality.HIGH_QUALITY, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_quality_title), Integer.valueOf(R.string.settings_streaming_option_high_quality_description))), new Pair(AudioQuality.LOSSLESS, new Pair(Integer.valueOf(R.string.settings_streaming_option_lossless_title), Integer.valueOf(R.string.settings_streaming_option_lossless_description))), new Pair(AudioQuality.HIGH_RES_LOSSLESS, new Pair(Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_title), Integer.valueOf(R.string.settings_streaming_option_high_res_lossless_description))));
    private static final C15015d LOSSLESS_STREAMING_CONFIRMATION = new C15015d(R.string.settings_streaming_option_lossless_confirm_title, R.string.settings_streaming_option_lossless_confirm_message, R.string.settings_streaming_option_lossless_confirm_positive);
    private static final C15015d LOSSLESS_DOWNLOAD_CONFIRMATION = new C15015d(R.string.settings_download_option_lossless_confirm_title, R.string.settings_download_option_lossless_confirm_message, R.string.settings_download_option_lossless_confirm_positive);
    private static final C15015d HIGH_RES_STREAMING_CONFIRMATION = new C15015d(R.string.settings_streaming_option_high_res_lossless_confirm_title, R.string.settings_streaming_option_high_res_lossless_confirm_message, R.string.settings_streaming_option_high_res_lossless_confirm_positive);
    private static final C15015d HIGH_RES_HARDWARE_CONFIRMATION = new C15015d(R.string.settings_streaming_option_high_res_lossless_hardware_title, R.string.settings_streaming_option_high_res_lossless_hardware_message, R.string.ok);
    private static final C15015d HIGH_RES_DOWNLOAD_CONFIRMATION = new C15015d(R.string.settings_download_option_high_res_lossless_confirm_title, R.string.settings_download_option_high_res_lossless_confirm_message, R.string.settings_download_option_high_res_lossless_confirm_positive);

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1", m24904f = "AudioQualityOptionsViewModel.kt", m24905l = {106}, m24906m = "invokeSuspend")
    public static final class C15012a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51040a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AudioQualityOptionsViewModel f51042a;

            public a(AudioQualityOptionsViewModel audioQualityOptionsViewModel) {
                this.f51042a = audioQualityOptionsViewModel;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object value;
                String str = (String) obj;
                AudioQualityOptionsViewModel audioQualityOptionsViewModel = this.f51042a;
                InterfaceC4871j0 interfaceC4871j0 = audioQualityOptionsViewModel._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C15013b.m19026a((C15013b) value, audioQualityOptionsViewModel.parseQuality(str), null, null, 61)));
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<String> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4864g f51043a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f51044a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1$invokeSuspend$$inlined$map$1$2", m24904f = "AudioQualityOptionsViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26186a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f51045a;

                    /* JADX INFO: renamed from: b */
                    public int f51046b;

                    public C26186a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f51045a = obj;
                        this.f51046b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f51044a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26186a c26186a;
                    if (continuation instanceof C26186a) {
                        c26186a = (C26186a) continuation;
                        int i10 = c26186a.f51046b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26186a.f51046b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26186a = new C26186a(continuation);
                        }
                    } else {
                        c26186a = new C26186a(continuation);
                    }
                    Object obj2 = c26186a.f51045a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26186a.f51046b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        C19465u0.f62547a.getClass();
                        String str = (String) ((AbstractC4310e) obj).mo6534c(C19465u0.f62549c);
                        if (str == null) {
                            str = C19465u0.f62550d;
                        }
                        c26186a.f51046b = 1;
                        if (this.f51044a.emit(str, c26186a) == enumC18475a) {
                            return enumC18475a;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4864g interfaceC4864g) {
                this.f51043a = interfaceC4864g;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super String> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f51043a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C15012a(Continuation<? super C15012a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualityOptionsViewModel.this.new C15012a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15012a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51040a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AudioQualityOptionsViewModel audioQualityOptionsViewModel = AudioQualityOptionsViewModel.this;
                InterfaceC4864g interfaceC4864gM16685o = C12947Q0.m16685o(new b(audioQualityOptionsViewModel.settingsManager.f61991a.getData()));
                a aVar = new a(audioQualityOptionsViewModel);
                this.f51040a = 1;
                if (interfaceC4864gM16685o.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15013b {

        /* JADX INFO: renamed from: a */
        public final List<C5780Q> f51048a;

        /* JADX INFO: renamed from: b */
        public final AudioQuality f51049b;

        /* JADX INFO: renamed from: c */
        public final int f51050c;

        /* JADX INFO: renamed from: d */
        public final boolean f51051d;

        /* JADX INFO: renamed from: e */
        public final AudioQuality f51052e;

        /* JADX INFO: renamed from: f */
        public final List<C15015d> f51053f;

        public C15013b(List<C5780Q> options, AudioQuality selected, int i10, boolean z10, AudioQuality audioQuality, List<C15015d> confirmations) {
            C19981l.m26525g(options, "options");
            C19981l.m26525g(selected, "selected");
            C19981l.m26525g(confirmations, "confirmations");
            this.f51048a = options;
            this.f51049b = selected;
            this.f51050c = i10;
            this.f51051d = z10;
            this.f51052e = audioQuality;
            this.f51053f = confirmations;
        }

        /* JADX INFO: renamed from: a */
        public static C15013b m19026a(C15013b c15013b, AudioQuality audioQuality, AudioQuality audioQuality2, List list, int i10) {
            List<C5780Q> options = c15013b.f51048a;
            if ((i10 & 2) != 0) {
                audioQuality = c15013b.f51049b;
            }
            AudioQuality selected = audioQuality;
            int i11 = c15013b.f51050c;
            boolean z10 = c15013b.f51051d;
            if ((i10 & 16) != 0) {
                audioQuality2 = c15013b.f51052e;
            }
            AudioQuality audioQuality3 = audioQuality2;
            if ((i10 & 32) != 0) {
                list = c15013b.f51053f;
            }
            List confirmations = list;
            c15013b.getClass();
            C19981l.m26525g(options, "options");
            C19981l.m26525g(selected, "selected");
            C19981l.m26525g(confirmations, "confirmations");
            return new C15013b(options, selected, i11, z10, audioQuality3, confirmations);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15013b)) {
                return false;
            }
            C15013b c15013b = (C15013b) obj;
            return C19981l.m26521c(this.f51048a, c15013b.f51048a) && this.f51049b == c15013b.f51049b && this.f51050c == c15013b.f51050c && this.f51051d == c15013b.f51051d && this.f51052e == c15013b.f51052e && C19981l.m26521c(this.f51053f, c15013b.f51053f);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C2084W.m3470a(this.f51050c, (this.f51049b.hashCode() + (this.f51048a.hashCode() * 31)) * 31, 31), 31, this.f51051d);
            AudioQuality audioQuality = this.f51052e;
            return this.f51053f.hashCode() + ((iM2296b + (audioQuality == null ? 0 : audioQuality.hashCode())) * 31);
        }

        public final String toString() {
            return "AudioQualityOptionsState(options=" + this.f51048a + ", selected=" + this.f51049b + ", mouseprintRes=" + this.f51050c + ", isLosslessInfoShown=" + this.f51051d + ", pendingSelection=" + this.f51052e + ", confirmations=" + this.f51053f + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15015d {

        /* JADX INFO: renamed from: a */
        public final int f51054a;

        /* JADX INFO: renamed from: b */
        public final int f51055b;

        /* JADX INFO: renamed from: c */
        public final int f51056c;

        public C15015d(int i10, int i11, int i12) {
            this.f51054a = i10;
            this.f51055b = i11;
            this.f51056c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15015d)) {
                return false;
            }
            C15015d c15015d = (C15015d) obj;
            return this.f51054a == c15015d.f51054a && this.f51055b == c15015d.f51055b && this.f51056c == c15015d.f51056c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f51056c) + C2084W.m3470a(this.f51055b, Integer.hashCode(this.f51054a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Confirmation(titleRes=");
            sb2.append(this.f51054a);
            sb2.append(", messageRes=");
            sb2.append(this.f51055b);
            sb2.append(", positiveRes=");
            return C1592m.m2677b(this.f51056c, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15016e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f51057a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f51058b;

        static {
            int[] iArr = new int[EnumC15099a.values().length];
            try {
                iArr[EnumC15099a.CELLULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC15099a.WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC15099a.DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f51057a = iArr;
            int[] iArr2 = new int[AudioQuality.values().length];
            try {
                iArr2[AudioQuality.LOSSLESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AudioQuality.HIGH_RES_LOSSLESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f51058b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel", m24904f = "AudioQualityOptionsViewModel.kt", m24905l = {C13449BR.isDarkBG, 224}, m24906m = "confirmationsFor")
    public static final class C15017f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f51059a;

        /* JADX INFO: renamed from: c */
        public int f51061c;

        public C15017f(Continuation<? super C15017f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51059a = obj;
            this.f51061c |= Integer.MIN_VALUE;
            return AudioQualityOptionsViewModel.this.confirmationsFor(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$isDownloadingOnCellular$2", m24904f = "AudioQualityOptionsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C15018g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {
        public C15018g() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15018g(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
            return ((C15018g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(C19383J.m25688d());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$onQualitySelected$1", m24904f = "AudioQualityOptionsViewModel.kt", m24905l = {122}, m24906m = "invokeSuspend")
    public static final class C15019h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51062a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AudioQuality f51064c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15019h(AudioQuality audioQuality, Continuation<? super C15019h> continuation) {
            super(2, continuation);
            this.f51064c = audioQuality;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AudioQualityOptionsViewModel.this.new C15019h(this.f51064c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15019h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51062a;
            AudioQuality audioQuality = this.f51064c;
            AudioQualityOptionsViewModel audioQualityOptionsViewModel = AudioQualityOptionsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f51062a = 1;
                obj = audioQualityOptionsViewModel.confirmationsFor(audioQuality, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                audioQualityOptionsViewModel.applyQuality(audioQuality);
            } else {
                InterfaceC4871j0 interfaceC4871j0 = audioQualityOptionsViewModel._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C15013b.m19026a((C15013b) value, null, audioQuality, list, 15)));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioQualityOptionsViewModel(Application application, SavedStateHandle savedStateHandle) {
        EnumC15099a next;
        int i10;
        int i11;
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        EnumC15099a.a aVar = EnumC15099a.Companion;
        String str = (String) savedStateHandle.m12790a(EnumC15099a.KEY_AUDIO_TYPE);
        aVar.getClass();
        Iterator<EnumC15099a> it = EnumC15099a.m19118a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19981l.m26521c(next.name(), str));
        EnumC15099a enumC15099a = next;
        enumC15099a = enumC15099a == null ? EnumC15099a.CELLULAR : enumC15099a;
        this.audioType = enumC15099a;
        int[] iArr = C15016e.f51057a;
        int i12 = iArr[enumC15099a.ordinal()];
        boolean z10 = true;
        if (i12 == 1) {
            i10 = R.string.settings_cellular_streaming_preference_title;
        } else if (i12 == 2) {
            i10 = R.string.settings_wifi_streaming_preference_title;
        } else {
            if (i12 != 3) {
                throw new C8537n();
            }
            i10 = R.string.settings_downloads_preference_title;
        }
        this.screenTitleRes = i10;
        List<C5780Q> listBuildOptions = buildOptions();
        AudioQuality audioQualityInitialSelection = initialSelection();
        int i13 = iArr[enumC15099a.ordinal()];
        if (i13 == 1) {
            i11 = R.string.settings_about_lossless_cellular_mouseprint;
        } else if (i13 == 2) {
            i11 = R.string.settings_about_lossless_wifi_mouseprint;
        } else {
            if (i13 != 3) {
                throw new C8537n();
            }
            i11 = R.string.settings_about_lossless_download_mouseprint;
        }
        int i14 = i11;
        if (enumC15099a == EnumC15099a.CELLULAR && !MediaPlaybackPreferences.getInstance().isLosslessEnabled()) {
            z10 = false;
        }
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15013b(listBuildOptions, audioQualityInitialSelection, i14, z10, null, C10085x.f36819a));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        if (enumC15099a == EnumC15099a.DOWNLOAD) {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15012a(null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyQuality(AudioQuality quality) {
        C15013b value;
        int i10 = C15016e.f51057a[this.audioType.ordinal()];
        if (i10 == 1) {
            MediaPlaybackPreferences.getInstance().setCellularAudioQuality(quality);
        } else if (i10 == 2) {
            MediaPlaybackPreferences.getInstance().setWifiAudioQuality(quality);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            String value2 = quality.name();
            C19465u0 c19465u0 = C19465u0.f62547a;
            C19981l.m26525g(value2, "value");
            C19465u0.f62547a.getClass();
            C19465u0.m25828j().m25683h(C19465u0.f62549c, value2);
        }
        InterfaceC4871j0<C15013b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15013b.m19026a(value, quality, null, null, 61)));
    }

    private final List<C5780Q> buildOptions() {
        List<AudioQuality> listM14390t;
        C5780Q c5780q;
        int i10 = C15016e.f51057a[this.audioType.ordinal()];
        if (i10 == 1) {
            listM14390t = MediaPlaybackPreferences.getInstance().isLosslessEnabled() ? C10076o.m14390t(AudioQuality.HIGH_EFFICIENCY, AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS) : C10076o.m14390t(AudioQuality.HIGH_EFFICIENCY, AudioQuality.HIGH_QUALITY);
        } else if (i10 == 2) {
            listM14390t = C10076o.m14390t(AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            listM14390t = C10076o.m14390t(AudioQuality.HIGH_QUALITY, AudioQuality.LOSSLESS, AudioQuality.HIGH_RES_LOSSLESS);
        }
        ArrayList arrayList = new ArrayList();
        for (AudioQuality audioQuality : listM14390t) {
            Pair<Integer, Integer> pair = optionLabels.get(audioQuality);
            if (pair != null) {
                int iIntValue = pair.component1().intValue();
                int iIntValue2 = pair.component2().intValue();
                String string = getApplication().getApplicationContext().getString(iIntValue);
                C19981l.m26524f(string, "getString(...)");
                c5780q = new C5780Q(audioQuality, string, getApplication().getApplicationContext().getString(iIntValue2));
            } else {
                c5780q = null;
            }
            if (c5780q != null) {
                arrayList.add(c5780q);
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
    */
    public final Object confirmationsFor(AudioQuality audioQuality, Continuation<? super List<C15015d>> continuation) {
        C15017f c15017f;
        if (continuation instanceof C15017f) {
            c15017f = (C15017f) continuation;
            int i10 = c15017f.f51061c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15017f.f51061c = i10 - Integer.MIN_VALUE;
            } else {
                c15017f = new C15017f(continuation);
            }
        } else {
            c15017f = new C15017f(continuation);
        }
        Object objIsDownloadingOnCellular = c15017f.f51059a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15017f.f51061c;
        C10085x c10085x = C10085x.f36819a;
        if (i11 == 0) {
            C8541r.m11034b(objIsDownloadingOnCellular);
            int i12 = C15016e.f51058b[audioQuality.ordinal()];
            if (i12 == 1) {
                EnumC15099a enumC15099a = this.audioType;
                if (enumC15099a == EnumC15099a.CELLULAR) {
                    return C0354c.m568l(LOSSLESS_STREAMING_CONFIRMATION);
                }
                if (enumC15099a == EnumC15099a.DOWNLOAD) {
                    c15017f.f51061c = 1;
                    objIsDownloadingOnCellular = isDownloadingOnCellular(c15017f);
                }
            } else if (i12 == 2) {
                EnumC15099a enumC15099a2 = this.audioType;
                if (enumC15099a2 == EnumC15099a.CELLULAR) {
                    return C10076o.m14390t(HIGH_RES_STREAMING_CONFIRMATION, HIGH_RES_HARDWARE_CONFIRMATION);
                }
                if (enumC15099a2 == EnumC15099a.WIFI) {
                    return C0354c.m568l(HIGH_RES_HARDWARE_CONFIRMATION);
                }
                if (enumC15099a2 == EnumC15099a.DOWNLOAD) {
                    c15017f.f51061c = 2;
                    objIsDownloadingOnCellular = isDownloadingOnCellular(c15017f);
                }
            }
        } else if (i11 == 1) {
            C8541r.m11034b(objIsDownloadingOnCellular);
            if (((Boolean) objIsDownloadingOnCellular).booleanValue()) {
                return C0354c.m568l(LOSSLESS_DOWNLOAD_CONFIRMATION);
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objIsDownloadingOnCellular);
            if (((Boolean) objIsDownloadingOnCellular).booleanValue()) {
                return C0354c.m568l(HIGH_RES_DOWNLOAD_CONFIRMATION);
            }
        }
        return c10085x;
    }

    private final AudioQuality initialSelection() {
        int i10 = C15016e.f51057a[this.audioType.ordinal()];
        if (i10 == 1) {
            AudioQuality cellularAudioQuality = MediaPlaybackPreferences.getInstance().getCellularAudioQuality();
            C19981l.m26524f(cellularAudioQuality, "getCellularAudioQuality(...)");
            return cellularAudioQuality;
        }
        if (i10 == 2) {
            AudioQuality wifiAudioQuality = MediaPlaybackPreferences.getInstance().getWifiAudioQuality();
            C19981l.m26524f(wifiAudioQuality, "getWifiAudioQuality(...)");
            return wifiAudioQuality;
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        C19465u0.f62547a.getClass();
        return parseQuality(C19465u0.f62550d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object isDownloadingOnCellular(Continuation<? super Boolean> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C15018g(2, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQuality parseQuality(String name) {
        Object objM11033a;
        try {
            objM11033a = AudioQuality.valueOf(name);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Object obj = AudioQuality.LOSSLESS;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = obj;
        }
        return (AudioQuality) objM11033a;
    }

    public final int getScreenTitleRes() {
        return this.screenTitleRes;
    }

    public final InterfaceC4899x0<C15013b> getState() {
        return this.state;
    }

    public final void onConfirmationAccepted() {
        C15013b value;
        C15013b value2;
        List listM14440V = C10083v.m14440V(this._state.getValue().f51053f, 1);
        if (!listM14440V.isEmpty()) {
            InterfaceC4871j0<C15013b> interfaceC4871j0 = this._state;
            do {
                value2 = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value2, C15013b.m19026a(value2, null, null, listM14440V, 31)));
            return;
        }
        AudioQuality audioQuality = this._state.getValue().f51052e;
        InterfaceC4871j0<C15013b> interfaceC4871j1 = this._state;
        do {
            value = interfaceC4871j1.getValue();
        } while (!interfaceC4871j1.compareAndSet(value, C15013b.m19026a(value, null, null, C10085x.f36819a, 15)));
        if (audioQuality != null) {
            applyQuality(audioQuality);
        }
    }

    public final void onConfirmationDismissed() {
        C15013b value;
        InterfaceC4871j0<C15013b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15013b.m19026a(value, null, null, C10085x.f36819a, 15)));
    }

    public final void onQualitySelected(AudioQuality quality) {
        C19981l.m26525g(quality, "quality");
        if (quality == this._state.getValue().f51049b) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15019h(quality, null), 3);
    }
}
