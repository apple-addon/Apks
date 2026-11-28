package com.apple.android.music.profiles;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import android.content.Context;
import com.apple.android.medialibrary.library.MediaLibrary;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001WB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010)J\u001f\u0010/\u001a\u00020'2\u0006\u0010.\u001a\u00020-2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020'2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u001e¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u00106J)\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020-2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b=\u0010>J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020'H\u0014¢\u0006\u0004\bB\u0010CR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010IR \u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/apple/android/music/profiles/ArtistViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "profileRequestType", "", "", "getQueryParams", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "requestProfileType", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)LNj/D;", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaEntity", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "", "mergeFavoriteAttributes", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "getArtistInFavorites", "Landroidx/lifecycle/C;", "lifecycle", "setArtistInFavorites", "(Landroidx/lifecycle/C;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "keyName", "isEnabled", "enableNewMusicNotifications", "(Ljava/lang/String;Z)V", "getPlayActivityFeatureName", "()Ljava/lang/String;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "getEpoxyController", "(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "()V", "", "views", "Ljava/util/List;", "addedSongsLimitedViews", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "LAh/b;", "dispose", "LAh/b;", "artistDefaultPlayableErrorHandler", "LNj/D;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private static final String TAG = "ArtistViewModel";
    private final Map<String, String> addedSongsArtistParams;
    private final List<String> addedSongsLimitedViews;
    private final Nj.D artistDefaultPlayableErrorHandler;
    private InterfaceC1721r0 artistPageRequestJob;
    private final Map<String, String> artistParams;
    private final Map<String, String> defaultPlayableContentParams;
    private Ah.b dispose;
    private InterfaceC1721r0 isArtistFavoriteJob;
    private InterfaceC1721r0 setFavoriteJob;
    private final List<String> views;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47521a;

        static {
            int[] iArr = new int[GenericProfileViewModel.a.values().length];
            try {
                iArr[GenericProfileViewModel.a.GENERIC_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GenericProfileViewModel.a.SIMPLIFIED_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47521a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f47522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f47523b;

        public c(String str, boolean z10) {
            this.f47522a = str;
            this.f47523b = z10;
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            BaseResponse response = (BaseResponse) obj;
            kotlin.jvm.internal.l.g(response, "response");
            if (response.isSuccess()) {
                PushNotificationsHandler.setNotificationChannel(this.f47522a, this.f47523b);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> implements Dh.e {
        public d() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            Throwable throwable = (Throwable) obj;
            kotlin.jvm.internal.l.g(throwable, "throwable");
            String unused = ArtistViewModel.TAG;
            throwable.getMessage();
            ArtistViewModel.this.getPushNotificationEnablerError().postValue(throwable);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {BR.isItemSelected}, m = "getArtistID")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f47525a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47527c;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47525a = obj;
            this.f47527c |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getArtistID(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$getArtistInFavorites$1", f = "ArtistViewModel.kt", l = {BR.itemChecked}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47529b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47530c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47531a;

            public a(ArtistViewModel artistViewModel) {
                this.f47531a = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                String unused = ArtistViewModel.TAG;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.isFavorite();
                }
                ArtistViewModel artistViewModel = this.f47531a;
                artistViewModel.mergeFavoriteAttributes(mediaEntity);
                artistViewModel.getInvalidateMenuOptions().setValue(Boolean.TRUE);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation continuation) {
            super(2, continuation);
            this.f47529b = artistViewModel;
            this.f47530c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f47530c, this.f47529b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47528a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MediaEntity mediaEntity = this.f47530c;
                ArtistViewModel artistViewModel = this.f47529b;
                InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(artistViewModel.queryCmdForArtistDetailPage(mediaEntity).build());
                a aVar2 = new a(artistViewModel);
                this.f47528a = 1;
                if (interfaceC1832gQueryEntityWithFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$getPageResponse$1", f = "ArtistViewModel.kt", l = {BR.indicatorColor, BR.isDarkBackground, BR.isDescriptionVisible}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiRepository f47532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47533b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ GenericProfileViewModel.a f47535d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47536a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GenericProfileViewModel.a f47537b;

            public a(ArtistViewModel artistViewModel, GenericProfileViewModel.a aVar) {
                this.f47536a = artistViewModel;
                this.f47537b = aVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f47536a.handleProfileRequestResponse(mediaApiResponse, this.f47537b);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(GenericProfileViewModel.a aVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f47535d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new g(this.f47535d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.ArtistViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {BR.hideEllipse}, m = "getQueryCmd")
    public static final class h extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiQueryCmd.Builder f47538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47539b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47541d;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47539b = obj;
            this.f47541d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryCmd(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {130}, m = "getQueryParams")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArtistViewModel f47542a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public GenericProfileViewModel.a f47543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f47544c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47546e;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47544c = obj;
            this.f47546e |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryParams(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel", f = "ArtistViewModel.kt", l = {BR.isProfileEditMode}, m = "queryLibraryEntityMetadata")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47548b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47550d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47548b = obj;
            this.f47550d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.ArtistViewModel$setArtistInFavorites$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47552b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(MediaEntity mediaEntity, ArtistViewModel artistViewModel, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f47551a = mediaEntity;
            this.f47552b = artistViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f47551a, this.f47552b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaEntity mediaEntity = this.f47551a;
            if (mediaEntity.isFavorite()) {
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                kotlin.jvm.internal.l.e(collectionItemView$default, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                F9.o.v((BaseContentItem) collectionItemView$default, MediaLibrary.f.a(1), 1, true);
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes != null) {
                    libraryAttributes.setLikeState(1);
                }
            } else {
                CollectionItemView collectionItemView$default2 = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                kotlin.jvm.internal.l.e(collectionItemView$default2, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                F9.o.v((BaseContentItem) collectionItemView$default2, MediaLibrary.f.a(2), 2, true);
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                if (libraryAttributes2 != null) {
                    libraryAttributes2.setLikeState(2);
                }
            }
            this.f47552b.getInvalidateMenuOptions().postValue(Boolean.TRUE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47553a;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(ArtistViewModel artistViewModel) {
            Nj.D.a aVar = Nj.D.a.f13561a;
            this.f47553a = artistViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ArtistViewModel.TAG;
            this.f47553a.getId();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        List<String> listT = p042bi.o.t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.TOP_MUSIC_VIDEOS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.MORE_TO_HEAR, BaseProfileEpoxyController.MORE_TO_SEE, BaseProfileEpoxyController.SIMILAR_ARTISTS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE, BaseProfileEpoxyController.RADIO_SHOWS, BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        this.views = listT;
        List<String> listT2 = p042bi.o.t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE);
        this.addedSongsLimitedViews = listT2;
        this.artistParams = p042bi.H.t(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, p042bi.v.j0(p042bi.o.t("hero", "bornOrFormed", "artistBio", "isGroup", "editorialArtwork", TtmlNode.ATTR_TTS_ORIGIN), ",", null, null, null, 62)), new Pair("extend[artists]", "editorialVideo"), new Pair("extend[albums]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", p042bi.v.j0(listT, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("include[concerts]", p042bi.v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets"));
        this.addedSongsArtistParams = p042bi.H.t(new Pair("extend[artists]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", p042bi.v.j0(listT2, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("limit[artists:view.nearby-upcoming-concerts]", "4"), new Pair("relate[songs]", p042bi.v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.ALBUMS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.defaultPlayableContentParams = p042bi.H.t(new Pair("art[artists:url]", "c"), new Pair("include", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.artistDefaultPlayableErrorHandler = new l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getArtistID(Continuation<? super String> continuation) {
        e eVar;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f47527c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f47527c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objQueryLibraryEntityMetadata = eVar.f47525a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f47527c;
        boolean z10 = true;
        if (i11 == 0) {
            p020ai.r.b(objQueryLibraryEntityMetadata);
            getPersistentId();
            Artist artist = new Artist();
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                artist.setPersistentId(persistentId.longValue());
                artist.setType(Type.ARTISTS.getType());
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) {
                    ArrayList arrayListU = C9.G.u(artist);
                    M6.d dVar = arrayListU != null ? (M6.d) p042bi.v.b0(arrayListU) : null;
                    eVar.f47527c = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(dVar, false, eVar);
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
        p020ai.r.b(objQueryLibraryEntityMetadata);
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

    private final Nj.D getErrorHandler(GenericProfileViewModel.a requestProfileType) {
        int i10 = b.f47521a[requestProfileType.ordinal()];
        if (i10 == 1) {
            return getGenericProfileErrorHandler();
        }
        if (i10 == 2) {
            return this.artistDefaultPlayableErrorHandler;
        }
        if (i10 == 3) {
            return getGenericProfileErrorHandler();
        }
        throw new p020ai.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCmd(GenericProfileViewModel.a aVar, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        h hVar;
        MediaApiQueryCmd.Builder builder;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f47541d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f47541d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object obj = hVar.f47539b;
        Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f47541d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(getQueryEntity());
            hVar.f47538a = builderForEntity;
            hVar.f47541d = 1;
            Object queryParams = getQueryParams(aVar, hVar);
            if (queryParams == obj2) {
                return obj2;
            }
            obj = queryParams;
            builder = builderForEntity;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = hVar.f47538a;
            p020ai.r.b(obj);
        }
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = builder.withUrlQueryParams((Map) obj);
        builderWithUrlQueryParams.withSources(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)}));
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
    public final Object getQueryParams(GenericProfileViewModel.a aVar, Continuation<? super Map<String, String>> continuation) {
        i iVar;
        String strF;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f47546e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f47546e = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objA = iVar.f47544c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f47546e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            iVar.f47542a = this;
            iVar.f47543b = aVar;
            iVar.f47546e = 1;
            objA = p202ja.r.a(iVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = iVar.f47543b;
            this = iVar.f47542a;
            p020ai.r.b(objA);
        }
        p200j8.B b10 = (p200j8.B) objA;
        int i12 = b.f47521a[aVar.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return this.defaultPlayableContentParams;
            }
            if (i12 == 3) {
                return this.addedSongsArtistParams;
            }
            throw new p020ai.n();
        }
        if (b10 != null && (strF = p200j8.J.f(b10)) != null) {
            ArrayList arrayListO0 = p042bi.v.O0(this.views);
            arrayListO0.add(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS);
            this.artistParams.put("views", p042bi.v.j0(arrayListO0, ",", null, null, null, 62));
            this.artistParams.put("geoHashLocation", strF);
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
        builderForEntity.withMediaLibraryQueryParams(new N6.b(new N6.b.a())).withSources(p042bi.L.q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(M6.d dVar, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f47550d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f47550d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objB = jVar.f47548b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f47550d;
        if (i11 == 0) {
            p020ai.r.b(objB);
            Objects.toString(dVar);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return null;
            }
            p522zh.m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVar, null);
            jVar.f47547a = z10;
            jVar.f47550d = 1;
            objB = p515z9.j.b(mVarC, jVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = jVar.f47547a;
            p020ai.r.b(objB);
        }
        kotlin.jvm.internal.l.f(objB, "toSuspendable(...)");
        return C9.G.p((com.apple.android.medialibrary.results.l) objB, z10, null, 4);
    }

    public final void enableNewMusicNotifications(String keyName, boolean isEnabled) {
        kotlin.jvm.internal.l.g(keyName, "keyName");
        Ah.b bVar = this.dispose;
        if (bVar != null && !bVar.e()) {
            bVar.dispose();
        }
        this.dispose = PushNotificationsHandler.setNotificationSettingsToServer(keyName, isEnabled).j(new c(keyName, isEnabled), new d());
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getArtistInFavorites(MediaEntity mediaEntity) {
        InterfaceC1721r0 interfaceC1721r0;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        mediaEntity.getTitle();
        mediaEntity.getId();
        InterfaceC1721r0 interfaceC1721r1 = this.isArtistFavoriteJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.isArtistFavoriteJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.isArtistFavoriteJob = C1699g.c(androidx.lifecycle.c0.a(this), null, null, new f(mediaEntity, this, null), 3);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public BaseProfileEpoxyController getEpoxyController(androidx.lifecycle.C viewLifecycleOwner, Context context, BaseProfileEpoxyController.b controllerCallbacks) {
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(context, "context");
        return new ArtistEpoxyController(viewLifecycleOwner, context, getPlaylistSession(), controllerCallbacks);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.a requestProfileType) {
        InterfaceC1721r0 interfaceC1721r0;
        kotlin.jvm.internal.l.g(requestProfileType, "requestProfileType");
        InterfaceC1721r0 interfaceC1721r1 = this.artistPageRequestJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.artistPageRequestJob) != null) {
            interfaceC1721r0.a(null);
        }
        Nj.D errorHandler = getErrorHandler(requestProfileType);
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        this.artistPageRequestJob = C1699g.c(aVarA, Xj.b.f26480b.plus(errorHandler), null, new g(requestProfileType, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "artist_detail";
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public J9.a getPlaylistSession() {
        com.apple.android.music.viewmodel.a aVar = this.activityLevelAttributesReaderInterface;
        if (aVar != null) {
            return (J9.a) aVar.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1;
        InterfaceC1721r0 interfaceC1721r2;
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r3 = this.artistPageRequestJob;
        if (interfaceC1721r3 != null && interfaceC1721r3.isActive() && (interfaceC1721r2 = this.artistPageRequestJob) != null) {
            interfaceC1721r2.a(null);
        }
        InterfaceC1721r0 interfaceC1721r4 = this.isArtistFavoriteJob;
        if (interfaceC1721r4 != null && interfaceC1721r4.isActive() && (interfaceC1721r1 = this.isArtistFavoriteJob) != null) {
            interfaceC1721r1.a(null);
        }
        InterfaceC1721r0 interfaceC1721r5 = this.setFavoriteJob;
        if (interfaceC1721r5 != null && interfaceC1721r5.isActive() && (interfaceC1721r0 = this.setFavoriteJob) != null) {
            interfaceC1721r0.a(null);
        }
        Ah.b bVar = this.dispose;
        if (bVar == null || bVar.e()) {
            return;
        }
        bVar.dispose();
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void setArtistInFavorites(androidx.lifecycle.C lifecycle, MediaEntity mediaEntity) {
        InterfaceC1721r0 interfaceC1721r0;
        kotlin.jvm.internal.l.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        mediaEntity.getId();
        InterfaceC1721r0 interfaceC1721r1 = this.setFavoriteJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.setFavoriteJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.setFavoriteJob = C1699g.c(androidx.lifecycle.c0.a(this), null, null, new k(mediaEntity, this, null), 3);
    }
}
