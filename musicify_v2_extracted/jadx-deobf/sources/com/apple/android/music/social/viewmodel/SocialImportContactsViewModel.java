package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.app.Application;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.C10055G;
import bi.C10056H;
import bi.C10077p;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.SocialRecommendedFriendsApiResponse;
import com.apple.android.music.model.ContactHash;
import com.apple.android.music.model.ContactRequestBodyModel;
import com.apple.android.music.model.SocialContactsResponse;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.model.social.ContactsPageData;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15483B0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0002c;
import p035Bd.C0354c;
import p047C3.C0514b;
import p067D1.C0767v;
import p087E.C0911a;
import p149Gj.C1711b;
import p150H.C1787a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p487Xa.C7754c;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18823r;
import p660gk.C18831z;
import p734kb.C19881E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR)\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020!0 0\u001f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R$\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010#R'\u0010*\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010'\u0018\u00010&0)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010#R%\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180&0)8\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0&0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010#R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010#R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0)8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010:R\u0014\u0010<\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010=\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "loadProfileShareUrl", "()V", "", "profileId", "followContact", "(Ljava/lang/String;)V", "unfollowContact", "cancelContactFollowRequest", "", "offline", "fetchUserProfile", "(Z)V", "grantedContactsPermission", "loadListOfContacts", "Landroidx/lifecycle/SavedStateHandle;", "Lcom/apple/android/music/model/social/ContactsPageData;", "contactsPageData", "Lcom/apple/android/music/model/social/ContactsPageData;", "getContactsPageData", "()Lcom/apple/android/music/model/social/ContactsPageData;", "setContactsPageData", "(Lcom/apple/android/music/model/social/ContactsPageData;)V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/apple/android/music/model/SocialProfileStatus;", "statusOverrides", "Landroidx/lifecycle/MutableLiveData;", "getStatusOverrides", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "_userProfile", "Landroidx/lifecycle/H;", "userProfileLiveData", "Landroidx/lifecycle/H;", "getUserProfileLiveData", "()Landroidx/lifecycle/H;", "_contactsList", "contactsListLiveData", "getContactsListLiveData", "_contactAction", "_profileShareUrl", "profileShareUrlLiveData", "getProfileShareUrlLiveData", "LXa/c;", "socialHelper", "LXa/c;", "LNj/D;", "contactsErrorHandler", "LNj/D;", "userProfileErrorHandler", "contactActionErrorHandler", "shareUrlErrorHandler", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialImportContactsViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private static final int DEFAULT_HASH_MATCH_LENGTH = 29;
    private static final String KEY_STATUS_OVERRIDES = "importContacts.statusOverrides";
    private final MutableLiveData<C11590T0<String>> _contactAction;
    private final MutableLiveData<C11590T0<ContactsPageData>> _contactsList;
    private final MutableLiveData<String> _profileShareUrl;
    private final MutableLiveData<C11590T0<UserProfile>> _userProfile;
    private final InterfaceC4046D contactActionErrorHandler;
    private final InterfaceC4046D contactsErrorHandler;
    private final AbstractC9138H<C11590T0<ContactsPageData>> contactsListLiveData;
    private ContactsPageData contactsPageData;
    private final AbstractC9138H<String> profileShareUrlLiveData;
    private final SavedStateHandle savedStateHandle;
    private final InterfaceC4046D shareUrlErrorHandler;
    private final C7754c socialHelper;
    private final MutableLiveData<Map<String, SocialProfileStatus>> statusOverrides;
    private final InterfaceC4046D userProfileErrorHandler;
    private final AbstractC9138H<C11590T0<UserProfile>> userProfileLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$cancelContactFollowRequest$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {106}, m24906m = "invokeSuspend")
    public static final class C15234b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51713a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f51714b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15234b(String str, Continuation<? super C15234b> continuation) {
            super(2, continuation);
            this.f51714b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15234b(this.f51714b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15234b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51713a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                List listM568l = C0354c.m568l(this.f51714b);
                this.f51713a = 1;
                if (mediaApi.mo30599a0(listM568l, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15235c implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15235c f51715a = new C15235c();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error on follow/unfollow action";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15236d implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15236d f51716a = new C15236d();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading contacts list";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$fetchUserProfile$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {125, 127}, m24906m = "invokeSuspend")
    public static final class C15237e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51717a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f51719c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15237e(boolean z10, Continuation<? super C15237e> continuation) {
            super(2, continuation);
            this.f51719c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialImportContactsViewModel.this.new C15237e(this.f51719c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15237e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r11 == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
        
            if (r11 == r0) goto L28;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            UserProfile userProfile;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51717a;
            SocialImportContactsViewModel socialImportContactsViewModel = SocialImportContactsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                socialImportContactsViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                AccountStoreInterface accountStoreInterfaceM26791a = C0767v.m1394e().m26791a();
                if (accountStoreInterfaceM26791a == null) {
                    socialImportContactsViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("AccountStore is null")));
                    return Unit.f64582a;
                }
                long jDsid = accountStoreInterfaceM26791a.dsid();
                if (jDsid == 0) {
                    socialImportContactsViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.FAIL, null, new IllegalStateException("Invalid DSID")));
                    return Unit.f64582a;
                }
                if (this.f51719c) {
                    userProfile = C0767v.m1394e().m26797i().userProfile(jDsid);
                    if (userProfile == null) {
                        C0767v.m1394e();
                        this.f51717a = 1;
                        obj = C25789q.m32202a(jDsid, this);
                    }
                } else {
                    C0767v.m1394e();
                    this.f51717a = 2;
                    obj = C25789q.m32202a(jDsid, this);
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                userProfile = (UserProfile) obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                userProfile = (UserProfile) obj;
            }
            socialImportContactsViewModel._userProfile.postValue(new C11590T0(EnumC11592U0.SUCCESS, userProfile, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$followContact$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {87}, m24906m = "invokeSuspend")
    public static final class C15238f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51720a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f51721b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15238f(String str, Continuation<? super C15238f> continuation) {
            super(2, continuation);
            this.f51721b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15238f(this.f51721b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15238f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51720a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                List listM568l = C0354c.m568l(this.f51721b);
                this.f51720a = 1;
                if (mediaApi.mo30603c0(listM568l, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadListOfContacts$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {C13449BR.footnote}, m24906m = "invokeSuspend")
    public static final class C15239g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public HashMap f51722a;

        /* JADX INFO: renamed from: b */
        public HashMap f51723b;

        /* JADX INFO: renamed from: c */
        public C19881E f51724c;

        /* JADX INFO: renamed from: d */
        public int f51725d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f51726e;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f51728g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15239g(boolean z10, Continuation<? super C15239g> continuation) {
            super(2, continuation);
            this.f51728g = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15239g c15239g = SocialImportContactsViewModel.this.new C15239g(this.f51728g, continuation);
            c15239g.f51726e = obj;
            return c15239g;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15239g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v17, types: [bi.x] */
        /* JADX WARN: Type inference failed for: r3v21, types: [java.util.ArrayList] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            ContactsPageData contactsPageData;
            Throwable th2;
            SocialImportContactsViewModel socialImportContactsViewModel;
            int i10;
            int i11;
            SocialImportContactsViewModel socialImportContactsViewModel2;
            int i12;
            String strSubstring;
            Object objMo30631r;
            HashMap map;
            C19881E c19881e;
            HashMap map2;
            ContactRequestBodyModel contactRequestBodyModel;
            ArrayList arrayList;
            SocialContactsResponse socialContactsResponse;
            SocialRecommendedFriendsApiResponse.ContactGroup contactsToInvite;
            List<SocialRecommendedFriendsApiResponse.ContactEntry> contacts;
            SocialRecommendedFriendsApiResponse.ContactGroup friendsToFollow;
            List<SocialRecommendedFriendsApiResponse.ContactEntry> friends;
            ArrayList arrayListM10236d;
            ArrayList arrayListM10236d2;
            int i13 = 1;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i14 = this.f51725d;
            SocialImportContactsViewModel socialImportContactsViewModel3 = SocialImportContactsViewModel.this;
            if (i14 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f51726e;
                socialImportContactsViewModel3._contactsList.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                if (this.f51728g) {
                    socialImportContactsViewModel3.socialHelper.getClass();
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    Cursor cursorQuery = AppleMusicApplication.C10541a.m15193a().getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"contact_id", "display_name", "photo_uri", "mimetype", "data1", "data1", "is_primary"}, "mimetype=? OR mimetype=?", new String[]{"vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/phone_v2"}, null);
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
                                map4.put(UUID.randomUUID().toString(), new ContactHash(contactRequestBodyModel3.getId(), C0911a.m1578k(it.next().replaceAll("\\D+", ""))));
                            }
                            Iterator<String> it2 = contactRequestBodyModel3.getEmails().iterator();
                            while (it2.hasNext()) {
                                map4.put(UUID.randomUUID().toString(), new ContactHash(contactRequestBodyModel3.getId(), C0911a.m1578k(it2.next().toLowerCase())));
                            }
                        }
                    }
                    if (map4.isEmpty()) {
                        th2 = null;
                        contactsPageData = new ContactsPageData(null, null);
                        socialImportContactsViewModel = socialImportContactsViewModel3;
                    } else {
                        BagConfig bagConfigM3016b = C1787a.m3016b();
                        int partialHashMatchLength = bagConfigM3016b != null ? bagConfigM3016b.getPartialHashMatchLength() : 29;
                        C18823r c18823r = C15483B0.f52437a;
                        C18831z c18831z = new C18831z();
                        if (map4.isEmpty()) {
                            socialImportContactsViewModel2 = socialImportContactsViewModel3;
                        } else {
                            C18810e c18810e = new C18810e();
                            Iterator it3 = map4.entrySet().iterator();
                            while (it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                String str = (String) entry.getKey();
                                ContactHash contactHash = (ContactHash) entry.getValue();
                                C18831z c18831z2 = new C18831z();
                                c18831z2.m25080b(C18818m.m25061c(str), "id");
                                String string5 = new BigInteger(contactHash.fullHash, 16).toString(2);
                                int length = string5.length();
                                if (length < 256) {
                                    for (int i15 = 0; i15 < 256 - length; i15++) {
                                        string5 = C0001b.m5e("0", string5);
                                    }
                                }
                                if (string5.length() > partialHashMatchLength) {
                                    strSubstring = string5.substring(0, partialHashMatchLength);
                                    int i16 = 4 - (partialHashMatchLength % 4);
                                    i12 = i11;
                                    if (i16 != i12) {
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            strSubstring = C0002c.m10d(strSubstring, "0");
                                        }
                                    }
                                } else {
                                    i12 = i11;
                                    strSubstring = null;
                                }
                                c18831z2.m25080b(C18818m.m25061c(new BigInteger(strSubstring, 2).toString(16)), "tag");
                                c18810e.m25055a(c18831z2.m25079a());
                                i11 = i12;
                                it3 = it3;
                                socialImportContactsViewModel3 = socialImportContactsViewModel3;
                            }
                            socialImportContactsViewModel2 = socialImportContactsViewModel3;
                            Unit unit = Unit.f64582a;
                            c18831z.m25080b(c18810e.m25056b(), "contacts");
                        }
                        String string6 = c18831z.m25079a().toString();
                        C19881E c19881e2 = C19881E.f64292a;
                        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        byte[] bytes = string6.getBytes(C1711b.f5563b);
                        C19981l.m26524f(bytes, "getBytes(...)");
                        this.f51726e = interfaceC4052G;
                        this.f51722a = map3;
                        this.f51723b = map4;
                        this.f51724c = c19881e2;
                        this.f51725d = i10;
                        objMo30631r = mediaApi.mo30631r(bytes, this);
                        if (objMo30631r == enumC18475a) {
                            return enumC18475a;
                        }
                        map = map4;
                        c19881e = c19881e2;
                        map2 = map3;
                    }
                } else {
                    th2 = null;
                    contactsPageData = new ContactsPageData(null, null);
                    socialImportContactsViewModel = socialImportContactsViewModel3;
                }
                socialImportContactsViewModel.setContactsPageData(contactsPageData);
                C19981l.m26525g(interfaceC4052G, "<this>");
                socialImportContactsViewModel._contactsList.postValue(new C11590T0(EnumC11592U0.SUCCESS, contactsPageData, th2));
                return Unit.f64582a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19881e = this.f51724c;
            map = this.f51723b;
            map2 = this.f51722a;
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51726e;
            C8541r.m11034b(obj);
            interfaceC4052G = interfaceC4052G2;
            socialImportContactsViewModel2 = socialImportContactsViewModel3;
            objMo30631r = obj;
            SocialRecommendedFriendsApiResponse socialRecommendedFriendsApiResponse = (SocialRecommendedFriendsApiResponse) objMo30631r;
            c19881e.getClass();
            if (socialRecommendedFriendsApiResponse == null) {
                socialContactsResponse = new SocialContactsResponse();
            } else {
                SocialRecommendedFriendsApiResponse.Results results = socialRecommendedFriendsApiResponse.getResults();
                Object arrayList2 = C10085x.f36819a;
                if (results == null || (friendsToFollow = results.getFriendsToFollow()) == null || (friends = friendsToFollow.getFriends()) == null) {
                    arrayList = arrayList2;
                } else {
                    List<SocialRecommendedFriendsApiResponse.ContactEntry> list = friends;
                    arrayList = new ArrayList(C10077p.m14397A(list, 10));
                    for (SocialRecommendedFriendsApiResponse.ContactEntry contactEntry : list) {
                        arrayList.add(C19881E.m26349f(contactEntry.getContactId(), contactEntry.getPayload()));
                    }
                }
                SocialRecommendedFriendsApiResponse.Results results2 = socialRecommendedFriendsApiResponse.getResults();
                if (results2 != null && (contactsToInvite = results2.getContactsToInvite()) != null && (contacts = contactsToInvite.getContacts()) != null) {
                    List<SocialRecommendedFriendsApiResponse.ContactEntry> list2 = contacts;
                    arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
                    for (SocialRecommendedFriendsApiResponse.ContactEntry contactEntry2 : list2) {
                        arrayList2.add(C19881E.m26349f(contactEntry2.getContactId(), contactEntry2.getPayload()));
                    }
                }
                Map mapM14324s = C10056H.m14324s(new Pair("friendsToFollow", C10055G.m14318o(new Pair("friends", arrayList))), new Pair("contactsToInvite", C10055G.m14318o(new Pair("contacts", arrayList2))));
                Gson gson = C19881E.f64293b;
                Object objFromJson = gson.fromJson(gson.toJson(mapM14324s), (Class<Object>) SocialContactsResponse.class);
                C19981l.m26524f(objFromJson, "fromJson(...)");
                socialContactsResponse = (SocialContactsResponse) objFromJson;
            }
            socialImportContactsViewModel2.socialHelper.getClass();
            if (map != null) {
                arrayListM10236d2 = C7754c.m10236d(map2, map, socialContactsResponse.getContactsToFollow(), false);
                arrayListM10236d = C7754c.m10236d(map2, map, socialContactsResponse.getContactsToInvite(), true);
            } else {
                arrayListM10236d = null;
                arrayListM10236d2 = null;
            }
            contactsPageData = new ContactsPageData(arrayListM10236d2, arrayListM10236d);
            socialImportContactsViewModel = socialImportContactsViewModel2;
            th2 = null;
            socialImportContactsViewModel.setContactsPageData(contactsPageData);
            C19981l.m26525g(interfaceC4052G, "<this>");
            socialImportContactsViewModel._contactsList.postValue(new C11590T0(EnumC11592U0.SUCCESS, contactsPageData, th2));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$loadProfileShareUrl$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {80}, m24906m = "invokeSuspend")
    public static final class C15240h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51729a;

        public C15240h(Continuation<? super C15240h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SocialImportContactsViewModel.this.new C15240h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15240h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Attributes attributes;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51729a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7768q c7768q = C7768q.f26510a;
                this.f51729a = 1;
                obj = c7768q.m10246b(false, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
            SocialImportContactsViewModel.this._profileShareUrl.postValue((personalSocialProfile == null || (attributes = personalSocialProfile.getAttributes()) == null) ? null : attributes.getUrl());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15241i implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15241i f51731a = new C15241i();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading profile share url";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15242j extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialImportContactsViewModel f51732a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15242j(SocialImportContactsViewModel socialImportContactsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51732a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15236d c15236d = C15236d.f51716a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f51732a;
            C0514b.m950i(socialImportContactsViewModel, c15236d);
            socialImportContactsViewModel._contactsList.postValue(new C11590T0(socialImportContactsViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15243k extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialImportContactsViewModel f51733a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15243k(SocialImportContactsViewModel socialImportContactsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51733a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15247o c15247o = C15247o.f51738a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f51733a;
            C0514b.m950i(socialImportContactsViewModel, c15247o);
            socialImportContactsViewModel._userProfile.postValue(new C11590T0(socialImportContactsViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15244l extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialImportContactsViewModel f51734a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15244l(SocialImportContactsViewModel socialImportContactsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51734a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15235c c15235c = C15235c.f51715a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f51734a;
            C0514b.m950i(socialImportContactsViewModel, c15235c);
            socialImportContactsViewModel._contactAction.postValue(new C11590T0(socialImportContactsViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15245m extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SocialImportContactsViewModel f51735a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15245m(SocialImportContactsViewModel socialImportContactsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51735a = socialImportContactsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15241i c15241i = C15241i.f51731a;
            SocialImportContactsViewModel socialImportContactsViewModel = this.f51735a;
            C0514b.m950i(socialImportContactsViewModel, c15241i);
            socialImportContactsViewModel._profileShareUrl.postValue(null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$unfollowContact$1", m24904f = "SocialImportContactsViewModel.kt", m24905l = {95}, m24906m = "invokeSuspend")
    public static final class C15246n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51736a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f51737b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15246n(String str, Continuation<? super C15246n> continuation) {
            super(2, continuation);
            this.f51737b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15246n(this.f51737b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15246n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51736a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                String str = this.f51737b;
                this.f51736a = 1;
                if (mediaApi.mo30629p0(str, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C7768q.f26510a.getClass();
            C7768q.f26516g = true;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialImportContactsViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15247o implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15247o f51738a = new C15247o();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error fetching user profile";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialImportContactsViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.statusOverrides = savedStateHandle.m12791b(KEY_STATUS_OVERRIDES, true, C10086y.f36820a);
        MutableLiveData<C11590T0<UserProfile>> mutableLiveData = new MutableLiveData<>();
        this._userProfile = mutableLiveData;
        this.userProfileLiveData = mutableLiveData;
        MutableLiveData<C11590T0<ContactsPageData>> mutableLiveData2 = new MutableLiveData<>();
        this._contactsList = mutableLiveData2;
        this.contactsListLiveData = mutableLiveData2;
        this._contactAction = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._profileShareUrl = mutableLiveData3;
        this.profileShareUrlLiveData = mutableLiveData3;
        this.socialHelper = new C7754c();
        this.contactsErrorHandler = new C15242j(this);
        this.userProfileErrorHandler = new C15243k(this);
        this.contactActionErrorHandler = new C15244l(this);
        this.shareUrlErrorHandler = new C15245m(this);
    }

    public static /* synthetic */ void fetchUserProfile$default(SocialImportContactsViewModel socialImportContactsViewModel, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        socialImportContactsViewModel.fetchUserProfile(z10);
    }

    public final void cancelContactFollowRequest(String profileId) {
        C19981l.m26525g(profileId, "profileId");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.contactActionErrorHandler), null, new C15234b(profileId, null), 2);
    }

    public final void fetchUserProfile(boolean offline) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.userProfileErrorHandler), null, new C15237e(offline, null), 2);
    }

    public final void followContact(String profileId) {
        C19981l.m26525g(profileId, "profileId");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.contactActionErrorHandler), null, new C15238f(profileId, null), 2);
    }

    public final AbstractC9138H<C11590T0<ContactsPageData>> getContactsListLiveData() {
        return this.contactsListLiveData;
    }

    public final ContactsPageData getContactsPageData() {
        return this.contactsPageData;
    }

    public final AbstractC9138H<String> getProfileShareUrlLiveData() {
        return this.profileShareUrlLiveData;
    }

    public final MutableLiveData<Map<String, SocialProfileStatus>> getStatusOverrides() {
        return this.statusOverrides;
    }

    public final AbstractC9138H<C11590T0<UserProfile>> getUserProfileLiveData() {
        return this.userProfileLiveData;
    }

    public final void loadListOfContacts(boolean grantedContactsPermission) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.contactsErrorHandler), null, new C15239g(grantedContactsPermission, null), 2);
    }

    public final void loadProfileShareUrl() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.shareUrlErrorHandler), null, new C15240h(null), 2);
    }

    public final void setContactsPageData(ContactsPageData contactsPageData) {
        this.contactsPageData = contactsPageData;
    }

    public final void unfollowContact(String profileId) {
        C19981l.m26525g(profileId, "profileId");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.contactActionErrorHandler), null, new C15246n(profileId, null), 2);
    }
}
