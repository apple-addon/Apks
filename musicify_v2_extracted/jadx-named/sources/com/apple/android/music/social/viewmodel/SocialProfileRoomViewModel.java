package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11170x;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.fragments.C12725N;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.SocialProfileModuleTypes;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p047C3.C0514b;
import p067D1.C0767v;
import p116F7.C1333p;
import p118F9.C1358d;
import p118F9.C1364j;
import p149Gj.C1708A;
import p196J4.C2802w1;
import p212K.C2983V0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.C4315j;
import p298O4.C4388u;
import p315P0.C4569o;
import p389Sb.C5892K;
import p487Xa.C7768q;
import p602db.C18081g;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\fJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006;"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Ldb/g;", "person", "", "revertFollowState", "(Ldb/g;)V", "publish", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newEntities", "", "addPeople", "(Ljava/util/List;)Z", "toRoomPerson", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;", "", "url", "", "nextPageQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "moduleType", "relationshipKeyFor", "(Ljava/lang/String;)Ljava/lang/String;", "profileId", "init", "(Ljava/lang/String;Ljava/lang/String;)V", "", "titleRes", "()I", "load", "loadMore", "toggleFollow", "Ljava/lang/String;", "relationshipKey", "isPeople", "Z", "nextPageUrl", "", "people", "Ljava/util/List;", "peopleEntities", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/c;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileRoomViewModel extends SocialPageViewModel {
    public static final int $stable = 8;

    @Deprecated
    public static final String ATTRIBUTE_FOLLOW_STATE = "followState";
    private static final C15272a Companion = new C15272a();

    @Deprecated
    public static final int MAX_PAGES_PER_LOAD_MORE = 5;

    @Deprecated
    public static final String QUERY_PARAM_EXTEND = "extend";
    private final MutableLiveData<AbstractC15304c> _uiState;
    private final List<MediaEntity> content;
    private boolean isPeople;
    private String moduleType;
    private String nextPageUrl;
    private final List<C18081g> people;
    private final List<MediaEntity> peopleEntities;
    private String profileId;
    private String relationshipKey;
    private final AbstractC9138H<AbstractC15304c> uiState;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15272a {
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$load$1", m24904f = "SocialProfileRoomViewModel.kt", m24905l = {113, 115}, m24906m = "invokeSuspend")
    public static final class C15273b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51802a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51803b;

        public C15273b(Continuation<? super C15273b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15273b c15273b = SocialProfileRoomViewModel.this.new C15273b(continuation);
            c15273b.f51803b = obj;
            return c15273b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15273b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$b, gi.c, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v13 */
        /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v22 */
        /* JADX WARN: Type inference failed for: r10v23 */
        /* JADX WARN: Type inference failed for: r10v7 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            InterfaceC4052G interfaceC4052G2;
            UserProfile userProfile;
            MediaEntity mediaEntity;
            MediaEntity[] entities;
            Map<String, Relationship> relationships;
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51802a;
            SocialProfileRoomViewModel socialProfileRoomViewModel = SocialProfileRoomViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f51803b;
                    try {
                        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        String socialProfileId = (!C0767v.m1394e().m26791a().isLoggedIn() || (userProfile = C0767v.m1394e().m26797i().userProfile(C0767v.m1394e().m26791a().dsid())) == null) ? null : userProfile.getSocialProfileId();
                        if (socialProfileRoomViewModel.profileId == null || (socialProfileId != null && C19981l.m26521c(socialProfileRoomViewModel.profileId, socialProfileId))) {
                            C7768q c7768q = C7768q.f26510a;
                            this.f51803b = interfaceC4052G3;
                            this.f51802a = 1;
                            Serializable serializableM10246b = c7768q.m10246b(true, this);
                            if (serializableM10246b != enumC18475a) {
                                obj = serializableM10246b;
                                interfaceC4052G = interfaceC4052G3;
                                mediaEntity = (MediaEntity) obj;
                                this = interfaceC4052G;
                            }
                        } else {
                            String str = socialProfileRoomViewModel.profileId;
                            C19981l.m26522d(str);
                            String languageTag = Locale.getDefault().toLanguageTag();
                            C19981l.m26524f(languageTag, "toLanguageTag(...)");
                            this.f51803b = interfaceC4052G3;
                            this.f51802a = 2;
                            Object objMo30637u = mediaApi.mo30637u(str, languageTag, this);
                            if (objMo30637u != enumC18475a) {
                                obj = objMo30637u;
                                interfaceC4052G2 = interfaceC4052G3;
                                mediaApiResponse = (MediaApiResponse) obj;
                                if (mediaApiResponse != null) {
                                    mediaEntity = null;
                                    this = interfaceC4052G2;
                                } else {
                                    mediaEntity = null;
                                    this = interfaceC4052G2;
                                }
                            }
                        }
                        return enumC18475a;
                    } catch (Exception e10) {
                        e = e10;
                        this = interfaceC4052G3;
                        C0514b.m950i(this, new C11170x(3));
                        socialProfileRoomViewModel._uiState.postValue(new AbstractC15304c.c(e));
                        socialProfileRoomViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, e));
                    }
                } else if (i10 == 1) {
                    InterfaceC4052G interfaceC4052G4 = (InterfaceC4052G) this.f51803b;
                    C8541r.m11034b(obj);
                    interfaceC4052G = interfaceC4052G4;
                    mediaEntity = (MediaEntity) obj;
                    this = interfaceC4052G;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC4052G interfaceC4052G5 = (InterfaceC4052G) this.f51803b;
                    C8541r.m11034b(obj);
                    interfaceC4052G2 = interfaceC4052G5;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity = null;
                        this = interfaceC4052G2;
                    } else {
                        mediaEntity = (MediaEntity) C10075n.m14359S(data);
                        this = interfaceC4052G2;
                    }
                }
                Relationship relationship = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null) ? null : relationships.get(socialProfileRoomViewModel.relationshipKey);
                socialProfileRoomViewModel.nextPageUrl = relationship != null ? relationship.getNext() : null;
                List listM14379m0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
                if (listM14379m0 == null) {
                    listM14379m0 = C10085x.f36819a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    socialProfileRoomViewModel.people.clear();
                    socialProfileRoomViewModel.peopleEntities.clear();
                    socialProfileRoomViewModel.addPeople(listM14379m0);
                } else {
                    socialProfileRoomViewModel.content.clear();
                    socialProfileRoomViewModel.content.addAll(listM14379m0);
                }
                socialProfileRoomViewModel.publish();
                socialProfileRoomViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
            } catch (Exception e11) {
                e = e11;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$loadMore$1", m24904f = "SocialProfileRoomViewModel.kt", m24905l = {C13449BR.hasArtistLink}, m24906m = "invokeSuspend")
    public static final class C15274c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51805a;

        /* JADX INFO: renamed from: b */
        public int f51806b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51807c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f51808d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SocialProfileRoomViewModel f51809e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15274c(String str, SocialProfileRoomViewModel socialProfileRoomViewModel, Continuation<? super C15274c> continuation) {
            super(2, continuation);
            this.f51808d = str;
            this.f51809e = socialProfileRoomViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15274c c15274c = new C15274c(this.f51808d, this.f51809e, continuation);
            c15274c.f51807c = obj;
            return c15274c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15274c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002d  */
        /* JADX WARN: Code duplicated, block: B:21:0x0050 A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:6:0x0012, B:19:0x004a, B:21:0x0050, B:24:0x0058, B:26:0x005e, B:28:0x0064, B:29:0x0066, B:31:0x006c, B:16:0x0033, B:37:0x0089, B:32:0x0072), top: B:42:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0055  */
        /* JADX WARN: Code duplicated, block: B:28:0x0064 A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:6:0x0012, B:19:0x004a, B:21:0x0050, B:24:0x0058, B:26:0x005e, B:28:0x0064, B:29:0x0066, B:31:0x006c, B:16:0x0033, B:37:0x0089, B:32:0x0072), top: B:42:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x006c A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:6:0x0012, B:19:0x004a, B:21:0x0050, B:24:0x0058, B:26:0x005e, B:28:0x0064, B:29:0x0066, B:31:0x006c, B:16:0x0033, B:37:0x0089, B:32:0x0072), top: B:42:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: Exception -> 0x0090, TryCatch #0 {Exception -> 0x0090, blocks: (B:6:0x0012, B:19:0x004a, B:21:0x0050, B:24:0x0058, B:26:0x005e, B:28:0x0064, B:29:0x0066, B:31:0x006c, B:16:0x0033, B:37:0x0089, B:32:0x0072), top: B:42:0x0012 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x0084  */
        /* JADX WARN: Code duplicated, block: B:35:0x0086  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0047 -> B:19:0x004a). Please report as a decompilation issue!!! */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            String str;
            int i10;
            boolean zAddPeople;
            String next;
            MediaEntity[] data;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = this.f51806b;
            SocialProfileRoomViewModel socialProfileRoomViewModel = this.f51809e;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f51807c;
                str = this.f51808d;
                i10 = 0;
                zAddPeople = false;
                if (zAddPeople) {
                }
                socialProfileRoomViewModel.nextPageUrl = str;
                socialProfileRoomViewModel.publish();
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f51805a;
            interfaceC4052G = (InterfaceC4052G) this.f51807c;
            try {
                C8541r.m11034b(obj);
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                i10++;
                List listM14379m0 = null;
                if (mediaApiResponse != null) {
                    next = mediaApiResponse.getNext();
                } else {
                    next = null;
                }
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    listM14379m0 = C10075n.m14379m0(data);
                }
                if (listM14379m0 == null) {
                    listM14379m0 = C10085x.f36819a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    zAddPeople = socialProfileRoomViewModel.addPeople(listM14379m0);
                } else {
                    socialProfileRoomViewModel.content.addAll(listM14379m0);
                    if (listM14379m0.isEmpty()) {
                        zAddPeople = false;
                    } else {
                        zAddPeople = true;
                    }
                }
                str = next;
                if (!zAddPeople || i10 >= 5 || str == null) {
                    socialProfileRoomViewModel.nextPageUrl = str;
                    socialProfileRoomViewModel.publish();
                    return Unit.f64582a;
                }
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Map mapNextPageQueryParams = socialProfileRoomViewModel.nextPageQueryParams(str);
                this.f51807c = interfaceC4052G;
                this.f51805a = i10;
                this.f51806b = 1;
                obj = mediaApi.mo30591T(this, str, mapNextPageQueryParams);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
                i10++;
                List listM14379m1 = null;
                if (mediaApiResponse2 != null) {
                    next = mediaApiResponse2.getNext();
                } else {
                    next = null;
                }
                if (mediaApiResponse2 != null) {
                    listM14379m1 = C10075n.m14379m0(data);
                }
                if (listM14379m1 == null) {
                    listM14379m1 = C10085x.f36819a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    zAddPeople = socialProfileRoomViewModel.addPeople(listM14379m1);
                } else {
                    socialProfileRoomViewModel.content.addAll(listM14379m1);
                    if (listM14379m1.isEmpty()) {
                        zAddPeople = true;
                    } else {
                        zAddPeople = false;
                    }
                }
                str = next;
                if (zAddPeople) {
                }
                socialProfileRoomViewModel.nextPageUrl = str;
                socialProfileRoomViewModel.publish();
                return Unit.f64582a;
            } catch (Exception unused) {
                C0514b.m950i(interfaceC4052G, new C2983V0(6));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$toggleFollow$1", m24904f = "SocialProfileRoomViewModel.kt", m24905l = {C13449BR.imageUrls, 192, C13449BR.imageWidth}, m24906m = "invokeSuspend")
    public static final class C15275d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51810a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51811b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f51812c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C18081g f51813d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f51814e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ SocialProfileRoomViewModel f51815f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15275d(boolean z10, C18081g c18081g, boolean z11, SocialProfileRoomViewModel socialProfileRoomViewModel, Continuation<? super C15275d> continuation) {
            super(2, continuation);
            this.f51812c = z10;
            this.f51813d = c18081g;
            this.f51814e = z11;
            this.f51815f = socialProfileRoomViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15275d c15275d = new C15275d(this.f51812c, this.f51813d, this.f51814e, this.f51815f, continuation);
            c15275d.f51811b = obj;
            return c15275d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15275d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            MediaApiResponse mediaApiResponse;
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51810a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51811b;
                    try {
                        InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        if (this.f51812c) {
                            List listM568l = C0354c.m568l(this.f51813d.f58221a);
                            this.f51811b = interfaceC4052G2;
                            this.f51810a = 1;
                            Object objMo30599a0 = mediaApi.mo30599a0(listM568l, this);
                            if (objMo30599a0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30599a0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else if (this.f51814e) {
                            String str = this.f51813d.f58221a;
                            this.f51811b = interfaceC4052G2;
                            this.f51810a = 2;
                            Object objMo30629p0 = mediaApi.mo30629p0(str, this);
                            if (objMo30629p0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30629p0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else {
                            List listM568l2 = C0354c.m568l(this.f51813d.f58221a);
                            this.f51811b = interfaceC4052G2;
                            this.f51810a = 3;
                            Object objMo30603c0 = mediaApi.mo30603c0(listM568l2, this);
                            if (objMo30603c0 != obj2) {
                                interfaceC4052G = interfaceC4052G2;
                                obj = objMo30603c0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        }
                        return obj2;
                    } catch (Exception unused) {
                        obj2 = interfaceC4052G2;
                        C0514b.m950i(obj2, new C1333p(this.f51813d, 4));
                        this.f51815f.revertFollowState(this.f51813d);
                    }
                } else if (i10 == 1) {
                    interfaceC4052G = (InterfaceC4052G) this.f51811b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else if (i10 == 2) {
                    interfaceC4052G = (InterfaceC4052G) this.f51811b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC4052G = (InterfaceC4052G) this.f51811b;
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                }
                if (!C4315j.m6554i(mediaApiResponse)) {
                    C0514b.m950i(interfaceC4052G, new C5892K(this.f51813d, 4, mediaApiResponse));
                    this.f51815f.revertFollowState(this.f51813d);
                    return Unit.f64582a;
                }
                C19403T0.m25726n(true);
                C7768q.f26510a.getClass();
                C7768q.f26516g = true;
                return Unit.f64582a;
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileRoomViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        C19981l.m26525g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.people = new ArrayList();
        this.peopleEntities = new ArrayList();
        this.content = new ArrayList();
        MutableLiveData<AbstractC15304c> mutableLiveData = new MutableLiveData<>(AbstractC15304c.d.f51888a);
        this._uiState = mutableLiveData;
        this.uiState = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addPeople(List<? extends MediaEntity> newEntities) {
        List<C18081g> list = this.people;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((C18081g) it.next()).f58221a);
        }
        boolean z10 = false;
        for (MediaEntity mediaEntity : newEntities) {
            C18081g roomPerson = toRoomPerson(mediaEntity);
            if (roomPerson != null && linkedHashSet.add(roomPerson.f58221a)) {
                this.people.add(roomPerson);
                this.peopleEntities.add(mediaEntity);
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> nextPageQueryParams(String url) {
        return (this.isPeople && !C1708A.m2849F(url, "extend=", false)) ? C1358d.m2285a(QUERY_PARAM_EXTEND, ATTRIBUTE_FOLLOW_STATE) : C10086y.f36820a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish() {
        AbstractC15304c aVar;
        AbstractC15304c abstractC15304c;
        MutableLiveData<AbstractC15304c> mutableLiveData = this._uiState;
        if (this.isPeople && this.people.isEmpty()) {
            abstractC15304c = AbstractC15304c.b.f51886a;
        } else {
            if (this.isPeople) {
                aVar = new AbstractC15304c.e(C10083v.m14426M0(this.people), C10083v.m14426M0(this.peopleEntities));
            } else if (this.content.isEmpty()) {
                abstractC15304c = AbstractC15304c.b.f51886a;
            } else {
                aVar = new AbstractC15304c.a(C10083v.m14426M0(this.content));
            }
            abstractC15304c = aVar;
        }
        mutableLiveData.postValue(abstractC15304c);
    }

    private final String relationshipKeyFor(String moduleType) {
        if (moduleType == null) {
            return null;
        }
        switch (moduleType) {
            case "USER_FOLLOWEES":
                return "followees";
            case "USER_FOLLOWERS":
                return "followers";
            case "USER_ENGAGEMENT":
                return "listening-to";
            case "USER_PLAYLISTS":
                return "shared-playlists";
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void revertFollowState(C18081g person) {
        Iterator<C18081g> it = this.people.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next().f58221a.equals(person.f58221a)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            List<C18081g> list = this.people;
            list.set(i10, C18081g.m24074a(list.get(i10), person.f58226f));
            publish();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r0.getFollowState();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C18081g toRoomPerson(MediaEntity mediaEntity) {
        SocialProfileStatus socialProfileStatus;
        String followState;
        SocialProfileStatus socialProfileStatusFromString;
        String id2 = mediaEntity.getId();
        if (id2 == null) {
            return null;
        }
        if (!C4569o.m6871l(mediaEntity)) {
            C0514b.m950i(mediaEntity, new C4388u(id2, 6));
            return null;
        }
        Attributes attributes = mediaEntity.getAttributes();
        if (attributes == null || followState == null) {
            socialProfileStatus = null;
        } else {
            try {
                socialProfileStatusFromString = SocialProfileStatus.fromString(followState);
            } catch (Exception unused) {
                C0514b.m950i(mediaEntity, new C12725N(followState, 1, id2));
                socialProfileStatusFromString = null;
            }
            socialProfileStatus = socialProfileStatusFromString;
        }
        String title = mediaEntity.getTitle();
        if (title == null) {
            title = "";
        }
        return new C18081g(id2, title, attributes != null ? attributes.getHandle() : null, mediaEntity.getImageUrl(), attributes != null ? C19981l.m26521c(attributes.getIsPrivate(), Boolean.TRUE) : false, socialProfileStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRoomPerson$lambda$4(String str) {
        return C1364j.m2297c("Skipping social profile ", str, " with no name or handle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRoomPerson$lambda$6$lambda$5(String str, String str2) {
        return C2802w1.m4655d("Unrecognized followState '", str, "' for profile ", str2);
    }

    public final AbstractC9138H<AbstractC15304c> getUiState() {
        return this.uiState;
    }

    public final void init(String moduleType, String profileId) {
        this.moduleType = moduleType;
        this.profileId = profileId;
        this.relationshipKey = relationshipKeyFor(moduleType);
        this.isPeople = C19981l.m26521c(moduleType, SocialProfileModuleTypes.USER_FOLLOWERS) || C19981l.m26521c(moduleType, SocialProfileModuleTypes.USER_FOLLOWEES);
    }

    public final void load() {
        this._uiState.postValue(AbstractC15304c.d.f51888a);
        getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15273b(null), 3);
    }

    public final void loadMore() {
        String str = this.nextPageUrl;
        if (str == null) {
            return;
        }
        this.nextPageUrl = null;
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15274c(str, this, null), 3);
    }

    public final int titleRes() {
        String str = this.moduleType;
        if (str == null) {
            return R.string.social_profile_followers_heading;
        }
        switch (str.hashCode()) {
            case -1841180946:
                return !str.equals(SocialProfileModuleTypes.USER_FOLLOWEES) ? R.string.social_profile_followers_heading : R.string.social_profile_following_heading;
            case -1841180543:
                str.equals(SocialProfileModuleTypes.USER_FOLLOWERS);
                return R.string.social_profile_followers_heading;
            case -780207821:
                return !str.equals(SocialProfileModuleTypes.USER_ENGAGEMENT) ? R.string.social_profile_followers_heading : R.string.social_profile_listening_to;
            case -177953459:
                return !str.equals(SocialProfileModuleTypes.USER_PLAYLISTS) ? R.string.social_profile_followers_heading : R.string.social_profile_shared_playlists;
            default:
                return R.string.social_profile_followers_heading;
        }
    }

    public final void toggleFollow(C18081g person) {
        C19981l.m26525g(person, "person");
        Iterator<C18081g> it = this.people.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next().f58221a.equals(person.f58221a)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_FOLLOW_REQUESTED;
        SocialProfileStatus socialProfileStatus2 = person.f58226f;
        boolean z10 = socialProfileStatus2 == socialProfileStatus;
        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_FOLLOWING;
        boolean z11 = socialProfileStatus2 == socialProfileStatus3 || z10;
        if (z11) {
            socialProfileStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
        } else if (!person.f58225e) {
            socialProfileStatus = socialProfileStatus3;
        }
        this.people.set(i10, C18081g.m24074a(person, socialProfileStatus));
        publish();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15275d(z10, person, z11, this, null), 3);
    }
}
