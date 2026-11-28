package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import F7.C1124c;
import F7.C1130i;
import I.A0;
import Nj.C1699g;
import Nj.G;
import O2.j;
import U5.B;
import Xa.q;
import android.text.TextUtils;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.collection.mediaapi.fragment.U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.C3659q;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileFollowRequestsResponse;
import com.apple.android.music.profiles.J;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.s;
import p042bi.v;
import p079db.h;
import p150gi.i;
import p202ja.T0;
import p224kb.x;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010.\u001a\u0010\u0012\f\u0012\n -*\u0004\u0018\u00010,0,0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0'8\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+¨\u00061"}, d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "publish", "()V", "", "", "ids", "", "Lcom/apple/android/music/model/CollectionItemView;", "data", "", "Ldb/d;", "mapItems", "(Ljava/util/Collection;Ljava/util/Map;)Ljava/util/List;", "loadFollowRequests", "loadMore", "id", "approve", "(Ljava/lang/String;)V", "decline", "approveAll", "onActionFailureShown", "LXa/c;", "helper", "LXa/c;", "nextPageUrl", "Ljava/lang/String;", "", "requests", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/b;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "", "kotlin.jvm.PlatformType", "_actionFailed", "actionFailed", "getActionFailed", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFollowViewModel extends SocialPageViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Boolean> _actionFailed;
    private final MutableLiveData<com.apple.android.music.social.viewmodel.b> _uiState;
    private final H<Boolean> actionFailed;
    private final Xa.c helper;
    private String nextPageUrl;
    private final List<p079db.d> requests;
    private final H<com.apple.android.music.social.viewmodel.b> uiState;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approve$1", f = "SocialProfileFollowViewModel.kt", l = {90}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileFollowViewModel f50395d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SocialProfileFollowViewModel socialProfileFollowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f50394c = str;
            this.f50395d = socialProfileFollowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f50395d, this.f50394c, continuation);
            aVar.f50393b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            MediaApiResponse mediaApiResponse;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50392a;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50393b;
                try {
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listL = Bd.c.l(this.f50394c);
                    this.f50393b = g11;
                    this.f50392a = 1;
                    Object objM = mediaApi.m(listL, this);
                    if (objM == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                    obj = objM;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new J(this.f50394c, 2, mediaApiResponse));
                        this.f50395d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    s.K(this.f50395d.requests, new h(this.f50394c, 0));
                    this.f50395d.publish();
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new C1124c(this.f50394c, 9));
                    this.f50395d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50393b;
                try {
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new J(this.f50394c, 2, mediaApiResponse));
                        this.f50395d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    s.K(this.f50395d.requests, new h(this.f50394c, 0));
                    this.f50395d.publish();
                } catch (Exception unused2) {
                    C0984b.i(g10, new C1124c(this.f50394c, 9));
                    this.f50395d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approveAll$1", f = "SocialProfileFollowViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayList f50398c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileFollowViewModel f50399d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ArrayList arrayList, SocialProfileFollowViewModel socialProfileFollowViewModel, Continuation continuation) {
            super(2, continuation);
            this.f50398c = arrayList;
            this.f50399d = socialProfileFollowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f50398c, this.f50399d, continuation);
            bVar.f50397b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003d A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x000d, B:15:0x0035, B:17:0x003d, B:19:0x0055), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x0055 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x000d, B:15:0x0035, B:17:0x003d, B:19:0x0055), top: B:26:0x000d }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            MediaApiResponse mediaApiResponse;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50396a;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50397b;
                try {
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    ArrayList arrayList = this.f50398c;
                    this.f50397b = g11;
                    this.f50396a = 1;
                    Object objM = mediaApi.m(arrayList, this);
                    if (objM == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                    obj = objM;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new A0(mediaApiResponse, 14));
                        this.f50399d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    this.f50399d.requests.clear();
                    this.f50399d.publish();
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new N0.i(4));
                    this.f50399d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50397b;
                try {
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new A0(mediaApiResponse, 14));
                        this.f50399d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    this.f50399d.requests.clear();
                    this.f50399d.publish();
                } catch (Exception unused2) {
                    C0984b.i(g10, new N0.i(4));
                    this.f50399d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$decline$1", f = "SocialProfileFollowViewModel.kt", l = {110}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SocialProfileFollowViewModel f50403d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SocialProfileFollowViewModel socialProfileFollowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f50402c = str;
            this.f50403d = socialProfileFollowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f50403d, this.f50402c, continuation);
            cVar.f50401b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            MediaApiResponse mediaApiResponse;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50400a;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50401b;
                try {
                    InterfaceC6589a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listL = Bd.c.l(this.f50402c);
                    this.f50401b = g11;
                    this.f50400a = 1;
                    Object objX = mediaApi.X(listL, this);
                    if (objX == aVar) {
                        return aVar;
                    }
                    g10 = g11;
                    obj = objX;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new U0(this.f50402c, 3, mediaApiResponse));
                        this.f50403d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    s.K(this.f50403d.requests, new B(this.f50402c, 1));
                    this.f50403d.publish();
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new C3659q(this.f50402c, 2));
                    this.f50403d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50401b;
                try {
                    r.b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!j.i(mediaApiResponse)) {
                        C0984b.i(g10, new U0(this.f50402c, 3, mediaApiResponse));
                        this.f50403d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f62964a;
                    }
                    q.f26161a.getClass();
                    q.f26167g = true;
                    T0.n(true);
                    s.K(this.f50403d.requests, new B(this.f50402c, 1));
                    this.f50403d.publish();
                } catch (Exception unused2) {
                    C0984b.i(g10, new C3659q(this.f50402c, 2));
                    this.f50403d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadFollowRequests$1", f = "SocialProfileFollowViewModel.kt", l = {58}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50405b;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = SocialProfileFollowViewModel.this.new d(continuation);
            dVar.f50405b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Exception e10;
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50404a;
            SocialProfileFollowViewModel socialProfileFollowViewModel = SocialProfileFollowViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50405b;
                try {
                    socialProfileFollowViewModel.helper.getClass();
                    TextUtils.isEmpty(null);
                    Mh.a aVar2 = new Mh.a(new x(null));
                    this.f50405b = g11;
                    this.f50404a = 1;
                    Object objG = B3.h.g(aVar2, this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    obj = objG;
                    g10 = g11;
                } catch (Exception e11) {
                    e10 = e11;
                    g10 = g11;
                    C0984b.i(g10, new Sa.G(8));
                    socialProfileFollowViewModel._uiState.postValue(new com.apple.android.music.social.viewmodel.b.C0609b(e10));
                    socialProfileFollowViewModel.getPageResponse().postValue(new com.apple.android.music.common.T0<>(com.apple.android.music.common.U0.FAIL, null, e10));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50405b;
                try {
                    r.b(obj);
                } catch (Exception e12) {
                    e10 = e12;
                    C0984b.i(g10, new Sa.G(8));
                    socialProfileFollowViewModel._uiState.postValue(new com.apple.android.music.social.viewmodel.b.C0609b(e10));
                    socialProfileFollowViewModel.getPageResponse().postValue(new com.apple.android.music.common.T0<>(com.apple.android.music.common.U0.FAIL, null, e10));
                }
            }
            l.f(obj, "await(...)");
            SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse = (SocialProfileFollowRequestsResponse) obj;
            l.g(g10, "<this>");
            socialProfileFollowViewModel.nextPageUrl = socialProfileFollowRequestsResponse.nextPageUrl;
            socialProfileFollowViewModel.requests.clear();
            socialProfileFollowViewModel.requests.addAll(socialProfileFollowViewModel.mapItems(socialProfileFollowRequestsResponse.getItemIds(), socialProfileFollowRequestsResponse.getStorePlatformData()));
            socialProfileFollowViewModel.publish();
            socialProfileFollowViewModel.getPageResponse().postValue(new com.apple.android.music.common.T0<>(com.apple.android.music.common.U0.SUCCESS, null, null));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadMore$1", f = "SocialProfileFollowViewModel.kt", l = {77}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50408b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f50410d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f50410d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = SocialProfileFollowViewModel.this.new e(this.f50410d, continuation);
            eVar.f50408b = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50407a;
            SocialProfileFollowViewModel socialProfileFollowViewModel = SocialProfileFollowViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50408b;
                try {
                    Xa.c cVar = socialProfileFollowViewModel.helper;
                    String str = this.f50410d;
                    cVar.getClass();
                    if (TextUtils.isEmpty(str)) {
                        str = null;
                    }
                    Mh.a aVar2 = new Mh.a(new x(str));
                    this.f50408b = g11;
                    this.f50407a = 1;
                    Object objG = B3.h.g(aVar2, this);
                    if (objG == aVar) {
                        return aVar;
                    }
                    obj = objG;
                    g10 = g11;
                } catch (Exception unused) {
                    g10 = g11;
                    C0984b.i(g10, new C1130i(5));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50408b;
                try {
                    r.b(obj);
                } catch (Exception unused2) {
                    C0984b.i(g10, new C1130i(5));
                }
            }
            l.f(obj, "await(...)");
            SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse = (SocialProfileFollowRequestsResponse) obj;
            socialProfileFollowViewModel.nextPageUrl = socialProfileFollowRequestsResponse.nextPageUrl;
            socialProfileFollowViewModel.requests.addAll(socialProfileFollowViewModel.mapItems(socialProfileFollowRequestsResponse.getItemIds(), socialProfileFollowRequestsResponse.getStorePlatformData()));
            socialProfileFollowViewModel.publish();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileFollowViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        l.g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.helper = new Xa.c();
        this.requests = new ArrayList();
        MutableLiveData<com.apple.android.music.social.viewmodel.b> mutableLiveData = new MutableLiveData<>(com.apple.android.music.social.viewmodel.b.c.f50512a);
        this._uiState = mutableLiveData;
        this.uiState = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this._actionFailed = mutableLiveData2;
        this.actionFailed = mutableLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p079db.d> mapItems(Collection<String> ids, Map<String, ? extends CollectionItemView> data) {
        if (ids == null || data == null) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : ids) {
            CollectionItemView collectionItemView = data.get(str);
            p079db.d dVar = null;
            SocialProfile socialProfile = collectionItemView instanceof SocialProfile ? (SocialProfile) collectionItemView : null;
            if (socialProfile != null) {
                String str2 = socialProfile.socialProfileId;
                if (str2 != null) {
                    str = str2;
                }
                String name = socialProfile.getName();
                if (name == null) {
                    name = "";
                }
                dVar = new p079db.d(str, name, socialProfile.getHandle(), socialProfile.getImageUrl());
            }
            if (dVar != null) {
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish() {
        this._uiState.postValue(this.requests.isEmpty() ? com.apple.android.music.social.viewmodel.b.a.f50510a : new com.apple.android.music.social.viewmodel.b.d(v.M0(this.requests)));
    }

    public final void approve(String id2) {
        l.g(id2, "id");
        C1699g.c(c0.a(this), null, null, new a(this, id2, null), 3);
    }

    public final void approveAll() {
        List<p079db.d> list = this.requests;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((p079db.d) it.next()).f56706a);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new b(arrayList, this, null), 3);
    }

    public final void decline(String id2) {
        l.g(id2, "id");
        C1699g.c(c0.a(this), null, null, new c(this, id2, null), 3);
    }

    public final H<Boolean> getActionFailed() {
        return this.actionFailed;
    }

    public final H<com.apple.android.music.social.viewmodel.b> getUiState() {
        return this.uiState;
    }

    public final void loadFollowRequests() {
        this._uiState.postValue(com.apple.android.music.social.viewmodel.b.c.f50512a);
        getPageResponse().postValue(new com.apple.android.music.common.T0<>(com.apple.android.music.common.U0.LOADING, null, null));
        C1699g.c(c0.a(this), null, null, new d(null), 3);
    }

    public final void loadMore() {
        String str = this.nextPageUrl;
        if (str == null) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new e(str, null), 3);
    }

    public final void onActionFailureShown() {
        this._actionFailed.setValue(Boolean.FALSE);
    }
}
