package com.apple.android.music.radio3;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Pj.k;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.H;
import p042bi.y;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/radio3/LiveRadioShowViewModel;", "Landroidx/lifecycle/b0;", "", "parentId", "<init>", "(Ljava/lang/String;)V", "", "delayMs", "", "scheduleRefresh", "(J)V", "", "paramsToAdd", "queryParams", "(Ljava/util/Map;)Ljava/util/Map;", "LPj/h;", "loadPage", "LPj/h;", "LNj/r0;", "refreshJob", "LNj/r0;", "LQj/x0;", "Lcom/apple/android/music/radio3/e;", "scheduleUiStateFlow", "LQj/x0;", "getScheduleUiStateFlow", "()LQj/x0;", "getScheduleUiStateFlow$annotations", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveRadioShowViewModel extends b0 {
    public static final int $stable = 8;
    private final Pj.h<Unit> loadPage;
    private InterfaceC1721r0 refreshJob;
    private final x0<com.apple.android.music.radio3.e> scheduleUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48257a;

        public a(String str) {
            this.f48257a = str;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new LiveRadioShowViewModel(this.f48257a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleRefresh$1", f = "LiveRadioShowViewModel.kt", l = {94, 95}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f48259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LiveRadioShowViewModel f48260c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, LiveRadioShowViewModel liveRadioShowViewModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f48259b = j10;
            this.f48260c = liveRadioShowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f48259b, this.f48260c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r6.I(r1, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f48258a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L3b
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                r5.f48258a = r3
                long r3 = r5.f48259b
                java.lang.Object r6 = Nj.S.b(r3, r5)
                if (r6 != r0) goto L2a
                goto L3a
            L2a:
                com.apple.android.music.radio3.LiveRadioShowViewModel r6 = r5.f48260c
                Pj.h r6 = com.apple.android.music.radio3.LiveRadioShowViewModel.access$getLoadPage$p(r6)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r5.f48258a = r2
                java.lang.Object r5 = r6.I(r1, r5)
                if (r5 != r0) goto L3b
            L3a:
                return r0
            L3b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio3.LiveRadioShowViewModel.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$1", f = "LiveRadioShowViewModel.kt", l = {35}, m = "invokeSuspend")
    public static final class c extends i implements p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48261a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LiveRadioShowViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48261a;
            if (i10 == 0) {
                r.b(obj);
                Pj.h hVar = LiveRadioShowViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48261a = 1;
                if (hVar.I(unit, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$scheduleUiStateFlow$2$1", f = "LiveRadioShowViewModel.kt", l = {40, 45, 65, 80}, m = "invokeSuspend")
    public static final class d extends i implements p<InterfaceC1833h<? super com.apple.android.music.radio3.e>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.radio3.e f48263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ LiveRadioShowViewModel f48267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(LiveRadioShowViewModel liveRadioShowViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f48266d = str;
            this.f48267e = liveRadioShowViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f48267e, this.f48266d, continuation);
            dVar.f48265c = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.radio3.e> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:73:0x0101 A[Catch: Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:15:0x002f, B:27:0x006f, B:29:0x0073, B:31:0x0079, B:33:0x007c, B:35:0x0082, B:39:0x008d, B:41:0x0093, B:43:0x009d, B:45:0x00a3, B:47:0x00ac, B:49:0x00b4, B:51:0x00ba, B:54:0x00c1, B:57:0x00cd, B:58:0x00d0, B:59:0x00d4, B:62:0x00e0, B:71:0x00f0, B:80:0x0114, B:72:0x00f6, B:73:0x0101, B:75:0x0105, B:77:0x010b, B:79:0x0111, B:24:0x0057), top: B:109:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:75:0x0105 A[Catch: Exception -> 0x0035, TryCatch #1 {Exception -> 0x0035, blocks: (B:15:0x002f, B:27:0x006f, B:29:0x0073, B:31:0x0079, B:33:0x007c, B:35:0x0082, B:39:0x008d, B:41:0x0093, B:43:0x009d, B:45:0x00a3, B:47:0x00ac, B:49:0x00b4, B:51:0x00ba, B:54:0x00c1, B:57:0x00cd, B:58:0x00d0, B:59:0x00d4, B:62:0x00e0, B:71:0x00f0, B:80:0x0114, B:72:0x00f6, B:73:0x0101, B:75:0x0105, B:77:0x010b, B:79:0x0111, B:24:0x0057), top: B:109:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:78:0x0110  */
        /* JADX WARN: Code duplicated, block: B:83:0x0121  */
        /* JADX WARN: Code duplicated, block: B:86:0x012a A[Catch: Exception -> 0x0163, TryCatch #2 {Exception -> 0x0163, blocks: (B:12:0x0026, B:84:0x0126, B:86:0x012a, B:88:0x0136, B:90:0x013c, B:96:0x0159, B:97:0x015d, B:99:0x0160, B:93:0x0143), top: B:111:0x0026, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:88:0x0136 A[Catch: Exception -> 0x0163, TryCatch #2 {Exception -> 0x0163, blocks: (B:12:0x0026, B:84:0x0126, B:86:0x012a, B:88:0x0136, B:90:0x013c, B:96:0x0159, B:97:0x015d, B:99:0x0160, B:93:0x0143), top: B:111:0x0026, inners: #0 }] */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x0172, code lost:
        
            if (r4.emit(r2, r18) == r1) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
        
            if (r2.emit(r3, r18) == r1) goto L103;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v5, types: [Qj.h, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v1 */
        /* JADX WARN: Type inference failed for: r4v19 */
        /* JADX WARN: Type inference failed for: r4v2, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r4v20 */
        /* JADX WARN: Type inference failed for: r4v22, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r4v23 */
        /* JADX WARN: Type inference failed for: r4v5 */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 376
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio3.LiveRadioShowViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.LiveRadioShowViewModel$special$$inlined$flatMapLatest$1", f = "LiveRadioShowViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends i implements q<InterfaceC1833h<? super com.apple.android.music.radio3.e>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48271d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ LiveRadioShowViewModel f48272e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(LiveRadioShowViewModel liveRadioShowViewModel, String str, Continuation continuation) {
            super(3, continuation);
            this.f48271d = str;
            this.f48272e = liveRadioShowViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.radio3.e> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            e eVar = new e(this.f48272e, this.f48271d, continuation);
            eVar.f48269b = interfaceC1833h;
            eVar.f48270c = unit;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48268a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48269b;
                m0 m0Var = new m0(new d(this.f48272e, this.f48271d, null));
                this.f48268a = 1;
                if (Q0.q(interfaceC1833h, m0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public LiveRadioShowViewModel(String str) {
        Pj.c cVarA = k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.scheduleUiStateFlow = Q0.E(Q0.H(new C1849y(Q0.D(cVarA), new c(null)), new e(this, str, null)), c0.a(this), u0.a.a(2), com.apple.android.music.radio3.e.b.f48315a);
    }

    private final Map<String, String> queryParams(Map<String, String> paramsToAdd) {
        HashMap mapR = H.r(new Pair("platform", "android"), new Pair("extend[stations]", "editorialArtwork"), new Pair("include[stations]", RadioStation.Relationship.EVENTS), new Pair("art[url]", "c"));
        mapR.putAll(paramsToAdd);
        return mapR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map queryParams$default(LiveRadioShowViewModel liveRadioShowViewModel, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = y.f36259a;
        }
        return liveRadioShowViewModel.queryParams(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleRefresh(long delayMs) {
        InterfaceC1721r0 interfaceC1721r0 = this.refreshJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.refreshJob = C1699g.c(c0.a(this), null, null, new b(delayMs, this, null), 3);
    }

    public final x0<com.apple.android.music.radio3.e> getScheduleUiStateFlow() {
        return this.scheduleUiStateFlow;
    }

    public static /* synthetic */ void getScheduleUiStateFlow$annotations() {
    }
}
