package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import Gj.C1150b;
import H.C1151a;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Xa.q;
import android.app.Application;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse;
import com.apple.android.music.model.ContactHash;
import com.apple.android.music.model.ContactRequestBodyModel;
import com.apple.android.music.model.SocialContactsResponse;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.social.ContactsPageData;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.B0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import gk.z;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.x;
import p042bi.y;
import p224kb.E;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR)\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020!0 0\u001f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R'\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0)8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010#R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010#R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0)8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010=\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:¨\u0006@"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadProfileShareUrl", "()V", "", "profileId", "followContact", "(Ljava/lang/String;)V", "unfollowContact", "cancelContactFollowRequest", "", "offline", "fetchUserProfile", "(Z)V", "grantedContactsPermission", "loadListOfContacts", "Landroidx/lifecycle/SavedStateHandle;", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "Lcom/apple/android/music/model/social/ContactsPageData;", "getContactsPageData", "()Lcom/apple/android/music/model/social/ContactsPageData;", "setContactsPageData", "(Lcom/apple/android/music/model/social/ContactsPageData;)V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "statusOverrides", "Landroidx/lifecycle/MutableLiveData;", "getStatusOverrides", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "_userProfile", "Landroidx/lifecycle/H;", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "()Landroidx/lifecycle/H;", "_contactsList", "contactsListLiveData", "getContactsListLiveData", "_contactAction", "_profileShareUrl", "profileShareUrlLiveData", "getProfileShareUrlLiveData", "LXa/c;", "socialHelper", "LXa/c;", "LNj/D;", "contactsErrorHandler", "LNj/D;", "userProfileErrorHandler", "contactActionErrorHandler", "shareUrlErrorHandler", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialImportContactsViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private static final int DEFAULT_HASH_MATCH_LENGTH = 29;
    private static final String KEY_STATUS_OVERRIDES = "importContacts.statusOverrides";
    private final MutableLiveData<T0<String>> _contactAction;
    private final MutableLiveData<T0<ContactsPageData>> _contactsList;
    private final MutableLiveData<String> _profileShareUrl;
    private final MutableLiveData<T0<UserProfile>> _userProfile;
    private final D contactActionErrorHandler;
    private final D contactsErrorHandler;
    private final H<T0<ContactsPageData>> contactsListLiveData;
    private ContactsPageData contactsPageData;
    private final H<String> profileShareUrlLiveData;
    private final SavedStateHandle savedStateHandle;
    private final D shareUrlErrorHandler;
    private final Xa.c socialHelper;
    private final MutableLiveData<Map<String, SocialProfileStatus>> statusOverrides;
    private final D userProfileErrorHandler;
    private final H<T0<UserProfile>> userProfileLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$cancelContactFollowRequest$1", f = "SocialImportContactsViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50343b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f50343b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f50343b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50342a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                List listL = Bd.c.l(this.f50343b);
                this.f50342a = 1;
                if (mediaApi.a0(listL, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            q.f26161a.getClass();
            q.f26167g = true;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f50344a = new c();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error on follow/unfollow action";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f50345a = new d();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading contacts list";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$fetchUserProfile$1", f = "SocialImportContactsViewModel.kt", l = {125, 127}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50346a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f50348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f50348c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialImportContactsViewModel.this.new e(this.f50348c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r11 == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r11 == r0) goto L28;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f50346a
                com.apple.android.music.social.viewmodel.SocialImportContactsViewModel r2 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.this
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r11)
                goto La2
            L14:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1c:
                p020ai.r.b(r11)
                goto L93
            L20:
                p020ai.r.b(r11)
                androidx.lifecycle.MutableLiveData r11 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.LOADING
                r1.<init>(r6, r5, r5)
                r11.postValue(r1)
                lb.b r11 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r11 = r11.a()
                if (r11 != 0) goto L53
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r11 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "AccountStore is null"
                r1.<init>(r2)
                r11.<init>(r0, r5, r1)
                r10.postValue(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L53:
                long r6 = r11.dsid()
                r8 = 0
                int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r11 != 0) goto L75
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r11 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "Invalid DSID"
                r1.<init>(r2)
                r11.<init>(r0, r5, r1)
                r10.postValue(r11)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L75:
                boolean r11 = r10.f50348c
                if (r11 == 0) goto L96
                lb.b r11 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r11 = r11.i()
                com.apple.android.music.storeapi.model.UserProfile r11 = r11.userProfile(r6)
                if (r11 != 0) goto La4
                D1.v.e()
                r10.f50346a = r4
                java.lang.Object r11 = p516zb.q.a(r6, r10)
                if (r11 != r0) goto L93
                goto La1
            L93:
                com.apple.android.music.storeapi.model.UserProfile r11 = (com.apple.android.music.storeapi.model.UserProfile) r11
                goto La4
            L96:
                D1.v.e()
                r10.f50346a = r3
                java.lang.Object r11 = p516zb.q.a(r6, r10)
                if (r11 != r0) goto La2
            La1:
                return r0
            La2:
                com.apple.android.music.storeapi.model.UserProfile r11 = (com.apple.android.music.storeapi.model.UserProfile) r11
            La4:
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.access$get_userProfile$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r1, r11, r5)
                r10.postValue(r0)
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$followContact$1", f = "SocialImportContactsViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50350b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f50350b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f50350b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50349a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                List listL = Bd.c.l(this.f50350b);
                this.f50349a = 1;
                if (mediaApi.c0(listL, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            q.f26161a.getClass();
            q.f26167g = true;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadListOfContacts$1", f = "SocialImportContactsViewModel.kt", l = {BR.footnote}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashMap f50351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public HashMap f50352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public E f50353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f50355e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f50357g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f50357g = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = SocialImportContactsViewModel.this.new g(this.f50357g, continuation);
            gVar.f50355e = obj;
            return gVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v17, types: [bi.x] */
        /* JADX WARN: Type inference failed for: r3v21, types: [java.util.ArrayList] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            ContactsPageData contactsPageData;
            Throwable th2;
            SocialImportContactsViewModel socialImportContactsViewModel;
            int i10;
            int i11;
            SocialImportContactsViewModel socialImportContactsViewModel2;
            int i12;
            String strSubstring;
            Object objR;
            HashMap map;
            E e10;
            HashMap map2;
            ContactRequestBodyModel contactRequestBodyModel;
            ArrayList arrayList;
            SocialContactsResponse socialContactsResponse;
            SocialRecommendedFriendsApiResponse.ContactGroup contactsToInvite;
            List<SocialRecommendedFriendsApiResponse.ContactEntry> contacts;
            SocialRecommendedFriendsApiResponse.ContactGroup friendsToFollow;
            List<SocialRecommendedFriendsApiResponse.ContactEntry> friends;
            ArrayList arrayListD;
            ArrayList arrayListD2;
            int i13 = 1;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i14 = this.f50354d;
            SocialImportContactsViewModel socialImportContactsViewModel3 = SocialImportContactsViewModel.this;
            if (i14 == 0) {
                r.b(obj);
                g10 = (G) this.f50355e;
                socialImportContactsViewModel3._contactsList.postValue(new T0(U0.LOADING, null, null));
                if (this.f50357g) {
                    socialImportContactsViewModel3.socialHelper.getClass();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    Cursor cursorQuery = AppleMusicApplication.a.a().getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "display_name", "photo_uri", "mimetype", "data1", "data1", "is_primary"}, "mimetype=? OR mimetype=?", new String[]{"vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/phone_v2"}, null);
                    HashMap map3 = new HashMap();
                    if (cursorQuery.moveToFirst()) {
                        while (true) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("contact_id"));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                            i10 = i13;
                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("photo_uri"));
                            i11 = 4;
                            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("mimetype"));
                            if (map3.containsKey(string)) {
                                contactRequestBodyModel = (ContactRequestBodyModel) map3.get(string);
                            } else {
                                ContactRequestBodyModel contactRequestBodyModel2 = new ContactRequestBodyModel();
                                contactRequestBodyModel2.setId(string);
                                contactRequestBodyModel2.setName(string2);
                                contactRequestBodyModel2.setImageUrl(string3);
                                map3.put(string, contactRequestBodyModel2);
                                contactRequestBodyModel = contactRequestBodyModel2;
                            }
                            if (string4.equals("vnd.android.cursor.item/phone_v2")) {
                                contactRequestBodyModel.addPhoneNumber(cursorQuery.getString(cursorQuery.getColumnIndex("data1")));
                            } else if (string4.equals("vnd.android.cursor.item/email_v2")) {
                                contactRequestBodyModel.addEmailId(cursorQuery.getString(cursorQuery.getColumnIndex("data1")), cursorQuery.getInt(cursorQuery.getColumnIndex("is_primary")));
                            }
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            i13 = i10;
                        }
                    } else {
                        i10 = 1;
                        i11 = 4;
                    }
                    cursorQuery.close();
                    socialImportContactsViewModel3.socialHelper.getClass();
                    HashMap map4 = new HashMap();
                    for (ContactRequestBodyModel contactRequestBodyModel3 : map3.values()) {
                        if (contactRequestBodyModel3.getPhoneNumbers() != null && !contactRequestBodyModel3.getPhoneNumbers().isEmpty()) {
                            Iterator<String> it = contactRequestBodyModel3.getPhoneNumbers().iterator();
                            while (it.hasNext()) {
                                map4.put(UUID.randomUUID().toString(), new ContactHash(contactRequestBodyModel3.getId(), E.a.k(it.next().replaceAll("\\D+", ""))));
                            }
                            Iterator<String> it2 = contactRequestBodyModel3.getEmails().iterator();
                            while (it2.hasNext()) {
                                map4.put(UUID.randomUUID().toString(), new ContactHash(contactRequestBodyModel3.getId(), E.a.k(it2.next().toLowerCase())));
                            }
                        }
                    }
                    if (map4.isEmpty()) {
                        th2 = null;
                        contactsPageData = new ContactsPageData(null, null);
                        socialImportContactsViewModel = socialImportContactsViewModel3;
                    } else {
                        BagConfig bagConfigB = C1151a.b();
                        int partialHashMatchLength = bagConfigB != null ? bagConfigB.getPartialHashMatchLength() : 29;
                        gk.r rVar = B0.f51059a;
                        z zVar = new z();
                        if (map4.isEmpty()) {
                            socialImportContactsViewModel2 = socialImportContactsViewModel3;
                        } else {
                            gk.e eVar = new gk.e();
                            Iterator it3 = map4.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                String str = (String) entry.getKey();
                                ContactHash contactHash = (ContactHash) entry.getValue();
                                z zVar2 = new z();
                                zVar2.b(gk.m.c(str), "id");
                                String string5 = new BigInteger(contactHash.fullHash, 16).toString(2);
                                int length = string5.length();
                                if (length < 256) {
                                    for (int i15 = 0; i15 < 256 - length; i15++) {
                                        string5 = A.b.e("0", string5);
                                    }
                                }
                                if (string5.length() > partialHashMatchLength) {
                                    strSubstring = string5.substring(0, partialHashMatchLength);
                                    int i16 = 4 - (partialHashMatchLength % 4);
                                    i12 = i11;
                                    if (i16 != i12) {
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            strSubstring = A.c.d(strSubstring, "0");
                                        }
                                    }
                                } else {
                                    i12 = i11;
                                    strSubstring = null;
                                }
                                zVar2.b(gk.m.c(new BigInteger(strSubstring, 2).toString(16)), "tag");
                                eVar.a(zVar2.a());
                                i11 = i12;
                                it3 = it3;
                                socialImportContactsViewModel3 = socialImportContactsViewModel3;
                            }
                            socialImportContactsViewModel2 = socialImportContactsViewModel3;
                            Unit unit = Unit.f62964a;
                            zVar.b(eVar.b(), "contacts");
                        }
                        String string6 = zVar.a().toString();
                        E e11 = E.f62677a;
                        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        byte[] bytes = string6.getBytes(C1150b.f5517b);
                        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                        this.f50355e = g10;
                        this.f50351a = map3;
                        this.f50352b = map4;
                        this.f50353c = e11;
                        this.f50354d = i10;
                        objR = mediaApi.r(bytes, this);
                        if (objR == aVar) {
                            return aVar;
                        }
                        map = map4;
                        e10 = e11;
                        map2 = map3;
                    }
                } else {
                    th2 = null;
                    contactsPageData = new ContactsPageData(null, null);
                    socialImportContactsViewModel = socialImportContactsViewModel3;
                }
                socialImportContactsViewModel.setContactsPageData(contactsPageData);
                kotlin.jvm.internal.l.g(g10, "<this>");
                socialImportContactsViewModel._contactsList.postValue(new T0(U0.SUCCESS, contactsPageData, th2));
                return Unit.f62964a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e10 = this.f50353c;
            map = this.f50352b;
            map2 = this.f50351a;
            G g11 = (G) this.f50355e;
            r.b(obj);
            g10 = g11;
            socialImportContactsViewModel2 = socialImportContactsViewModel3;
            objR = obj;
            SocialRecommendedFriendsApiResponse socialRecommendedFriendsApiResponse = (SocialRecommendedFriendsApiResponse) objR;
            e10.getClass();
            if (socialRecommendedFriendsApiResponse == null) {
                socialContactsResponse = new SocialContactsResponse();
            } else {
                SocialRecommendedFriendsApiResponse.Results results = socialRecommendedFriendsApiResponse.getResults();
                Object arrayList2 = x.f36258a;
                if (results == null || (friendsToFollow = results.getFriendsToFollow()) == null || (friends = friendsToFollow.getFriends()) == null) {
                    arrayList = arrayList2;
                } else {
                    List<SocialRecommendedFriendsApiResponse.ContactEntry> list = friends;
                    arrayList = new ArrayList(p042bi.p.A(list, 10));
                    for (SocialRecommendedFriendsApiResponse.ContactEntry contactEntry : list) {
                        arrayList.add(E.f(contactEntry.getContactId(), contactEntry.getPayload()));
                    }
                }
                SocialRecommendedFriendsApiResponse.Results results2 = socialRecommendedFriendsApiResponse.getResults();
                if (results2 != null && (contactsToInvite = results2.getContactsToInvite()) != null && (contacts = contactsToInvite.getContacts()) != null) {
                    List<SocialRecommendedFriendsApiResponse.ContactEntry> list2 = contacts;
                    arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
                    for (SocialRecommendedFriendsApiResponse.ContactEntry contactEntry2 : list2) {
                        arrayList2.add(E.f(contactEntry2.getContactId(), contactEntry2.getPayload()));
                    }
                }
                Map mapS = p042bi.H.s(new Pair("friendsToFollow", p042bi.G.o(new Pair("friends", arrayList))), new Pair("contactsToInvite", p042bi.G.o(new Pair("contacts", arrayList2))));
                Gson gson = E.f62678b;
                Object objFromJson = gson.fromJson(gson.toJson(mapS), (Class<Object>) SocialContactsResponse.class);
                kotlin.jvm.internal.l.f(objFromJson, "fromJson(...)");
                socialContactsResponse = (SocialContactsResponse) objFromJson;
            }
            socialImportContactsViewModel2.socialHelper.getClass();
            if (map != null) {
                arrayListD2 = Xa.c.d(map2, map, socialContactsResponse.getContactsToFollow(), false);
                arrayListD = Xa.c.d(map2, map, socialContactsResponse.getContactsToInvite(), true);
            } else {
                arrayListD = null;
                arrayListD2 = null;
            }
            contactsPageData = new ContactsPageData(arrayListD2, arrayListD);
            socialImportContactsViewModel = socialImportContactsViewModel2;
            th2 = null;
            socialImportContactsViewModel.setContactsPageData(contactsPageData);
            kotlin.jvm.internal.l.g(g10, "<this>");
            socialImportContactsViewModel._contactsList.postValue(new T0(U0.SUCCESS, contactsPageData, th2));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadProfileShareUrl$1", f = "SocialImportContactsViewModel.kt", l = {80}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50358a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialImportContactsViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Attributes attributes;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50358a;
            if (i10 == 0) {
                r.b(obj);
                q qVar = q.f26161a;
                this.f50358a = 1;
                obj = qVar.b(false, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
            SocialImportContactsViewModel.this._profileShareUrl.postValue((personalSocialProfile == null || (attributes = personalSocialProfile.getAttributes()) == null) ? null : attributes.getUrl());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f50360a = new i();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading profile share url";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialImportContactsViewModel f50361a;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(SocialImportContactsViewModel socialImportContactsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50361a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            d dVar = d.f50345a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f50361a;
            C0984b.i(socialImportContactsViewModel, dVar);
            socialImportContactsViewModel._contactsList.postValue(new T0(socialImportContactsViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialImportContactsViewModel f50362a;

        /* JADX WARN: Illegal instructions before constructor call */
        public k(SocialImportContactsViewModel socialImportContactsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50362a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            o oVar = o.f50367a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f50362a;
            C0984b.i(socialImportContactsViewModel, oVar);
            socialImportContactsViewModel._userProfile.postValue(new T0(socialImportContactsViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialImportContactsViewModel f50363a;

        /* JADX WARN: Illegal instructions before constructor call */
        public l(SocialImportContactsViewModel socialImportContactsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50363a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            c cVar = c.f50344a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f50363a;
            C0984b.i(socialImportContactsViewModel, cVar);
            socialImportContactsViewModel._contactAction.postValue(new T0(socialImportContactsViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SocialImportContactsViewModel f50364a;

        /* JADX WARN: Illegal instructions before constructor call */
        public m(SocialImportContactsViewModel socialImportContactsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50364a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            i iVar = i.f50360a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f50364a;
            C0984b.i(socialImportContactsViewModel, iVar);
            socialImportContactsViewModel._profileShareUrl.postValue(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$unfollowContact$1", f = "SocialImportContactsViewModel.kt", l = {95}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f50366b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f50366b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f50366b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50365a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                String str = this.f50366b;
                this.f50365a = 1;
                if (mediaApi.p0(str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            q.f26161a.getClass();
            q.f26167g = true;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f50367a = new o();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching user profile";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialImportContactsViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        kotlin.jvm.internal.l.g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.statusOverrides = savedStateHandle.b(KEY_STATUS_OVERRIDES, true, y.f36259a);
        MutableLiveData<T0<UserProfile>> mutableLiveData = new MutableLiveData<>();
        this._userProfile = mutableLiveData;
        this.userProfileLiveData = mutableLiveData;
        MutableLiveData<T0<ContactsPageData>> mutableLiveData2 = new MutableLiveData<>();
        this._contactsList = mutableLiveData2;
        this.contactsListLiveData = mutableLiveData2;
        this._contactAction = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._profileShareUrl = mutableLiveData3;
        this.profileShareUrlLiveData = mutableLiveData3;
        this.socialHelper = new Xa.c();
        this.contactsErrorHandler = new j(this);
        this.userProfileErrorHandler = new k(this);
        this.contactActionErrorHandler = new l(this);
        this.shareUrlErrorHandler = new m(this);
    }

    public static /* synthetic */ void fetchUserProfile$default(SocialImportContactsViewModel socialImportContactsViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        socialImportContactsViewModel.fetchUserProfile(z10);
    }

    public final void cancelContactFollowRequest(String profileId) {
        kotlin.jvm.internal.l.g(profileId, "profileId");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.contactActionErrorHandler), null, new b(profileId, null), 2);
    }

    public final void fetchUserProfile(boolean offline) {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.userProfileErrorHandler), null, new e(offline, null), 2);
    }

    public final void followContact(String profileId) {
        kotlin.jvm.internal.l.g(profileId, "profileId");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.contactActionErrorHandler), null, new f(profileId, null), 2);
    }

    public final H<T0<ContactsPageData>> getContactsListLiveData() {
        return this.contactsListLiveData;
    }

    public final ContactsPageData getContactsPageData() {
        return this.contactsPageData;
    }

    public final H<String> getProfileShareUrlLiveData() {
        return this.profileShareUrlLiveData;
    }

    public final MutableLiveData<Map<String, SocialProfileStatus>> getStatusOverrides() {
        return this.statusOverrides;
    }

    public final H<T0<UserProfile>> getUserProfileLiveData() {
        return this.userProfileLiveData;
    }

    public final void loadListOfContacts(boolean grantedContactsPermission) {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.contactsErrorHandler), null, new g(grantedContactsPermission, null), 2);
    }

    public final void loadProfileShareUrl() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.shareUrlErrorHandler), null, new h(null), 2);
    }

    public final void setContactsPageData(ContactsPageData contactsPageData) {
        this.contactsPageData = contactsPageData;
    }

    public final void unfollowContact(String profileId) {
        kotlin.jvm.internal.l.g(profileId, "profileId");
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.contactActionErrorHandler), null, new n(profileId, null), 2);
    }
}
