package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import D1.v;
import F9.o;
import Nj.C1699g;
import Nj.C1709l;
import Nj.D;
import Nj.G;
import Nj.Y;
import Sa.C2134h;
import Xa.y;
import android.app.Application;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library3.W;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.z;
import p224kb.E;
import p308oi.p;
import p516zb.q;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00110\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R)\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0,8F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u001f\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0,8F¢\u0006\u0006\u001a\u0004\b2\u0010.¨\u00066"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "items", "", "assignLibraryIds", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPlaylists", "()V", "", "playlistIds", "postPlaylists", "(Ljava/util/Set;)V", "fetchProfileId", "Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "selectedPlaylistIds", "Landroidx/lifecycle/MutableLiveData;", "getSelectedPlaylistIds", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_playlistsResult", "_postPlaylistsResult", "_profileIdResult", "LNj/D;", "loadPlaylistsErrorHandler", "LNj/D;", "postPlaylistsErrorHandler", "profileIdErrorHandler", "", "value", "getSelectionSeeded", "()Z", "setSelectionSeeded", "(Z)V", "selectionSeeded", "Landroidx/lifecycle/H;", "getPlaylistsResult", "()Landroidx/lifecycle/H;", "playlistsResult", "getPostPlaylistsResult", "postPlaylistsResult", "getProfileIdResult", "profileIdResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialSharePlaylistViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private static final String KEY_SELECTED_IDS = "sharePlaylist.selectedIds";
    private static final String KEY_SELECTION_SEEDED = "sharePlaylist.selectionSeeded";
    private final MutableLiveData<T0<Map<String, CollectionItemView>>> _playlistsResult;
    private final MutableLiveData<T0<Unit>> _postPlaylistsResult;
    private final MutableLiveData<T0<String>> _profileIdResult;
    private final D loadPlaylistsErrorHandler;
    private final D postPlaylistsErrorHandler;
    private final D profileIdErrorHandler;
    private final SavedStateHandle savedStateHandle;
    private final MutableLiveData<Set<String>> selectedPlaylistIds;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel", f = "SocialSharePlaylistViewModel.kt", l = {99}, m = "assignLibraryIds")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SocialSharePlaylistViewModel f50488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map f50489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50490c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50492e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50490c = obj;
            this.f50492e |= Integer.MIN_VALUE;
            return SocialSharePlaylistViewModel.this.assignLibraryIds(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$fetchProfileId$1", f = "SocialSharePlaylistViewModel.kt", l = {BR.extendGradientColor}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50493a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50493a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                socialSharePlaylistViewModel._profileIdResult.postValue(new T0(U0.LOADING, null, null));
                AccountStoreInterface accountStoreInterfaceA = v.e().a();
                Long l = accountStoreInterfaceA != null ? new Long(accountStoreInterfaceA.dsid()) : null;
                if (l == null || l.longValue() == 0) {
                    socialSharePlaylistViewModel._profileIdResult.postValue(new T0(U0.FAIL, null, new IllegalStateException("Invalid DSID")));
                    return Unit.f62964a;
                }
                v.e();
                long jLongValue = l.longValue();
                this.f50493a = 1;
                obj = q.a(jLongValue, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            UserProfile userProfile = (UserProfile) obj;
            Xa.q.a(userProfile);
            socialSharePlaylistViewModel._profileIdResult.postValue(new T0(U0.SUCCESS, userProfile != null ? userProfile.getSocialProfileId() : null, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$loadPlaylists$1", f = "SocialSharePlaylistViewModel.kt", l = {85, 87}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f50495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50496b;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Exception {
            E e10;
            Map<String, CollectionItemView> storePlatformData;
            Map<String, CollectionItemView> map;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50496b;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                socialSharePlaylistViewModel._playlistsResult.postValue(new T0(U0.LOADING, null, null));
                e10 = E.f62677a;
                v.e();
                this.f50495a = e10;
                this.f50496b = 1;
                obj = Bb.g.e(this);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                e10 = (E) this.f50495a;
                r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) this.f50495a;
                r.b(obj);
            }
            storePlatformData = map;
            socialSharePlaylistViewModel._playlistsResult.postValue(new T0(U0.SUCCESS, storePlatformData, null));
            return Unit.f62964a;
            SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) obj;
            e10.getClass();
            l.g(socialPlaylistResponse, "<this>");
            Gson gson = E.f62678b;
            Object objFromJson = gson.fromJson(gson.toJson(socialPlaylistResponse), (Class<Object>) com.apple.android.music.model.SocialPlaylistResponse.class);
            l.f(objFromJson, "fromJson(...)");
            storePlatformData = ((com.apple.android.music.model.SocialPlaylistResponse) objFromJson).getStorePlatformData();
            if (storePlatformData != null) {
                this.f50495a = storePlatformData;
                this.f50496b = 2;
                if (socialSharePlaylistViewModel.assignLibraryIds(storePlatformData, this) != aVar) {
                    map = storePlatformData;
                    storePlatformData = map;
                }
                return aVar;
            }
            socialSharePlaylistViewModel._playlistsResult.postValue(new T0(U0.SUCCESS, storePlatformData, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f50498a = new e();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading playlists";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$postPlaylists$1", f = "SocialSharePlaylistViewModel.kt", l = {BR.downloaded}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50499a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Set<String> f50501c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Set<String> set, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f50501c = set;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new f(this.f50501c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50499a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                socialSharePlaylistViewModel._postPlaylistsResult.postValue(new T0(U0.LOADING, null, null));
                Xa.q qVar = Xa.q.f26161a;
                List listM0 = p042bi.v.M0(this.f50501c);
                this.f50499a = 1;
                qVar.getClass();
                Xj.c cVar = Y.f13596a;
                if (C1699g.f(Xj.b.f26480b, new y(listM0, null), this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            MutableLiveData mutableLiveData = socialSharePlaylistViewModel._postPlaylistsResult;
            U0 u9 = U0.SUCCESS;
            Unit unit = Unit.f62964a;
            mutableLiveData.postValue(new T0(u9, unit, null));
            return unit;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f50502a = new g();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error posting playlists";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f50503a = new h();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching profile id";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialSharePlaylistViewModel f50504a;

        /* JADX WARN: Illegal instructions before constructor call */
        public i(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50504a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            e eVar2 = e.f50498a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f50504a;
            C0984b.i(socialSharePlaylistViewModel, eVar2);
            socialSharePlaylistViewModel._playlistsResult.postValue(new T0(socialSharePlaylistViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialSharePlaylistViewModel f50505a;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50505a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            g gVar = g.f50502a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f50505a;
            C0984b.i(socialSharePlaylistViewModel, gVar);
            socialSharePlaylistViewModel._postPlaylistsResult.postValue(new T0(socialSharePlaylistViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialSharePlaylistViewModel f50506a;

        /* JADX WARN: Illegal instructions before constructor call */
        public k(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50506a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            h hVar = h.f50503a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f50506a;
            C0984b.i(socialSharePlaylistViewModel, hVar);
            socialSharePlaylistViewModel._profileIdResult.postValue(new T0(socialSharePlaylistViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialSharePlaylistViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.selectedPlaylistIds = savedStateHandle.b(KEY_SELECTED_IDS, true, z.f36260a);
        this._playlistsResult = new MutableLiveData<>();
        this._postPlaylistsResult = new MutableLiveData<>();
        this._profileIdResult = new MutableLiveData<>();
        this.loadPlaylistsErrorHandler = new i(this);
        this.postPlaylistsErrorHandler = new j(this);
        this.profileIdErrorHandler = new k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object assignLibraryIds(Map<String, ? extends CollectionItemView> map, Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f50492e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f50492e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objR = bVar.f50490c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f50492e;
        try {
            if (i11 == 0) {
                r.b(objR);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return Unit.f62964a;
                }
                if (!((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
                    return Unit.f62964a;
                }
                m<com.apple.android.medialibrary.results.l> mVarO = o.o(map.keySet());
                bVar.f50488a = this;
                bVar.f50489b = map;
                bVar.f50492e = 1;
                C1709l c1709l = new C1709l(1, W.c(bVar));
                c1709l.s();
                mVarO.b(new p248lh.f(c1709l));
                objR = c1709l.r();
                if (objR == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = bVar.f50489b;
                SocialSharePlaylistViewModel socialSharePlaylistViewModel = bVar.f50488a;
                r.b(objR);
            }
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objR;
            if (lVar == null) {
                return Unit.f62964a;
            }
            int itemCount = lVar.getItemCount();
            for (int i12 = 0; i12 < itemCount; i12++) {
                B6.f fVarA = lVar.a(i12);
                B6.k kVar = fVarA instanceof B6.k ? (B6.k) fVarA : null;
                if (kVar != null) {
                    CollectionItemView collectionItemView = map.get(kVar.f918m);
                    PlaylistCollectionItem playlistCollectionItem = collectionItemView instanceof PlaylistCollectionItem ? (PlaylistCollectionItem) collectionItemView : null;
                    if (playlistCollectionItem != null) {
                        o.b(playlistCollectionItem, kVar);
                        if (!playlistCollectionItem.isHasCloudArtwork()) {
                            playlistCollectionItem.setImageUrl(null);
                        }
                    }
                }
            }
            lVar.release();
            return Unit.f62964a;
        } catch (Exception unused) {
            C0984b.i(this, new C2134h(6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assignLibraryIds$lambda$3() {
        return "Error assigning library IDs to playlists";
    }

    public final void fetchProfileId() {
        T0<String> value = this._profileIdResult.getValue();
        if ((value != null ? value.f40702a : null) == U0.LOADING) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.profileIdErrorHandler), null, new c(null), 2);
    }

    public final H<T0<Map<String, CollectionItemView>>> getPlaylistsResult() {
        return this._playlistsResult;
    }

    public final H<T0<Unit>> getPostPlaylistsResult() {
        return this._postPlaylistsResult;
    }

    public final H<T0<String>> getProfileIdResult() {
        return this._profileIdResult;
    }

    public final MutableLiveData<Set<String>> getSelectedPlaylistIds() {
        return this.selectedPlaylistIds;
    }

    public final boolean getSelectionSeeded() {
        Boolean bool = (Boolean) this.savedStateHandle.a(KEY_SELECTION_SEEDED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadPlaylists() {
        T0<Map<String, CollectionItemView>> value = this._playlistsResult.getValue();
        if ((value != null ? value.f40702a : null) == U0.LOADING) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.loadPlaylistsErrorHandler), null, new d(null), 2);
    }

    public final void postPlaylists(Set<String> playlistIds) {
        l.g(playlistIds, "playlistIds");
        T0<Unit> value = this._postPlaylistsResult.getValue();
        if ((value != null ? value.f40702a : null) == U0.LOADING) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.postPlaylistsErrorHandler), null, new f(playlistIds, null), 2);
    }

    public final void setSelectionSeeded(boolean z10) {
        this.savedStateHandle.c(KEY_SELECTION_SEEDED, Boolean.valueOf(z10));
    }
}
