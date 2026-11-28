package com.apple.android.music.common.actionsheet;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.SleepTimer;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/d0;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d0 extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40932L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40933H;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a END_OF_CONTAINER;
        public static final a END_OF_ITEM;
        public static final a MIN_15;
        public static final a MIN_30;
        public static final a MIN_45;
        public static final a MIN_60;
        public static final a TIMER_OFF;
        private final long DURATION_MS_15MIN;
        private final long DURATION_MS_30MIN;
        private final long DURATION_MS_45MIN;
        private final long DURATION_MS_60MIN;
        private final Context context;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0495a extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 4) {
                    return "EndOfPlaylist";
                }
                return (numValueOf != null && numValueOf.intValue() == 3) ? "EndOfAlbum" : "EndOfContainer";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                String title;
                return (mediaEntity == null || (title = mediaEntity.getTitle()) == null) ? "" : title;
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 4) {
                    String string = a().getString(R.string.sleeptimer_end_of_playlist);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    return string;
                }
                if (numValueOf != null && numValueOf.intValue() == 3) {
                    String string2 = a().getString(R.string.sleeptimer_end_of_album);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    return string2;
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                String string3 = a().getString(R.string.sleeptimer_end_of_song);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                return string3;
            }

            /* JADX WARN: Code duplicated, block: B:40:0x008b  */
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                String albumName;
                Attributes attributes;
                W7.d.c cVar;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                Objects.toString(mediaEntity);
                Integer numValueOf = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if ((numValueOf == null || numValueOf.intValue() != 4) && (numValueOf == null || numValueOf.intValue() != 3)) {
                    if (mediaEntity2 != null) {
                        mediaEntity2.getContentType();
                    }
                    SleepTimer.Companion companion = SleepTimer.INSTANCE;
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    companion.getInstance(AppleMusicApplication.a.c()).setTimerEndofEntity(mediaEntity);
                    companion.getInstance(AppleMusicApplication.a.c()).setCurrentlySelectedOption(this);
                    p248lh.b.b().f(new SnackBarEvent(W7.d.c.SLEEPTIMER_CONTAINER_SET, q(mediaEntity)));
                    return;
                }
                if (mediaEntity2 != null) {
                    mediaEntity2.getTitle();
                }
                if (mediaEntity2 == null || (albumName = mediaEntity2.getTitle()) == null) {
                    if (mediaEntity2 == null || mediaEntity2.getContentType() != 3) {
                        albumName = null;
                    } else {
                        Song song = mediaEntity instanceof Song ? (Song) mediaEntity : null;
                        if (song == null || (attributes = song.getAttributes()) == null) {
                            albumName = null;
                        } else {
                            albumName = attributes.getAlbumName();
                        }
                    }
                }
                SleepTimer.Companion companion2 = SleepTimer.INSTANCE;
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                companion2.getInstance(AppleMusicApplication.a.c()).setTimerEndofEntity(mediaEntity2);
                companion2.getInstance(AppleMusicApplication.a.c()).setCurrentlySelectedOption(this);
                if (albumName != null) {
                    p248lh.b.b().f(new SnackBarEvent(W7.d.c.SLEEPTIMER_CONTAINER_SET, albumName));
                    return;
                }
                p248lh.b bVarB = p248lh.b.b();
                Integer numValueOf2 = mediaEntity2 != null ? Integer.valueOf(mediaEntity2.getContentType()) : null;
                if (numValueOf2 != null && numValueOf2.intValue() == 4) {
                    cVar = W7.d.c.SLEEPTIMER_END_OF_PLAYLIST;
                } else if (numValueOf2 != null && numValueOf2.intValue() == 3) {
                    cVar = W7.d.c.SLEEPTIMER_END_OF_ALBUM;
                } else {
                    if (mediaEntity2 != null) {
                        mediaEntity2.getContentType();
                    }
                    cVar = W7.d.c.SLEEPTIMER_END_OF_SONG;
                }
                bVarB.f(new SnackBarEvent(cVar));
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "EndOfSong";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                String title;
                return (mediaEntity == null || (title = mediaEntity.getTitle()) == null) ? "" : title;
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
                if (numValueOf != null && numValueOf.intValue() == 1) {
                    String string = a().getString(R.string.sleeptimer_end_of_song);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    return string;
                }
                if (numValueOf != null && numValueOf.intValue() == 27) {
                    String string2 = a().getString(R.string.sleeptimer_end_of_episode);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    return string2;
                }
                if (numValueOf != null && numValueOf.intValue() == 33) {
                    String string3 = a().getString(R.string.sleeptimer_end_of_show);
                    kotlin.jvm.internal.l.f(string3, "getString(...)");
                    return string3;
                }
                if (numValueOf == null || numValueOf.intValue() != 9) {
                    if (mediaEntity != null) {
                        mediaEntity.getContentType();
                    }
                    String string4 = a().getString(R.string.sleeptimer_end_of_song);
                    kotlin.jvm.internal.l.f(string4, "getString(...)");
                    return string4;
                }
                RadioStation radioStation = mediaEntity instanceof RadioStation ? (RadioStation) mediaEntity : null;
                Attributes attributes = radioStation != null ? radioStation.getAttributes() : null;
                if (attributes == null) {
                    if (mediaEntity != null) {
                        mediaEntity.getContentType();
                    }
                    String string5 = a().getString(R.string.sleeptimer_end_of_song);
                    kotlin.jvm.internal.l.f(string5, "getString(...)");
                    return string5;
                }
                if (attributes.getStreamingRadioSubType() != null && "EPISODE".equals(attributes.getStreamingRadioSubType())) {
                    String string6 = a().getString(R.string.sleeptimer_end_of_episode);
                    kotlin.jvm.internal.l.f(string6, "getString(...)");
                    return string6;
                }
                Integer trackNumber = attributes.getTrackNumber();
                if (trackNumber == null || trackNumber.intValue() != -1) {
                    String string7 = a().getString(R.string.sleeptimer_end_of_episode);
                    kotlin.jvm.internal.l.f(string7, "getString(...)");
                    return string7;
                }
                if (mediaEntity != null) {
                    mediaEntity.getContentType();
                }
                String string8 = a().getString(R.string.sleeptimer_end_of_song);
                kotlin.jvm.internal.l.f(string8, "getString(...)");
                return string8;
            }

            /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
            
                if ("EPISODE".equals(null) != false) goto L35;
             */
            @Override // com.apple.android.music.common.actionsheet.d0.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.models.MediaEntity r8) {
                /*
                    Method dump skipped, instruction units count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.d0.a.b.s(com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.mediaapi.models.MediaEntity):void");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "15min";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_snackbar_15_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_15_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.t(this, e());
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "30min";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_snackbar_30_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_30_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.t(this, g());
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "45min";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_snackbar_45_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_45_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.t(this, n());
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "1hour";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_snackbar_1_hour, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_60_min, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                a.t(this, o());
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String p(MediaEntity mediaEntity) {
                return "TurnOff";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String q(MediaEntity mediaEntity) {
                return "";
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final String r(MediaEntity mediaEntity) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                return J3.r.e(R.string.sleeptimer_off, "getString(...)");
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(MediaEntity mediaEntity, MediaEntity mediaEntity2) {
                SleepTimer.Companion companion = SleepTimer.INSTANCE;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                companion.getInstance(AppleMusicApplication.a.c()).cleanup();
                companion.getInstance(AppleMusicApplication.a.c()).setCurrentlySelectedOption(this);
            }
        }

        static {
            g gVar = new g("TIMER_OFF", 0);
            TIMER_OFF = gVar;
            c cVar = new c("MIN_15", 1);
            MIN_15 = cVar;
            d dVar = new d("MIN_30", 2);
            MIN_30 = dVar;
            e eVar = new e("MIN_45", 3);
            MIN_45 = eVar;
            f fVar = new f("MIN_60", 4);
            MIN_60 = fVar;
            b bVar = new b("END_OF_ITEM", 5);
            END_OF_ITEM = bVar;
            C0495a c0495a = new C0495a("END_OF_CONTAINER", 6);
            END_OF_CONTAINER = c0495a;
            a[] aVarArr = {gVar, cVar, dVar, eVar, fVar, bVar, c0495a};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public a(String str, int i10) {
            super(str, i10);
            this.DURATION_MS_15MIN = 900000L;
            this.DURATION_MS_30MIN = 1800000L;
            this.DURATION_MS_45MIN = 2700000L;
            this.DURATION_MS_60MIN = 3600000L;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            this.context = AppleMusicApplication.a.a();
        }

        public static void t(a aVar, long j10) {
            SleepTimer.Companion companion = SleepTimer.INSTANCE;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            companion.getInstance(AppleMusicApplication.a.c()).setTimer(j10);
            companion.getInstance(AppleMusicApplication.a.c()).setCurrentlySelectedOption(aVar);
            p248lh.b.b().f(new SnackBarEvent(aVar.q(null)));
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public final Context a() {
            return this.context;
        }

        public final long e() {
            return this.DURATION_MS_15MIN;
        }

        public final long g() {
            return this.DURATION_MS_30MIN;
        }

        public final long n() {
            return this.DURATION_MS_45MIN;
        }

        public final long o() {
            return this.DURATION_MS_60MIN;
        }

        public abstract String p(MediaEntity mediaEntity);

        public abstract String q(MediaEntity mediaEntity);

        public abstract String r(MediaEntity mediaEntity);

        public abstract void s(MediaEntity mediaEntity, MediaEntity mediaEntity2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return d0.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f40935a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f40935a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40935a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40936a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f40936a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40936a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40937a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f40937a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40937a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40939b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f40939b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40939b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = d0.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public d0() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new c(new b()));
        this.f40933H = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(SleepTimerViewModel.class), new d(kVarA), new e(kVarA), new f(kVarA));
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(inflater, R.layout.sleep_timer_dialog_fragment, viewGroup, true, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(viewDataBindingD, "inflate(...)");
        View view = viewDataBindingD.f30564d;
        View viewFindViewById = view.findViewById(R.id.action_sheet_list);
        kotlin.jvm.internal.l.f(viewFindViewById, "findViewById(...)");
        androidx.lifecycle.d0 d0Var = this.f40933H;
        ((SleepTimerViewModel) d0Var.getValue()).parseArguments(getArguments());
        ((SleepTimerViewModel) d0Var.getValue()).getEventsLiveData().observe(getViewLifecycleOwner(), new b0(this, 0));
        final a[] aVarArrValues = a.values();
        SleepTimerViewModel sleepTimerViewModel = (SleepTimerViewModel) d0Var.getValue();
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        final SleepTimerEpoxyController sleepTimerEpoxyController = new SleepTimerEpoxyController(sleepTimerViewModel, activityC2871tRequireActivity);
        ((EpoxyRecyclerView) viewFindViewById).setController(sleepTimerEpoxyController);
        sleepTimerEpoxyController.setData(aVarArrValues);
        SleepTimer.INSTANCE.getOnFinishLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K() { // from class: com.apple.android.music.common.actionsheet.c0
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                sleepTimerEpoxyController.setData(aVarArrValues);
            }
        });
        return view;
    }
}
