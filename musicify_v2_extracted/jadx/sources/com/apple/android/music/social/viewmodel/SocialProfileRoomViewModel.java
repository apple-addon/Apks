package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import D1.v;
import Gj.A;
import J4.C1480w1;
import K.V0;
import Nj.C1699g;
import Nj.G;
import O2.j;
import Sb.K;
import Xa.q;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.x;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.SocialProfileModuleTypes;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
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
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.y;
import p079db.g;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\fJ\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\fJ\u0015\u0010%\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "Ldb/g;", "person", "", "revertFollowState", "(Ldb/g;)V", "publish", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "newEntities", "", "addPeople", "(Ljava/util/List;)Z", "toRoomPerson", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ldb/g;", "", "url", "", "nextPageQueryParams", "(Ljava/lang/String;)Ljava/util/Map;", "moduleType", "relationshipKeyFor", "(Ljava/lang/String;)Ljava/lang/String;", "profileId", "init", "(Ljava/lang/String;Ljava/lang/String;)V", "", "titleRes", "()I", "load", "loadMore", "toggleFollow", "Ljava/lang/String;", "relationshipKey", "isPeople", "Z", "nextPageUrl", "", "people", "Ljava/util/List;", "peopleEntities", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/c;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileRoomViewModel extends SocialPageViewModel {
    public static final int $stable = 8;

    @Deprecated
    public static final String ATTRIBUTE_FOLLOW_STATE = "followState";
    private static final a Companion = new a();

    @Deprecated
    public static final int MAX_PAGES_PER_LOAD_MORE = 5;

    @Deprecated
    public static final String QUERY_PARAM_EXTEND = "extend";
    private final MutableLiveData<com.apple.android.music.social.viewmodel.c> _uiState;
    private final List<MediaEntity> content;
    private boolean isPeople;
    private String moduleType;
    private String nextPageUrl;
    private final List<g> people;
    private final List<MediaEntity> peopleEntities;
    private String profileId;
    private String relationshipKey;
    private final H<com.apple.android.music.social.viewmodel.c> uiState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$load$1", f = "SocialProfileRoomViewModel.kt", l = {113, 115}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50432b;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = SocialProfileRoomViewModel.this.new b(continuation);
            bVar.f50432b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            G g11;
            UserProfile userProfile;
            MediaEntity mediaEntity;
            MediaEntity[] entities;
            Map<String, Relationship> relationships;
            MediaApiResponse mediaApiResponse;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50431a;
            SocialProfileRoomViewModel socialProfileRoomViewModel = SocialProfileRoomViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g12 = (G) this.f50432b;
                    try {
                        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        String socialProfileId = (!v.e().a().isLoggedIn() || (userProfile = v.e().i().userProfile(v.e().a().dsid())) == null) ? null : userProfile.getSocialProfileId();
                        if (socialProfileRoomViewModel.profileId == null || (socialProfileId != null && l.c(socialProfileRoomViewModel.profileId, socialProfileId))) {
                            q qVar = q.f26161a;
                            this.f50432b = g12;
                            this.f50431a = 1;
                            Serializable serializableB = qVar.b(true, this);
                            if (serializableB != aVar) {
                                obj = serializableB;
                                g10 = g12;
                                mediaEntity = (MediaEntity) obj;
                                this = g10;
                            }
                        } else {
                            String str = socialProfileRoomViewModel.profileId;
                            l.d(str);
                            String languageTag = Locale.getDefault().toLanguageTag();
                            l.f(languageTag, "toLanguageTag(...)");
                            this.f50432b = g12;
                            this.f50431a = 2;
                            Object objU = mediaApi.u(str, languageTag, this);
                            if (objU != aVar) {
                                obj = objU;
                                g11 = g12;
                                mediaApiResponse = (MediaApiResponse) obj;
                                if (mediaApiResponse != null) {
                                    mediaEntity = null;
                                    this = g11;
                                } else {
                                    mediaEntity = null;
                                    this = g11;
                                }
                            }
                        }
                        return aVar;
                    } catch (Exception e10) {
                        e = e10;
                        this = g12;
                        C0984b.i(this, new x(3));
                        socialProfileRoomViewModel._uiState.postValue(new com.apple.android.music.social.viewmodel.c.C0610c(e));
                        socialProfileRoomViewModel.getPageResponse().postValue(new T0<>(U0.FAIL, null, e));
                    }
                } else if (i10 == 1) {
                    G g13 = (G) this.f50432b;
                    r.b(obj);
                    g10 = g13;
                    mediaEntity = (MediaEntity) obj;
                    this = g10;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    G g14 = (G) this.f50432b;
                    r.b(obj);
                    g11 = g14;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse != null || (data = mediaApiResponse.getData()) == null) {
                        mediaEntity = null;
                        this = g11;
                    } else {
                        mediaEntity = (MediaEntity) n.S(data);
                        this = g11;
                    }
                }
                Relationship relationship = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null) ? null : relationships.get(socialProfileRoomViewModel.relationshipKey);
                socialProfileRoomViewModel.nextPageUrl = relationship != null ? relationship.getNext() : null;
                List listM0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : n.m0(entities);
                if (listM0 == null) {
                    listM0 = p042bi.x.f36258a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    socialProfileRoomViewModel.people.clear();
                    socialProfileRoomViewModel.peopleEntities.clear();
                    socialProfileRoomViewModel.addPeople(listM0);
                } else {
                    socialProfileRoomViewModel.content.clear();
                    socialProfileRoomViewModel.content.addAll(listM0);
                }
                socialProfileRoomViewModel.publish();
                socialProfileRoomViewModel.getPageResponse().postValue(new T0<>(U0.SUCCESS, null, null));
            } catch (Exception e11) {
                e = e11;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$loadMore$1", f = "SocialProfileRoomViewModel.kt", l = {BR.hasArtistLink}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ SocialProfileRoomViewModel f50438e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, SocialProfileRoomViewModel socialProfileRoomViewModel, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f50437d = str;
            this.f50438e = socialProfileRoomViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f50437d, this.f50438e, continuation);
            cVar.f50436c = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            String str;
            int i10;
            boolean zAddPeople;
            String next;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = this.f50435b;
            SocialProfileRoomViewModel socialProfileRoomViewModel = this.f50438e;
            if (i11 == 0) {
                r.b(obj);
                g10 = (G) this.f50436c;
                str = this.f50437d;
                i10 = 0;
                zAddPeople = false;
                if (zAddPeople) {
                }
                socialProfileRoomViewModel.nextPageUrl = str;
                socialProfileRoomViewModel.publish();
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f50434a;
            g10 = (G) this.f50436c;
            try {
                r.b(obj);
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                i10++;
                List listM0 = null;
                if (mediaApiResponse != null) {
                    next = mediaApiResponse.getNext();
                } else {
                    next = null;
                }
                if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                    listM0 = n.m0(data);
                }
                if (listM0 == null) {
                    listM0 = p042bi.x.f36258a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    zAddPeople = socialProfileRoomViewModel.addPeople(listM0);
                } else {
                    socialProfileRoomViewModel.content.addAll(listM0);
                    if (listM0.isEmpty()) {
                        zAddPeople = false;
                    } else {
                        zAddPeople = true;
                    }
                }
                str = next;
                if (!zAddPeople || i10 >= 5 || str == null) {
                    socialProfileRoomViewModel.nextPageUrl = str;
                    socialProfileRoomViewModel.publish();
                    return Unit.f62964a;
                }
                InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Map mapNextPageQueryParams = socialProfileRoomViewModel.nextPageQueryParams(str);
                this.f50436c = g10;
                this.f50434a = i10;
                this.f50435b = 1;
                obj = mediaApi.T(this, str, mapNextPageQueryParams);
                if (obj == aVar) {
                    return aVar;
                }
                MediaApiResponse mediaApiResponse2 = (MediaApiResponse) obj;
                i10++;
                List listM1 = null;
                if (mediaApiResponse2 != null) {
                    next = mediaApiResponse2.getNext();
                } else {
                    next = null;
                }
                if (mediaApiResponse2 != null) {
                    listM1 = n.m0(data);
                }
                if (listM1 == null) {
                    listM1 = p042bi.x.f36258a;
                }
                if (socialProfileRoomViewModel.isPeople) {
                    zAddPeople = socialProfileRoomViewModel.addPeople(listM1);
                } else {
                    socialProfileRoomViewModel.content.addAll(listM1);
                    if (listM1.isEmpty()) {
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
                return Unit.f62964a;
            } catch (Exception unused) {
                C0984b.i(g10, new V0(6));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$toggleFollow$1", f = "SocialProfileRoomViewModel.kt", l = {BR.imageUrls, 192, BR.imageWidth}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f50441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ g f50442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50443e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ SocialProfileRoomViewModel f50444f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, g gVar, boolean z11, SocialProfileRoomViewModel socialProfileRoomViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f50441c = z10;
            this.f50442d = gVar;
            this.f50443e = z11;
            this.f50444f = socialProfileRoomViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f50441c, this.f50442d, this.f50443e, this.f50444f, continuation);
            dVar.f50440b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            MediaApiResponse mediaApiResponse;
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50439a;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    G g11 = (G) this.f50440b;
                    try {
                        InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                        if (this.f50441c) {
                            List listL = Bd.c.l(this.f50442d.f56715a);
                            this.f50440b = g11;
                            this.f50439a = 1;
                            Object objA0 = mediaApi.a0(listL, this);
                            if (objA0 != obj2) {
                                g10 = g11;
                                obj = objA0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else if (this.f50443e) {
                            String str = this.f50442d.f56715a;
                            this.f50440b = g11;
                            this.f50439a = 2;
                            Object objP0 = mediaApi.p0(str, this);
                            if (objP0 != obj2) {
                                g10 = g11;
                                obj = objP0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        } else {
                            List listL2 = Bd.c.l(this.f50442d.f56715a);
                            this.f50440b = g11;
                            this.f50439a = 3;
                            Object objC0 = mediaApi.c0(listL2, this);
                            if (objC0 != obj2) {
                                g10 = g11;
                                obj = objC0;
                                mediaApiResponse = (MediaApiResponse) obj;
                            }
                        }
                        return obj2;
                    } catch (Exception unused) {
                        obj2 = g11;
                        C0984b.i(obj2, new F7.p(this.f50442d, 4));
                        this.f50444f.revertFollowState(this.f50442d);
                    }
                } else if (i10 == 1) {
                    g10 = (G) this.f50440b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else if (i10 == 2) {
                    g10 = (G) this.f50440b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g10 = (G) this.f50440b;
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                }
                if (!j.i(mediaApiResponse)) {
                    C0984b.i(g10, new K(this.f50442d, 4, mediaApiResponse));
                    this.f50444f.revertFollowState(this.f50442d);
                    return Unit.f62964a;
                }
                p202ja.T0.n(true);
                q.f26161a.getClass();
                q.f26167g = true;
                return Unit.f62964a;
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileRoomViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        l.g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.people = new ArrayList();
        this.peopleEntities = new ArrayList();
        this.content = new ArrayList();
        MutableLiveData<com.apple.android.music.social.viewmodel.c> mutableLiveData = new MutableLiveData<>(com.apple.android.music.social.viewmodel.c.d.f50517a);
        this._uiState = mutableLiveData;
        this.uiState = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addPeople(List<? extends MediaEntity> newEntities) {
        List<g> list = this.people;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((g) it.next()).f56715a);
        }
        boolean z10 = false;
        for (MediaEntity mediaEntity : newEntities) {
            g roomPerson = toRoomPerson(mediaEntity);
            if (roomPerson != null && linkedHashSet.add(roomPerson.f56715a)) {
                this.people.add(roomPerson);
                this.peopleEntities.add(mediaEntity);
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> nextPageQueryParams(String url) {
        return (this.isPeople && !A.F(url, "extend=", false)) ? F9.d.a(QUERY_PARAM_EXTEND, ATTRIBUTE_FOLLOW_STATE) : y.f36259a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish() {
        com.apple.android.music.social.viewmodel.c aVar;
        com.apple.android.music.social.viewmodel.c cVar;
        MutableLiveData<com.apple.android.music.social.viewmodel.c> mutableLiveData = this._uiState;
        if (this.isPeople && this.people.isEmpty()) {
            cVar = com.apple.android.music.social.viewmodel.c.b.f50515a;
        } else {
            if (this.isPeople) {
                aVar = new com.apple.android.music.social.viewmodel.c.e(p042bi.v.M0(this.people), p042bi.v.M0(this.peopleEntities));
            } else if (this.content.isEmpty()) {
                cVar = com.apple.android.music.social.viewmodel.c.b.f50515a;
            } else {
                aVar = new com.apple.android.music.social.viewmodel.c.a(p042bi.v.M0(this.content));
            }
            cVar = aVar;
        }
        mutableLiveData.postValue(cVar);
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
    public final void revertFollowState(g person) {
        Iterator<g> it = this.people.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next().f56715a.equals(person.f56715a)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            List<g> list = this.people;
            list.set(i10, g.a(list.get(i10), person.f56720f));
            publish();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r0.getFollowState();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p079db.g toRoomPerson(com.apple.android.music.mediaapi.models.MediaEntity r8) {
        /*
            r7 = this;
            java.lang.String r1 = r8.getId()
            r7 = 0
            if (r1 != 0) goto L8
            return r7
        L8:
            boolean r0 = P0.o.l(r8)
            if (r0 != 0) goto L18
            O4.u r0 = new O4.u
            r2 = 6
            r0.<init>(r1, r2)
            C3.C0984b.i(r8, r0)
            return r7
        L18:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r8.getAttributes()
            if (r0 == 0) goto L36
            java.lang.String r2 = r0.getFollowState()
            if (r2 == 0) goto L36
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.fromString(r2)     // Catch: java.lang.Exception -> L29
            goto L33
        L29:
            com.apple.android.music.library.fragments.N r3 = new com.apple.android.music.library.fragments.N
            r4 = 1
            r3.<init>(r2, r4, r1)
            C3.C0984b.i(r8, r3)
            r2 = r7
        L33:
            r6 = r2
        L34:
            r2 = r0
            goto L38
        L36:
            r6 = r7
            goto L34
        L38:
            db.g r0 = new db.g
            java.lang.String r3 = r8.getTitle()
            if (r3 != 0) goto L42
            java.lang.String r3 = ""
        L42:
            if (r2 == 0) goto L48
            java.lang.String r7 = r2.getHandle()
        L48:
            java.lang.String r4 = r8.getImageUrl()
            if (r2 == 0) goto L5c
            java.lang.Boolean r8 = r2.getIsPrivate()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.l.c(r8, r2)
        L58:
            r5 = r8
            r2 = r3
            r3 = r7
            goto L5e
        L5c:
            r8 = 0
            goto L58
        L5e:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel.toRoomPerson(com.apple.android.music.mediaapi.models.MediaEntity):db.g");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRoomPerson$lambda$4(String str) {
        return F9.j.c("Skipping social profile ", str, " with no name or handle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toRoomPerson$lambda$6$lambda$5(String str, String str2) {
        return C1480w1.d("Unrecognized followState '", str, "' for profile ", str2);
    }

    public final H<com.apple.android.music.social.viewmodel.c> getUiState() {
        return this.uiState;
    }

    public final void init(String moduleType, String profileId) {
        this.moduleType = moduleType;
        this.profileId = profileId;
        this.relationshipKey = relationshipKeyFor(moduleType);
        this.isPeople = l.c(moduleType, SocialProfileModuleTypes.USER_FOLLOWERS) || l.c(moduleType, SocialProfileModuleTypes.USER_FOLLOWEES);
    }

    public final void load() {
        this._uiState.postValue(com.apple.android.music.social.viewmodel.c.d.f50517a);
        getPageResponse().postValue(new T0<>(U0.LOADING, null, null));
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    public final void loadMore() {
        String str = this.nextPageUrl;
        if (str == null) {
            return;
        }
        this.nextPageUrl = null;
        C1699g.c(c0.a(this), null, null, new c(str, this, null), 3);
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

    public final void toggleFollow(g person) {
        l.g(person, "person");
        Iterator<g> it = this.people.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            } else if (it.next().f56715a.equals(person.f56715a)) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            return;
        }
        SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_FOLLOW_REQUESTED;
        SocialProfileStatus socialProfileStatus2 = person.f56720f;
        boolean z10 = socialProfileStatus2 == socialProfileStatus;
        SocialProfileStatus socialProfileStatus3 = SocialProfileStatus.PROFILE_FOLLOWING;
        boolean z11 = socialProfileStatus2 == socialProfileStatus3 || z10;
        if (z11) {
            socialProfileStatus = SocialProfileStatus.PROFILE_NOT_FOLLOWING;
        } else if (!person.f56719e) {
            socialProfileStatus = socialProfileStatus3;
        }
        this.people.set(i10, g.a(person, socialProfileStatus));
        publish();
        C1699g.c(c0.a(this), null, null, new d(z10, person, z11, this, null), 3);
    }
}
