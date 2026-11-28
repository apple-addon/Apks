package com.apple.android.music.concerts;

import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;", "Landroidx/lifecycle/b0;", "", "containerId", "", "queryParams", "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V", "Lj8/u;", "LPj/h;", "", "loadShelves", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/concerts/x;", "shelvesUiStateFlow", "LQj/x0;", "getShelvesUiStateFlow", "()LQj/x0;", "getShelvesUiStateFlow$annotations", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubRoomViewModel extends b0 {
    public static final int $stable = 8;
    private final p200j8.u dataSource;
    private final Pj.h<Unit> loadShelves;
    private final x0<x> shelvesUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42813a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f42814b;

        public a(String str, Map<String, String> queryParams) {
            kotlin.jvm.internal.l.g(queryParams, "queryParams");
            this.f42813a = str;
            this.f42814b = queryParams;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new ConcertHubRoomViewModel(this.f42813a, this.f42814b, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$1", f = "ConcertHubRoomViewModel.kt", l = {30}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42815a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubRoomViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42815a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ConcertHubRoomViewModel.this.loadShelves;
                Unit unit = Unit.f62964a;
                this.f42815a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$2$1", f = "ConcertHubRoomViewModel.kt", l = {35, 48, 51, 85}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<InterfaceC1833h<? super x>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ConcertHubRoomViewModel f42820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Map<String, String> f42821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConcertHubRoomViewModel concertHubRoomViewModel, String str, Map map, Continuation continuation) {
            super(2, continuation);
            this.f42819c = str;
            this.f42820d = concertHubRoomViewModel;
            this.f42821e = map;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f42820d, this.f42819c, this.f42821e, continuation);
            cVar.f42818b = obj;
            return cVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super x> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x007c  */
        /* JADX WARN: Code duplicated, block: B:63:0x00e7 A[Catch: all -> 0x00fc, CancellationException -> 0x010f, TryCatch #2 {CancellationException -> 0x010f, all -> 0x00fc, blocks: (B:12:0x0022, B:29:0x007e, B:31:0x0082, B:33:0x0088, B:35:0x008b, B:37:0x0091, B:39:0x0097, B:41:0x009d, B:43:0x00a3, B:45:0x00a9, B:48:0x00b1, B:52:0x00b7, B:55:0x00be, B:57:0x00c7, B:59:0x00d1, B:60:0x00d9, B:61:0x00db, B:62:0x00e1, B:63:0x00e7, B:65:0x00eb, B:67:0x00f1, B:69:0x00f7, B:15:0x002a, B:26:0x0058, B:23:0x004c), top: B:79:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:65:0x00eb A[Catch: all -> 0x00fc, CancellationException -> 0x010f, TryCatch #2 {CancellationException -> 0x010f, all -> 0x00fc, blocks: (B:12:0x0022, B:29:0x007e, B:31:0x0082, B:33:0x0088, B:35:0x008b, B:37:0x0091, B:39:0x0097, B:41:0x009d, B:43:0x00a3, B:45:0x00a9, B:48:0x00b1, B:52:0x00b7, B:55:0x00be, B:57:0x00c7, B:59:0x00d1, B:60:0x00d9, B:61:0x00db, B:62:0x00e1, B:63:0x00e7, B:65:0x00eb, B:67:0x00f1, B:69:0x00f7, B:15:0x002a, B:26:0x0058, B:23:0x004c), top: B:79:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:68:0x00f6  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        
            if (r2.emit(r13, r12) == r1) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0109, code lost:
        
            if (r2.emit(r13, r12) == r1) goto L74;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [Qj.h] */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v15 */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubRoomViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$special$$inlined$flatMapLatest$1", f = "ConcertHubRoomViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.q<InterfaceC1833h<? super x>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f42825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ConcertHubRoomViewModel f42826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Map f42827f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ConcertHubRoomViewModel concertHubRoomViewModel, String str, Map map, Continuation continuation) {
            super(3, continuation);
            this.f42825d = str;
            this.f42826e = concertHubRoomViewModel;
            this.f42827f = map;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super x> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            Map map = this.f42827f;
            d dVar = new d(this.f42826e, this.f42825d, map, continuation);
            dVar.f42823b = interfaceC1833h;
            dVar.f42824c = unit;
            return dVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42822a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42823b;
                m0 m0Var = new m0(new c(this.f42826e, this.f42825d, this.f42827f, null));
                this.f42822a = 1;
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

    public /* synthetic */ ConcertHubRoomViewModel(String str, Map map, p200j8.u uVar, int i10, C5263g c5263g) {
        this(str, map, (i10 & 4) != 0 ? new p200j8.u() : uVar);
    }

    public final x0<x> getShelvesUiStateFlow() {
        return this.shelvesUiStateFlow;
    }

    public ConcertHubRoomViewModel(String str, Map<String, String> queryParams, p200j8.u dataSource) {
        kotlin.jvm.internal.l.g(queryParams, "queryParams");
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.dataSource = dataSource;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadShelves = cVarA;
        this.shelvesUiStateFlow = Q0.E(Q0.H(new C1849y(Q0.D(cVarA), new b(null)), new d(this, str, queryParams, null)), c0.a(this), u0.a.a(2), x.b.f42893a);
    }

    public static /* synthetic */ void getShelvesUiStateFlow$annotations() {
    }
}
