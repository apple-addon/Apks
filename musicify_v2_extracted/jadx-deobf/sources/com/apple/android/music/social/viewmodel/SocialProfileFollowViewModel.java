package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.C12867q;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileFollowRequestsResponse;
import com.apple.android.music.profiles.C14061J;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p035Bd.C0354c;
import p047C3.C0514b;
import p116F7.C1320c;
import p116F7.C1326i;
import p170I.C2042A0;
import p270Mh.C3747a;
import p274N0.C3793i;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.C4315j;
import p388Sa.C5770G;
import p424U5.C6618B;
import p487Xa.C7754c;
import p487Xa.C7768q;
import p602db.C18078d;
import p602db.C18082h;
import p712ja.C19403T0;
import p734kb.C19910x;
import p803oi.InterfaceC21237p;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\bJ\r\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\bR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u0010.\u001a\u0010\u0012\f\u0012\n -*\u0004\u0018\u00010,0,0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010&R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020,0'8\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialPageViewModel;", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "metricsPageRenderEvent", "<init>", "(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "publish", "()V", "", "", "ids", "", "Lcom/apple/android/music/model/CollectionItemView;", "data", "", "Ldb/d;", "mapItems", "(Ljava/util/Collection;Ljava/util/Map;)Ljava/util/List;", "loadFollowRequests", "loadMore", "id", "approve", "(Ljava/lang/String;)V", "decline", "approveAll", "onActionFailureShown", "LXa/c;", "helper", "LXa/c;", "nextPageUrl", "Ljava/lang/String;", "", "requests", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/social/viewmodel/b;", "_uiState", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/H;", "uiState", "Landroidx/lifecycle/H;", "getUiState", "()Landroidx/lifecycle/H;", "", "kotlin.jvm.PlatformType", "_actionFailed", "actionFailed", "getActionFailed", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileFollowViewModel extends SocialPageViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Boolean> _actionFailed;
    private final MutableLiveData<AbstractC15303b> _uiState;
    private final AbstractC9138H<Boolean> actionFailed;
    private final C7754c helper;
    private String nextPageUrl;
    private final List<C18078d> requests;
    private final AbstractC9138H<AbstractC15303b> uiState;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approve$1", m24904f = "SocialProfileFollowViewModel.kt", m24905l = {90}, m24906m = "invokeSuspend")
    public static final class C15258a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51763a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51764b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51765c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileFollowViewModel f51766d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15258a(SocialProfileFollowViewModel socialProfileFollowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f51765c = str;
            this.f51766d = socialProfileFollowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15258a c15258a = new C15258a(this.f51766d, this.f51765c, continuation);
            c15258a.f51764b = obj;
            return c15258a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15258a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            MediaApiResponse mediaApiResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51763a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51764b;
                try {
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listM568l = C0354c.m568l(this.f51765c);
                    this.f51764b = interfaceC4052G2;
                    this.f51763a = 1;
                    Object objMo30622m = mediaApi.mo30622m(listM568l, this);
                    if (objMo30622m == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                    obj = objMo30622m;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C14061J(this.f51765c, 2, mediaApiResponse));
                        this.f51766d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    C10080s.m14407K(this.f51766d.requests, new C18082h(this.f51765c, 0));
                    this.f51766d.publish();
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C1320c(this.f51765c, 9));
                    this.f51766d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51764b;
                try {
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C14061J(this.f51765c, 2, mediaApiResponse));
                        this.f51766d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    C10080s.m14407K(this.f51766d.requests, new C18082h(this.f51765c, 0));
                    this.f51766d.publish();
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C1320c(this.f51765c, 9));
                    this.f51766d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approveAll$1", m24904f = "SocialProfileFollowViewModel.kt", m24905l = {132}, m24906m = "invokeSuspend")
    public static final class C15259b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51767a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51768b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArrayList f51769c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileFollowViewModel f51770d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15259b(ArrayList arrayList, SocialProfileFollowViewModel socialProfileFollowViewModel, Continuation continuation) {
            super(2, continuation);
            this.f51769c = arrayList;
            this.f51770d = socialProfileFollowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15259b c15259b = new C15259b(this.f51769c, this.f51770d, continuation);
            c15259b.f51768b = obj;
            return c15259b;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15259b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003d A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x000d, B:15:0x0035, B:17:0x003d, B:19:0x0055), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x0055 A[Catch: Exception -> 0x006f, TRY_LEAVE, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x000d, B:15:0x0035, B:17:0x003d, B:19:0x0055), top: B:26:0x000d }] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            MediaApiResponse mediaApiResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51767a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51768b;
                try {
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    ArrayList arrayList = this.f51769c;
                    this.f51768b = interfaceC4052G2;
                    this.f51767a = 1;
                    Object objMo30622m = mediaApi.mo30622m(arrayList, this);
                    if (objMo30622m == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                    obj = objMo30622m;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C2042A0(mediaApiResponse, 14));
                        this.f51770d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    this.f51770d.requests.clear();
                    this.f51770d.publish();
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C3793i(4));
                    this.f51770d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51768b;
                try {
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C2042A0(mediaApiResponse, 14));
                        this.f51770d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    this.f51770d.requests.clear();
                    this.f51770d.publish();
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C3793i(4));
                    this.f51770d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$decline$1", m24904f = "SocialProfileFollowViewModel.kt", m24905l = {110}, m24906m = "invokeSuspend")
    public static final class C15260c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51771a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51772b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51773c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SocialProfileFollowViewModel f51774d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15260c(SocialProfileFollowViewModel socialProfileFollowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f51773c = str;
            this.f51774d = socialProfileFollowViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15260c c15260c = new C15260c(this.f51774d, this.f51773c, continuation);
            c15260c.f51772b = obj;
            return c15260c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15260c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: Exception -> 0x007c, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x007c, blocks: (B:6:0x000d, B:15:0x0039, B:17:0x0041, B:19:0x005a), top: B:26:0x000d }] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            MediaApiResponse mediaApiResponse;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51771a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51772b;
                try {
                    InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                    List listM568l = C0354c.m568l(this.f51773c);
                    this.f51772b = interfaceC4052G2;
                    this.f51771a = 1;
                    Object objMo30595X = mediaApi.mo30595X(listM568l, this);
                    if (objMo30595X == enumC18475a) {
                        return enumC18475a;
                    }
                    interfaceC4052G = interfaceC4052G2;
                    obj = objMo30595X;
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C10938U0(this.f51773c, 3, mediaApiResponse));
                        this.f51774d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    C10080s.m14407K(this.f51774d.requests, new C6618B(this.f51773c, 1));
                    this.f51774d.publish();
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C12867q(this.f51773c, 2));
                    this.f51774d._actionFailed.postValue(Boolean.TRUE);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51772b;
                try {
                    C8541r.m11034b(obj);
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (!C4315j.m6554i(mediaApiResponse)) {
                        C0514b.m950i(interfaceC4052G, new C10938U0(this.f51773c, 3, mediaApiResponse));
                        this.f51774d._actionFailed.postValue(Boolean.TRUE);
                        return Unit.f64582a;
                    }
                    C7768q.f26510a.getClass();
                    C7768q.f26516g = true;
                    C19403T0.m25726n(true);
                    C10080s.m14407K(this.f51774d.requests, new C6618B(this.f51773c, 1));
                    this.f51774d.publish();
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C12867q(this.f51773c, 2));
                    this.f51774d._actionFailed.postValue(Boolean.TRUE);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadFollowRequests$1", m24904f = "SocialProfileFollowViewModel.kt", m24905l = {58}, m24906m = "invokeSuspend")
    public static final class C15261d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51775a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51776b;

        public C15261d(Continuation<? super C15261d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15261d c15261d = SocialProfileFollowViewModel.this.new C15261d(continuation);
            c15261d.f51776b = obj;
            return c15261d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15261d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Exception e10;
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51775a;
            SocialProfileFollowViewModel socialProfileFollowViewModel = SocialProfileFollowViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51776b;
                try {
                    socialProfileFollowViewModel.helper.getClass();
                    TextUtils.isEmpty(null);
                    C3747a c3747a = new C3747a(new C19910x(null));
                    this.f51776b = interfaceC4052G2;
                    this.f51775a = 1;
                    Object objM486g = C0236h.m486g(c3747a, this);
                    if (objM486g == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM486g;
                    interfaceC4052G = interfaceC4052G2;
                } catch (Exception e11) {
                    e10 = e11;
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C5770G(8));
                    socialProfileFollowViewModel._uiState.postValue(new AbstractC15303b.b(e10));
                    socialProfileFollowViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, e10));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51776b;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception e12) {
                    e10 = e12;
                    C0514b.m950i(interfaceC4052G, new C5770G(8));
                    socialProfileFollowViewModel._uiState.postValue(new AbstractC15303b.b(e10));
                    socialProfileFollowViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, e10));
                }
            }
            C19981l.m26524f(obj, "await(...)");
            SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse = (SocialProfileFollowRequestsResponse) obj;
            C19981l.m26525g(interfaceC4052G, "<this>");
            socialProfileFollowViewModel.nextPageUrl = socialProfileFollowRequestsResponse.nextPageUrl;
            socialProfileFollowViewModel.requests.clear();
            socialProfileFollowViewModel.requests.addAll(socialProfileFollowViewModel.mapItems(socialProfileFollowRequestsResponse.getItemIds(), socialProfileFollowRequestsResponse.getStorePlatformData()));
            socialProfileFollowViewModel.publish();
            socialProfileFollowViewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, null, null));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadMore$1", m24904f = "SocialProfileFollowViewModel.kt", m24905l = {77}, m24906m = "invokeSuspend")
    public static final class C15262e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51778a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51779b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f51781d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15262e(String str, Continuation<? super C15262e> continuation) {
            super(2, continuation);
            this.f51781d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15262e c15262e = SocialProfileFollowViewModel.this.new C15262e(this.f51781d, continuation);
            c15262e.f51779b = obj;
            return c15262e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15262e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51778a;
            SocialProfileFollowViewModel socialProfileFollowViewModel = SocialProfileFollowViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51779b;
                try {
                    C7754c c7754c = socialProfileFollowViewModel.helper;
                    String str = this.f51781d;
                    c7754c.getClass();
                    if (TextUtils.isEmpty(str)) {
                        str = null;
                    }
                    C3747a c3747a = new C3747a(new C19910x(str));
                    this.f51779b = interfaceC4052G2;
                    this.f51778a = 1;
                    Object objM486g = C0236h.m486g(c3747a, this);
                    if (objM486g == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objM486g;
                    interfaceC4052G = interfaceC4052G2;
                } catch (Exception unused) {
                    interfaceC4052G = interfaceC4052G2;
                    C0514b.m950i(interfaceC4052G, new C1326i(5));
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51779b;
                try {
                    C8541r.m11034b(obj);
                } catch (Exception unused2) {
                    C0514b.m950i(interfaceC4052G, new C1326i(5));
                }
            }
            C19981l.m26524f(obj, "await(...)");
            SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponse = (SocialProfileFollowRequestsResponse) obj;
            socialProfileFollowViewModel.nextPageUrl = socialProfileFollowRequestsResponse.nextPageUrl;
            socialProfileFollowViewModel.requests.addAll(socialProfileFollowViewModel.mapItems(socialProfileFollowRequestsResponse.getItemIds(), socialProfileFollowRequestsResponse.getStorePlatformData()));
            socialProfileFollowViewModel.publish();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialProfileFollowViewModel(PageRenderEvent metricsPageRenderEvent) {
        super(metricsPageRenderEvent);
        C19981l.m26525g(metricsPageRenderEvent, "metricsPageRenderEvent");
        this.helper = new C7754c();
        this.requests = new ArrayList();
        MutableLiveData<AbstractC15303b> mutableLiveData = new MutableLiveData<>(AbstractC15303b.c.f51883a);
        this._uiState = mutableLiveData;
        this.uiState = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>(Boolean.FALSE);
        this._actionFailed = mutableLiveData2;
        this.actionFailed = mutableLiveData2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<C18078d> mapItems(Collection<String> ids, Map<String, ? extends CollectionItemView> data) {
        if (ids == null || data == null) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : ids) {
            CollectionItemView collectionItemView = data.get(str);
            C18078d c18078d = null;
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
                c18078d = new C18078d(str, name, socialProfile.getHandle(), socialProfile.getImageUrl());
            }
            if (c18078d != null) {
                arrayList.add(c18078d);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publish() {
        this._uiState.postValue(this.requests.isEmpty() ? AbstractC15303b.a.f51881a : new AbstractC15303b.d(C10083v.m14426M0(this.requests)));
    }

    public final void approve(String id2) {
        C19981l.m26525g(id2, "id");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15258a(this, id2, null), 3);
    }

    public final void approveAll() {
        List<C18078d> list = this.requests;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C18078d) it.next()).f58212a);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15259b(arrayList, this, null), 3);
    }

    public final void decline(String id2) {
        C19981l.m26525g(id2, "id");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15260c(this, id2, null), 3);
    }

    public final AbstractC9138H<Boolean> getActionFailed() {
        return this.actionFailed;
    }

    public final AbstractC9138H<AbstractC15303b> getUiState() {
        return this.uiState;
    }

    public final void loadFollowRequests() {
        this._uiState.postValue(AbstractC15303b.c.f51883a);
        getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15261d(null), 3);
    }

    public final void loadMore() {
        String str = this.nextPageUrl;
        if (str == null) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15262e(str, null), 3);
    }

    public final void onActionFailureShown() {
        this._actionFailed.setValue(Boolean.FALSE);
    }
}
