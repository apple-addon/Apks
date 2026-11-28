package com.apple.android.music.replayinapp;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4853a0;
import p355Qj.C4863f0;
import p355Qj.C4875l0;
import p355Qj.C4877m0;
import p355Qj.C4895v0;
import p355Qj.C4900y;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p890u3.C23408a;
import p930wa.C24585Q;
import p930wa.C24586Q0;
import p930wa.C24587S;
import p930wa.C24588T;
import p930wa.C24589U;
import p930wa.C24595a;
import p930wa.C24619m;
import p930wa.InterfaceC24556B0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001?B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R#\u00105\u001a\b\u0012\u0004\u0012\u0002040!8\u0006¢\u0006\u0012\n\u0004\b5\u0010#\u0012\u0004\b7\u0010\u0012\u001a\u0004\b6\u0010%R#\u00109\u001a\b\u0012\u0004\u0012\u0002080!8\u0006¢\u0006\u0012\n\u0004\b9\u0010#\u0012\u0004\b;\u0010\u0012\u001a\u0004\b:\u0010%R#\u0010<\u001a\b\u0012\u0004\u0012\u00020)0!8\u0006¢\u0006\u0012\n\u0004\b<\u0010#\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010%¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;", "Landroidx/lifecycle/b0;", "", "preselectedYear", "Lwa/U;", "dataSource", "<init>", "(Ljava/lang/String;Lwa/U;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "year", "", "onYearSelected", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lwa/B0;", "tab", "onTabSelected", "(Lwa/B0;)V", "reload", "()V", "reloadMainContent", "previousTab", "currentTab", "", "shouldShowLoading", "(Lwa/B0;Lwa/B0;)Z", "data", "prepareMainContentData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "Lwa/U;", "LQj/j0;", "_selectedYearStateFlow", "LQj/j0;", "LQj/x0;", "selectedYearStateFlow", "LQj/x0;", "getSelectedYearStateFlow", "()LQj/x0;", "_selectedTabStateFlow", "selectedTabStateFlow", "getSelectedTabStateFlow", "Lcom/apple/android/music/replayinapp/b;", "previousMainUiState", "Lcom/apple/android/music/replayinapp/b;", "Lwa/B0;", "LPj/h;", "loadPage", "LPj/h;", "loadMainContent", "", "firstYearOfListening", "I", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiStateFlow", "getYearSelectorUiStateFlow", "getYearSelectorUiStateFlow$annotations", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiStateFlow", "getTabBarUiStateFlow", "getTabBarUiStateFlow$annotations", "mainContentUiState", "getMainContentUiState", "getMainContentUiState$annotations", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReplayInAppViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4871j0<InterfaceC24556B0> _selectedTabStateFlow;
    private final InterfaceC4871j0<MediaEntity> _selectedYearStateFlow;
    private final C24589U dataSource;
    private int firstYearOfListening;
    private final InterfaceC4682h<Unit> loadMainContent;
    private final InterfaceC4682h<Unit> loadPage;
    private final InterfaceC4899x0<InterfaceC14508b> mainContentUiState;
    private final String preselectedYear;
    private InterfaceC14508b previousMainUiState;
    private InterfaceC24556B0 previousTab;
    private final InterfaceC4899x0<InterfaceC24556B0> selectedTabStateFlow;
    private final InterfaceC4899x0<MediaEntity> selectedYearStateFlow;
    private final InterfaceC4899x0<InterfaceC14525r> tabBarUiStateFlow;
    private final InterfaceC4899x0<InterfaceC14526s> yearSelectorUiStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14475a implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f49784a;

        public C14475a(String str) {
            this.f49784a = str;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new ReplayInAppViewModel(this.f49784a, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {C13449BR.hometown}, m24906m = "invokeSuspend")
    public static final class C14476b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49785a;

        public C14476b(Continuation<? super C14476b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new C14476b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14476b) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49785a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ReplayInAppViewModel.this.loadMainContent;
                Unit unit = Unit.f64582a;
                this.f49785a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14477c extends AbstractC18781i implements InterfaceC21238q<Unit, InterfaceC24556B0, Continuation<? super InterfaceC24556B0>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC24556B0 f49787a;

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Unit unit, InterfaceC24556B0 interfaceC24556B0, Continuation<? super InterfaceC24556B0> continuation) {
            C14477c c14477c = new C14477c(3, continuation);
            c14477c.f49787a = interfaceC24556B0;
            return c14477c.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return this.f49787a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$3$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {188, C13449BR.imageWidth, C13449BR.includedLayoutMargins, C13449BR.isCloudIdUniversal}, m24906m = "invokeSuspend")
    public static final class C14478d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC14508b>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49788a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49789b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC24556B0 f49790c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ReplayInAppViewModel f49791d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14478d(ReplayInAppViewModel replayInAppViewModel, Continuation continuation, InterfaceC24556B0 interfaceC24556B0) {
            super(2, continuation);
            this.f49790c = interfaceC24556B0;
            this.f49791d = replayInAppViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14478d c14478d = new C14478d(this.f49791d, continuation, this.f49790c);
            c14478d.f49789b = obj;
            return c14478d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC14508b> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14478d) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x007a A[PHI: r1
          0x007a: PHI (r1v3 Qj.h) = (r1v2 Qj.h), (r1v2 Qj.h), (r1v6 Qj.h) binds: [B:26:0x0076, B:24:0x006a, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x0095 A[PHI: r1 r10
          0x0095: PHI (r1v4 Qj.h) = (r1v3 Qj.h), (r1v8 Qj.h) binds: [B:29:0x0092, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
          0x0095: PHI (r10v16 java.lang.Object) = (r10v15 java.lang.Object), (r10v0 java.lang.Object) binds: [B:29:0x0092, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x0099  */
        /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:50:0x00d2  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
        
            if (r1.emit(r3, r9) == r0) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L54;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            String str;
            MediaApiResponse mediaApiResponse;
            InterfaceC14508b bVar;
            List listM14379m0;
            Error[] errors;
            InterfaceC14508b bVar2;
            Error[] errors2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49788a;
            ReplayInAppViewModel replayInAppViewModel = this.f49791d;
            InterfaceC24556B0 interfaceC24556B0 = this.f49790c;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        interfaceC4866h = (InterfaceC4866h) this.f49789b;
                        C8541r.m11034b(obj);
                        C24589U c24589u = replayInAppViewModel.dataSource;
                        this.f49789b = interfaceC4866h;
                        this.f49788a = 3;
                        c24589u.getClass();
                        C7858c c7858c = C4087Y.f13770a;
                        obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C24585Q(interfaceC24556B0, null), this);
                        if (obj != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i10 == 3) {
                        interfaceC4866h = (InterfaceC4866h) this.f49789b;
                        C8541r.m11034b(obj);
                    } else if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse == null && ((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                        MediaEntity[] data = mediaApiResponse.getData();
                        MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
                        if (mediaEntity == null) {
                            bVar2 = new InterfaceC14508b.b(null);
                        } else {
                            bVar = new InterfaceC14508b.d(interfaceC24556B0, replayInAppViewModel.prepareMainContentData(mediaEntity));
                        }
                        replayInAppViewModel.previousMainUiState = bVar2;
                        this.f49789b = null;
                        this.f49788a = 4;
                    } else {
                        if (mediaApiResponse != null || (errors = mediaApiResponse.getErrors()) == null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = C10075n.m14379m0(errors);
                        }
                        bVar = new InterfaceC14508b.b(listM14379m0);
                    }
                    bVar2 = bVar;
                    replayInAppViewModel.previousMainUiState = bVar2;
                    this.f49789b = null;
                    this.f49788a = 4;
                }
                C8541r.m11034b(obj);
                replayInAppViewModel.previousTab = interfaceC24556B0;
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4866h = (InterfaceC4866h) this.f49789b;
            if ((interfaceC24556B0 instanceof C24619m) && (str = ((C24619m) interfaceC24556B0).f83954g) != null) {
                InterfaceC14508b.a aVar = new InterfaceC14508b.a(str);
                replayInAppViewModel.previousMainUiState = aVar;
                this.f49788a = 1;
            } else if (!(replayInAppViewModel.previousMainUiState instanceof InterfaceC14508b.d) || replayInAppViewModel.shouldShowLoading(replayInAppViewModel.previousTab, interfaceC24556B0)) {
                InterfaceC14508b.c cVar = InterfaceC14508b.c.f49858a;
                this.f49789b = interfaceC4866h;
                this.f49788a = 2;
                if (interfaceC4866h.emit(cVar, this) != enumC18475a) {
                    C24589U c24589u2 = replayInAppViewModel.dataSource;
                    this.f49789b = interfaceC4866h;
                    this.f49788a = 3;
                    c24589u2.getClass();
                    C7858c c7858c2 = C4087Y.f13770a;
                    obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C24585Q(interfaceC24556B0, null), this);
                    if (obj != enumC18475a) {
                        mediaApiResponse = (MediaApiResponse) obj;
                        if (mediaApiResponse == null) {
                            if (mediaApiResponse != null) {
                                listM14379m0 = null;
                            } else {
                                listM14379m0 = null;
                            }
                            bVar = new InterfaceC14508b.b(listM14379m0);
                            bVar2 = bVar;
                        } else {
                            if (mediaApiResponse != null) {
                                listM14379m0 = null;
                            } else {
                                listM14379m0 = null;
                            }
                            bVar = new InterfaceC14508b.b(listM14379m0);
                            bVar2 = bVar;
                        }
                        replayInAppViewModel.previousMainUiState = bVar2;
                        this.f49789b = null;
                        this.f49788a = 4;
                    }
                }
            } else {
                C24589U c24589u3 = replayInAppViewModel.dataSource;
                this.f49789b = interfaceC4866h;
                this.f49788a = 3;
                c24589u3.getClass();
                C7858c c7858c3 = C4087Y.f13770a;
                obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C24585Q(interfaceC24556B0, null), this);
                if (obj != enumC18475a) {
                    mediaApiResponse = (MediaApiResponse) obj;
                    if (mediaApiResponse == null) {
                        if (mediaApiResponse != null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = null;
                        }
                        bVar = new InterfaceC14508b.b(listM14379m0);
                        bVar2 = bVar;
                    } else {
                        if (mediaApiResponse != null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = null;
                        }
                        bVar = new InterfaceC14508b.b(listM14379m0);
                        bVar2 = bVar;
                    }
                    replayInAppViewModel.previousMainUiState = bVar2;
                    this.f49789b = null;
                    this.f49788a = 4;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onTabSelected$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
    public static final class C14479e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49792a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC24556B0 f49794c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14479e(Continuation continuation, InterfaceC24556B0 interfaceC24556B0) {
            super(2, continuation);
            this.f49794c = interfaceC24556B0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new C14479e(continuation, this.f49794c);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14479e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49792a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ReplayInAppViewModel.this._selectedTabStateFlow;
                this.f49792a = 1;
                if (interfaceC4871j0.emit(this.f49794c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onYearSelected$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {C13449BR.isExplanationVisible}, m24906m = "invokeSuspend")
    public static final class C14480f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49795a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ReplayInAppViewModel f49796b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f49797c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14480f(MediaEntity mediaEntity, ReplayInAppViewModel replayInAppViewModel, Continuation continuation) {
            super(2, continuation);
            this.f49796b = replayInAppViewModel;
            this.f49797c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14480f(this.f49797c, this.f49796b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14480f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49795a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = this.f49796b._selectedYearStateFlow;
                this.f49795a = 1;
                if (interfaceC4871j0.emit(this.f49797c, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reload$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {C13449BR.isPointerOnTop}, m24906m = "invokeSuspend")
    public static final class C14481g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49798a;

        public C14481g(Continuation<? super C14481g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new C14481g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14481g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49798a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ReplayInAppViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f49798a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reloadMainContent$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {255}, m24906m = "invokeSuspend")
    public static final class C14482h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49800a;

        public C14482h(Continuation<? super C14482h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new C14482h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14482h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49800a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ReplayInAppViewModel.this.loadMainContent;
                Unit unit = Unit.f64582a;
                this.f49800a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14483i extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14526s>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49802a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f49803b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49804c;

        public C14483i(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14526s> interfaceC4866h, Boolean bool, Continuation<? super Unit> continuation) {
            C14483i c14483i = ReplayInAppViewModel.this.new C14483i(continuation);
            c14483i.f49803b = interfaceC4866h;
            c14483i.f49804c = bool;
            return c14483i.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4864g interfaceC4864gM16665C;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49802a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f49803b;
                if (((Boolean) this.f49804c).booleanValue()) {
                    ReplayInAppViewModel replayInAppViewModel = ReplayInAppViewModel.this;
                    replayInAppViewModel.dataSource.getClass();
                    C4877m0 c4877m0 = new C4877m0(new C24588T(2, null));
                    C7858c c7858c = C4087Y.f13770a;
                    interfaceC4864gM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), replayInAppViewModel.new C14490p(null));
                } else {
                    interfaceC4864gM16665C = new C4877m0(new C14489o(2, null));
                }
                this.f49802a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, interfaceC4864gM16665C, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14484j extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14525r>, MediaEntity, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49806a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f49807b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49808c;

        public C14484j(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14525r> interfaceC4866h, MediaEntity mediaEntity, Continuation<? super Unit> continuation) {
            C14484j c14484j = ReplayInAppViewModel.this.new C14484j(continuation);
            c14484j.f49807b = interfaceC4866h;
            c14484j.f49808c = mediaEntity;
            return c14484j.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49806a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f49807b;
                C4877m0 c4877m0 = new C4877m0(new C14486l((MediaEntity) this.f49808c, ReplayInAppViewModel.this, null));
                this.f49806a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$3", m24904f = "ReplayInAppViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14485k extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14508b>, InterfaceC24556B0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49810a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f49811b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49812c;

        public C14485k(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14508b> interfaceC4866h, InterfaceC24556B0 interfaceC24556B0, Continuation<? super Unit> continuation) {
            C14485k c14485k = ReplayInAppViewModel.this.new C14485k(continuation);
            c14485k.f49811b = interfaceC4866h;
            c14485k.f49812c = interfaceC24556B0;
            return c14485k.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49810a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f49811b;
                C4877m0 c4877m0 = new C4877m0(new C14478d(ReplayInAppViewModel.this, null, (InterfaceC24556B0) this.f49812c));
                this.f49810a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c4877m0, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$tabBarUiStateFlow$1$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {C13449BR.duration, C13449BR.elapsedTimeFormatted, 127, C13449BR.errorMode, C13449BR.explicit, C13449BR.hasOwnerRequestedToFollow, C13449BR.heroImageUrl}, m24906m = "invokeSuspend")
    public static final class C14486l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC14525r>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public ArrayList f49814a;

        /* JADX INFO: renamed from: b */
        public int f49815b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49816c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaEntity f49817d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ReplayInAppViewModel f49818e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14486l(MediaEntity mediaEntity, ReplayInAppViewModel replayInAppViewModel, Continuation<? super C14486l> continuation) {
            super(2, continuation);
            this.f49817d = mediaEntity;
            this.f49818e = replayInAppViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14486l c14486l = new C14486l(this.f49817d, this.f49818e, continuation);
            c14486l.f49816c = obj;
            return c14486l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC14525r> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14486l) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:127:0x0221  */
        /* JADX WARN: Code duplicated, block: B:129:0x0225  */
        /* JADX WARN: Code duplicated, block: B:132:0x0230  */
        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:19:0x0067  */
        /* JADX WARN: Code duplicated, block: B:22:0x0070  */
        /* JADX WARN: Code duplicated, block: B:25:0x0084  */
        /* JADX WARN: Code duplicated, block: B:27:0x008a  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:46:0x00eb A[PHI: r3 r5
          0x00eb: PHI (r3v7 Qj.h) = (r3v3 Qj.h), (r3v9 Qj.h) binds: [B:44:0x00e7, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x00eb: PHI (r5v8 java.lang.Object) = (r5v5 java.lang.Object), (r5v26 java.lang.Object) binds: [B:44:0x00e7, B:8:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:54:0x0108  */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x0212, code lost:
        
            if (r4.emit(r5, r19) == r2) goto L136;
         */
        /* JADX WARN: Code restructure failed: missing block: B:135:0x023f, code lost:
        
            if (r3.emit(r4, r19) == r2) goto L136;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00a0, code lost:
        
            if (r3.emit(r5, r19) == r2) goto L136;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00c3, code lost:
        
            if (r3.emit(r1, r19) == r2) goto L136;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            Attributes attributes;
            String period;
            Attributes attributes2;
            Integer year;
            Object objM6224f;
            InterfaceC14525r.c cVar;
            String title;
            MediaApiResponse mediaApiResponse;
            InterfaceC14525r aVar;
            List listM14379m0;
            Error[] errors;
            Error[] errors2;
            Meta meta;
            Integer latestYear;
            Boolean isEndOfYear;
            Attributes attributes3;
            Integer year2;
            boolean z10;
            ArrayList arrayList;
            Description description;
            Object objPrevious;
            InterfaceC24556B0 interfaceC24556B0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49815b;
            ReplayInAppViewModel replayInAppViewModel = this.f49818e;
            MediaEntity mediaEntity = this.f49817d;
            switch (i10) {
                case 0:
                    C8541r.m11034b(obj);
                    interfaceC4866h = (InterfaceC4866h) this.f49816c;
                    InterfaceC14525r.b bVar = InterfaceC14525r.b.f49904a;
                    this.f49816c = interfaceC4866h;
                    this.f49815b = 1;
                    if (interfaceC4866h.emit(bVar, this) != enumC18475a) {
                        attributes = mediaEntity.getAttributes();
                        if (attributes != null) {
                            period = attributes.getPeriod();
                        } else {
                            period = null;
                        }
                        if (!C19981l.m26521c(period, "all-time")) {
                            cVar = new InterfaceC14525r.c(C10085x.f36819a);
                            this.f49816c = null;
                            this.f49815b = 2;
                            if (interfaceC4866h.emit(cVar, this) != enumC18475a) {
                                title = mediaEntity.getTitle();
                                if (title == null) {
                                    title = "";
                                }
                                InterfaceC4871j0 interfaceC4871j0 = replayInAppViewModel._selectedTabStateFlow;
                                C24595a c24595a = new C24595a(title, title, replayInAppViewModel.firstYearOfListening);
                                this.f49815b = 3;
                            }
                        } else {
                            attributes2 = mediaEntity.getAttributes();
                            if (attributes2 != null) {
                                year = attributes2.getYear();
                            } else {
                                year = null;
                            }
                            if (year == null) {
                                InterfaceC14525r.a aVar2 = new InterfaceC14525r.a(null);
                                this.f49816c = null;
                                this.f49815b = 4;
                            } else {
                                C24589U c24589u = replayInAppViewModel.dataSource;
                                String string = year.toString();
                                this.f49816c = interfaceC4866h;
                                this.f49815b = 5;
                                c24589u.getClass();
                                C7858c c7858c = C4087Y.f13770a;
                                objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C24587S(string, null), this);
                                if (objM6224f != enumC18475a) {
                                    mediaApiResponse = (MediaApiResponse) objM6224f;
                                    if (mediaApiResponse != null && ((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                                        MediaEntity value = replayInAppViewModel.getSelectedYearStateFlow().getValue();
                                        MediaEntity[] data = mediaApiResponse.getData();
                                        if (data == null || (meta = mediaApiResponse.getMeta()) == null || (latestYear = meta.getLatestYear()) == null) {
                                            arrayList = null;
                                        } else {
                                            int iIntValue = latestYear.intValue();
                                            Meta meta2 = mediaApiResponse.getMeta();
                                            if (meta2 == null || (isEndOfYear = meta2.getIsEndOfYear()) == null) {
                                                arrayList = null;
                                            } else {
                                                boolean zBooleanValue = isEndOfYear.booleanValue();
                                                if (value == null || (attributes3 = value.getAttributes()) == null || (year2 = attributes3.getYear()) == null) {
                                                    arrayList = null;
                                                } else {
                                                    int iIntValue2 = year2.intValue();
                                                    boolean z11 = iIntValue2 == iIntValue;
                                                    String id2 = value.getId();
                                                    if (id2 == null) {
                                                        arrayList = null;
                                                    } else {
                                                        ArrayList arrayList2 = new ArrayList();
                                                        if (zBooleanValue || iIntValue2 < iIntValue) {
                                                            z10 = z11;
                                                            String strM19433p = C15564i.m19433p(iIntValue2);
                                                            arrayList2.add(new C24586Q0(iIntValue2, id2, strM19433p, strM19433p, z10));
                                                        } else {
                                                            z10 = z11;
                                                        }
                                                        for (MediaEntity mediaEntity2 : data) {
                                                            iIntValue2 = iIntValue2;
                                                            String id3 = mediaEntity2.getId();
                                                            Attributes attributes4 = mediaEntity2.getAttributes();
                                                            Integer month = attributes4 != null ? attributes4.getMonth() : null;
                                                            z10 = z10;
                                                            String title2 = mediaEntity2.getTitle();
                                                            if (id3 != null && month != null && title2 != null) {
                                                                Attributes attributes5 = mediaEntity2.getAttributes();
                                                                arrayList2.add(new C24619m(id3, iIntValue2, z10, C15564i.m19431n(month.intValue(), TextStyle.SHORT_STANDALONE), title2, month.intValue(), (attributes5 == null || (description = attributes5.getDescription()) == null) ? null : description.getStandard()));
                                                            }
                                                        }
                                                        arrayList = arrayList2;
                                                    }
                                                }
                                            }
                                        }
                                        if (arrayList == null || arrayList.isEmpty()) {
                                            aVar = new InterfaceC14525r.a(null);
                                        } else {
                                            if (C10083v.m14448d0(arrayList) instanceof C24586Q0) {
                                                interfaceC24556B0 = (InterfaceC24556B0) C10083v.m14448d0(arrayList);
                                            } else {
                                                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                                                while (true) {
                                                    if (listIterator.hasPrevious()) {
                                                        objPrevious = listIterator.previous();
                                                        InterfaceC24556B0 interfaceC24556B1 = (InterfaceC24556B0) objPrevious;
                                                        if (!(interfaceC24556B1 instanceof C24619m) || ((C24619m) interfaceC24556B1).f83954g != null) {
                                                        }
                                                    } else {
                                                        objPrevious = null;
                                                    }
                                                }
                                                interfaceC24556B0 = (InterfaceC24556B0) objPrevious;
                                                if (interfaceC24556B0 == null) {
                                                    interfaceC24556B0 = (InterfaceC24556B0) C10083v.m14457m0(arrayList);
                                                }
                                            }
                                            InterfaceC4871j0 interfaceC4871j1 = replayInAppViewModel._selectedTabStateFlow;
                                            this.f49816c = interfaceC4866h;
                                            this.f49814a = arrayList;
                                            this.f49815b = 6;
                                        }
                                    } else {
                                        if (mediaApiResponse != null || (errors = mediaApiResponse.getErrors()) == null) {
                                            listM14379m0 = null;
                                        } else {
                                            listM14379m0 = C10075n.m14379m0(errors);
                                        }
                                        aVar = new InterfaceC14525r.a(listM14379m0);
                                    }
                                    this.f49816c = null;
                                    this.f49814a = null;
                                    this.f49815b = 7;
                                }
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                case 1:
                    interfaceC4866h = (InterfaceC4866h) this.f49816c;
                    C8541r.m11034b(obj);
                    attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        period = attributes.getPeriod();
                    } else {
                        period = null;
                    }
                    if (!C19981l.m26521c(period, "all-time")) {
                        attributes2 = mediaEntity.getAttributes();
                        if (attributes2 != null) {
                            year = attributes2.getYear();
                        } else {
                            year = null;
                        }
                        if (year == null) {
                            InterfaceC14525r.a aVar3 = new InterfaceC14525r.a(null);
                            this.f49816c = null;
                            this.f49815b = 4;
                        } else {
                            C24589U c24589u2 = replayInAppViewModel.dataSource;
                            String string2 = year.toString();
                            this.f49816c = interfaceC4866h;
                            this.f49815b = 5;
                            c24589u2.getClass();
                            C7858c c7858c2 = C4087Y.f13770a;
                            objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C24587S(string2, null), this);
                            if (objM6224f != enumC18475a) {
                                mediaApiResponse = (MediaApiResponse) objM6224f;
                                if (mediaApiResponse != null) {
                                    if (mediaApiResponse != null) {
                                        listM14379m0 = null;
                                    } else {
                                        listM14379m0 = null;
                                    }
                                    aVar = new InterfaceC14525r.a(listM14379m0);
                                    this.f49816c = null;
                                    this.f49814a = null;
                                    this.f49815b = 7;
                                } else {
                                    if (mediaApiResponse != null) {
                                        listM14379m0 = null;
                                    } else {
                                        listM14379m0 = null;
                                    }
                                    aVar = new InterfaceC14525r.a(listM14379m0);
                                    this.f49816c = null;
                                    this.f49814a = null;
                                    this.f49815b = 7;
                                }
                            }
                        }
                        break;
                    } else {
                        cVar = new InterfaceC14525r.c(C10085x.f36819a);
                        this.f49816c = null;
                        this.f49815b = 2;
                        if (interfaceC4866h.emit(cVar, this) != enumC18475a) {
                            title = mediaEntity.getTitle();
                            if (title == null) {
                                title = "";
                            }
                            InterfaceC4871j0 interfaceC4871j2 = replayInAppViewModel._selectedTabStateFlow;
                            C24595a c24595a2 = new C24595a(title, title, replayInAppViewModel.firstYearOfListening);
                            this.f49815b = 3;
                        }
                        break;
                    }
                    return enumC18475a;
                case 2:
                    C8541r.m11034b(obj);
                    title = mediaEntity.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    InterfaceC4871j0 interfaceC4871j3 = replayInAppViewModel._selectedTabStateFlow;
                    C24595a c24595a3 = new C24595a(title, title, replayInAppViewModel.firstYearOfListening);
                    this.f49815b = 3;
                    break;
                case 3:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 4:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                case 5:
                    interfaceC4866h = (InterfaceC4866h) this.f49816c;
                    C8541r.m11034b(obj);
                    objM6224f = obj;
                    mediaApiResponse = (MediaApiResponse) objM6224f;
                    if (mediaApiResponse != null) {
                        if (mediaApiResponse != null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = null;
                        }
                        aVar = new InterfaceC14525r.a(listM14379m0);
                        this.f49816c = null;
                        this.f49814a = null;
                        this.f49815b = 7;
                        break;
                    } else {
                        if (mediaApiResponse != null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = null;
                        }
                        aVar = new InterfaceC14525r.a(listM14379m0);
                        this.f49816c = null;
                        this.f49814a = null;
                        this.f49815b = 7;
                        break;
                    }
                    return enumC18475a;
                case 6:
                    arrayList = this.f49814a;
                    interfaceC4866h = (InterfaceC4866h) this.f49816c;
                    C8541r.m11034b(obj);
                    aVar = new InterfaceC14525r.c(arrayList);
                    this.f49816c = null;
                    this.f49814a = null;
                    this.f49815b = 7;
                    break;
                case 7:
                    C8541r.m11034b(obj);
                    return Unit.f64582a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {61}, m24906m = "invokeSuspend")
    public static final class C14487m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49819a;

        public C14487m(Continuation<? super C14487m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new C14487m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14487m) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49819a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ReplayInAppViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f49819a = 1;
                if (interfaceC4682h.mo6942I(unit, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14488n extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<? super Boolean>, Object> {
        public C14488n() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14488n(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((C14488n) create(unit, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$1", m24904f = "ReplayInAppViewModel.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class C14489o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC14526s>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49821a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49822b;

        public C14489o() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14489o c14489o = new C14489o(2, continuation);
            c14489o.f49822b = obj;
            return c14489o;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC14526s> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14489o) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49821a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f49822b;
                InterfaceC14526s.c cVar = InterfaceC14526s.c.f49908a;
                this.f49821a = 1;
                if (interfaceC4866h.emit(cVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$2", m24904f = "ReplayInAppViewModel.kt", m24905l = {87}, m24906m = "invokeSuspend")
    public static final class C14490p extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC14526s>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49823a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49824b;

        public C14490p(Continuation<? super C14490p> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14490p c14490p = ReplayInAppViewModel.this.new C14490p(continuation);
            c14490p.f49824b = obj;
            return c14490p;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC14526s> continuation) {
            return ((C14490p) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            Object objPrevious;
            List list;
            boolean zM26521c;
            Attributes attributes;
            Integer year;
            Attributes attributes2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49823a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f49824b;
                List listM14379m0 = null;
                Object obj2 = null;
                listM14379m0 = null;
                if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                    if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                        listM14379m0 = C10075n.m14379m0(errors);
                    }
                    return new InterfaceC14526s.a(listM14379m0);
                }
                MediaEntity[] data = mediaApiResponse.getData();
                List listM14379m1 = data != null ? C10075n.m14379m0(data) : null;
                List list2 = listM14379m1;
                if (list2 == null || list2.isEmpty()) {
                    return new InterfaceC14526s.a(null);
                }
                Meta meta = mediaApiResponse.getMeta();
                Integer latestYear = meta != null ? meta.getLatestYear() : null;
                ListIterator listIterator = listM14379m1.listIterator(listM14379m1.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    attributes2 = ((MediaEntity) objPrevious).getAttributes();
                } while ((attributes2 != null ? attributes2.getYear() : null) == null);
                MediaEntity mediaEntity = (MediaEntity) objPrevious;
                int iIntValue = (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (year = attributes.getYear()) == null) ? 2015 : year.intValue();
                ReplayInAppViewModel replayInAppViewModel = ReplayInAppViewModel.this;
                replayInAppViewModel.firstYearOfListening = iIntValue;
                InterfaceC4871j0 interfaceC4871j0 = replayInAppViewModel._selectedYearStateFlow;
                for (Object obj3 : listM14379m1) {
                    MediaEntity mediaEntity2 = (MediaEntity) obj3;
                    if (C19981l.m26521c(replayInAppViewModel.preselectedYear, "all-time-insights")) {
                        Attributes attributes3 = mediaEntity2.getAttributes();
                        zM26521c = C19981l.m26521c(attributes3 != null ? attributes3.getPeriod() : null, "all-time");
                    } else {
                        Attributes attributes4 = mediaEntity2.getAttributes();
                        zM26521c = C19981l.m26521c(attributes4 != null ? attributes4.getYear() : null, latestYear);
                    }
                    if (zM26521c) {
                        obj2 = obj3;
                        break;
                    }
                }
                this.f49824b = listM14379m1;
                this.f49823a = 1;
                if (interfaceC4871j0.emit(obj2, this) == enumC18475a) {
                    return enumC18475a;
                }
                list = listM14379m1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f49824b;
                C8541r.m11034b(obj);
            }
            return new InterfaceC14526s.d(list);
        }
    }

    public ReplayInAppViewModel(String str, C24589U c24589u, int i10, C19976g c19976g) {
        this(str, (i10 & 2) != 0 ? new C24589U() : c24589u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaEntity prepareMainContentData(MediaEntity data) {
        Relationship relationship;
        Relationship relationship2;
        Relationship relationship3;
        Meta meta;
        ArrayList arrayList;
        Relationship relationship4;
        Meta meta2;
        Relationship relationship5;
        MediaEntity[] entities;
        Views views;
        Meta meta3 = data.getMeta();
        String[] order = (meta3 == null || (views = meta3.getViews()) == null) ? null : views.getOrder();
        if (order != null) {
            for (String str : order) {
                Map<String, Relationship> views2 = data.getViews();
                List listM14379m0 = (views2 == null || (relationship5 = views2.get(str)) == null || (entities = relationship5.getEntities()) == null) ? null : C10075n.m14379m0(entities);
                if (C19981l.m26521c(str, "year-summary-comparison")) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Map<String, Relationship> views3 = data.getViews();
                    Comparison[] comparisonOrder = (views3 == null || (relationship4 = views3.get(str)) == null || (meta2 = relationship4.getMeta()) == null) ? null : meta2.getComparisonOrder();
                    if (comparisonOrder != null) {
                        for (Comparison comparison : comparisonOrder) {
                            if (listM14379m0 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : listM14379m0) {
                                    if (obj instanceof MusicSummaries) {
                                        arrayList4.add(obj);
                                    }
                                }
                                arrayList = new ArrayList();
                                for (Object obj2 : arrayList4) {
                                    if (C19981l.m26521c(((MusicSummaries) obj2).getType(), comparison.getType())) {
                                        arrayList.add(obj2);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                            if (arrayList != null) {
                                ArrayList arrayList5 = new ArrayList();
                                for (Object obj3 : arrayList) {
                                    if (((MusicSummaries) obj3).unwrapEntity().getAttributes() != null) {
                                        arrayList5.add(obj3);
                                    }
                                }
                                if (arrayList5.size() == 2) {
                                    arrayList2.add(comparison);
                                    arrayList3.addAll(arrayList);
                                }
                            }
                        }
                    }
                    Map<String, Relationship> views4 = data.getViews();
                    if (views4 != null && (relationship3 = views4.get(str)) != null && (meta = relationship3.getMeta()) != null) {
                        meta.setComparisonOrder((Comparison[]) arrayList2.toArray(new Comparison[0]));
                    }
                    Map<String, Relationship> views5 = data.getViews();
                    if (views5 != null && (relationship2 = views5.get(str)) != null) {
                        relationship2.setEntities((MediaEntity[]) arrayList3.toArray(new MediaEntity[0]));
                    }
                } else {
                    ArrayList arrayListM18823e = C14524q.m18823e(str, listM14379m0);
                    MediaEntity[] mediaEntityArr = arrayListM18823e != null ? (MediaEntity[]) arrayListM18823e.toArray(new MediaEntity[0]) : null;
                    Map<String, Relationship> views6 = data.getViews();
                    if (views6 != null && (relationship = views6.get(str)) != null) {
                        relationship.setEntities(mediaEntityArr);
                    }
                }
            }
        }
        return data;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShowLoading(InterfaceC24556B0 previousTab, InterfaceC24556B0 currentTab) {
        if ((previousTab instanceof C24619m) && (currentTab instanceof C24586Q0)) {
            return true;
        }
        if ((previousTab instanceof C24586Q0) && (currentTab instanceof C24619m)) {
            return true;
        }
        return !C19981l.m26521c(previousTab != null ? Integer.valueOf(previousTab.getYear()) : null, currentTab != null ? Integer.valueOf(currentTab.getYear()) : null);
    }

    public final InterfaceC4899x0<InterfaceC14508b> getMainContentUiState() {
        return this.mainContentUiState;
    }

    public final InterfaceC4899x0<InterfaceC24556B0> getSelectedTabStateFlow() {
        return this.selectedTabStateFlow;
    }

    public final InterfaceC4899x0<MediaEntity> getSelectedYearStateFlow() {
        return this.selectedYearStateFlow;
    }

    public final InterfaceC4899x0<InterfaceC14525r> getTabBarUiStateFlow() {
        return this.tabBarUiStateFlow;
    }

    public final InterfaceC4899x0<InterfaceC14526s> getYearSelectorUiStateFlow() {
        return this.yearSelectorUiStateFlow;
    }

    public final void onTabSelected(InterfaceC24556B0 tab) {
        C19981l.m26525g(tab, "tab");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14479e(null, tab), 3);
    }

    public final void onYearSelected(MediaEntity year) {
        C19981l.m26525g(year, "year");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14480f(year, this, null), 3);
    }

    public final void reload() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14481g(null), 3);
    }

    public final void reloadMainContent() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14482h(null), 3);
    }

    public ReplayInAppViewModel(String str, C24589U dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.preselectedYear = str;
        this.dataSource = dataSource;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._selectedYearStateFlow = c4901y0M7132a;
        C4875l0 c4875l0M16676f = C12947Q0.m16676f(c4901y0M7132a);
        this.selectedYearStateFlow = c4875l0M16676f;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._selectedTabStateFlow = c4901y0M7132a2;
        C4875l0 c4875l0M16676f2 = C12947Q0.m16676f(c4901y0M7132a2);
        this.selectedTabStateFlow = c4875l0M16676f2;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        C4677c c4677cM6971a2 = C4685k.m6971a(-1, 6, null);
        this.loadMainContent = c4677cM6971a2;
        this.firstYearOfListening = 2015;
        C5496k c5496kM16670H = C12947Q0.m16670H(C12947Q0.m16665C(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C14487m(null)), new C14488n(2, null)), new C14483i(null));
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C4895v0 c4895v0 = InterfaceC4893u0.a.f16419b;
        this.yearSelectorUiStateFlow = C12947Q0.m16667E(c5496kM16670H, c23408aM12808a, c4895v0, InterfaceC14526s.b.f49907a);
        this.tabBarUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4853a0(c4875l0M16676f), new C14484j(null)), C9161c0.m12808a(this), c4895v0, InterfaceC14525r.b.f49904a);
        this.mainContentUiState = C12947Q0.m16667E(C12947Q0.m16670H(new C4853a0(new C4863f0(new C4900y(C12947Q0.m16666D(c4677cM6971a2), new C14476b(null)), c4875l0M16676f2, new C14477c(3, null))), new C14485k(null)), C9161c0.m12808a(this), c4895v0, InterfaceC14508b.c.f49858a);
    }

    public static /* synthetic */ void getMainContentUiState$annotations() {
    }

    public static /* synthetic */ void getTabBarUiStateFlow$annotations() {
    }

    public static /* synthetic */ void getYearSelectorUiStateFlow$annotations() {
    }
}
