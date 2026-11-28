package com.apple.android.music.concerts;

import Ei.k0;
import J4.C1416j1;
import Nj.C1699g;
import Nj.G;
import Pe.C1817a;
import Pe.C1819c;
import Qj.C1822a0;
import Qj.C1840o;
import Qj.C1841p;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.l0;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sb.B3;
import V.C2534z;
import Ve.C2598a;
import Ve.F;
import Ve.InterfaceC2603f;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p200j8.B;
import p200j8.C;
import p245le.AbstractC5411p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010%R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0&8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150&8\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R#\u0010<\u001a\b\u0012\u0004\u0012\u00020;0&8\u0006¢\u0006\u0012\n\u0004\b<\u0010(\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010*¨\u0006A"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;", "Landroidx/lifecycle/b0;", "Lj8/u;", "dataSource", "<init>", "(Lj8/u;)V", "Lj8/C;", "locationOption", "Lkotlin/Function0;", "", "onSuccess", "updateSelection", "(Lj8/C;Loi/a;)V", "Landroid/location/Location;", "location", "updateNearbyLocation", "(Landroid/location/Location;)V", "fetchNearbyLocation", "()V", "onCleared", "clearRecentLocations", "", "query", "onQueryChanged", "(Ljava/lang/String;)V", "LPe/a;", "locationClient", "getCurrentLocation", "(LPe/a;)V", "initUIStatesFromSharedPreferences", "Lj8/B;", "selectedCoordinate", "updateRecentLocations", "(Lj8/B;)V", "Lj8/u;", "LQj/j0;", "_selectedLocationStateFlow", "LQj/j0;", "LQj/x0;", "selectedLocationStateFlow", "LQj/x0;", "getSelectedLocationStateFlow", "()LQj/x0;", "_nearbyLocationStateFlow", "nearbyLocationStateFlow", "getNearbyLocationStateFlow", "LSb/B3;", "_recentLocationsStateFlow", "recentLocationsStateFlow", "getRecentLocationsStateFlow", "_searchQueryStateFlow", "searchQueryStateFlow", "getSearchQueryStateFlow", "LZj/a;", "recentLocationsMutex", "LZj/a;", "LVe/a;", "cancellationTokenSource", "LVe/a;", "Lcom/apple/android/music/concerts/z;", "searchResultUiStateFlow", "getSearchResultUiStateFlow", "getSearchResultUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubLocationViewModel extends b0 {
    public static final int $stable = 8;
    public static final int RECENT_MAX_SIZE = 20;
    private static final String TAG = "ConcertHubLocationViewModel";
    private static long searchDebounceDuration = 300;
    private final j0<C> _nearbyLocationStateFlow;
    private final j0<B3<C>> _recentLocationsStateFlow;
    private final j0<String> _searchQueryStateFlow;
    private final j0<C> _selectedLocationStateFlow;
    private C2598a cancellationTokenSource;
    private final p200j8.u dataSource;
    private final x0<C> nearbyLocationStateFlow;
    private final Zj.a recentLocationsMutex;
    private final x0<B3<C>> recentLocationsStateFlow;
    private final x0<String> searchQueryStateFlow;
    private final x0<z> searchResultUiStateFlow;
    private final x0<C> selectedLocationStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$clearRecentLocations$1", f = "ConcertHubLocationViewModel.kt", l = {BR.menuItem, BR.heroBGColor, BR.heroImageUrl}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zj.a f42770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConcertHubLocationViewModel f42771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42772c;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0077  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ConcertHubLocationViewModel concertHubLocationViewModel;
            Zj.a aVar;
            p202ja.r rVar;
            Throwable th2;
            Zj.a aVar2;
            j0 j0Var;
            B3 b3M;
            p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42772c;
            p042bi.x xVar = p042bi.x.f36258a;
            try {
                try {
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        concertHubLocationViewModel = ConcertHubLocationViewModel.this;
                        aVar = concertHubLocationViewModel.recentLocationsMutex;
                        this.f42770a = aVar;
                        this.f42771b = concertHubLocationViewModel;
                        this.f42772c = 1;
                        if (aVar.a(this) != aVar3) {
                        }
                        return aVar3;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = this.f42770a;
                            try {
                                p020ai.r.b(obj);
                                Unit unit = Unit.f62964a;
                                aVar2.b(null);
                                return Unit.f62964a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                aVar2.b(null);
                                throw th2;
                            }
                        }
                        ConcertHubLocationViewModel concertHubLocationViewModel2 = this.f42771b;
                        Zj.a aVar4 = this.f42770a;
                        try {
                            p020ai.r.b(obj);
                            concertHubLocationViewModel = concertHubLocationViewModel2;
                            aVar = aVar4;
                            j0Var = concertHubLocationViewModel._recentLocationsStateFlow;
                            b3M = C4.f.m(xVar);
                            this.f42770a = aVar;
                            this.f42771b = null;
                            this.f42772c = 3;
                            if (j0Var.emit(b3M, this) != aVar3) {
                                aVar2 = aVar;
                                Unit unit2 = Unit.f62964a;
                                aVar2.b(null);
                                return Unit.f62964a;
                            }
                            return aVar3;
                        } catch (Throwable th4) {
                            th2 = th4;
                            aVar2 = aVar4;
                            aVar2.b(null);
                            throw th2;
                        }
                    }
                    ConcertHubLocationViewModel concertHubLocationViewModel3 = this.f42771b;
                    Zj.a aVar5 = this.f42770a;
                    p020ai.r.b(obj);
                    concertHubLocationViewModel = concertHubLocationViewModel3;
                    aVar = aVar5;
                    rVar.getClass();
                    if (p202ja.r.i(xVar, this) != aVar3) {
                        j0Var = concertHubLocationViewModel._recentLocationsStateFlow;
                        b3M = C4.f.m(xVar);
                        this.f42770a = aVar;
                        this.f42771b = null;
                        this.f42772c = 3;
                        if (j0Var.emit(b3M, this) != aVar3) {
                            aVar2 = aVar;
                            Unit unit3 = Unit.f62964a;
                            aVar2.b(null);
                            return Unit.f62964a;
                        }
                    }
                    return aVar3;
                } catch (Throwable th5) {
                    th2 = th5;
                    aVar2 = aVar;
                    aVar2.b(null);
                    throw th2;
                }
                rVar = p202ja.r.f60901a;
                this.f42770a = aVar;
                this.f42771b = concertHubLocationViewModel;
                this.f42772c = 2;
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$initUIStatesFromSharedPreferences$1", f = "ConcertHubLocationViewModel.kt", l = {172, BR.hideSchedule, BR.hideSeparatorItemAtPosition, BR.hideTitle}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42774a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0054 A[PHI: r8
          0x0054: PHI (r8v8 java.lang.Object) = (r8v7 java.lang.Object), (r8v0 java.lang.Object) binds: [B:21:0x0051, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L25;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f42774a
                com.apple.android.music.concerts.ConcertHubLocationViewModel r2 = com.apple.android.music.concerts.ConcertHubLocationViewModel.this
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L2c
                if (r1 == r6) goto L28
                if (r1 == r5) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                p020ai.r.b(r8)
                goto L67
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L20:
                p020ai.r.b(r8)
                goto L54
            L24:
                p020ai.r.b(r8)
                goto L49
            L28:
                p020ai.r.b(r8)
                goto L3a
            L2c:
                p020ai.r.b(r8)
                j8.J r8 = p200j8.J.f60277a
                r7.f42774a = r6
                java.lang.Object r8 = r8.h(r7)
                if (r8 != r0) goto L3a
                goto L66
            L3a:
                j8.C r8 = (p200j8.C) r8
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_selectedLocationStateFlow$p(r2)
                r7.f42774a = r5
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto L49
                goto L66
            L49:
                j8.J r8 = p200j8.J.f60277a
                r7.f42774a = r4
                java.lang.Object r8 = r8.g(r7)
                if (r8 != r0) goto L54
                goto L66
            L54:
                java.util.List r8 = (java.util.List) r8
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_recentLocationsStateFlow$p(r2)
                Sb.B3 r8 = C4.f.m(r8)
                r7.f42774a = r3
                java.lang.Object r7 = r1.emit(r8, r7)
                if (r7 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubLocationViewModel.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$onQueryChanged$1", f = "ConcertHubLocationViewModel.kt", l = {BR.itemChecked}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42776a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42778c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f42778c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new d(this.f42778c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42776a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubLocationViewModel.this._searchQueryStateFlow;
                this.f42776a = 1;
                if (j0Var.emit(this.f42778c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$searchResultUiStateFlow$1$1", f = "ConcertHubLocationViewModel.kt", l = {BR.isButtonEnabled, BR.isDarkArtwork, BR.isSelected}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<InterfaceC1833h<? super z>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f42780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f42781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationViewModel f42782d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConcertHubLocationViewModel concertHubLocationViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f42781c = str;
            this.f42782d = concertHubLocationViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f42782d, this.f42781c, continuation);
            eVar.f42780b = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super z> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006d  */
        /* JADX WARN: Code duplicated, block: B:25:0x0070  */
        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        /* JADX WARN: Code duplicated, block: B:28:0x0076  */
        /* JADX WARN: Code duplicated, block: B:34:0x0084 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x0086  */
        /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:71:0x0111  */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        
            if (r3.emit(r4, r22) == r2) goto L74;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x011b, code lost:
        
            if (r3.emit(r1, r22) == r2) goto L74;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 289
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubLocationViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$special$$inlined$flatMapLatest$1", f = "ConcertHubLocationViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<InterfaceC1833h<? super z>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42785c;

        public f(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super z> interfaceC1833h, String str, Continuation<? super Unit> continuation) {
            f fVar = ConcertHubLocationViewModel.this.new f(continuation);
            fVar.f42784b = interfaceC1833h;
            fVar.f42785c = str;
            return fVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42783a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42784b;
                m0 m0Var = new m0(new e(ConcertHubLocationViewModel.this, (String) this.f42785c, null));
                this.f42783a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateNearbyLocation$1", f = "ConcertHubLocationViewModel.kt", l = {100, 100, 102}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public B f42787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Location f42789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationViewModel f42790d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Location location, ConcertHubLocationViewModel concertHubLocationViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f42789c = location;
            this.f42790d = concertHubLocationViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f42789c, this.f42790d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        
            if (r14 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r1.emit(r14, r13) == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f42788b
                r2 = 0
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L26
                if (r1 == r5) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r14)
                goto L73
            L14:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L1c:
                p020ai.r.b(r14)
                goto L5a
            L20:
                j8.B r1 = r13.f42787a
                p020ai.r.b(r14)
                goto L49
            L26:
                p020ai.r.b(r14)
                j8.B r6 = new j8.B
                android.location.Location r14 = r13.f42789c
                double r7 = r14.getLatitude()
                double r9 = r14.getLongitude()
                r12 = 8
                r11 = 0
                r6.<init>(r7, r9, r11, r12)
                j8.J r14 = p200j8.J.f60277a
                r13.f42787a = r6
                r13.f42788b = r5
                java.lang.Object r14 = r14.c(r6, r13)
                if (r14 != r0) goto L48
                goto L72
            L48:
                r1 = r6
            L49:
                j8.C r14 = (p200j8.C) r14
                if (r14 != 0) goto L5c
                j8.J r14 = p200j8.J.f60277a
                r13.f42787a = r2
                r13.f42788b = r4
                java.lang.Object r14 = r14.d(r1, r13)
                if (r14 != r0) goto L5a
                goto L72
            L5a:
                j8.C r14 = (p200j8.C) r14
            L5c:
                com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getTAG$cp()
                java.util.Objects.toString(r14)
                com.apple.android.music.concerts.ConcertHubLocationViewModel r1 = r13.f42790d
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_nearbyLocationStateFlow$p(r1)
                r13.f42787a = r2
                r13.f42788b = r3
                java.lang.Object r13 = r1.emit(r14, r13)
                if (r13 != r0) goto L73
            L72:
                return r0
            L73:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubLocationViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateRecentLocations$1", f = "ConcertHubLocationViewModel.kt", l = {BR.menuItem, BR.horizontalPaddingOverride, BR.imageUrl, BR.includedLayoutMargins, BR.includedLayoutMargins}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f42791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public B f42792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42793c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ B f42795e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(B b10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f42795e = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new h(this.f42795e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00a1 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:19:0x0040, B:32:0x0082, B:33:0x009b, B:35:0x00a1, B:37:0x00ae, B:38:0x00b2), top: B:53:0x0040 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[PHI: r1 r14
          0x00e5: PHI (r1v14 Qj.j0) = (r1v13 Qj.j0), (r1v21 Qj.j0) binds: [B:44:0x00e2, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
          0x00e5: PHI (r14v15 java.lang.Object) = (r14v14 java.lang.Object), (r14v0 java.lang.Object) binds: [B:44:0x00e2, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x00ae A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x009b A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00f3, code lost:
        
            if (r1.emit(r14, r13) == r0) goto L48;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12, types: [Zj.a] */
        /* JADX WARN: Type inference failed for: r1v2, types: [Zj.a] */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubLocationViewModel.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateSelection$1", f = "ConcertHubLocationViewModel.kt", l = {79, 84}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B f42797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationViewModel f42798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C f42799d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f42800e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(B b10, ConcertHubLocationViewModel concertHubLocationViewModel, C c10, p308oi.a<Unit> aVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f42797b = b10;
            this.f42798c = concertHubLocationViewModel;
            this.f42799d = c10;
            this.f42800e = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f42797b, this.f42798c, this.f42799d, this.f42800e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
        
            if (r7.emit(r2, r6) == r0) goto L18;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f42796a
                j8.C r2 = r6.f42799d
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r7)
                goto L61
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                p020ai.r.b(r7)
                goto L2e
            L1e:
                p020ai.r.b(r7)
                j8.J r7 = p200j8.J.f60277a
                r6.f42796a = r4
                j8.B r1 = r6.f42797b
                java.lang.Object r7 = r7.c(r1, r6)
                if (r7 != r0) goto L2e
                goto L60
            L2e:
                j8.C r7 = (p200j8.C) r7
                if (r7 == 0) goto L52
                j8.B r1 = r7.f60244a
                java.lang.String r7 = r7.f60246c
                p202ja.r.j(r1, r7)
                java.lang.String r1 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$getTAG$cp()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "updateLocation(): geocodedLocation displayName = "
                r4.<init>(r5)
                r4.append(r7)
                java.lang.String r7 = r4.toString()
                int r7 = android.util.Log.d(r1, r7)
                Nj.K.c(r7)
            L52:
                com.apple.android.music.concerts.ConcertHubLocationViewModel r7 = r6.f42798c
                Qj.j0 r7 = com.apple.android.music.concerts.ConcertHubLocationViewModel.access$get_selectedLocationStateFlow$p(r7)
                r6.f42796a = r3
                java.lang.Object r7 = r7.emit(r2, r6)
                if (r7 != r0) goto L61
            L60:
                return r0
            L61:
                if (r2 == 0) goto L68
                oi.a<kotlin.Unit> r6 = r6.f42800e
                r6.invoke()
            L68:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubLocationViewModel.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcertHubLocationViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchNearbyLocation$lambda$0(ConcertHubLocationViewModel concertHubLocationViewModel, C1817a c1817a, Location location) {
        if (location != null) {
            concertHubLocationViewModel.updateNearbyLocation(location);
        } else {
            concertHubLocationViewModel.getCurrentLocation(c1817a);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchNearbyLocation$lambda$2(ConcertHubLocationViewModel concertHubLocationViewModel, C1817a c1817a, Exception result) {
        kotlin.jvm.internal.l.g(result, "result");
        result.printStackTrace();
        concertHubLocationViewModel.getCurrentLocation(c1817a);
    }

    private final void getCurrentLocation(C1817a locationClient) {
        C2598a c2598a = this.cancellationTokenSource;
        if (c2598a != null) {
            c2598a.a();
        }
        C2598a c2598a2 = new C2598a();
        this.cancellationTokenSource = c2598a2;
        F fE = locationClient.e(c2598a2.f24185a);
        C1416j1 c1416j1 = new C1416j1(new Aa.a(this, 14));
        fE.getClass();
        fE.g(Ve.m.f24188a, c1416j1);
        fE.d(new J3.G(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCurrentLocation$lambda$3(ConcertHubLocationViewModel concertHubLocationViewModel, Location location) {
        if (location != null) {
            concertHubLocationViewModel.updateNearbyLocation(location);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentLocation$lambda$5(Exception result) {
        kotlin.jvm.internal.l.g(result, "result");
        result.printStackTrace();
    }

    private final void initUIStatesFromSharedPreferences() {
        C1699g.c(c0.a(this), null, null, new c(null), 3);
    }

    private final void updateRecentLocations(B selectedCoordinate) {
        C1699g.c(c0.a(this), null, null, new h(selectedCoordinate, null), 3);
    }

    public final void clearRecentLocations() {
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    public final void fetchNearbyLocation() {
        int i10 = 3;
        Context context = (Context) Oc.c.h().a().f2301a;
        p227ke.a<ke.a.d.c> aVar = C1819c.f15407a;
        final C1817a c1817a = new C1817a(context, null, C1819c.f15407a, ke.a.d.f62857G, new ke.f.a(new k0(9), Looper.getMainLooper()));
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new B5.c(c1817a, i10);
        aVarA.f64449d = 2414;
        F fD = c1817a.d(0, aVarA.a());
        C2.a aVar2 = new C2.a(new C2534z(this, i10, c1817a), 7);
        fD.getClass();
        fD.g(Ve.m.f24188a, aVar2);
        fD.d(new InterfaceC2603f() { // from class: j8.d
            @Override // Ve.InterfaceC2603f
            public final void onFailure(Exception exc) {
                ConcertHubLocationViewModel.fetchNearbyLocation$lambda$2(this.f60292a, c1817a, exc);
            }
        });
    }

    public final x0<C> getNearbyLocationStateFlow() {
        return this.nearbyLocationStateFlow;
    }

    public final x0<B3<C>> getRecentLocationsStateFlow() {
        return this.recentLocationsStateFlow;
    }

    public final x0<String> getSearchQueryStateFlow() {
        return this.searchQueryStateFlow;
    }

    public final x0<z> getSearchResultUiStateFlow() {
        return this.searchResultUiStateFlow;
    }

    public final x0<C> getSelectedLocationStateFlow() {
        return this.selectedLocationStateFlow;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        C2598a c2598a = this.cancellationTokenSource;
        if (c2598a != null) {
            c2598a.a();
        }
        super.onCleared();
    }

    public final void onQueryChanged(String query) {
        kotlin.jvm.internal.l.g(query, "query");
        C1699g.c(c0.a(this), null, null, new d(query, null), 3);
    }

    public final void updateNearbyLocation(Location location) {
        kotlin.jvm.internal.l.g(location, "location");
        location.toString();
        try {
            C1699g.c(c0.a(this), null, null, new g(location, this, null), 3);
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    public final void updateSelection(C locationOption, p308oi.a<Unit> onSuccess) {
        kotlin.jvm.internal.l.g(onSuccess, "onSuccess");
        Objects.toString(locationOption);
        B b10 = locationOption != null ? locationOption.f60244a : null;
        p202ja.r.j(b10, locationOption != null ? locationOption.f60246c : null);
        C1699g.c(c0.a(this), null, null, new i(b10, this, locationOption, onSuccess, null), 3);
        if (b10 == null || locationOption.f60244a.f60242c) {
            return;
        }
        updateRecentLocations(b10);
    }

    public /* synthetic */ ConcertHubLocationViewModel(p200j8.u uVar, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new p200j8.u() : uVar);
    }

    public ConcertHubLocationViewModel(p200j8.u dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.dataSource = dataSource;
        y0 y0VarA = z0.a(null);
        this._selectedLocationStateFlow = y0VarA;
        this.selectedLocationStateFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(null);
        this._nearbyLocationStateFlow = y0VarA2;
        this.nearbyLocationStateFlow = y0VarA2;
        y0 y0VarA3 = z0.a(C4.f.m(p042bi.x.f36258a));
        this._recentLocationsStateFlow = y0VarA3;
        this.recentLocationsStateFlow = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a(null);
        this._searchQueryStateFlow = y0VarA4;
        l0 l0VarF = Q0.f(y0VarA4);
        this.searchQueryStateFlow = l0VarF;
        this.recentLocationsMutex = Zj.d.a();
        initUIStatesFromSharedPreferences();
        C1822a0 c1822a0 = new C1822a0(l0VarF);
        long j10 = searchDebounceDuration;
        InterfaceC1832g interfaceC1832g = c1822a0;
        if (j10 >= 0) {
            this.searchResultUiStateFlow = Q0.E(Q0.H(j10 != 0 ? new E7.l(new C1841p(new C1840o(j10, 0), c1822a0, null)) : interfaceC1832g, new f(null)), c0.a(this), u0.a.f16219b, z.a.f42902a);
            return;
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    public static /* synthetic */ void getSearchResultUiStateFlow$annotations() {
    }
}
