package com.apple.android.music.replayinapp;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.C1822a0;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.f0;
import Qj.j0;
import Qj.l0;
import Qj.m0;
import Qj.u0;
import Qj.v0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p456wa.B0;
import p456wa.C6690m;
import p456wa.T;
import p456wa.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001?B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R#\u00105\u001a\b\u0012\u0004\u0012\u0002040!8\u0006¢\u0006\u0012\n\u0004\b5\u0010#\u0012\u0004\b7\u0010\u0012\u001a\u0004\b6\u0010%R#\u00109\u001a\b\u0012\u0004\u0012\u0002080!8\u0006¢\u0006\u0012\n\u0004\b9\u0010#\u0012\u0004\b;\u0010\u0012\u001a\u0004\b:\u0010%R#\u0010<\u001a\b\u0012\u0004\u0012\u00020)0!8\u0006¢\u0006\u0012\n\u0004\b<\u0010#\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010%¨\u0006@"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;", "Landroidx/lifecycle/b0;", "", "preselectedYear", "Lwa/U;", "dataSource", "<init>", "(Ljava/lang/String;Lwa/U;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "year", "", "onYearSelected", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lwa/B0;", "tab", "onTabSelected", "(Lwa/B0;)V", "reload", "()V", "reloadMainContent", "previousTab", "currentTab", "", "shouldShowLoading", "(Lwa/B0;Lwa/B0;)Z", "data", "prepareMainContentData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "Lwa/U;", "LQj/j0;", "_selectedYearStateFlow", "LQj/j0;", "LQj/x0;", "selectedYearStateFlow", "LQj/x0;", "getSelectedYearStateFlow", "()LQj/x0;", "_selectedTabStateFlow", "selectedTabStateFlow", "getSelectedTabStateFlow", "Lcom/apple/android/music/replayinapp/b;", "previousMainUiState", "Lcom/apple/android/music/replayinapp/b;", "Lwa/B0;", "LPj/h;", "loadPage", "LPj/h;", "loadMainContent", "", "firstYearOfListening", "I", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiStateFlow", "getYearSelectorUiStateFlow", "getYearSelectorUiStateFlow$annotations", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiStateFlow", "getTabBarUiStateFlow", "getTabBarUiStateFlow$annotations", "mainContentUiState", "getMainContentUiState", "getMainContentUiState$annotations", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayInAppViewModel extends b0 {
    public static final int $stable = 8;
    private final j0<B0> _selectedTabStateFlow;
    private final j0<MediaEntity> _selectedYearStateFlow;
    private final U dataSource;
    private int firstYearOfListening;
    private final Pj.h<Unit> loadMainContent;
    private final Pj.h<Unit> loadPage;
    private final x0<com.apple.android.music.replayinapp.b> mainContentUiState;
    private final String preselectedYear;
    private com.apple.android.music.replayinapp.b previousMainUiState;
    private B0 previousTab;
    private final x0<B0> selectedTabStateFlow;
    private final x0<MediaEntity> selectedYearStateFlow;
    private final x0<r> tabBarUiStateFlow;
    private final x0<s> yearSelectorUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48426a;

        public a(String str) {
            this.f48426a = str;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new ReplayInAppViewModel(this.f48426a, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$1", f = "ReplayInAppViewModel.kt", l = {BR.hometown}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48427a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48427a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ReplayInAppViewModel.this.loadMainContent;
                Unit unit = Unit.f62964a;
                this.f48427a = 1;
                if (hVar.I(unit, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$2", f = "ReplayInAppViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.q<Unit, B0, Continuation<? super B0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ B0 f48429a;

        @Override // p308oi.q
        public final Object invoke(Unit unit, B0 b10, Continuation<? super B0> continuation) {
            c cVar = new c(3, continuation);
            cVar.f48429a = b10;
            return cVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return this.f48429a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$mainContentUiState$3$1", f = "ReplayInAppViewModel.kt", l = {188, BR.imageWidth, BR.includedLayoutMargins, BR.isCloudIdUniversal}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<InterfaceC1833h<? super com.apple.android.music.replayinapp.b>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B0 f48432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ReplayInAppViewModel f48433d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ReplayInAppViewModel replayInAppViewModel, Continuation continuation, B0 b10) {
            super(2, continuation);
            this.f48432c = b10;
            this.f48433d = replayInAppViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f48433d, continuation, this.f48432c);
            dVar.f48431b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.replayinapp.b> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.replayinapp.ReplayInAppViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onTabSelected$1", f = "ReplayInAppViewModel.kt", l = {BR.isGreyedOut}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48434a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B0 f48436c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, B0 b10) {
            super(2, continuation);
            this.f48436c = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new e(continuation, this.f48436c);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48434a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ReplayInAppViewModel.this._selectedTabStateFlow;
                this.f48434a = 1;
                if (j0Var.emit(this.f48436c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$onYearSelected$1", f = "ReplayInAppViewModel.kt", l = {BR.isExplanationVisible}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ReplayInAppViewModel f48438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48439c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MediaEntity mediaEntity, ReplayInAppViewModel replayInAppViewModel, Continuation continuation) {
            super(2, continuation);
            this.f48438b = replayInAppViewModel;
            this.f48439c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f48439c, this.f48438b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48437a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = this.f48438b._selectedYearStateFlow;
                this.f48437a = 1;
                if (j0Var.emit(this.f48439c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reload$1", f = "ReplayInAppViewModel.kt", l = {BR.isPointerOnTop}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48440a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48440a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ReplayInAppViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48440a = 1;
                if (hVar.I(unit, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$reloadMainContent$1", f = "ReplayInAppViewModel.kt", l = {255}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48442a;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new h(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48442a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ReplayInAppViewModel.this.loadMainContent;
                Unit unit = Unit.f62964a;
                this.f48442a = 1;
                if (hVar.I(unit, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$1", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.q<InterfaceC1833h<? super s>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48446c;

        public i(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super s> interfaceC1833h, Boolean bool, Continuation<? super Unit> continuation) {
            i iVar = ReplayInAppViewModel.this.new i(continuation);
            iVar.f48445b = interfaceC1833h;
            iVar.f48446c = bool;
            return iVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1832g interfaceC1832gC;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48444a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48445b;
                if (((Boolean) this.f48446c).booleanValue()) {
                    ReplayInAppViewModel replayInAppViewModel = ReplayInAppViewModel.this;
                    replayInAppViewModel.dataSource.getClass();
                    m0 m0Var = new m0(new T(2, null));
                    Xj.c cVar = Y.f13596a;
                    interfaceC1832gC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), replayInAppViewModel.new p(null));
                } else {
                    interfaceC1832gC = new m0(new o(2, null));
                }
                this.f48444a = 1;
                if (Q0.q(interfaceC1833h, interfaceC1832gC, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$2", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.q<InterfaceC1833h<? super r>, MediaEntity, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48450c;

        public j(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super r> interfaceC1833h, MediaEntity mediaEntity, Continuation<? super Unit> continuation) {
            j jVar = ReplayInAppViewModel.this.new j(continuation);
            jVar.f48449b = interfaceC1833h;
            jVar.f48450c = mediaEntity;
            return jVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48448a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48449b;
                m0 m0Var = new m0(new l((MediaEntity) this.f48450c, ReplayInAppViewModel.this, null));
                this.f48448a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$special$$inlined$flatMapLatest$3", f = "ReplayInAppViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.q<InterfaceC1833h<? super com.apple.android.music.replayinapp.b>, B0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48453b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48454c;

        public k(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.replayinapp.b> interfaceC1833h, B0 b10, Continuation<? super Unit> continuation) {
            k kVar = ReplayInAppViewModel.this.new k(continuation);
            kVar.f48453b = interfaceC1833h;
            kVar.f48454c = b10;
            return kVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48452a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48453b;
                m0 m0Var = new m0(new d(ReplayInAppViewModel.this, null, (B0) this.f48454c));
                this.f48452a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$tabBarUiStateFlow$1$1", f = "ReplayInAppViewModel.kt", l = {BR.duration, BR.elapsedTimeFormatted, 127, BR.errorMode, BR.explicit, BR.hasOwnerRequestedToFollow, BR.heroImageUrl}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<InterfaceC1833h<? super r>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f48456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f48459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ReplayInAppViewModel f48460e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(MediaEntity mediaEntity, ReplayInAppViewModel replayInAppViewModel, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f48459d = mediaEntity;
            this.f48460e = replayInAppViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.f48459d, this.f48460e, continuation);
            lVar.f48458c = obj;
            return lVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super r> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 602
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.replayinapp.ReplayInAppViewModel.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$1", f = "ReplayInAppViewModel.kt", l = {61}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48461a;

        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ReplayInAppViewModel.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((m) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48461a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ReplayInAppViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48461a = 1;
                if (hVar.I(unit, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$2", f = "ReplayInAppViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Unit, Continuation<? super Boolean>, Object> {
        public n() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((n) create(unit, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            if (v.e().a().isLoggedIn()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j()) {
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

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$1", f = "ReplayInAppViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<InterfaceC1833h<? super s>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48464b;

        public o() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            o oVar = new o(2, continuation);
            oVar.f48464b = obj;
            return oVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super s> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((o) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48463a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f48464b;
                s.c cVar = s.c.f48550a;
                this.f48463a = 1;
                if (interfaceC1833h.emit(cVar, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayInAppViewModel$yearSelectorUiStateFlow$3$2", f = "ReplayInAppViewModel.kt", l = {87}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<MediaApiResponse, Continuation<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48466b;

        public p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = ReplayInAppViewModel.this.new p(continuation);
            pVar.f48466b = obj;
            return pVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super s> continuation) {
            return ((p) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            Object objPrevious;
            List list;
            boolean zC;
            Attributes attributes;
            Integer year;
            Attributes attributes2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48465a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f48466b;
                List listM0 = null;
                Object obj2 = null;
                listM0 = null;
                if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                    if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                        listM0 = p042bi.n.m0(errors);
                    }
                    return new s.a(listM0);
                }
                MediaEntity[] data = mediaApiResponse.getData();
                List listM1 = data != null ? p042bi.n.m0(data) : null;
                List list2 = listM1;
                if (list2 == null || list2.isEmpty()) {
                    return new s.a(null);
                }
                Meta meta = mediaApiResponse.getMeta();
                Integer latestYear = meta != null ? meta.getLatestYear() : null;
                ListIterator listIterator = listM1.listIterator(listM1.size());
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
                j0 j0Var = replayInAppViewModel._selectedYearStateFlow;
                for (Object obj3 : listM1) {
                    MediaEntity mediaEntity2 = (MediaEntity) obj3;
                    if (kotlin.jvm.internal.l.c(replayInAppViewModel.preselectedYear, "all-time-insights")) {
                        Attributes attributes3 = mediaEntity2.getAttributes();
                        zC = kotlin.jvm.internal.l.c(attributes3 != null ? attributes3.getPeriod() : null, "all-time");
                    } else {
                        Attributes attributes4 = mediaEntity2.getAttributes();
                        zC = kotlin.jvm.internal.l.c(attributes4 != null ? attributes4.getYear() : null, latestYear);
                    }
                    if (zC) {
                        obj2 = obj3;
                        break;
                    }
                }
                this.f48466b = listM1;
                this.f48465a = 1;
                if (j0Var.emit(obj2, this) == aVar) {
                    return aVar;
                }
                list = listM1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f48466b;
                p020ai.r.b(obj);
            }
            return new s.d(list);
        }
    }

    public ReplayInAppViewModel(String str, U u9, int i10, C5263g c5263g) {
        this(str, (i10 & 2) != 0 ? new U() : u9);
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
                List listM0 = (views2 == null || (relationship5 = views2.get(str)) == null || (entities = relationship5.getEntities()) == null) ? null : p042bi.n.m0(entities);
                if (kotlin.jvm.internal.l.c(str, "year-summary-comparison")) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Map<String, Relationship> views3 = data.getViews();
                    Comparison[] comparisonOrder = (views3 == null || (relationship4 = views3.get(str)) == null || (meta2 = relationship4.getMeta()) == null) ? null : meta2.getComparisonOrder();
                    if (comparisonOrder != null) {
                        for (Comparison comparison : comparisonOrder) {
                            if (listM0 != null) {
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj : listM0) {
                                    if (obj instanceof MusicSummaries) {
                                        arrayList4.add(obj);
                                    }
                                }
                                arrayList = new ArrayList();
                                for (Object obj2 : arrayList4) {
                                    if (kotlin.jvm.internal.l.c(((MusicSummaries) obj2).getType(), comparison.getType())) {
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
                    ArrayList arrayListE = q.e(str, listM0);
                    MediaEntity[] mediaEntityArr = arrayListE != null ? (MediaEntity[]) arrayListE.toArray(new MediaEntity[0]) : null;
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
    public final boolean shouldShowLoading(B0 previousTab, B0 currentTab) {
        if ((previousTab instanceof C6690m) && (currentTab instanceof p456wa.Q0)) {
            return true;
        }
        if ((previousTab instanceof p456wa.Q0) && (currentTab instanceof C6690m)) {
            return true;
        }
        return !kotlin.jvm.internal.l.c(previousTab != null ? Integer.valueOf(previousTab.getYear()) : null, currentTab != null ? Integer.valueOf(currentTab.getYear()) : null);
    }

    public final x0<com.apple.android.music.replayinapp.b> getMainContentUiState() {
        return this.mainContentUiState;
    }

    public final x0<B0> getSelectedTabStateFlow() {
        return this.selectedTabStateFlow;
    }

    public final x0<MediaEntity> getSelectedYearStateFlow() {
        return this.selectedYearStateFlow;
    }

    public final x0<r> getTabBarUiStateFlow() {
        return this.tabBarUiStateFlow;
    }

    public final x0<s> getYearSelectorUiStateFlow() {
        return this.yearSelectorUiStateFlow;
    }

    public final void onTabSelected(B0 tab) {
        kotlin.jvm.internal.l.g(tab, "tab");
        C1699g.c(c0.a(this), null, null, new e(null, tab), 3);
    }

    public final void onYearSelected(MediaEntity year) {
        kotlin.jvm.internal.l.g(year, "year");
        C1699g.c(c0.a(this), null, null, new f(year, this, null), 3);
    }

    public final void reload() {
        C1699g.c(c0.a(this), null, null, new g(null), 3);
    }

    public final void reloadMainContent() {
        C1699g.c(c0.a(this), null, null, new h(null), 3);
    }

    public ReplayInAppViewModel(String str, U dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.preselectedYear = str;
        this.dataSource = dataSource;
        y0 y0VarA = z0.a(null);
        this._selectedYearStateFlow = y0VarA;
        l0 l0VarF = Q0.f(y0VarA);
        this.selectedYearStateFlow = l0VarF;
        y0 y0VarA2 = z0.a(null);
        this._selectedTabStateFlow = y0VarA2;
        l0 l0VarF2 = Q0.f(y0VarA2);
        this.selectedTabStateFlow = l0VarF2;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        Pj.c cVarA2 = Pj.k.a(-1, 6, null);
        this.loadMainContent = cVarA2;
        this.firstYearOfListening = 2015;
        Rj.k kVarH = Q0.H(Q0.C(new C1849y(Q0.D(cVarA), new m(null)), new n(2, null)), new i(null));
        p413u3.a aVarA = c0.a(this);
        v0 v0Var = u0.a.f16219b;
        this.yearSelectorUiStateFlow = Q0.E(kVarH, aVarA, v0Var, s.b.f48549a);
        this.tabBarUiStateFlow = Q0.E(Q0.H(new C1822a0(l0VarF), new j(null)), c0.a(this), v0Var, r.b.f48546a);
        this.mainContentUiState = Q0.E(Q0.H(new C1822a0(new f0(new C1849y(Q0.D(cVarA2), new b(null)), l0VarF2, new c(3, null))), new k(null)), c0.a(this), v0Var, com.apple.android.music.replayinapp.b.c.f48500a);
    }

    public static /* synthetic */ void getMainContentUiState$annotations() {
    }

    public static /* synthetic */ void getTabBarUiStateFlow$annotations() {
    }

    public static /* synthetic */ void getYearSelectorUiStateFlow$annotations() {
    }
}
