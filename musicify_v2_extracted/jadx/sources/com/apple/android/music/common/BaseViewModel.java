package com.apple.android.music.common;

import Nj.C1699g;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import android.content.Context;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0017\u0018\u0000 >2\u00020\u0001:\u0001?B9\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0019H\u0084@¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\"\u0010\rR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010#R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R$\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00148\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0016R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0013\u00106\u001a\u0004\u0018\u0001038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010=\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/apple/android/music/common/BaseViewModel;", "Landroidx/lifecycle/b0;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "startListeningCloudServiceEvents", "()V", "", "code", "", "payload", "setAndNotifyActivityAttributeChange", "(ILjava/lang/Object;)V", "", "canLoadContent", "()Z", "updateNetworkConnectionStatus", "reloadFromCloudServiceEvent", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "updateLibraryAttributesForItem", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "queryLibraryAttributesFromSource", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "responseCollection", "fetchLibraryArtworksIfNeeded", "onCleared", "Lcom/apple/android/music/viewmodel/a;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/viewmodel/c;", "value", "hasNetworkConnection", "Z", "getHasNetworkConnection", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCatalogSubmitted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCatalogSubmitted", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "Lcom/apple/android/music/common/B;", "cloudServiceEventsListener", "Lcom/apple/android/music/common/B;", "", "getCurrentPlaybackId", "()Ljava/lang/String;", "currentPlaybackId", "", "getCurrentPlaybackPersistentId", "()J", "currentPlaybackPersistentId", "getCurrentPlaybackState", "()I", "currentPlaybackState", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final long MOTION_ARTWORK_TIMEOUT_MS = 5000;
    private static final String TAG = "BaseViewModel";
    protected com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface;
    private B cloudServiceEventsListener;
    private boolean hasNetworkConnection;
    private AtomicBoolean isCatalogSubmitted;
    protected LibraryViewModel libraryViewModel;
    protected com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel", f = "BaseViewModel.kt", l = {BR.hideEndMargin, BR.isPronunciationRtl}, m = "fetchLibraryArtworksIfNeeded")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BaseViewModel f40386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaEntity f40387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f40388c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f40390e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f40388c = obj;
            this.f40390e |= Integer.MIN_VALUE;
            return BaseViewModel.this.fetchLibraryArtworksIfNeeded(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel$fetchLibraryArtworksIfNeeded$2", f = "BaseViewModel.kt", l = {BR.isSeeAllInvisible}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MutableLiveData<String[]> f40392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f40393c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                System.currentTimeMillis();
                String unused = BaseViewModel.TAG;
                int length = ((String[]) obj).length;
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MutableLiveData<String[]> mutableLiveData, long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f40392b = mutableLiveData;
            this.f40393c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f40392b, this.f40393c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40391a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qj.I iF = com.apple.android.music.library3.Q0.F(C2916n.a(this.f40392b), 1);
                a aVar2 = new a();
                this.f40391a = 1;
                if (iF.collect(aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel", f = "BaseViewModel.kt", l = {BR.forceLyricsButtonEnabled}, m = "queryLibraryAttributesFromSource")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public kotlin.jvm.internal.F f40394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f40395b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f40397d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f40395b = obj;
            this.f40397d |= Integer.MIN_VALUE;
            return BaseViewModel.this.queryLibraryAttributesFromSource(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<LibraryAttributes> f40398a;

        public e(kotlin.jvm.internal.F<LibraryAttributes> f10) {
            this.f40398a = f10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            MediaEntity[] data;
            MediaEntity[] data2;
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused = BaseViewModel.TAG;
            if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                new Integer(data2.length);
            }
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                if (data.length == 0) {
                    data = null;
                }
                if (data != null) {
                    mediaEntity = (MediaEntity) p042bi.n.S(data);
                }
            }
            if (mediaEntity != null) {
                String unused2 = BaseViewModel.TAG;
                mediaEntity.getTitle();
                mediaEntity.getId();
                mediaEntity.getPersistentId();
                Objects.toString(mediaEntity.getLibraryAttributes());
                this.f40398a.f62969a = (T) mediaEntity.getLibraryAttributes();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.BaseViewModel$updateLibraryAttributesForItem$1", f = "BaseViewModel.kt", l = {BR.drawableResId}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40399a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f40401c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MediaEntity mediaEntity, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f40401c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseViewModel.this.new f(this.f40401c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40399a;
            MediaEntity mediaEntity = this.f40401c;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f40399a = 1;
                obj = BaseViewModel.this.queryLibraryAttributesFromSource(mediaEntity, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            LibraryAttributes libraryAttributes = (LibraryAttributes) obj;
            if (libraryAttributes != null && mediaEntity != null) {
                mediaEntity.setLibraryAttributes(libraryAttributes);
            }
            return Unit.f62964a;
        }
    }

    public BaseViewModel() {
        this(null, null, null, null, 15, null);
    }

    private final void startListeningCloudServiceEvents() {
        this.cloudServiceEventsListener.b(new Ck.H(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startListeningCloudServiceEvents$lambda$0(BaseViewModel baseViewModel, p452w6.c cVar) {
        if ((cVar != null ? cVar.f80338a : null) == w6.c.a.REVISION_NUMBER_UPDATE && (cVar instanceof p452w6.a)) {
            p452w6.a aVar = (p452w6.a) cVar;
            if (aVar.f80335c > aVar.f80334b) {
                baseViewModel.reloadFromCloudServiceEvent();
            }
        }
        return Unit.f62964a;
    }

    public final boolean canLoadContent() {
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        boolean zF = p144gc.d.f(contextA);
        boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.a.a());
        if (!zF) {
            return false;
        }
        if (useCellularData) {
            return true;
        }
        p144gc.d.d().getClass();
        return p144gc.d.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012b, code lost:
    
        if (Nj.S0.b(5000, r13, r0) == r1) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchLibraryArtworksIfNeeded(com.apple.android.music.mediaapi.models.MediaEntity r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.BaseViewModel.fetchLibraryArtworksIfNeeded(com.apple.android.music.mediaapi.models.MediaEntity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String getCurrentPlaybackId() {
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar != null) {
            return (String) aVar.getAttributeValue(41, String.class);
        }
        return null;
    }

    public final long getCurrentPlaybackPersistentId() {
        Long l;
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar == null || (l = (Long) aVar.getAttributeValue(39, Long.class)) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public final int getCurrentPlaybackState() {
        Integer num;
        com.apple.android.music.viewmodel.a aVar = this.playerLevelAttributesReaderInterface;
        if (aVar == null || (num = (Integer) aVar.getAttributeValue(40, Integer.class)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean getHasNetworkConnection() {
        return this.hasNetworkConnection;
    }

    /* JADX INFO: renamed from: isCatalogSubmitted, reason: from getter */
    public final AtomicBoolean getIsCatalogSubmitted() {
        return this.isCatalogSubmitted;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        this.cloudServiceEventsListener.a();
        this.activityLevelAttributesReaderInterface = null;
        this.playerLevelAttributesReaderInterface = null;
        this.libraryViewModel = null;
        this.notifyActivityOfChanges = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryAttributesFromSource(MediaEntity mediaEntity, Continuation<? super LibraryAttributes> continuation) {
        d dVar;
        String id2;
        MediaEntity album;
        kotlin.jvm.internal.F f10;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f40397d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f40397d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object obj = dVar.f40395b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f40397d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (mediaEntity == null || (id2 = mediaEntity.getId()) == null) {
                return null;
            }
            int contentType = mediaEntity.getContentType();
            if (contentType == 3) {
                album = new Album(id2);
            } else if (contentType == 4) {
                album = new Playlist(id2);
            } else if (contentType != 5) {
                album = null;
            } else {
                album = new Album(id2);
            }
            if (album == null) {
                return null;
            }
            album.getId();
            MediaApiQueryCmd.Builder builderWithQueryResults = new MediaApiQueryCmd.Builder().forEntity(album).withMediaLibraryQueryParams(new N6.f(new N6.f.a())).withSources(p042bi.L.q(new Integer(2))).withQueryResults(false);
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
            InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = companion.queryEntityWithFlow(builderWithQueryResults.build());
            e eVar = new e(f11);
            dVar.f40394a = f11;
            dVar.f40397d = 1;
            if (interfaceC1832gQueryEntityWithFlow.collect(eVar, dVar) == aVar) {
                return aVar;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = dVar.f40394a;
            p020ai.r.b(obj);
        }
        return f10.f62969a;
    }

    public final void setAndNotifyActivityAttributeChange(int code, Object payload) {
        com.apple.android.music.viewmodel.c cVar = this.notifyActivityOfChanges;
        if (cVar != null) {
            cVar.setAndNotifyAttributeChange(code, payload);
        }
    }

    public final void setCatalogSubmitted(AtomicBoolean atomicBoolean) {
        kotlin.jvm.internal.l.g(atomicBoolean, "<set-?>");
        this.isCatalogSubmitted = atomicBoolean;
    }

    public final void updateLibraryAttributesForItem(MediaEntity mediaEntity) {
        if (mediaEntity != null) {
            mediaEntity.getTitle();
        }
        if (mediaEntity != null) {
            mediaEntity.getId();
        }
        if (Nj.H.g(androidx.lifecycle.c0.a(this))) {
            C1699g.c(androidx.lifecycle.c0.a(this), null, null, new f(mediaEntity, null), 3);
        }
    }

    public final void updateNetworkConnectionStatus() {
        this.hasNetworkConnection = canLoadContent();
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a aVar) {
        this(aVar, null, null, null, 14, null);
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2) {
        this(aVar, aVar2, null, null, 12, null);
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel) {
        this(aVar, aVar2, libraryViewModel, null, 8, null);
    }

    public /* synthetic */ BaseViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? null : aVar2, (i10 & 4) != 0 ? null : libraryViewModel, (i10 & 8) != 0 ? null : cVar);
    }

    public BaseViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar) {
        this.activityLevelAttributesReaderInterface = aVar;
        this.playerLevelAttributesReaderInterface = aVar2;
        this.libraryViewModel = libraryViewModel;
        this.notifyActivityOfChanges = cVar;
        this.isCatalogSubmitted = new AtomicBoolean(false);
        this.hasNetworkConnection = canLoadContent();
        this.cloudServiceEventsListener = new B();
        startListeningCloudServiceEvents();
    }

    public void reloadFromCloudServiceEvent() {
    }
}
