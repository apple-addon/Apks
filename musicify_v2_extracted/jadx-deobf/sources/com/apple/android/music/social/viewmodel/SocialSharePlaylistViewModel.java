package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.C10083v;
import bi.C10087z;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p028B6.C0249f;
import p028B6.C0254k;
import p033Bb.C0347g;
import p047C3.C0514b;
import p067D1.C0767v;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p388Sa.C5803h;
import p487Xa.C7768q;
import p487Xa.C7776y;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p734kb.C19881E;
import p753lh.C20394f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\r\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00110\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR,\u0010\u001d\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R$\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R)\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u001c0,8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001d\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0,8F¢\u0006\u0006\u001a\u0004\b0\u0010.R\u001f\u00103\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001c0,8F¢\u0006\u0006\u001a\u0004\b2\u0010.¨\u00066"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "items", "", "assignLibraryIds", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadPlaylists", "()V", "", "playlistIds", "postPlaylists", "(Ljava/util/Set;)V", "fetchProfileId", "Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "selectedPlaylistIds", "Landroidx/lifecycle/MutableLiveData;", "getSelectedPlaylistIds", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "_playlistsResult", "_postPlaylistsResult", "_profileIdResult", "LNj/D;", "loadPlaylistsErrorHandler", "LNj/D;", "postPlaylistsErrorHandler", "profileIdErrorHandler", "", "value", "getSelectionSeeded", "()Z", "setSelectionSeeded", "(Z)V", "selectionSeeded", "Landroidx/lifecycle/H;", "getPlaylistsResult", "()Landroidx/lifecycle/H;", "playlistsResult", "getPostPlaylistsResult", "postPlaylistsResult", "getProfileIdResult", "profileIdResult", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialSharePlaylistViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private static final String KEY_SELECTED_IDS = "sharePlaylist.selectedIds";
    private static final String KEY_SELECTION_SEEDED = "sharePlaylist.selectionSeeded";
    private final MutableLiveData<C11590T0<Map<String, CollectionItemView>>> _playlistsResult;
    private final MutableLiveData<C11590T0<Unit>> _postPlaylistsResult;
    private final MutableLiveData<C11590T0<String>> _profileIdResult;
    private final InterfaceC4046D loadPlaylistsErrorHandler;
    private final InterfaceC4046D postPlaylistsErrorHandler;
    private final InterfaceC4046D profileIdErrorHandler;
    private final SavedStateHandle savedStateHandle;
    private final MutableLiveData<Set<String>> selectedPlaylistIds;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel", m24904f = "SocialSharePlaylistViewModel.kt", m24905l = {99}, m24906m = "assignLibraryIds")
    public static final class C15292b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SocialSharePlaylistViewModel f51859a;

        /* JADX INFO: renamed from: b */
        public Map f51860b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51861c;

        /* JADX INFO: renamed from: e */
        public int f51863e;

        public C15292b(Continuation<? super C15292b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51861c = obj;
            this.f51863e |= Integer.MIN_VALUE;
            return SocialSharePlaylistViewModel.this.assignLibraryIds(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$fetchProfileId$1", m24904f = "SocialSharePlaylistViewModel.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "invokeSuspend")
    public static final class C15293c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51864a;

        public C15293c(Continuation<? super C15293c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new C15293c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15293c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51864a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                socialSharePlaylistViewModel._profileIdResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                AccountStoreInterface accountStoreInterfaceM26791a = C0767v.m1394e().m26791a();
                Long l = accountStoreInterfaceM26791a != null ? new Long(accountStoreInterfaceM26791a.dsid()) : null;
                if (l == null || l.longValue() == 0) {
                    socialSharePlaylistViewModel._profileIdResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("Invalid DSID")));
                    return Unit.f64582a;
                }
                C0767v.m1394e();
                long jLongValue = l.longValue();
                this.f51864a = 1;
                obj = C25789q.m32202a(jLongValue, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            UserProfile userProfile = (UserProfile) obj;
            C7768q.m10244a(userProfile);
            socialSharePlaylistViewModel._profileIdResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, userProfile != null ? userProfile.getSocialProfileId() : null, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$loadPlaylists$1", m24904f = "SocialSharePlaylistViewModel.kt", m24905l = {85, 87}, m24906m = "invokeSuspend")
    public static final class C15294d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f51866a;

        /* JADX INFO: renamed from: b */
        public int f51867b;

        public C15294d(Continuation<? super C15294d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new C15294d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15294d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Exception {
            C19881E c19881e;
            Map<String, CollectionItemView> storePlatformData;
            Map<String, CollectionItemView> map;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51867b;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                socialSharePlaylistViewModel._playlistsResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                c19881e = C19881E.f64292a;
                C0767v.m1394e();
                this.f51866a = c19881e;
                this.f51867b = 1;
                obj = C0347g.m555e(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                c19881e = (C19881E) this.f51866a;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = (Map) this.f51866a;
                C8541r.m11034b(obj);
            }
            storePlatformData = map;
            socialSharePlaylistViewModel._playlistsResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, storePlatformData, null));
            return Unit.f64582a;
            SocialPlaylistResponse socialPlaylistResponse = (SocialPlaylistResponse) obj;
            c19881e.getClass();
            C19981l.m26525g(socialPlaylistResponse, "<this>");
            Gson gson = C19881E.f64293b;
            Object objFromJson = gson.fromJson(gson.toJson(socialPlaylistResponse), (Class<Object>) com.apple.android.music.model.SocialPlaylistResponse.class);
            C19981l.m26524f(objFromJson, "fromJson(...)");
            storePlatformData = ((com.apple.android.music.model.SocialPlaylistResponse) objFromJson).getStorePlatformData();
            if (storePlatformData != null) {
                this.f51866a = storePlatformData;
                this.f51867b = 2;
                if (socialSharePlaylistViewModel.assignLibraryIds(storePlatformData, this) != enumC18475a) {
                    map = storePlatformData;
                    storePlatformData = map;
                }
                return enumC18475a;
            }
            socialSharePlaylistViewModel._playlistsResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, storePlatformData, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15295e implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15295e f51869a = new C15295e();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading playlists";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$postPlaylists$1", m24904f = "SocialSharePlaylistViewModel.kt", m24905l = {C13449BR.downloaded}, m24906m = "invokeSuspend")
    public static final class C15296f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51870a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Set<String> f51872c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15296f(Set<String> set, Continuation<? super C15296f> continuation) {
            super(2, continuation);
            this.f51872c = set;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialSharePlaylistViewModel.this.new C15296f(this.f51872c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15296f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51870a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = SocialSharePlaylistViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                socialSharePlaylistViewModel._postPlaylistsResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                C7768q c7768q = C7768q.f26510a;
                List listM14426M0 = C10083v.m14426M0(this.f51872c);
                this.f51870a = 1;
                c7768q.getClass();
                C7858c c7858c = C4087Y.f13770a;
                if (C4101g.m6224f(ExecutorC7857b.f26834b, new C7776y(listM14426M0, null), this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MutableLiveData mutableLiveData = socialSharePlaylistViewModel._postPlaylistsResult;
            EnumC11592U0 enumC11592U0 = EnumC11592U0.SUCCESS;
            Unit unit = Unit.f64582a;
            mutableLiveData.postValue(new C11590T0(enumC11592U0, unit, null));
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15297g implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15297g f51873a = new C15297g();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error posting playlists";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15298h implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15298h f51874a = new C15298h();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching profile id";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15299i extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialSharePlaylistViewModel f51875a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15299i(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51875a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15295e c15295e = C15295e.f51869a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f51875a;
            C0514b.m950i(socialSharePlaylistViewModel, c15295e);
            socialSharePlaylistViewModel._playlistsResult.postValue(new C11590T0(socialSharePlaylistViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15300j extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialSharePlaylistViewModel f51876a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15300j(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51876a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15297g c15297g = C15297g.f51873a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f51876a;
            C0514b.m950i(socialSharePlaylistViewModel, c15297g);
            socialSharePlaylistViewModel._postPlaylistsResult.postValue(new C11590T0(socialSharePlaylistViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15301k extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialSharePlaylistViewModel f51877a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15301k(SocialSharePlaylistViewModel socialSharePlaylistViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51877a = socialSharePlaylistViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15298h c15298h = C15298h.f51874a;
            SocialSharePlaylistViewModel socialSharePlaylistViewModel = this.f51877a;
            C0514b.m950i(socialSharePlaylistViewModel, c15298h);
            socialSharePlaylistViewModel._profileIdResult.postValue(new C11590T0(socialSharePlaylistViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialSharePlaylistViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.selectedPlaylistIds = savedStateHandle.m12791b(KEY_SELECTED_IDS, true, C10087z.f36821a);
        this._playlistsResult = new MutableLiveData<>();
        this._postPlaylistsResult = new MutableLiveData<>();
        this._profileIdResult = new MutableLiveData<>();
        this.loadPlaylistsErrorHandler = new C15299i(this);
        this.postPlaylistsErrorHandler = new C15300j(this);
        this.profileIdErrorHandler = new C15301k(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object assignLibraryIds(Map<String, ? extends CollectionItemView> map, Continuation<? super Unit> continuation) throws Throwable {
        C15292b c15292b;
        if (continuation instanceof C15292b) {
            c15292b = (C15292b) continuation;
            int i10 = c15292b.f51863e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15292b.f51863e = i10 - Integer.MIN_VALUE;
            } else {
                c15292b = new C15292b(continuation);
            }
        } else {
            c15292b = new C15292b(continuation);
        }
        Object objM6244r = c15292b.f51861c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15292b.f51863e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6244r);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return Unit.f64582a;
                }
                if (!((C10503a) mediaLibraryM15114d0).isReady()) {
                    return Unit.f64582a;
                }
                AbstractC25927m<AbstractC10525l> abstractC25927mM2318o = C1369o.m2318o(map.keySet());
                c15292b.f51859a = this;
                c15292b.f51860b = map;
                c15292b.f51863e = 1;
                C4111l c4111l = new C4111l(1, C12957W.m16698c(c15292b));
                c4111l.m6245s();
                abstractC25927mM2318o.mo32290b(new C20394f(c4111l));
                objM6244r = c4111l.m6244r();
                if (objM6244r == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = c15292b.f51860b;
                SocialSharePlaylistViewModel socialSharePlaylistViewModel = c15292b.f51859a;
                C8541r.m11034b(objM6244r);
            }
            AbstractC10525l abstractC10525l = (AbstractC10525l) objM6244r;
            if (abstractC10525l == null) {
                return Unit.f64582a;
            }
            int itemCount = abstractC10525l.getItemCount();
            for (int i12 = 0; i12 < itemCount; i12++) {
                C0249f c0249fMo15149a = abstractC10525l.mo15149a(i12);
                C0254k c0254k = c0249fMo15149a instanceof C0254k ? (C0254k) c0249fMo15149a : null;
                if (c0254k != null) {
                    CollectionItemView collectionItemView = map.get(c0254k.f900m);
                    PlaylistCollectionItem playlistCollectionItem = collectionItemView instanceof PlaylistCollectionItem ? (PlaylistCollectionItem) collectionItemView : null;
                    if (playlistCollectionItem != null) {
                        C1369o.m2305b(playlistCollectionItem, c0254k);
                        if (!playlistCollectionItem.isHasCloudArtwork()) {
                            playlistCollectionItem.setImageUrl(null);
                        }
                    }
                }
            }
            abstractC10525l.release();
            return Unit.f64582a;
        } catch (Exception unused) {
            C0514b.m950i(this, new C5803h(6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String assignLibraryIds$lambda$3() {
        return "Error assigning library IDs to playlists";
    }

    public final void fetchProfileId() {
        C11590T0<String> value = this._profileIdResult.getValue();
        if ((value != null ? value.f41890a : null) == EnumC11592U0.LOADING) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.profileIdErrorHandler), null, new C15293c(null), 2);
    }

    public final AbstractC9138H<C11590T0<Map<String, CollectionItemView>>> getPlaylistsResult() {
        return this._playlistsResult;
    }

    public final AbstractC9138H<C11590T0<Unit>> getPostPlaylistsResult() {
        return this._postPlaylistsResult;
    }

    public final AbstractC9138H<C11590T0<String>> getProfileIdResult() {
        return this._profileIdResult;
    }

    public final MutableLiveData<Set<String>> getSelectedPlaylistIds() {
        return this.selectedPlaylistIds;
    }

    public final boolean getSelectionSeeded() {
        Boolean bool = (Boolean) this.savedStateHandle.m12790a(KEY_SELECTION_SEEDED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadPlaylists() {
        C11590T0<Map<String, CollectionItemView>> value = this._playlistsResult.getValue();
        if ((value != null ? value.f41890a : null) == EnumC11592U0.LOADING) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.loadPlaylistsErrorHandler), null, new C15294d(null), 2);
    }

    public final void postPlaylists(Set<String> playlistIds) {
        C19981l.m26525g(playlistIds, "playlistIds");
        C11590T0<Unit> value = this._postPlaylistsResult.getValue();
        if ((value != null ? value.f41890a : null) == EnumC11592U0.LOADING) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.postPlaylistsErrorHandler), null, new C15296f(playlistIds, null), 2);
    }

    public final void setSelectionSeeded(boolean z10) {
        this.savedStateHandle.m12792c(KEY_SELECTION_SEEDED, Boolean.valueOf(z10));
    }
}
