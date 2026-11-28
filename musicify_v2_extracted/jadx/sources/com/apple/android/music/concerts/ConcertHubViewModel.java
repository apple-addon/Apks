package com.apple.android.music.concerts;

import Ba.a0;
import Ba.d0;
import Ei.k0;
import J3.C1336f;
import J4.J0;
import J4.K;
import Nj.C1699g;
import Nj.G;
import Pe.C1817a;
import Pe.C1819c;
import Qj.C1830e0;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.l0;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Ve.C2598a;
import Ve.F;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p200j8.A;
import p200j8.B;
import p200j8.C;
import p200j8.J;
import p245le.AbstractC5411p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u0006H\u0003¢\u0006\u0004\b%\u0010\bJ\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J3\u00108\u001a\u0002072\f\u00103\u001a\b\u0012\u0004\u0012\u00020 022\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000205\u0018\u000104H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010D\u001a\u0002072\u0006\u0010C\u001a\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bD\u0010FR\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150>8\u0006¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010BR \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010=R#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190>8\u0006¢\u0006\f\n\u0004\bK\u0010@\u001a\u0004\bL\u0010BR\"\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010=R%\u0010O\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020>8\u0006¢\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010BR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u0002070Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010=R\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006¢\u0006\f\n\u0004\bW\u0010@\u001a\u0004\bX\u0010BR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R#\u0010`\u001a\b\u0012\u0004\u0012\u00020_0>8\u0006¢\u0006\u0012\n\u0004\b`\u0010@\u0012\u0004\bb\u0010\b\u001a\u0004\ba\u0010B¨\u0006e"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubViewModel;", "Landroidx/lifecycle/b0;", "Lj8/u;", "dataSource", "<init>", "(Lj8/u;)V", "", "showGenresBottomSheet", "()V", "dismissGenresBottomSheet", "Landroid/content/Context;", "context", "initUIStates", "(Landroid/content/Context;)V", "onCleared", "Lj8/C;", "newNearbyLocation", "dismissLocationTooltip", "(Lj8/C;)V", "locationOption", "updateSelectedLocation", "Lj8/x;", "dateRange", "updateDates", "(Lj8/x;)V", "", "Lj8/A;", "genres", "updateGenres", "(Ljava/util/Set;)V", "removeFilters", "reloadShelves", "", "getDateRangeParam", "()Ljava/lang/String;", "getGenresParam", "checkLocationPermissionState", "initShowTooltip", "LPe/a;", "locationClient", "getCurrentLocation", "(LPe/a;)V", "Landroid/location/Location;", "nearbyLocation", "updateShowTooltip", "(Landroid/location/Location;)V", "Lj8/B;", "prevNearbyCoordinate", "determineShowTooltip", "(Lj8/C;Lj8/B;)V", "", "order", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "containers", "", "hasConcerts", "([Ljava/lang/String;Ljava/util/Map;)Z", "Lj8/u;", "LQj/j0;", "_selectedLocationStateFlow", "LQj/j0;", "LQj/x0;", "selectedLocationStateFlow", "LQj/x0;", "getSelectedLocationStateFlow", "()LQj/x0;", "value", "isLocationHydrated", "Z", "()Z", "_selectedDateRangeStateFlow", "selectedDateRangeStateFlow", "getSelectedDateRangeStateFlow", "_selectedGenresStateFlow", "selectedGenresStateFlow", "getSelectedGenresStateFlow", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "_allGenres", "allGenres", "getAllGenres", "Lz0/t0;", "showDateBottomSheetState", "Lz0/t0;", "getShowDateBottomSheetState", "()Lz0/t0;", "_showToolTipStateFlow", "showTooltipStateFlow", "getShowTooltipStateFlow", "LVe/a;", "cancellationTokenSource", "LVe/a;", "LPj/h;", "loadShelves", "LPj/h;", "Lcom/apple/android/music/concerts/y;", "shelvesUiStateFlow", "getShelvesUiStateFlow", "getShelvesUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "ConcertHubViewModel";
    private final j0<MediaEntity[]> _allGenres;
    private final j0<p200j8.x> _selectedDateRangeStateFlow;
    private final j0<Set<A>> _selectedGenresStateFlow;
    private final j0<C> _selectedLocationStateFlow;
    private final j0<C> _showToolTipStateFlow;
    private final x0<MediaEntity[]> allGenres;
    private C2598a cancellationTokenSource;
    private final p200j8.u dataSource;
    private boolean isLocationHydrated;
    private final Pj.h<Unit> loadShelves;
    private final x0<p200j8.x> selectedDateRangeStateFlow;
    private final x0<Set<A>> selectedGenresStateFlow;
    private final x0<C> selectedLocationStateFlow;
    private final x0<y> shelvesUiStateFlow;
    private final InterfaceC7000t0<Boolean> showDateBottomSheetState;
    private final x0<C> showTooltipStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$determineShowTooltip$1", f = "ConcertHubViewModel.kt", l = {BR.labelColor, BR.likeCount}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f42829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ConcertHubViewModel f42830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C f42831d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10, ConcertHubViewModel concertHubViewModel, C c10, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f42829b = z10;
            this.f42830c = concertHubViewModel;
            this.f42831d = c10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f42829b, this.f42830c, this.f42831d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.emit(r4.f42831d, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r5.emit(null, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        
            return r0;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f42828a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L19
                if (r1 == r3) goto L15
                if (r1 != r2) goto Ld
                goto L15
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                goto L3f
            L19:
                p020ai.r.b(r5)
                com.apple.android.music.concerts.ConcertHubViewModel r5 = r4.f42830c
                boolean r1 = r4.f42829b
                if (r1 == 0) goto L31
                Qj.j0 r5 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_showToolTipStateFlow$p(r5)
                r4.f42828a = r3
                j8.C r1 = r4.f42831d
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L3f
                goto L3e
            L31:
                Qj.j0 r5 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_showToolTipStateFlow$p(r5)
                r4.f42828a = r2
                r1 = 0
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L3f
            L3e:
                return r0
            L3f:
                com.apple.android.music.concerts.ConcertHubViewModel.access$getTAG$cp()
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$dismissGenresBottomSheet$1", f = "ConcertHubViewModel.kt", l = {81}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42832a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42832a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubViewModel.this._allGenres;
                this.f42832a = 1;
                if (j0Var.emit(null, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$dismissLocationTooltip$1", f = "ConcertHubViewModel.kt", l = {BR.margin}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42834a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42834a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubViewModel.this._showToolTipStateFlow;
                this.f42834a = 1;
                if (j0Var.emit(null, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$initUIStates$1", f = "ConcertHubViewModel.kt", l = {BR.hideSeparatorItemAtPosition, BR.hideTitle}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42836a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r1.emit((p200j8.C) r6, r5) == r0) goto L15;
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
                int r1 = r5.f42836a
                com.apple.android.music.concerts.ConcertHubViewModel r2 = com.apple.android.music.concerts.ConcertHubViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L3b
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                j8.J r6 = p200j8.J.f60277a
                r5.f42836a = r4
                java.lang.Object r6 = r6.h(r5)
                if (r6 != r0) goto L2c
                goto L3a
            L2c:
                j8.C r6 = (p200j8.C) r6
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_selectedLocationStateFlow$p(r2)
                r5.f42836a = r3
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L3b
            L3a:
                return r0
            L3b:
                com.apple.android.music.concerts.ConcertHubViewModel.access$setLocationHydrated$p(r2, r4)
                com.apple.android.music.concerts.ConcertHubViewModel.access$initShowTooltip(r2)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$reloadShelves$1", f = "ConcertHubViewModel.kt", l = {319}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42838a;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42838a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ConcertHubViewModel.this.loadShelves;
                Unit unit = Unit.f62964a;
                this.f42838a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$removeFilters$1", f = "ConcertHubViewModel.kt", l = {BR.onHeaderClickListener, BR.outOfSync}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42840a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L15;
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
                int r1 = r5.f42840a
                com.apple.android.music.concerts.ConcertHubViewModel r2 = com.apple.android.music.concerts.ConcertHubViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L3e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2f
            L1e:
                p020ai.r.b(r6)
                Qj.j0 r6 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_selectedDateRangeStateFlow$p(r2)
                r5.f42840a = r4
                r1 = 0
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L2f
                goto L3d
            L2f:
                Qj.j0 r6 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_selectedGenresStateFlow$p(r2)
                bi.z r1 = p042bi.z.f36260a
                r5.f42840a = r3
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L3e
            L3d:
                return r0
            L3e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$1", f = "ConcertHubViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.s<Unit, C, p200j8.x, Set<? extends A>, Continuation<? super p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ C f42842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ p200j8.x f42843b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Set f42844c;

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return new p020ai.u(this.f42842a, this.f42843b, this.f42844c);
        }

        @Override // p308oi.s
        public final Object k(Unit unit, C c10, p200j8.x xVar, Set<? extends A> set, Continuation<? super p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>>> continuation) {
            h hVar = new h(5, continuation);
            hVar.f42842a = c10;
            hVar.f42843b = xVar;
            hVar.f42844c = set;
            return hVar.invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$2", f = "ConcertHubViewModel.kt", l = {97}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<InterfaceC1833h<? super p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42845a;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new i(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>>> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42845a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ConcertHubViewModel.this.loadShelves;
                Unit unit = Unit.f62964a;
                this.f42845a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$3$1", f = "ConcertHubViewModel.kt", l = {107, 108, 113, 126, BR.height}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<InterfaceC1833h<? super y>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f42847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f42848b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set f42849c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f42850d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f42851e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p020ai.u<C, p200j8.x, Set<A>> f42852f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ ConcertHubViewModel f42853g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(p020ai.u<C, p200j8.x, ? extends Set<A>> uVar, ConcertHubViewModel concertHubViewModel, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f42852f = uVar;
            this.f42853g = concertHubViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            j jVar = new j(this.f42852f, this.f42853g, continuation);
            jVar.f42851e = obj;
            return jVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super y> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0084  */
        /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:34:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f0 A[LOOP:1: B:36:0x00ea->B:38:0x00f0, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:42:0x0133 A[PHI: r3 r6 r7 r10
          0x0133: PHI (r3v6 java.util.Set<j8.A>) = (r3v5 java.util.Set<j8.A>), (r3v16 java.util.Set<j8.A>) binds: [B:40:0x012f, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x0133: PHI (r6v4 java.lang.Object) = (r6v3 java.lang.Object), (r6v12 java.lang.Object) binds: [B:40:0x012f, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x0133: PHI (r7v5 j8.x) = (r7v4 j8.x), (r7v13 j8.x) binds: [B:40:0x012f, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]
          0x0133: PHI (r10v5 Qj.h) = (r10v4 Qj.h), (r10v8 Qj.h) binds: [B:40:0x012f, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:44:0x0137  */
        /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
        /* JADX WARN: Code duplicated, block: B:85:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c2  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
        
            if (r3.emit(r1, r19) == r2) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x01d2, code lost:
        
            if (r10.emit(r1, r19) == r2) goto L92;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 472
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$showGenresBottomSheet$1", f = "ConcertHubViewModel.kt", l = {75, 75}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f42854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f42855b;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new k(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((k) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f42855b
                r2 = 0
                r3 = 1
                r4 = 2
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r6)
                goto L4e
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                Qj.j0 r1 = r5.f42854a
                p020ai.r.b(r6)
                goto L43
            L1f:
                p020ai.r.b(r6)
                com.apple.android.music.concerts.ConcertHubViewModel r6 = com.apple.android.music.concerts.ConcertHubViewModel.this
                Qj.j0 r1 = com.apple.android.music.concerts.ConcertHubViewModel.access$get_allGenres$p(r6)
                j8.u r6 = com.apple.android.music.concerts.ConcertHubViewModel.access$getDataSource$p(r6)
                r5.f42854a = r1
                r5.f42855b = r3
                r6.getClass()
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                j8.m r3 = new j8.m
                r3.<init>(r4, r2)
                java.lang.Object r6 = Nj.C1699g.f(r6, r3, r5)
                if (r6 != r0) goto L43
                goto L4d
            L43:
                r5.f42854a = r2
                r5.f42855b = r4
                java.lang.Object r5 = r1.emit(r6, r5)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$special$$inlined$flatMapLatest$1", f = "ConcertHubViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.q<InterfaceC1833h<? super y>, p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42859c;

        public l(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super y> interfaceC1833h, p020ai.u<? extends C, ? extends p200j8.x, ? extends Set<? extends A>> uVar, Continuation<? super Unit> continuation) {
            l lVar = ConcertHubViewModel.this.new l(continuation);
            lVar.f42858b = interfaceC1833h;
            lVar.f42859c = uVar;
            return lVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42857a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42858b;
                m0 m0Var = new m0(new j((p020ai.u) this.f42859c, ConcertHubViewModel.this, null));
                this.f42857a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$updateDates$1", f = "ConcertHubViewModel.kt", l = {BR.needsInputCode}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42861a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p200j8.x f42863c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p200j8.x xVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f42863c = xVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new m(this.f42863c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42861a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubViewModel.this._selectedDateRangeStateFlow;
                this.f42861a = 1;
                if (j0Var.emit(this.f42863c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$updateGenres$1", f = "ConcertHubViewModel.kt", l = {BR.nrPlayShareParticipants}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42864a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Set<A> f42866c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Set<A> set, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f42866c = set;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new n(this.f42866c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42864a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubViewModel.this._selectedGenresStateFlow;
                Collection collection = this.f42866c;
                if (collection == null) {
                    collection = p042bi.z.f36260a;
                }
                this.f42864a = 1;
                if (j0Var.emit(collection, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$updateSelectedLocation$1", f = "ConcertHubViewModel.kt", l = {BR.minHeightCollapsingToolbar}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42867a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C f42869c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(C c10, Continuation<? super o> continuation) {
            super(2, continuation);
            this.f42869c = c10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new o(this.f42869c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42867a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                j0 j0Var = ConcertHubViewModel.this._selectedLocationStateFlow;
                this.f42867a = 1;
                if (j0Var.emit(this.f42869c, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertHubViewModel$updateShowTooltip$1", f = "ConcertHubViewModel.kt", l = {BR.isPageHeader, BR.isPageHeader, BR.isPlayerVisible, BR.isPlaying, BR.isSelected}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f42870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f42871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f42872c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Location f42873d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ConcertHubViewModel f42874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Location location, ConcertHubViewModel concertHubViewModel, Continuation<? super p> continuation) {
            super(2, continuation);
            this.f42873d = location;
            this.f42874e = concertHubViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new p(this.f42873d, this.f42874e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00a7 A[PHI: r2 r5
          0x00a7: PHI (r2v11 j8.C) = (r2v8 j8.C), (r2v18 j8.C) binds: [B:26:0x00a4, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]
          0x00a7: PHI (r5v3 java.lang.Object) = (r5v2 java.lang.Object), (r5v7 java.lang.Object) binds: [B:26:0x00a4, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00bc A[PHI: r2 r4 r5
          0x00bc: PHI (r2v12 j8.C) = (r2v11 j8.C), (r2v20 j8.C) binds: [B:29:0x00b9, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
          0x00bc: PHI (r4v2 java.lang.Object) = (r4v1 java.lang.Object), (r4v7 java.lang.Object) binds: [B:29:0x00b9, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
          0x00bc: PHI (r5v6 boolean) = (r5v5 boolean), (r5v8 boolean) binds: [B:29:0x00b9, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00c2 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
        /* JADX WARN: Code duplicated, block: B:45:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0084, code lost:
        
            if (r2 == r1) goto L41;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 252
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.concerts.ConcertHubViewModel.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcertHubViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void checkLocationPermissionState(Context context) {
        C4153i.f51285a.getClass();
        kotlin.jvm.internal.l.g(context, "context");
        if (p235l2.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return;
        }
        p202ja.r.h(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void determineShowTooltip(C nearbyLocation, B prevNearbyCoordinate) {
        J j10 = J.f60277a;
        B nearby = nearbyLocation.f60244a;
        j10.getClass();
        kotlin.jvm.internal.l.g(prevNearbyCoordinate, "target");
        kotlin.jvm.internal.l.g(nearby, "nearby");
        float[] fArr = new float[1];
        Location.distanceBetween(prevNearbyCoordinate.f60240a, prevNearbyCoordinate.f60241b, nearby.f60240a, nearby.f60241b, fArr);
        boolean z10 = ((double) fArr[0]) * 6.21371E-4d >= 100.0d;
        Log.d(J.f60278b, "isFarAway = " + z10);
        C1699g.c(c0.a(this), null, null, new b(z10, this, nearbyLocation, null), 3);
    }

    private final void getCurrentLocation(C1817a locationClient) {
        C2598a c2598a = this.cancellationTokenSource;
        if (c2598a != null) {
            c2598a.a();
        }
        C2598a c2598a2 = new C2598a();
        this.cancellationTokenSource = c2598a2;
        F fE = locationClient.e(c2598a2.f24185a);
        Fd.b bVar = new Fd.b(new a0(this, 9), 8);
        fE.getClass();
        fE.g(Ve.m.f24188a, bVar);
        fE.d(new C1336f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCurrentLocation$lambda$4(ConcertHubViewModel concertHubViewModel, Location location) {
        if (location != null) {
            concertHubViewModel.updateShowTooltip(location);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentLocation$lambda$6(Exception result) {
        kotlin.jvm.internal.l.g(result, "result");
        result.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasConcerts(String[] order, Map<String, Relationship> containers) {
        Relationship relationship;
        for (String str : order) {
            MediaEntity[] entities = (containers == null || (relationship = containers.get(str)) == null) ? null : relationship.getEntities();
            if (entities != null && entities.length != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initShowTooltip() {
        int i10 = 3;
        Context context = (Context) Oc.c.h().a().f2301a;
        p227ke.a<ke.a.d.c> aVar = C1819c.f15407a;
        C1817a c1817a = new C1817a(context, null, C1819c.f15407a, ke.a.d.f62857G, new ke.f.a(new k0(9), Looper.getMainLooper()));
        AbstractC5411p.a aVarA = AbstractC5411p.a();
        aVarA.f64446a = new B5.c(c1817a, i10);
        aVarA.f64449d = 2414;
        F fD = c1817a.d(0, aVarA.a());
        K k10 = new K(new d0(this, 4, c1817a), i10);
        fD.getClass();
        fD.g(Ve.m.f24188a, k10);
        fD.d(new J0(this, c1817a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initShowTooltip$lambda$1(ConcertHubViewModel concertHubViewModel, C1817a c1817a, Location location) {
        if (location != null) {
            concertHubViewModel.updateShowTooltip(location);
        } else {
            concertHubViewModel.getCurrentLocation(c1817a);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initShowTooltip$lambda$3(ConcertHubViewModel concertHubViewModel, C1817a c1817a, Exception result) {
        kotlin.jvm.internal.l.g(result, "result");
        result.printStackTrace();
        concertHubViewModel.getCurrentLocation(c1817a);
    }

    private final void updateShowTooltip(Location nearbyLocation) {
        Objects.toString(nearbyLocation);
        try {
            C1699g.c(c0.a(this), null, null, new p(nearbyLocation, this, null), 3);
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    public final void dismissGenresBottomSheet() {
        C1699g.c(c0.a(this), null, null, new c(null), 3);
    }

    public final void dismissLocationTooltip(C newNearbyLocation) {
        kotlin.jvm.internal.l.g(newNearbyLocation, "newNearbyLocation");
        newNearbyLocation.toString();
        p202ja.r.h(newNearbyLocation.f60244a, newNearbyLocation.f60246c);
        C1699g.c(c0.a(this), null, null, new d(null), 3);
    }

    public final x0<MediaEntity[]> getAllGenres() {
        return this.allGenres;
    }

    public final String getDateRangeParam() {
        Pair<String, String> pair;
        p200j8.x value = this.selectedDateRangeStateFlow.getValue();
        if (value == null || (pair = value.f60357d) == null) {
            return null;
        }
        return ((Object) pair.getFirst()) + ".." + ((Object) pair.getSecond());
    }

    public final String getGenresParam() {
        Set<A> value = this.selectedGenresStateFlow.getValue();
        ArrayList arrayList = new ArrayList(p042bi.p.A(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((A) it.next()).f60238a);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return p042bi.v.j0(arrayList, ",", null, null, null, 62);
    }

    public final x0<p200j8.x> getSelectedDateRangeStateFlow() {
        return this.selectedDateRangeStateFlow;
    }

    public final x0<Set<A>> getSelectedGenresStateFlow() {
        return this.selectedGenresStateFlow;
    }

    public final x0<C> getSelectedLocationStateFlow() {
        return this.selectedLocationStateFlow;
    }

    public final x0<y> getShelvesUiStateFlow() {
        return this.shelvesUiStateFlow;
    }

    public final InterfaceC7000t0<Boolean> getShowDateBottomSheetState() {
        return this.showDateBottomSheetState;
    }

    public final x0<C> getShowTooltipStateFlow() {
        return this.showTooltipStateFlow;
    }

    public final void initUIStates(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        checkLocationPermissionState(context);
        C1699g.c(c0.a(this), null, null, new e(null), 3);
    }

    /* JADX INFO: renamed from: isLocationHydrated, reason: from getter */
    public final boolean getIsLocationHydrated() {
        return this.isLocationHydrated;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        C2598a c2598a = this.cancellationTokenSource;
        if (c2598a != null) {
            c2598a.a();
        }
        super.onCleared();
    }

    public final void reloadShelves() {
        C1699g.c(c0.a(this), null, null, new f(null), 3);
    }

    public final void removeFilters() {
        C1699g.c(c0.a(this), null, null, new g(null), 3);
    }

    public final void showGenresBottomSheet() {
        C1699g.c(c0.a(this), null, null, new k(null), 3);
    }

    public final void updateDates(p200j8.x dateRange) {
        Objects.toString(dateRange);
        C1699g.c(c0.a(this), null, null, new m(dateRange, null), 3);
    }

    public final void updateGenres(Set<A> genres) {
        Objects.toString(genres);
        C1699g.c(c0.a(this), null, null, new n(genres, null), 3);
    }

    public final void updateSelectedLocation(C locationOption) {
        kotlin.jvm.internal.l.g(locationOption, "locationOption");
        locationOption.toString();
        p202ja.r.j(locationOption.f60244a, locationOption.f60246c);
        C1699g.c(c0.a(this), null, null, new o(locationOption, null), 3);
    }

    public /* synthetic */ ConcertHubViewModel(p200j8.u uVar, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new p200j8.u() : uVar);
    }

    public ConcertHubViewModel(p200j8.u dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.dataSource = dataSource;
        y0 y0VarA = z0.a(null);
        this._selectedLocationStateFlow = y0VarA;
        l0 l0VarF = Q0.f(y0VarA);
        this.selectedLocationStateFlow = l0VarF;
        y0 y0VarA2 = z0.a(null);
        this._selectedDateRangeStateFlow = y0VarA2;
        l0 l0VarF2 = Q0.f(y0VarA2);
        this.selectedDateRangeStateFlow = l0VarF2;
        y0 y0VarA3 = z0.a(p042bi.z.f36260a);
        this._selectedGenresStateFlow = y0VarA3;
        l0 l0VarF3 = Q0.f(y0VarA3);
        this.selectedGenresStateFlow = l0VarF3;
        y0 y0VarA4 = z0.a(null);
        this._allGenres = y0VarA4;
        this.allGenres = Q0.f(y0VarA4);
        this.showDateBottomSheetState = C4.f.h(Boolean.FALSE);
        y0 y0VarA5 = z0.a(null);
        this._showToolTipStateFlow = y0VarA5;
        this.showTooltipStateFlow = y0VarA5;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadShelves = cVarA;
        this.shelvesUiStateFlow = Q0.E(Q0.H(new C1849y(new C1830e0(new InterfaceC1832g[]{Q0.D(cVarA), l0VarF, l0VarF2, l0VarF3}, new h(5, null)), new i(null)), new l(null)), c0.a(this), u0.a.f16219b, y.d.f42898a);
    }

    public static /* synthetic */ void getShelvesUiStateFlow$annotations() {
    }
}
