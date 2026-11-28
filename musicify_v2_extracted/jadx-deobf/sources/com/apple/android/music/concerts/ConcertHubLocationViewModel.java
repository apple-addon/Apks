package com.apple.android.music.concerts;

import ai.C8541r;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.concerts.ConcertHubLocationViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ke.AbstractC19925f;
import ke.C19920a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p027B5.C0242c;
import p035Bd.C0354c;
import p046C2.C0475a;
import p048C4.C0558f;
import p095E7.C1015l;
import p106Ei.C1151k0;
import p195J3.C2456G;
import p196J4.C2724j1;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p329Pe.C4617a;
import p329Pe.C4619c;
import p355Qj.C4853a0;
import p355Qj.C4875l0;
import p355Qj.C4877m0;
import p355Qj.C4880o;
import p355Qj.C4882p;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p389Sb.C5833B3;
import p437V.C6954z;
import p452Ve.C7190F;
import p452Ve.C7191a;
import p452Ve.C7203m;
import p452Ve.InterfaceC7196f;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p537Zj.C8349d;
import p537Zj.InterfaceC8346a;
import p710j8.C19328B;
import p710j8.C19329C;
import p710j8.C19336J;
import p710j8.C19356s;
import p710j8.C19358u;
import p710j8.EnumC19337K;
import p712ja.C19458r;
import p732k9.C19870k;
import p732k9.C19871l;
import p732k9.C19872m;
import p750le.AbstractC20376p;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010%R#\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060.0&8\u0006¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010%R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150&8\u0006¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R#\u0010<\u001a\b\u0012\u0004\u0012\u00020;0&8\u0006¢\u0006\u0012\n\u0004\b<\u0010(\u0012\u0004\b>\u0010\u0012\u001a\u0004\b=\u0010*¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;", "Landroidx/lifecycle/b0;", "Lj8/u;", "dataSource", "<init>", "(Lj8/u;)V", "Lj8/C;", "locationOption", "Lkotlin/Function0;", "", "onSuccess", "updateSelection", "(Lj8/C;Loi/a;)V", "Landroid/location/Location;", "location", "updateNearbyLocation", "(Landroid/location/Location;)V", "fetchNearbyLocation", "()V", "onCleared", "clearRecentLocations", "", "query", "onQueryChanged", "(Ljava/lang/String;)V", "LPe/a;", "locationClient", "getCurrentLocation", "(LPe/a;)V", "initUIStatesFromSharedPreferences", "Lj8/B;", "selectedCoordinate", "updateRecentLocations", "(Lj8/B;)V", "Lj8/u;", "LQj/j0;", "_selectedLocationStateFlow", "LQj/j0;", "LQj/x0;", "selectedLocationStateFlow", "LQj/x0;", "getSelectedLocationStateFlow", "()LQj/x0;", "_nearbyLocationStateFlow", "nearbyLocationStateFlow", "getNearbyLocationStateFlow", "LSb/B3;", "_recentLocationsStateFlow", "recentLocationsStateFlow", "getRecentLocationsStateFlow", "_searchQueryStateFlow", "searchQueryStateFlow", "getSearchQueryStateFlow", "LZj/a;", "recentLocationsMutex", "LZj/a;", "LVe/a;", "cancellationTokenSource", "LVe/a;", "Lcom/apple/android/music/concerts/z;", "searchResultUiStateFlow", "getSearchResultUiStateFlow", "getSearchResultUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubLocationViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    public static final int RECENT_MAX_SIZE = 20;
    private static final String TAG = "ConcertHubLocationViewModel";
    private static long searchDebounceDuration = 300;
    private final InterfaceC4871j0<C19329C> _nearbyLocationStateFlow;
    private final InterfaceC4871j0<C5833B3<C19329C>> _recentLocationsStateFlow;
    private final InterfaceC4871j0<String> _searchQueryStateFlow;
    private final InterfaceC4871j0<C19329C> _selectedLocationStateFlow;
    private C7191a cancellationTokenSource;
    private final C19358u dataSource;
    private final InterfaceC4899x0<C19329C> nearbyLocationStateFlow;
    private final InterfaceC8346a recentLocationsMutex;
    private final InterfaceC4899x0<C5833B3<C19329C>> recentLocationsStateFlow;
    private final InterfaceC4899x0<String> searchQueryStateFlow;
    private final InterfaceC4899x0<InterfaceC12279z> searchResultUiStateFlow;
    private final InterfaceC4899x0<C19329C> selectedLocationStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$clearRecentLocations$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {C13449BR.menuItem, C13449BR.heroBGColor, C13449BR.heroImageUrl}, m24906m = "invokeSuspend")
    public static final class C12219b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC8346a f43977a;

        /* JADX INFO: renamed from: b */
        public ConcertHubLocationViewModel f43978b;

        /* JADX INFO: renamed from: c */
        public int f43979c;

        public C12219b(Continuation<? super C12219b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new C12219b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12219b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0077  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            ConcertHubLocationViewModel concertHubLocationViewModel;
            InterfaceC8346a interfaceC8346a;
            C19458r c19458r;
            Throwable th2;
            InterfaceC8346a interfaceC8346a2;
            InterfaceC4871j0 interfaceC4871j0;
            C5833B3 c5833b3M1098m;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43979c;
            C10085x c10085x = C10085x.f36819a;
            try {
                try {
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        concertHubLocationViewModel = ConcertHubLocationViewModel.this;
                        interfaceC8346a = concertHubLocationViewModel.recentLocationsMutex;
                        this.f43977a = interfaceC8346a;
                        this.f43978b = concertHubLocationViewModel;
                        this.f43979c = 1;
                        if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC8346a2 = this.f43977a;
                            try {
                                C8541r.m11034b(obj);
                                Unit unit = Unit.f64582a;
                                interfaceC8346a2.mo10874b(null);
                                return Unit.f64582a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                interfaceC8346a2.mo10874b(null);
                                throw th2;
                            }
                        }
                        ConcertHubLocationViewModel concertHubLocationViewModel2 = this.f43978b;
                        InterfaceC8346a interfaceC8346a3 = this.f43977a;
                        try {
                            C8541r.m11034b(obj);
                            concertHubLocationViewModel = concertHubLocationViewModel2;
                            interfaceC8346a = interfaceC8346a3;
                            interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                            c5833b3M1098m = C0558f.m1098m(c10085x);
                            this.f43977a = interfaceC8346a;
                            this.f43978b = null;
                            this.f43979c = 3;
                            if (interfaceC4871j0.emit(c5833b3M1098m, this) != enumC18475a) {
                                interfaceC8346a2 = interfaceC8346a;
                                Unit unit2 = Unit.f64582a;
                                interfaceC8346a2.mo10874b(null);
                                return Unit.f64582a;
                            }
                            return enumC18475a;
                        } catch (Throwable th4) {
                            th2 = th4;
                            interfaceC8346a2 = interfaceC8346a3;
                            interfaceC8346a2.mo10874b(null);
                            throw th2;
                        }
                    }
                    ConcertHubLocationViewModel concertHubLocationViewModel3 = this.f43978b;
                    InterfaceC8346a interfaceC8346a4 = this.f43977a;
                    C8541r.m11034b(obj);
                    concertHubLocationViewModel = concertHubLocationViewModel3;
                    interfaceC8346a = interfaceC8346a4;
                    c19458r.getClass();
                    if (C19458r.m25813i(c10085x, this) != enumC18475a) {
                        interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                        c5833b3M1098m = C0558f.m1098m(c10085x);
                        this.f43977a = interfaceC8346a;
                        this.f43978b = null;
                        this.f43979c = 3;
                        if (interfaceC4871j0.emit(c5833b3M1098m, this) != enumC18475a) {
                            interfaceC8346a2 = interfaceC8346a;
                            Unit unit3 = Unit.f64582a;
                            interfaceC8346a2.mo10874b(null);
                            return Unit.f64582a;
                        }
                    }
                    return enumC18475a;
                } catch (Throwable th5) {
                    th2 = th5;
                    interfaceC8346a2 = interfaceC8346a;
                    interfaceC8346a2.mo10874b(null);
                    throw th2;
                }
                c19458r = C19458r.f62485a;
                this.f43977a = interfaceC8346a;
                this.f43978b = concertHubLocationViewModel;
                this.f43979c = 2;
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$initUIStatesFromSharedPreferences$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {172, C13449BR.hideSchedule, C13449BR.hideSeparatorItemAtPosition, C13449BR.hideTitle}, m24906m = "invokeSuspend")
    public static final class C12220c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43981a;

        public C12220c(Continuation<? super C12220c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new C12220c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12220c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0054 A[PHI: r8
          0x0054: PHI (r8v8 java.lang.Object) = (r8v7 java.lang.Object), (r8v0 java.lang.Object) binds: [B:21:0x0051, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L25;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43981a;
            ConcertHubLocationViewModel concertHubLocationViewModel = ConcertHubLocationViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19336J c19336j = C19336J.f61848a;
                this.f43981a = 1;
                obj = c19336j.m25658h(this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    C19336J c19336j2 = C19336J.f61848a;
                    this.f43981a = 3;
                    obj = c19336j2.m25657g(this);
                    if (obj != enumC18475a) {
                        InterfaceC4871j0 interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                        C5833B3 c5833b3M1098m = C0558f.m1098m((List) obj);
                        this.f43981a = 4;
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    C8541r.m11034b(obj);
                    InterfaceC4871j0 interfaceC4871j1 = concertHubLocationViewModel._recentLocationsStateFlow;
                    C5833B3 c5833b3M1098m2 = C0558f.m1098m((List) obj);
                    this.f43981a = 4;
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            }
            return Unit.f64582a;
            InterfaceC4871j0 interfaceC4871j2 = concertHubLocationViewModel._selectedLocationStateFlow;
            this.f43981a = 2;
            if (interfaceC4871j2.emit((C19329C) obj, this) != enumC18475a) {
                C19336J c19336j3 = C19336J.f61848a;
                this.f43981a = 3;
                obj = c19336j3.m25657g(this);
                if (obj != enumC18475a) {
                    InterfaceC4871j0 interfaceC4871j3 = concertHubLocationViewModel._recentLocationsStateFlow;
                    C5833B3 c5833b3M1098m3 = C0558f.m1098m((List) obj);
                    this.f43981a = 4;
                }
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$onQueryChanged$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {C13449BR.itemChecked}, m24906m = "invokeSuspend")
    public static final class C12221d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43983a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f43985c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12221d(String str, Continuation<? super C12221d> continuation) {
            super(2, continuation);
            this.f43985c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new C12221d(this.f43985c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12221d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43983a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubLocationViewModel.this._searchQueryStateFlow;
                this.f43983a = 1;
                if (interfaceC4871j0.emit(this.f43985c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$searchResultUiStateFlow$1$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {C13449BR.isButtonEnabled, C13449BR.isDarkArtwork, C13449BR.isSelected}, m24906m = "invokeSuspend")
    public static final class C12222e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC12279z>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43986a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f43987b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f43988c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ConcertHubLocationViewModel f43989d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12222e(ConcertHubLocationViewModel concertHubLocationViewModel, String str, Continuation continuation) {
            super(2, continuation);
            this.f43988c = str;
            this.f43989d = concertHubLocationViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12222e c12222e = new C12222e(this.f43989d, this.f43988c, continuation);
            c12222e.f43987b = obj;
            return c12222e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC12279z> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12222e) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            Object objM6224f;
            C19871l c19871l;
            C19872m[] c19872mArr;
            Error[] errorArr;
            InterfaceC12279z cVar;
            C19329C c19329c;
            String str;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43986a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4866h = (InterfaceC4866h) this.f43987b;
                String str2 = this.f43988c;
                if (str2.length() == 0) {
                    InterfaceC12279z.a aVar = InterfaceC12279z.a.f44110a;
                    this.f43986a = 1;
                } else {
                    C19358u c19358u = this.f43989d.dataSource;
                    this.f43987b = interfaceC4866h;
                    this.f43986a = 2;
                    c19358u.getClass();
                    C7858c c7858c = C4087Y.f13770a;
                    objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19356s(str2, null), this);
                    if (objM6224f != enumC18475a) {
                        c19871l = (C19871l) objM6224f;
                        if (c19871l != null) {
                            c19872mArr = c19871l.f64247a;
                        } else {
                            c19872mArr = null;
                        }
                        if (c19871l != null) {
                            errorArr = c19871l.f64248b;
                        } else {
                            errorArr = null;
                        }
                        if (errorArr == null) {
                            if (c19872mArr != null) {
                                cVar = InterfaceC12279z.a.f44110a;
                            } else {
                                cVar = InterfaceC12279z.a.f44110a;
                            }
                        } else if (c19872mArr != null) {
                            cVar = InterfaceC12279z.a.f44110a;
                        } else {
                            cVar = InterfaceC12279z.a.f44110a;
                        }
                        this.f43987b = null;
                        this.f43986a = 3;
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
            if (i10 == 2) {
                interfaceC4866h = (InterfaceC4866h) this.f43987b;
                C8541r.m11034b(obj);
                objM6224f = obj;
                c19871l = (C19871l) objM6224f;
                if (c19871l != null) {
                    c19872mArr = c19871l.f64247a;
                } else {
                    c19872mArr = null;
                }
                if (c19871l != null) {
                    errorArr = c19871l.f64248b;
                } else {
                    errorArr = null;
                }
                if (errorArr == null && errorArr.length != 0) {
                    cVar = new InterfaceC12279z.b();
                } else if (c19872mArr != null || c19872mArr.length == 0) {
                    cVar = InterfaceC12279z.a.f44110a;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (C19872m c19872m : c19872mArr) {
                        C19870k c19870k = c19872m.f64252b;
                        Double d10 = c19870k != null ? c19870k.f64243a : null;
                        Double d11 = c19870k != null ? c19870k.f64244b : null;
                        if (d10 == null || d11 == null) {
                            c19329c = null;
                        } else {
                            double dDoubleValue = d10.doubleValue();
                            double dDoubleValue2 = d11.doubleValue();
                            C19336J c19336j = C19336J.f61848a;
                            String str3 = c19872m.f64254d;
                            c19336j.getClass();
                            C19328B c19328b = new C19328B(dDoubleValue, dDoubleValue2, C19336J.m25652i(str3), 4);
                            String strM25651f = C19336J.m25651f(c19328b);
                            String[] strArr = c19872m.f64251a;
                            String str4 = strArr != null ? (String) C10075n.m14359S(strArr) : null;
                            if (strArr == null || (str = (String) C10075n.m14363W(1, strArr)) == null) {
                                str = "";
                            }
                            String str5 = str;
                            if (strM25651f == null || str4 == null) {
                                c19329c = null;
                            } else {
                                String str6 = c19872m.f64257g;
                                c19329c = new C19329C(c19328b, strM25651f, str6 == null ? str4 : str6, str4, str5);
                            }
                        }
                        if (c19329c != null) {
                            arrayList.add(c19329c);
                        }
                    }
                    cVar = new InterfaceC12279z.c(C0558f.m1098m(arrayList));
                }
                this.f43987b = null;
                this.f43986a = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$special$$inlined$flatMapLatest$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12223f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12279z>, String, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43990a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43991b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43992c;

        public C12223f(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12279z> interfaceC4866h, String str, Continuation<? super Unit> continuation) {
            C12223f c12223f = ConcertHubLocationViewModel.this.new C12223f(continuation);
            c12223f.f43991b = interfaceC4866h;
            c12223f.f43992c = str;
            return c12223f.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43990a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43991b;
                C4877m0 c4877m0 = new C4877m0(new C12222e(ConcertHubLocationViewModel.this, (String) this.f43992c, null));
                this.f43990a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateNearbyLocation$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {100, 100, 102}, m24906m = "invokeSuspend")
    public static final class C12224g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C19328B f43994a;

        /* JADX INFO: renamed from: b */
        public int f43995b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Location f43996c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ConcertHubLocationViewModel f43997d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12224g(Location location, ConcertHubLocationViewModel concertHubLocationViewModel, Continuation<? super C12224g> continuation) {
            super(2, continuation);
            this.f43996c = location;
            this.f43997d = concertHubLocationViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12224g(this.f43996c, this.f43997d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12224g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        
            if (r14 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r1.emit(r14, r13) == r0) goto L24;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C19328B c19328b;
            C19329C c19329c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43995b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Location location = this.f43996c;
                C19328B c19328b2 = new C19328B(location.getLatitude(), location.getLongitude(), (EnumC19337K) null, 8);
                C19336J c19336j = C19336J.f61848a;
                this.f43994a = c19328b2;
                this.f43995b = 1;
                obj = c19336j.m25654c(c19328b2, this);
                if (obj != enumC18475a) {
                    c19328b = c19328b2;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                c19328b = this.f43994a;
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                c19329c = (C19329C) obj;
                String unused = ConcertHubLocationViewModel.TAG;
                Objects.toString(c19329c);
                InterfaceC4871j0 interfaceC4871j0 = this.f43997d._nearbyLocationStateFlow;
                this.f43994a = null;
                this.f43995b = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            c19329c = (C19329C) obj;
            if (c19329c == null) {
                C19336J c19336j2 = C19336J.f61848a;
                this.f43994a = null;
                this.f43995b = 2;
                obj = c19336j2.m25655d(c19328b, this);
            } else {
                String unused2 = ConcertHubLocationViewModel.TAG;
                Objects.toString(c19329c);
                InterfaceC4871j0 interfaceC4871j1 = this.f43997d._nearbyLocationStateFlow;
                this.f43994a = null;
                this.f43995b = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateRecentLocations$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {C13449BR.menuItem, C13449BR.horizontalPaddingOverride, C13449BR.imageUrl, C13449BR.includedLayoutMargins, C13449BR.includedLayoutMargins}, m24906m = "invokeSuspend")
    public static final class C12225h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f43998a;

        /* JADX INFO: renamed from: b */
        public C19328B f43999b;

        /* JADX INFO: renamed from: c */
        public int f44000c;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19328B f44002e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12225h(C19328B c19328b, Continuation<? super C12225h> continuation) {
            super(2, continuation);
            this.f44002e = c19328b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubLocationViewModel.this.new C12225h(this.f44002e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12225h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC8346a interfaceC8346a;
            C19328B c19328b;
            C19328B c19328b2;
            InterfaceC8346a interfaceC8346a2;
            ArrayList arrayList;
            List listM14420G0;
            InterfaceC4871j0 interfaceC4871j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r10 = this.f44000c;
            ConcertHubLocationViewModel concertHubLocationViewModel = ConcertHubLocationViewModel.this;
            try {
                if (r10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC8346a interfaceC8346a3 = concertHubLocationViewModel.recentLocationsMutex;
                    this.f43998a = interfaceC8346a3;
                    C19328B c19328b3 = this.f44002e;
                    this.f43999b = c19328b3;
                    this.f44000c = 1;
                    if (interfaceC8346a3.mo10873a(this) != enumC18475a) {
                        interfaceC8346a = interfaceC8346a3;
                        c19328b = c19328b3;
                    }
                    return enumC18475a;
                }
                if (r10 != 1) {
                    if (r10 == 2) {
                        c19328b2 = this.f43999b;
                        interfaceC8346a2 = (InterfaceC8346a) this.f43998a;
                        try {
                            C8541r.m11034b(obj);
                            List list = (List) obj;
                            String unused = ConcertHubLocationViewModel.TAG;
                            list.size();
                            List listM568l = C0354c.m568l(c19328b2);
                            arrayList = new ArrayList();
                            for (Object obj2 : list) {
                                if (!C19981l.m26521c((C19328B) obj2, c19328b2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            listM14420G0 = C10083v.m14420G0(C10083v.m14465u0(arrayList, listM568l), 20);
                            C19458r c19458r = C19458r.f62485a;
                            this.f43998a = interfaceC8346a2;
                            this.f43999b = null;
                            this.f44000c = 3;
                            c19458r.getClass();
                            if (C19458r.m25813i(listM14420G0, this) != enumC18475a) {
                                r10 = interfaceC8346a2;
                                Unit unit = Unit.f64582a;
                                r10.mo10874b(null);
                                interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                                C19336J c19336j = C19336J.f61848a;
                                this.f43998a = interfaceC4871j0;
                                this.f44000c = 4;
                                obj = c19336j.m25657g(this);
                                if (obj != enumC18475a) {
                                    C5833B3 c5833b3M1098m = C0558f.m1098m((List) obj);
                                    this.f43998a = null;
                                    this.f44000c = 5;
                                }
                            }
                            return enumC18475a;
                        } catch (Throwable th2) {
                            th = th2;
                            r10 = interfaceC8346a2;
                            r10.mo10874b(null);
                            throw th;
                        }
                    }
                    if (r10 == 3) {
                        InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) this.f43998a;
                        C8541r.m11034b(obj);
                        r10 = interfaceC8346a4;
                        Unit unit2 = Unit.f64582a;
                        r10.mo10874b(null);
                        interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                        C19336J c19336j2 = C19336J.f61848a;
                        this.f43998a = interfaceC4871j0;
                        this.f44000c = 4;
                        obj = c19336j2.m25657g(this);
                        if (obj != enumC18475a) {
                            C5833B3 c5833b3M1098m2 = C0558f.m1098m((List) obj);
                            this.f43998a = null;
                            this.f44000c = 5;
                        }
                        return enumC18475a;
                    }
                    if (r10 == 4) {
                        interfaceC4871j0 = (InterfaceC4871j0) this.f43998a;
                        C8541r.m11034b(obj);
                        C5833B3 c5833b3M1098m3 = C0558f.m1098m((List) obj);
                        this.f43998a = null;
                        this.f44000c = 5;
                    } else {
                        if (r10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C19328B c19328b4 = this.f43999b;
                InterfaceC8346a interfaceC8346a5 = (InterfaceC8346a) this.f43998a;
                C8541r.m11034b(obj);
                c19328b = c19328b4;
                interfaceC8346a = interfaceC8346a5;
                C19458r c19458r2 = C19458r.f62485a;
                this.f43998a = interfaceC8346a;
                this.f43999b = c19328b;
                this.f44000c = 2;
                Serializable serializableM25816e = c19458r2.m25816e(this);
                if (serializableM25816e != enumC18475a) {
                    InterfaceC8346a interfaceC8346a6 = interfaceC8346a;
                    c19328b2 = c19328b;
                    obj = serializableM25816e;
                    interfaceC8346a2 = interfaceC8346a6;
                    List list2 = (List) obj;
                    String unused2 = ConcertHubLocationViewModel.TAG;
                    list2.size();
                    List listM568l2 = C0354c.m568l(c19328b2);
                    arrayList = new ArrayList();
                    while (r14.hasNext()) {
                        if (!C19981l.m26521c((C19328B) obj2, c19328b2)) {
                            arrayList.add(obj2);
                        }
                    }
                    listM14420G0 = C10083v.m14420G0(C10083v.m14465u0(arrayList, listM568l2), 20);
                    C19458r c19458r3 = C19458r.f62485a;
                    this.f43998a = interfaceC8346a2;
                    this.f43999b = null;
                    this.f44000c = 3;
                    c19458r3.getClass();
                    if (C19458r.m25813i(listM14420G0, this) != enumC18475a) {
                        r10 = interfaceC8346a2;
                        Unit unit3 = Unit.f64582a;
                        r10.mo10874b(null);
                        interfaceC4871j0 = concertHubLocationViewModel._recentLocationsStateFlow;
                        C19336J c19336j3 = C19336J.f61848a;
                        this.f43998a = interfaceC4871j0;
                        this.f44000c = 4;
                        obj = c19336j3.m25657g(this);
                        if (obj != enumC18475a) {
                            C5833B3 c5833b3M1098m4 = C0558f.m1098m((List) obj);
                            this.f43998a = null;
                            this.f44000c = 5;
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubLocationViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateSelection$1", m24904f = "ConcertHubLocationViewModel.kt", m24905l = {79, 84}, m24906m = "invokeSuspend")
    public static final class C12226i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44003a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19328B f44004b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ConcertHubLocationViewModel f44005c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19329C f44006d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21222a<Unit> f44007e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12226i(C19328B c19328b, ConcertHubLocationViewModel concertHubLocationViewModel, C19329C c19329c, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C12226i> continuation) {
            super(2, continuation);
            this.f44004b = c19328b;
            this.f44005c = concertHubLocationViewModel;
            this.f44006d = c19329c;
            this.f44007e = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12226i(this.f44004b, this.f44005c, this.f44006d, this.f44007e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12226i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
        
            if (r7.emit(r2, r6) == r0) goto L18;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44003a;
            C19329C c19329c = this.f44006d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19336J c19336j = C19336J.f61848a;
                this.f44003a = 1;
                obj = c19336j.m25654c(this.f44004b, this);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (c19329c != null) {
                this.f44007e.invoke();
            }
            return Unit.f64582a;
            C19329C c19329c2 = (C19329C) obj;
            if (c19329c2 != null) {
                C19328B c19328b = c19329c2.f61815a;
                String str = c19329c2.f61817c;
                C19458r.m25814j(c19328b, str);
                C4060K.m6151c(Log.d(ConcertHubLocationViewModel.TAG, "updateLocation(): geocodedLocation displayName = " + str));
            }
            InterfaceC4871j0 interfaceC4871j0 = this.f44005c._selectedLocationStateFlow;
            this.f44003a = 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcertHubLocationViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchNearbyLocation$lambda$0(ConcertHubLocationViewModel concertHubLocationViewModel, C4617a c4617a, Location location) {
        if (location != null) {
            concertHubLocationViewModel.updateNearbyLocation(location);
        } else {
            concertHubLocationViewModel.getCurrentLocation(c4617a);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchNearbyLocation$lambda$2(ConcertHubLocationViewModel concertHubLocationViewModel, C4617a c4617a, Exception result) {
        C19981l.m26525g(result, "result");
        result.printStackTrace();
        concertHubLocationViewModel.getCurrentLocation(c4617a);
    }

    private final void getCurrentLocation(C4617a locationClient) {
        C7191a c7191a = this.cancellationTokenSource;
        if (c7191a != null) {
            c7191a.m9684a();
        }
        C7191a c7191a2 = new C7191a();
        this.cancellationTokenSource = c7191a2;
        C7190F c7190fM6909e = locationClient.m6909e(c7191a2.f24504a);
        C2724j1 c2724j1 = new C2724j1(new C0095a(this, 14));
        c7190fM6909e.getClass();
        c7190fM6909e.mo9667g(C7203m.f24507a, c2724j1);
        c7190fM6909e.mo9664d(new C2456G(8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCurrentLocation$lambda$3(ConcertHubLocationViewModel concertHubLocationViewModel, Location location) {
        if (location != null) {
            concertHubLocationViewModel.updateNearbyLocation(location);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentLocation$lambda$5(Exception result) {
        C19981l.m26525g(result, "result");
        result.printStackTrace();
    }

    private final void initUIStatesFromSharedPreferences() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12220c(null), 3);
    }

    private final void updateRecentLocations(C19328B selectedCoordinate) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12225h(selectedCoordinate, null), 3);
    }

    public final void clearRecentLocations() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12219b(null), 3);
    }

    public final void fetchNearbyLocation() {
        int i10 = 3;
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        C19920a<C19920a.d.c> c19920a = C4619c.f15598a;
        final C4617a c4617a = new C4617a(context, null, C4619c.f15598a, C19920a.d.f64473G, new AbstractC19925f.a(new C1151k0(9), Looper.getMainLooper()));
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = new C0242c(c4617a, i10);
        aVarM26842a.f66093d = 2414;
        C7190F c7190fM26404d = c4617a.m26404d(0, aVarM26842a.m26843a());
        C0475a c0475a = new C0475a(new C6954z(this, i10, c4617a), 7);
        c7190fM26404d.getClass();
        c7190fM26404d.mo9667g(C7203m.f24507a, c0475a);
        c7190fM26404d.mo9664d(new InterfaceC7196f() { // from class: j8.d
            @Override // p452Ve.InterfaceC7196f
            public final void onFailure(Exception exc) {
                ConcertHubLocationViewModel.fetchNearbyLocation$lambda$2(this.f61863a, c4617a, exc);
            }
        });
    }

    public final InterfaceC4899x0<C19329C> getNearbyLocationStateFlow() {
        return this.nearbyLocationStateFlow;
    }

    public final InterfaceC4899x0<C5833B3<C19329C>> getRecentLocationsStateFlow() {
        return this.recentLocationsStateFlow;
    }

    public final InterfaceC4899x0<String> getSearchQueryStateFlow() {
        return this.searchQueryStateFlow;
    }

    public final InterfaceC4899x0<InterfaceC12279z> getSearchResultUiStateFlow() {
        return this.searchResultUiStateFlow;
    }

    public final InterfaceC4899x0<C19329C> getSelectedLocationStateFlow() {
        return this.selectedLocationStateFlow;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        C7191a c7191a = this.cancellationTokenSource;
        if (c7191a != null) {
            c7191a.m9684a();
        }
        super.onCleared();
    }

    public final void onQueryChanged(String query) {
        C19981l.m26525g(query, "query");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12221d(query, null), 3);
    }

    public final void updateNearbyLocation(Location location) {
        C19981l.m26525g(location, "location");
        location.toString();
        try {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12224g(location, this, null), 3);
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    public final void updateSelection(C19329C locationOption, InterfaceC21222a<Unit> onSuccess) {
        C19981l.m26525g(onSuccess, "onSuccess");
        Objects.toString(locationOption);
        C19328B c19328b = locationOption != null ? locationOption.f61815a : null;
        C19458r.m25814j(c19328b, locationOption != null ? locationOption.f61817c : null);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12226i(c19328b, this, locationOption, onSuccess, null), 3);
        if (c19328b == null || locationOption.f61815a.f61813c) {
            return;
        }
        updateRecentLocations(c19328b);
    }

    public /* synthetic */ ConcertHubLocationViewModel(C19358u c19358u, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new C19358u() : c19358u);
    }

    public ConcertHubLocationViewModel(C19358u dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.dataSource = dataSource;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._selectedLocationStateFlow = c4901y0M7132a;
        this.selectedLocationStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._nearbyLocationStateFlow = c4901y0M7132a2;
        this.nearbyLocationStateFlow = c4901y0M7132a2;
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(C0558f.m1098m(C10085x.f36819a));
        this._recentLocationsStateFlow = c4901y0M7132a3;
        this.recentLocationsStateFlow = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(null);
        this._searchQueryStateFlow = c4901y0M7132a4;
        C4875l0 c4875l0M16676f = C12947Q0.m16676f(c4901y0M7132a4);
        this.searchQueryStateFlow = c4875l0M16676f;
        this.recentLocationsMutex = C8349d.m10877a();
        initUIStatesFromSharedPreferences();
        C4853a0 c4853a0 = new C4853a0(c4875l0M16676f);
        long j10 = searchDebounceDuration;
        InterfaceC4864g interfaceC4864g = c4853a0;
        if (j10 >= 0) {
            this.searchResultUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(j10 != 0 ? new C1015l(new C4882p(new C4880o(j10, 0), c4853a0, null)) : interfaceC4864g, new C12223f(null)), C9161c0.m12808a(this), InterfaceC4893u0.a.f16419b, InterfaceC12279z.a.f44110a);
            return;
        }
        throw new IllegalArgumentException("Debounce timeout should not be negative");
    }

    public static /* synthetic */ void getSearchResultUiStateFlow$annotations() {
    }
}
