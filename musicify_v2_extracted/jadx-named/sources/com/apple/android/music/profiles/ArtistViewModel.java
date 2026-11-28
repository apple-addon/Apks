package com.apple.android.music.profiles;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p053C9.C0584G;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p201J9.InterfaceC2854a;
import p259M6.C3651d;
import p280N6.C3914b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p710j8.C19328B;
import p710j8.C19336J;
import p712ja.C19458r;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010)J\u001f\u0010/\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020'2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001e¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00106J)\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020-2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020'H\u0014¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, m26487d2 = {"Lcom/apple/android/music/profiles/ArtistViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "profileRequestType", "", "", "getQueryParams", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "requestProfileType", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEntity", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "", "mergeFavoriteAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "getArtistInFavorites", "Landroidx/lifecycle/C;", "lifecycle", "setArtistInFavorites", "(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "keyName", "isEnabled", "enableNewMusicNotifications", "(Ljava/lang/String;Z)V", "getPlayActivityFeatureName", "()Ljava/lang/String;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "getEpoxyController", "(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "()V", "", "views", "Ljava/util/List;", "addedSongsLimitedViews", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "LAh/b;", "dispose", "LAh/b;", "artistDefaultPlayableErrorHandler", "LNj/D;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ArtistViewModel";
    private final Map<String, String> addedSongsArtistParams;
    private final List<String> addedSongsLimitedViews;
    private final InterfaceC4046D artistDefaultPlayableErrorHandler;
    private InterfaceC4124r0 artistPageRequestJob;
    private final Map<String, String> artistParams;
    private final Map<String, String> defaultPlayableContentParams;
    private InterfaceC0136b dispose;
    private InterfaceC4124r0 isArtistFavoriteJob;
    private InterfaceC4124r0 setFavoriteJob;
    private final List<String> views;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14016b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48808a;

        static {
            int[] iArr = new int[GenericProfileViewModel.EnumC14055a.values().length];
            try {
                iArr[GenericProfileViewModel.EnumC14055a.GENERIC_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenericProfileViewModel.EnumC14055a.PLAYABLE_DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GenericProfileViewModel.EnumC14055a.SIMPLIFIED_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f48808a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14017c<T> implements InterfaceC0873e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f48809a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f48810b;

        public C14017c(String str, boolean z10) {
            this.f48809a = str;
            this.f48810b = z10;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            BaseResponse response = (BaseResponse) obj;
            C19981l.m26525g(response, "response");
            if (response.isSuccess()) {
                PushNotificationsHandler.setNotificationChannel(this.f48809a, this.f48810b);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14018d<T> implements InterfaceC0873e {
        public C14018d() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            Throwable throwable = (Throwable) obj;
            C19981l.m26525g(throwable, "throwable");
            String unused = ArtistViewModel.TAG;
            throwable.getMessage();
            ArtistViewModel.this.getPushNotificationEnablerError().postValue(throwable);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.isItemSelected}, m24906m = "getArtistID")
    public static final class C14019e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f48812a;

        /* JADX INFO: renamed from: c */
        public int f48814c;

        public C14019e(Continuation<? super C14019e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48812a = obj;
            this.f48814c |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getArtistID(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel$getArtistInFavorites$1", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.itemChecked}, m24906m = "invokeSuspend")
    public static final class C14020f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48815a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArtistViewModel f48816b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f48817c;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f48818a;

            public a(ArtistViewModel artistViewModel) {
                this.f48818a = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                String unused = ArtistViewModel.TAG;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.isFavorite();
                }
                ArtistViewModel artistViewModel = this.f48818a;
                artistViewModel.mergeFavoriteAttributes(mediaEntity);
                artistViewModel.getInvalidateMenuOptions().setValue(Boolean.TRUE);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14020f(MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation continuation) {
            super(2, continuation);
            this.f48816b = artistViewModel;
            this.f48817c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14020f(this.f48817c, this.f48816b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14020f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48815a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaEntity mediaEntity = this.f48817c;
                ArtistViewModel artistViewModel = this.f48816b;
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(artistViewModel.queryCmdForArtistDetailPage(mediaEntity).build());
                a aVar = new a(artistViewModel);
                this.f48815a = 1;
                if (interfaceC4864gQueryEntityWithFlow.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel$getPageResponse$1", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.indicatorColor, C13449BR.isDarkBackground, C13449BR.isDescriptionVisible}, m24906m = "invokeSuspend")
    public static final class C14021g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiRepository f48819a;

        /* JADX INFO: renamed from: b */
        public int f48820b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48822d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$g$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f48823a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48824b;

            public a(ArtistViewModel artistViewModel, GenericProfileViewModel.EnumC14055a enumC14055a) {
                this.f48823a = artistViewModel;
                this.f48824b = enumC14055a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f48823a.handleProfileRequestResponse(mediaApiResponse, this.f48824b);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14021g(GenericProfileViewModel.EnumC14055a enumC14055a, Continuation<? super C14021g> continuation) {
            super(2, continuation);
            this.f48822d = enumC14055a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14021g(this.f48822d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14021g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00b2 A[PHI: r1 r9
          0x00b2: PHI (r1v7 com.apple.android.music.mediaapi.repository.MediaApiRepository) = 
          (r1v2 com.apple.android.music.mediaapi.repository.MediaApiRepository)
          (r1v10 com.apple.android.music.mediaapi.repository.MediaApiRepository)
         binds: [B:30:0x00af, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x00b2: PHI (r9v11 java.lang.Object) = (r9v4 java.lang.Object), (r9v0 java.lang.Object) binds: [B:30:0x00af, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
        
            if (r9.collect(r1, r8) == r0) goto L34;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaApiRepository companion;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48820b;
            GenericProfileViewModel.EnumC14055a enumC14055a = this.f48822d;
            ArtistViewModel artistViewModel = ArtistViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    companion = this.f48819a;
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    companion = this.f48819a;
                    C8541r.m11034b(obj);
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar = new a(artistViewModel, enumC14055a);
                    this.f48819a = null;
                    this.f48820b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            if (artistViewModel.getId() == null) {
                this.f48819a = companion;
                this.f48820b = 1;
                obj = artistViewModel.getArtistID(this);
            } else {
                this.f48819a = companion;
                this.f48820b = 2;
                obj = artistViewModel.getQueryCmd(enumC14055a, this);
                if (obj != enumC18475a) {
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow2 = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar2 = new a(artistViewModel, enumC14055a);
                    this.f48819a = null;
                    this.f48820b = 3;
                }
            }
            return enumC18475a;
            String str = (String) obj;
            if (str != null) {
                artistViewModel.setId(str);
                this.f48819a = companion;
                this.f48820b = 2;
                obj = artistViewModel.getQueryCmd(enumC14055a, this);
                if (obj != enumC18475a) {
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow3 = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar3 = new a(artistViewModel, enumC14055a);
                    this.f48819a = null;
                    this.f48820b = 3;
                }
                return enumC18475a;
            }
            if (enumC14055a == GenericProfileViewModel.EnumC14055a.GENERIC_PROFILE || enumC14055a == GenericProfileViewModel.EnumC14055a.SIMPLIFIED_RESPONSE) {
                artistViewModel.getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, new Exception("Unable to get Artist Id from persistentID " + artistViewModel.getPersistentId() + " ")));
                return Unit.f64582a;
            }
            new Exception("Unable to get Default Playable Content for Artist Id from persistentID " + artistViewModel.getPersistentId() + " ");
            String unused = ArtistViewModel.TAG;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.hideEllipse}, m24906m = "getQueryCmd")
    public static final class C14022h extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public MediaApiQueryCmd.Builder f48825a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48826b;

        /* JADX INFO: renamed from: d */
        public int f48828d;

        public C14022h(Continuation<? super C14022h> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48826b = obj;
            this.f48828d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryCmd(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {130}, m24906m = "getQueryParams")
    public static final class C14023i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ArtistViewModel f48829a;

        /* JADX INFO: renamed from: b */
        public GenericProfileViewModel.EnumC14055a f48830b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f48831c;

        /* JADX INFO: renamed from: e */
        public int f48833e;

        public C14023i(Continuation<? super C14023i> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48831c = obj;
            this.f48833e |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryParams(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.isProfileEditMode}, m24906m = "queryLibraryEntityMetadata")
    public static final class C14024j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public boolean f48834a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f48835b;

        /* JADX INFO: renamed from: d */
        public int f48837d;

        public C14024j(Continuation<? super C14024j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f48835b = obj;
            this.f48837d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.ArtistViewModel$setArtistInFavorites$1", m24904f = "ArtistViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14025k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f48838a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArtistViewModel f48839b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14025k(MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation<? super C14025k> continuation) {
            super(2, continuation);
            this.f48838a = mediaEntity;
            this.f48839b = artistViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14025k(this.f48838a, this.f48839b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14025k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f48838a;
            if (mediaEntity.isFavorite()) {
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                C19981l.m26523e(collectionItemView$default, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                C1369o.m2325v((BaseContentItem) collectionItemView$default, MediaLibrary.EnumC10501f.m15109a(1), 1, true);
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.setLikeState(1);
                }
            } else {
                CollectionItemView collectionItemView$default2 = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                C19981l.m26523e(collectionItemView$default2, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                C1369o.m2325v((BaseContentItem) collectionItemView$default2, MediaLibrary.EnumC10501f.m15109a(2), 2, true);
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                if (libraryAttributes2 != null) {
                    libraryAttributes2.setLikeState(2);
                }
            }
            this.f48839b.getInvalidateMenuOptions().postValue(Boolean.TRUE);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14026l extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArtistViewModel f48840a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14026l(ArtistViewModel artistViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f48840a = artistViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ArtistViewModel.TAG;
            this.f48840a.getId();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        List<String> listM14390t = C10076o.m14390t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.TOP_MUSIC_VIDEOS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.MORE_TO_HEAR, BaseProfileEpoxyController.MORE_TO_SEE, BaseProfileEpoxyController.SIMILAR_ARTISTS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE, BaseProfileEpoxyController.RADIO_SHOWS, BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        this.views = listM14390t;
        List<String> listM14390t2 = C10076o.m14390t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE);
        this.addedSongsLimitedViews = listM14390t2;
        this.artistParams = C10056H.m14325t(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("hero", "bornOrFormed", "artistBio", "isGroup", "editorialArtwork", TtmlNode.ATTR_TTS_ORIGIN), ",", null, null, null, 62)), new Pair("extend[artists]", "editorialVideo"), new Pair("extend[albums]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", C10083v.m14454j0(listM14390t, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets"));
        this.addedSongsArtistParams = C10056H.m14325t(new Pair("extend[artists]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", C10083v.m14454j0(listM14390t2, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("limit[artists:view.nearby-upcoming-concerts]", "4"), new Pair("relate[songs]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.ALBUMS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.defaultPlayableContentParams = C10056H.m14325t(new Pair("art[artists:url]", "c"), new Pair("include", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.artistDefaultPlayableErrorHandler = new C14026l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getArtistID(Continuation<? super String> continuation) {
        C14019e c14019e;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof C14019e) {
            c14019e = (C14019e) continuation;
            int i10 = c14019e.f48814c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14019e.f48814c = i10 - Integer.MIN_VALUE;
            } else {
                c14019e = new C14019e(continuation);
            }
        } else {
            c14019e = new C14019e(continuation);
        }
        Object objQueryLibraryEntityMetadata = c14019e.f48812a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14019e.f48814c;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objQueryLibraryEntityMetadata);
            getPersistentId();
            Artist artist = new Artist();
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                artist.setPersistentId(persistentId.longValue());
                artist.setType(Type.ARTISTS.getType());
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) {
                    ArrayList arrayListM1163u = C0584G.m1163u(artist);
                    C3651d c3651d = arrayListM1163u != null ? (C3651d) C10083v.m14446b0(arrayListM1163u) : null;
                    c14019e.f48814c = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(c3651d, false, c14019e);
                    if (objQueryLibraryEntityMetadata == obj) {
                        return obj;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            if (!(data2.length == 0)) {
                z10 = false;
            }
        }
        if (!z10 && mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = data[0]) != null) {
            return mediaEntity.getId();
        }
        return null;
    }

    private final InterfaceC4046D getErrorHandler(GenericProfileViewModel.EnumC14055a requestProfileType) {
        int i10 = C14016b.f48808a[requestProfileType.ordinal()];
        if (i10 == 1) {
            return getGenericProfileErrorHandler();
        }
        if (i10 == 2) {
            return this.artistDefaultPlayableErrorHandler;
        }
        if (i10 == 3) {
            return getGenericProfileErrorHandler();
        }
        throw new C8537n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCmd(GenericProfileViewModel.EnumC14055a enumC14055a, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        C14022h c14022h;
        MediaApiQueryCmd.Builder builder;
        if (continuation instanceof C14022h) {
            c14022h = (C14022h) continuation;
            int i10 = c14022h.f48828d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14022h.f48828d = i10 - Integer.MIN_VALUE;
            } else {
                c14022h = new C14022h(continuation);
            }
        } else {
            c14022h = new C14022h(continuation);
        }
        Object obj = c14022h.f48826b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14022h.f48828d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(getQueryEntity());
            c14022h.f48825a = builderForEntity;
            c14022h.f48828d = 1;
            Object queryParams = getQueryParams(enumC14055a, c14022h);
            if (queryParams == obj2) {
                return obj2;
            }
            obj = queryParams;
            builder = builderForEntity;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = c14022h.f48825a;
            C8541r.m11034b(obj);
        }
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = builder.withUrlQueryParams((Map) obj);
        builderWithUrlQueryParams.withSources(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)}));
        return builderWithUrlQueryParams;
    }

    private final MediaEntity getQueryEntity() {
        Artist artist = new Artist();
        artist.setId(getId());
        artist.setType(Type.ARTISTS.getType());
        return artist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryParams(GenericProfileViewModel.EnumC14055a enumC14055a, Continuation<? super Map<String, String>> continuation) {
        C14023i c14023i;
        String strM25651f;
        if (continuation instanceof C14023i) {
            c14023i = (C14023i) continuation;
            int i10 = c14023i.f48833e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14023i.f48833e = i10 - Integer.MIN_VALUE;
            } else {
                c14023i = new C14023i(continuation);
            }
        } else {
            c14023i = new C14023i(continuation);
        }
        Object objM25807a = c14023i.f48831c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14023i.f48833e;
        if (i11 == 0) {
            C8541r.m11034b(objM25807a);
            c14023i.f48829a = this;
            c14023i.f48830b = enumC14055a;
            c14023i.f48833e = 1;
            objM25807a = C19458r.m25807a(c14023i);
            if (objM25807a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC14055a = c14023i.f48830b;
            this = c14023i.f48829a;
            C8541r.m11034b(objM25807a);
        }
        C19328B c19328b = (C19328B) objM25807a;
        int i12 = C14016b.f48808a[enumC14055a.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return this.defaultPlayableContentParams;
            }
            if (i12 == 3) {
                return this.addedSongsArtistParams;
            }
            throw new C8537n();
        }
        if (c19328b != null && (strM25651f = C19336J.m25651f(c19328b)) != null) {
            ArrayList arrayListM14428O0 = C10083v.m14428O0(this.views);
            arrayListM14428O0.add(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS);
            this.artistParams.put("views", C10083v.m14454j0(arrayListM14428O0, ",", null, null, null, 62));
            this.artistParams.put("geoHashLocation", strM25651f);
        }
        return this.artistParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mergeFavoriteAttributes(MediaEntity libraryArtistEntity) {
        Objects.toString(libraryArtistEntity);
        MediaEntity data = getData();
        if (data != null) {
            data.setLibraryAttributes(libraryArtistEntity != null ? libraryArtistEntity.getLibraryAttributes() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistDetailPage(MediaEntity mediaEntity) {
        Artist artist = new Artist();
        artist.setId(mediaEntity.getId());
        artist.setType(Type.ARTISTS.getType());
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new C3914b(new C3914b.a())).withSources(C10060L.m14334q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(C3651d c3651d, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        C14024j c14024j;
        if (continuation instanceof C14024j) {
            c14024j = (C14024j) continuation;
            int i10 = c14024j.f48837d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14024j.f48837d = i10 - Integer.MIN_VALUE;
            } else {
                c14024j = new C14024j(continuation);
            }
        } else {
            c14024j = new C14024j(continuation);
        }
        Object objM32194b = c14024j.f48835b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14024j.f48837d;
        if (i11 == 0) {
            C8541r.m11034b(objM32194b);
            Objects.toString(c3651d);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return null;
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d0).mo15063C(c3651d, null);
            c14024j.f48834a = z10;
            c14024j.f48837d = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15063C, c14024j);
            if (objM32194b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c14024j.f48834a;
            C8541r.m11034b(objM32194b);
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        return C0584G.m1158p((AbstractC10525l) objM32194b, z10, null, 4);
    }

    public final void enableNewMusicNotifications(String keyName, boolean isEnabled) {
        C19981l.m26525g(keyName, "keyName");
        InterfaceC0136b interfaceC0136b = this.dispose;
        if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
            interfaceC0136b.dispose();
        }
        this.dispose = PushNotificationsHandler.setNotificationSettingsToServer(keyName, isEnabled).m32295j(new C14017c(keyName, isEnabled), new C14018d());
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getArtistInFavorites(MediaEntity mediaEntity) {
        InterfaceC4124r0 interfaceC4124r0;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        mediaEntity.getTitle();
        mediaEntity.getId();
        InterfaceC4124r0 interfaceC4124r1 = this.isArtistFavoriteJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.isArtistFavoriteJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.isArtistFavoriteJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14020f(mediaEntity, this, null), 3);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public BaseProfileEpoxyController getEpoxyController(InterfaceC9131C viewLifecycleOwner, Context context, BaseProfileEpoxyController.InterfaceC14029b controllerCallbacks) {
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(context, "context");
        return new ArtistEpoxyController(viewLifecycleOwner, context, getPlaylistSession(), controllerCallbacks);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.EnumC14055a requestProfileType) {
        InterfaceC4124r0 interfaceC4124r0;
        C19981l.m26525g(requestProfileType, "requestProfileType");
        InterfaceC4124r0 interfaceC4124r1 = this.artistPageRequestJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.artistPageRequestJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4046D errorHandler = getErrorHandler(requestProfileType);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.artistPageRequestJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(errorHandler), null, new C14021g(requestProfileType, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "artist_detail";
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1;
        InterfaceC4124r0 interfaceC4124r2;
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r3 = this.artistPageRequestJob;
        if (interfaceC4124r3 != null && interfaceC4124r3.isActive() && (interfaceC4124r2 = this.artistPageRequestJob) != null) {
            interfaceC4124r2.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r4 = this.isArtistFavoriteJob;
        if (interfaceC4124r4 != null && interfaceC4124r4.isActive() && (interfaceC4124r1 = this.isArtistFavoriteJob) != null) {
            interfaceC4124r1.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r5 = this.setFavoriteJob;
        if (interfaceC4124r5 != null && interfaceC4124r5.isActive() && (interfaceC4124r0 = this.setFavoriteJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC0136b interfaceC0136b = this.dispose;
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            return;
        }
        interfaceC0136b.dispose();
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void setArtistInFavorites(InterfaceC9131C lifecycle, MediaEntity mediaEntity) {
        InterfaceC4124r0 interfaceC4124r0;
        C19981l.m26525g(lifecycle, "lifecycle");
        C19981l.m26525g(mediaEntity, "mediaEntity");
        mediaEntity.getId();
        InterfaceC4124r0 interfaceC4124r1 = this.setFavoriteJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.setFavoriteJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.setFavoriteJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14025k(mediaEntity, this, null), 3);
    }
}
