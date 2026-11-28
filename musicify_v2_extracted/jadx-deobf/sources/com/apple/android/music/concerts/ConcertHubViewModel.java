package com.apple.android.music.concerts;

import ai.C8541r;
import ai.C8544u;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import bi.C10087z;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.ConcertHubResults;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import ke.AbstractC19925f;
import ke.C19920a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p027B5.C0242c;
import p032Ba.C0304a0;
import p032Ba.C0310d0;
import p048C4.C0558f;
import p106Ei.C1151k0;
import p122Fd.C1415b;
import p195J3.C2497f;
import p196J4.C2585J0;
import p196J4.C2589K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p306Oc.C4446c;
import p329Pe.C4617a;
import p329Pe.C4619c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4861e0;
import p355Qj.C4875l0;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p452Ve.C7190F;
import p452Ve.C7191a;
import p452Ve.C7203m;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19327A;
import p710j8.C19328B;
import p710j8.C19329C;
import p710j8.C19336J;
import p710j8.C19350m;
import p710j8.C19354q;
import p710j8.C19358u;
import p710j8.C19361x;
import p710j8.EnumC19337K;
import p712ja.C19458r;
import p742l2.C20117a;
import p750le.AbstractC20376p;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21240s;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\bJ\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u0006H\u0003¢\u0006\u0004\b%\u0010\bJ\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&H\u0003¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J3\u00108\u001a\u0002072\f\u00103\u001a\b\u0012\u0004\u0012\u00020 022\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000205\u0018\u000104H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010D\u001a\u0002072\u0006\u0010C\u001a\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bD\u0010FR\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010=R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150>8\u0006¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010BR \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010=R#\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190>8\u0006¢\u0006\f\n\u0004\bK\u0010@\u001a\u0004\bL\u0010BR\"\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010=R%\u0010O\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020>8\u0006¢\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010BR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u0002070Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010=R\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006¢\u0006\f\n\u0004\bW\u0010@\u001a\u0004\bX\u0010BR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R#\u0010`\u001a\b\u0012\u0004\u0012\u00020_0>8\u0006¢\u0006\u0012\n\u0004\b`\u0010@\u0012\u0004\bb\u0010\b\u001a\u0004\ba\u0010B¨\u0006e"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubViewModel;", "Landroidx/lifecycle/b0;", "Lj8/u;", "dataSource", "<init>", "(Lj8/u;)V", "", "showGenresBottomSheet", "()V", "dismissGenresBottomSheet", "Landroid/content/Context;", "context", "initUIStates", "(Landroid/content/Context;)V", "onCleared", "Lj8/C;", "newNearbyLocation", "dismissLocationTooltip", "(Lj8/C;)V", "locationOption", "updateSelectedLocation", "Lj8/x;", "dateRange", "updateDates", "(Lj8/x;)V", "", "Lj8/A;", "genres", "updateGenres", "(Ljava/util/Set;)V", "removeFilters", "reloadShelves", "", "getDateRangeParam", "()Ljava/lang/String;", "getGenresParam", "checkLocationPermissionState", "initShowTooltip", "LPe/a;", "locationClient", "getCurrentLocation", "(LPe/a;)V", "Landroid/location/Location;", "nearbyLocation", "updateShowTooltip", "(Landroid/location/Location;)V", "Lj8/B;", "prevNearbyCoordinate", "determineShowTooltip", "(Lj8/C;Lj8/B;)V", "", "order", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "containers", "", "hasConcerts", "([Ljava/lang/String;Ljava/util/Map;)Z", "Lj8/u;", "LQj/j0;", "_selectedLocationStateFlow", "LQj/j0;", "LQj/x0;", "selectedLocationStateFlow", "LQj/x0;", "getSelectedLocationStateFlow", "()LQj/x0;", "value", "isLocationHydrated", "Z", "()Z", "_selectedDateRangeStateFlow", "selectedDateRangeStateFlow", "getSelectedDateRangeStateFlow", "_selectedGenresStateFlow", "selectedGenresStateFlow", "getSelectedGenresStateFlow", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "_allGenres", "allGenres", "getAllGenres", "Lz0/t0;", "showDateBottomSheetState", "Lz0/t0;", "getShowDateBottomSheetState", "()Lz0/t0;", "_showToolTipStateFlow", "showTooltipStateFlow", "getShowTooltipStateFlow", "LVe/a;", "cancellationTokenSource", "LVe/a;", "LPj/h;", "loadShelves", "LPj/h;", "Lcom/apple/android/music/concerts/y;", "shelvesUiStateFlow", "getShelvesUiStateFlow", "getShelvesUiStateFlow$annotations", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "ConcertHubViewModel";
    private final InterfaceC4871j0<MediaEntity[]> _allGenres;
    private final InterfaceC4871j0<C19361x> _selectedDateRangeStateFlow;
    private final InterfaceC4871j0<Set<C19327A>> _selectedGenresStateFlow;
    private final InterfaceC4871j0<C19329C> _selectedLocationStateFlow;
    private final InterfaceC4871j0<C19329C> _showToolTipStateFlow;
    private final InterfaceC4899x0<MediaEntity[]> allGenres;
    private C7191a cancellationTokenSource;
    private final C19358u dataSource;
    private boolean isLocationHydrated;
    private final InterfaceC4682h<Unit> loadShelves;
    private final InterfaceC4899x0<C19361x> selectedDateRangeStateFlow;
    private final InterfaceC4899x0<Set<C19327A>> selectedGenresStateFlow;
    private final InterfaceC4899x0<C19329C> selectedLocationStateFlow;
    private final InterfaceC4899x0<InterfaceC12278y> shelvesUiStateFlow;
    private final InterfaceC25623t0<Boolean> showDateBottomSheetState;
    private final InterfaceC4899x0<C19329C> showTooltipStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$determineShowTooltip$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.labelColor, C13449BR.likeCount}, m24906m = "invokeSuspend")
    public static final class C12239b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44035a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f44036b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ConcertHubViewModel f44037c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19329C f44038d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12239b(boolean z10, ConcertHubViewModel concertHubViewModel, C19329C c19329c, Continuation<? super C12239b> continuation) {
            super(2, continuation);
            this.f44036b = z10;
            this.f44037c = concertHubViewModel;
            this.f44038d = c19329c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12239b(this.f44036b, this.f44037c, this.f44038d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12239b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
        
            if (r5.emit(r4.f44038d, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r5.emit(null, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        
            return r0;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44035a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ConcertHubViewModel concertHubViewModel = this.f44037c;
                if (this.f44036b) {
                    InterfaceC4871j0 interfaceC4871j0 = concertHubViewModel._showToolTipStateFlow;
                    this.f44035a = 1;
                } else {
                    InterfaceC4871j0 interfaceC4871j1 = concertHubViewModel._showToolTipStateFlow;
                    this.f44035a = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            String unused = ConcertHubViewModel.TAG;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$dismissGenresBottomSheet$1", m24904f = "ConcertHubViewModel.kt", m24905l = {81}, m24906m = "invokeSuspend")
    public static final class C12240c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44039a;

        public C12240c(Continuation<? super C12240c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12240c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12240c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44039a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubViewModel.this._allGenres;
                this.f44039a = 1;
                if (interfaceC4871j0.emit(null, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$dismissLocationTooltip$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.margin}, m24906m = "invokeSuspend")
    public static final class C12241d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44041a;

        public C12241d(Continuation<? super C12241d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12241d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12241d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44041a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubViewModel.this._showToolTipStateFlow;
                this.f44041a = 1;
                if (interfaceC4871j0.emit(null, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$initUIStates$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.hideSeparatorItemAtPosition, C13449BR.hideTitle}, m24906m = "invokeSuspend")
    public static final class C12242e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44043a;

        public C12242e(Continuation<? super C12242e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12242e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12242e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r1.emit((p710j8.C19329C) r6, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44043a;
            ConcertHubViewModel concertHubViewModel = ConcertHubViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C19336J c19336j = C19336J.f61848a;
                this.f44043a = 1;
                obj = c19336j.m25658h(this);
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
            concertHubViewModel.isLocationHydrated = true;
            concertHubViewModel.initShowTooltip();
            return Unit.f64582a;
            InterfaceC4871j0 interfaceC4871j0 = concertHubViewModel._selectedLocationStateFlow;
            this.f44043a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$reloadShelves$1", m24904f = "ConcertHubViewModel.kt", m24905l = {319}, m24906m = "invokeSuspend")
    public static final class C12243f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44045a;

        public C12243f(Continuation<? super C12243f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12243f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12243f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44045a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ConcertHubViewModel.this.loadShelves;
                Unit unit = Unit.f64582a;
                this.f44045a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$removeFilters$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.onHeaderClickListener, C13449BR.outOfSync}, m24906m = "invokeSuspend")
    public static final class C12244g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44047a;

        public C12244g(Continuation<? super C12244g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12244g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12244g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44047a;
            ConcertHubViewModel concertHubViewModel = ConcertHubViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = concertHubViewModel._selectedDateRangeStateFlow;
                this.f44047a = 1;
                if (interfaceC4871j0.emit(null, this) != enumC18475a) {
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
            return Unit.f64582a;
            InterfaceC4871j0 interfaceC4871j1 = concertHubViewModel._selectedGenresStateFlow;
            C10087z c10087z = C10087z.f36821a;
            this.f44047a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$1", m24904f = "ConcertHubViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12245h extends AbstractC18781i implements InterfaceC21240s<Unit, C19329C, C19361x, Set<? extends C19327A>, Continuation<? super C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>>>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ C19329C f44049a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ C19361x f44050b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Set f44051c;

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return new C8544u(this.f44049a, this.f44050b, this.f44051c);
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Object mo3070k(Unit unit, C19329C c19329c, C19361x c19361x, Set<? extends C19327A> set, Continuation<? super C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>>> continuation) {
            C12245h c12245h = new C12245h(5, continuation);
            c12245h.f44049a = c19329c;
            c12245h.f44050b = c19361x;
            c12245h.f44051c = set;
            return c12245h.invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$2", m24904f = "ConcertHubViewModel.kt", m24905l = {97}, m24906m = "invokeSuspend")
    public static final class C12246i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44052a;

        public C12246i(Continuation<? super C12246i> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12246i(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>>> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12246i) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44052a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ConcertHubViewModel.this.loadShelves;
                Unit unit = Unit.f64582a;
                this.f44052a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$3$1", m24904f = "ConcertHubViewModel.kt", m24905l = {107, 108, 113, 126, C13449BR.height}, m24906m = "invokeSuspend")
    public static final class C12247j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC12278y>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f44054a;

        /* JADX INFO: renamed from: b */
        public Object f44055b;

        /* JADX INFO: renamed from: c */
        public Set f44056c;

        /* JADX INFO: renamed from: d */
        public int f44057d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f44058e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C8544u<C19329C, C19361x, Set<C19327A>> f44059f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ConcertHubViewModel f44060g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12247j(C8544u<C19329C, C19361x, ? extends Set<C19327A>> c8544u, ConcertHubViewModel concertHubViewModel, Continuation<? super C12247j> continuation) {
            super(2, continuation);
            this.f44059f = c8544u;
            this.f44060g = concertHubViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12247j c12247j = new C12247j(this.f44059f, this.f44060g, continuation);
            c12247j.f44058e = obj;
            return c12247j;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC12278y> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12247j) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            Set<C19327A> set;
            C19329C c19329c;
            C19361x c19361x;
            Object objM25807a;
            Pair<String, String> pair;
            ArrayList arrayList;
            Iterator<T> it;
            Object objM6224f;
            MediaApiConcertHubResultsResponse mediaApiConcertHubResultsResponse;
            InterfaceC12278y cVar;
            List listM14379m0;
            Error[] errors;
            Error[] errors2;
            Meta meta;
            Containers containers;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44057d;
            ConcertHubViewModel concertHubViewModel = this.f44060g;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4866h = (InterfaceC4866h) this.f44058e;
                C8544u<C19329C, C19361x, Set<C19327A>> c8544u = this.f44059f;
                C19329C c19329c2 = c8544u.f29533a;
                C19361x c19361x2 = c8544u.f29534b;
                Set<C19327A> set2 = c8544u.f29535c;
                if (c19329c2 == null) {
                    this.f44058e = interfaceC4866h;
                    this.f44057d = 1;
                    objM25807a = C19458r.m25807a(this);
                    if (objM25807a != enumC18475a) {
                        if (objM25807a == null) {
                            InterfaceC12278y.e eVar = InterfaceC12278y.e.f44107a;
                            this.f44058e = null;
                            this.f44057d = 2;
                        }
                        return Unit.f64582a;
                    }
                } else {
                    InterfaceC12278y.d dVar = InterfaceC12278y.d.f44106a;
                    this.f44058e = interfaceC4866h;
                    this.f44054a = c19329c2;
                    this.f44055b = c19361x2;
                    this.f44056c = set2;
                    this.f44057d = 3;
                    if (interfaceC4866h.emit(dVar, this) != enumC18475a) {
                        interfaceC4866h2 = interfaceC4866h;
                        set = set2;
                        c19329c = c19329c2;
                        c19361x = c19361x2;
                        String unused = ConcertHubViewModel.TAG;
                        Objects.toString(c19329c);
                        Set setM14383q0 = C10075n.m14383q0(new String[]{"popular-concerts", "favorite-artists-concerts", "concerts-this-week", "concerts-next-week", "popular-concerts", BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS, "more-upcoming-concerts"});
                        C19358u c19358u = concertHubViewModel.dataSource;
                        if (c19361x != null) {
                            pair = c19361x.f61928d;
                        } else {
                            pair = null;
                        }
                        Set<C19327A> set3 = set;
                        arrayList = new ArrayList(C10077p.m14397A(set3, 10));
                        it = set3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C19327A) it.next()).f61809a);
                        }
                        Set setM14433R0 = C10083v.m14433R0(arrayList);
                        String str = c19329c.f61816b;
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        int integer = AppleMusicApplication.C10541a.m15195c().getResources().getInteger(R.integer.concerts_shelf_limit);
                        this.f44058e = interfaceC4866h2;
                        this.f44054a = c19361x;
                        this.f44055b = set;
                        this.f44056c = null;
                        this.f44057d = 4;
                        c19358u.getClass();
                        C7858c c7858c = C4087Y.f13770a;
                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19354q(str, pair, setM14433R0, setM14383q0, integer, null), this);
                        if (objM6224f != enumC18475a) {
                            mediaApiConcertHubResultsResponse = (MediaApiConcertHubResultsResponse) objM6224f;
                            if (mediaApiConcertHubResultsResponse == null) {
                                if (mediaApiConcertHubResultsResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                cVar = new InterfaceC12278y.c(listM14379m0);
                            } else {
                                if (mediaApiConcertHubResultsResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                cVar = new InterfaceC12278y.c(listM14379m0);
                            }
                            this.f44058e = null;
                            this.f44054a = null;
                            this.f44055b = null;
                            this.f44057d = 5;
                        }
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f44058e;
                C8541r.m11034b(obj);
                interfaceC4866h = interfaceC4866h3;
                objM25807a = obj;
                if (objM25807a == null) {
                    InterfaceC12278y.e eVar2 = InterfaceC12278y.e.f44107a;
                    this.f44058e = null;
                    this.f44057d = 2;
                }
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        set = this.f44056c;
                        c19361x = (C19361x) this.f44055b;
                        c19329c = (C19329C) this.f44054a;
                        interfaceC4866h2 = (InterfaceC4866h) this.f44058e;
                        C8541r.m11034b(obj);
                        String unused2 = ConcertHubViewModel.TAG;
                        Objects.toString(c19329c);
                        Set setM14383q1 = C10075n.m14383q0(new String[]{"popular-concerts", "favorite-artists-concerts", "concerts-this-week", "concerts-next-week", "popular-concerts", BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS, "more-upcoming-concerts"});
                        C19358u c19358u2 = concertHubViewModel.dataSource;
                        if (c19361x != null) {
                            pair = c19361x.f61928d;
                        } else {
                            pair = null;
                        }
                        Set<C19327A> set4 = set;
                        arrayList = new ArrayList(C10077p.m14397A(set4, 10));
                        it = set4.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C19327A) it.next()).f61809a);
                        }
                        Set setM14433R1 = C10083v.m14433R0(arrayList);
                        String str2 = c19329c.f61816b;
                        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                        int integer2 = AppleMusicApplication.C10541a.m15195c().getResources().getInteger(R.integer.concerts_shelf_limit);
                        this.f44058e = interfaceC4866h2;
                        this.f44054a = c19361x;
                        this.f44055b = set;
                        this.f44056c = null;
                        this.f44057d = 4;
                        c19358u2.getClass();
                        C7858c c7858c2 = C4087Y.f13770a;
                        objM6224f = C4101g.m6224f(ExecutorC7857b.f26834b, new C19354q(str2, pair, setM14433R1, setM14383q1, integer2, null), this);
                        if (objM6224f != enumC18475a) {
                            mediaApiConcertHubResultsResponse = (MediaApiConcertHubResultsResponse) objM6224f;
                            if (mediaApiConcertHubResultsResponse == null) {
                                if (mediaApiConcertHubResultsResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                cVar = new InterfaceC12278y.c(listM14379m0);
                            } else {
                                if (mediaApiConcertHubResultsResponse != null) {
                                    listM14379m0 = null;
                                } else {
                                    listM14379m0 = null;
                                }
                                cVar = new InterfaceC12278y.c(listM14379m0);
                            }
                            this.f44058e = null;
                            this.f44054a = null;
                            this.f44055b = null;
                            this.f44057d = 5;
                        }
                        return enumC18475a;
                    }
                    if (i10 == 4) {
                        set = (Set) this.f44055b;
                        C19361x c19361x3 = (C19361x) this.f44054a;
                        InterfaceC4866h interfaceC4866h4 = (InterfaceC4866h) this.f44058e;
                        C8541r.m11034b(obj);
                        interfaceC4866h2 = interfaceC4866h4;
                        c19361x = c19361x3;
                        objM6224f = obj;
                        mediaApiConcertHubResultsResponse = (MediaApiConcertHubResultsResponse) objM6224f;
                        if (mediaApiConcertHubResultsResponse == null && ((errors2 = mediaApiConcertHubResultsResponse.getErrors()) == null || errors2.length == 0)) {
                            ConcertHubResults results = mediaApiConcertHubResultsResponse.getResults();
                            String[] order = (results == null || (meta = results.getMeta()) == null || (containers = meta.getContainers()) == null) ? null : containers.getOrder();
                            ConcertHubResults results2 = mediaApiConcertHubResultsResponse.getResults();
                            Map<String, Relationship> containers2 = results2 != null ? results2.getContainers() : null;
                            if (order == null || order.length == 0 || containers2 == null || containers2.isEmpty() || !concertHubViewModel.hasConcerts(order, containers2)) {
                                cVar = (c19361x == null && set.isEmpty()) ? InterfaceC12278y.b.f44104a : InterfaceC12278y.a.f44103a;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                for (String str3 : order) {
                                    Relationship relationship = containers2.get(str3);
                                    if (relationship != null) {
                                        arrayList2.add(new Pair(str3, relationship));
                                    }
                                }
                                cVar = new InterfaceC12278y.f(String.valueOf(containers2.hashCode()), arrayList2);
                            }
                        } else {
                            if (mediaApiConcertHubResultsResponse != null || (errors = mediaApiConcertHubResultsResponse.getErrors()) == null) {
                                listM14379m0 = null;
                            } else {
                                listM14379m0 = C10075n.m14379m0(errors);
                            }
                            cVar = new InterfaceC12278y.c(listM14379m0);
                        }
                        this.f44058e = null;
                        this.f44054a = null;
                        this.f44055b = null;
                        this.f44057d = 5;
                    } else {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$showGenresBottomSheet$1", m24904f = "ConcertHubViewModel.kt", m24905l = {75, 75}, m24906m = "invokeSuspend")
    public static final class C12248k extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4871j0 f44061a;

        /* JADX INFO: renamed from: b */
        public int f44062b;

        public C12248k(Continuation<? super C12248k> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12248k(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12248k) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r1.emit(r6, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4871j0 interfaceC4871j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44062b;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4871j0 = this.f44061a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            ConcertHubViewModel concertHubViewModel = ConcertHubViewModel.this;
            interfaceC4871j0 = concertHubViewModel._allGenres;
            C19358u c19358u = concertHubViewModel.dataSource;
            this.f44061a = interfaceC4871j0;
            this.f44062b = 1;
            c19358u.getClass();
            C7858c c7858c = C4087Y.f13770a;
            obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C19350m(2, null), this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            this.f44061a = null;
            this.f44062b = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$special$$inlined$flatMapLatest$1", m24904f = "ConcertHubViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12249l extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12278y>, C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44064a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f44065b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f44066c;

        public C12249l(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12278y> interfaceC4866h, C8544u<? extends C19329C, ? extends C19361x, ? extends Set<? extends C19327A>> c8544u, Continuation<? super Unit> continuation) {
            C12249l c12249l = ConcertHubViewModel.this.new C12249l(continuation);
            c12249l.f44065b = interfaceC4866h;
            c12249l.f44066c = c8544u;
            return c12249l.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44064a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f44065b;
                C4877m0 c4877m0 = new C4877m0(new C12247j((C8544u) this.f44066c, ConcertHubViewModel.this, null));
                this.f44064a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$updateDates$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.needsInputCode}, m24906m = "invokeSuspend")
    public static final class C12250m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44068a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19361x f44070c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12250m(C19361x c19361x, Continuation<? super C12250m> continuation) {
            super(2, continuation);
            this.f44070c = c19361x;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12250m(this.f44070c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12250m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44068a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubViewModel.this._selectedDateRangeStateFlow;
                this.f44068a = 1;
                if (interfaceC4871j0.emit(this.f44070c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$updateGenres$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.nrPlayShareParticipants}, m24906m = "invokeSuspend")
    public static final class C12251n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44071a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Set<C19327A> f44073c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12251n(Set<C19327A> set, Continuation<? super C12251n> continuation) {
            super(2, continuation);
            this.f44073c = set;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12251n(this.f44073c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12251n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44071a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubViewModel.this._selectedGenresStateFlow;
                Collection collection = this.f44073c;
                if (collection == null) {
                    collection = C10087z.f36821a;
                }
                this.f44071a = 1;
                if (interfaceC4871j0.emit(collection, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$updateSelectedLocation$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.minHeightCollapsingToolbar}, m24906m = "invokeSuspend")
    public static final class C12252o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44074a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19329C f44076c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12252o(C19329C c19329c, Continuation<? super C12252o> continuation) {
            super(2, continuation);
            this.f44076c = c19329c;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubViewModel.this.new C12252o(this.f44076c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12252o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44074a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j0 = ConcertHubViewModel.this._selectedLocationStateFlow;
                this.f44074a = 1;
                if (interfaceC4871j0.emit(this.f44076c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubViewModel$updateShowTooltip$1", m24904f = "ConcertHubViewModel.kt", m24905l = {C13449BR.isPageHeader, C13449BR.isPageHeader, C13449BR.isPlayerVisible, C13449BR.isPlaying, C13449BR.isSelected}, m24906m = "invokeSuspend")
    public static final class C12253p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Object f44077a;

        /* JADX INFO: renamed from: b */
        public boolean f44078b;

        /* JADX INFO: renamed from: c */
        public int f44079c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Location f44080d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConcertHubViewModel f44081e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12253p(Location location, ConcertHubViewModel concertHubViewModel, Continuation<? super C12253p> continuation) {
            super(2, continuation);
            this.f44080d = location;
            this.f44081e = concertHubViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12253p(this.f44080d, this.f44081e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12253p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C19328B c19328b;
            Object objM25654c;
            C19329C c19329c;
            Object objM25655d;
            Object objM25680e;
            boolean zBooleanValue;
            Object objM25815d;
            ConcertHubViewModel concertHubViewModel;
            InterfaceC4871j0 interfaceC4871j0;
            C19329C c19329c2;
            C19328B c19328b2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44079c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Location location = this.f44080d;
                c19328b = new C19328B(location.getLatitude(), location.getLongitude(), (EnumC19337K) null, 8);
                C19336J c19336j = C19336J.f61848a;
                this.f44077a = c19328b;
                this.f44079c = 1;
                objM25654c = c19336j.m25654c(c19328b, this);
                if (objM25654c != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C19328B c19328b3 = (C19328B) this.f44077a;
                C8541r.m11034b(obj);
                c19328b = c19328b3;
                objM25654c = obj;
            } else {
                if (i10 == 2) {
                    C8541r.m11034b(obj);
                    objM25655d = obj;
                    c19329c = (C19329C) objM25655d;
                    String unused = ConcertHubViewModel.TAG;
                    Objects.toString(c19329c);
                    C19458r c19458r = C19458r.f62485a;
                    this.f44077a = c19329c;
                    this.f44079c = 3;
                    c19458r.getClass();
                    objM25680e = C19458r.m25810f().m25680e(C19458r.f62486b, Boolean.FALSE, this);
                    if (objM25680e != enumC18475a) {
                        zBooleanValue = ((Boolean) objM25680e).booleanValue();
                        C19458r c19458r2 = C19458r.f62485a;
                        this.f44077a = c19329c;
                        this.f44078b = zBooleanValue;
                        this.f44079c = 4;
                        objM25815d = c19458r2.m25815d(this);
                        if (objM25815d != enumC18475a) {
                            C19328B c19328b4 = (C19328B) objM25815d;
                            concertHubViewModel = this.f44081e;
                            if (zBooleanValue) {
                            }
                            interfaceC4871j0 = concertHubViewModel._showToolTipStateFlow;
                            this.f44077a = c19329c;
                            this.f44079c = 5;
                            if (interfaceC4871j0.emit(null, this) != enumC18475a) {
                                c19329c2 = c19329c;
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 3) {
                    c19329c = (C19329C) this.f44077a;
                    C8541r.m11034b(obj);
                    objM25680e = obj;
                    zBooleanValue = ((Boolean) objM25680e).booleanValue();
                    C19458r c19458r3 = C19458r.f62485a;
                    this.f44077a = c19329c;
                    this.f44078b = zBooleanValue;
                    this.f44079c = 4;
                    objM25815d = c19458r3.m25815d(this);
                    if (objM25815d != enumC18475a) {
                        C19328B c19328b5 = (C19328B) objM25815d;
                        concertHubViewModel = this.f44081e;
                        if (zBooleanValue) {
                        }
                        interfaceC4871j0 = concertHubViewModel._showToolTipStateFlow;
                        this.f44077a = c19329c;
                        this.f44079c = 5;
                        if (interfaceC4871j0.emit(null, this) != enumC18475a) {
                            c19329c2 = c19329c;
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 4) {
                    boolean z10 = this.f44078b;
                    C19329C c19329c3 = (C19329C) this.f44077a;
                    C8541r.m11034b(obj);
                    zBooleanValue = z10;
                    c19329c = c19329c3;
                    objM25815d = obj;
                    C19328B c19328b6 = (C19328B) objM25815d;
                    concertHubViewModel = this.f44081e;
                    if (zBooleanValue || c19329c == null || c19328b6 == null) {
                        interfaceC4871j0 = concertHubViewModel._showToolTipStateFlow;
                        this.f44077a = c19329c;
                        this.f44079c = 5;
                        if (interfaceC4871j0.emit(null, this) != enumC18475a) {
                            c19329c2 = c19329c;
                        }
                        return enumC18475a;
                    }
                    concertHubViewModel.determineShowTooltip(c19329c, c19328b6);
                    if (concertHubViewModel.getShowTooltipStateFlow().getValue() == null) {
                        C19458r.m25812h(c19329c.f61815a, c19329c.f61817c);
                    }
                    return Unit.f64582a;
                }
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19329c2 = (C19329C) this.f44077a;
                C8541r.m11034b(obj);
            }
            if (c19329c2 != null) {
                c19328b2 = c19329c2.f61815a;
            } else {
                c19328b2 = null;
            }
            C19458r.m25812h(c19328b2, c19329c2 != null ? c19329c2.f61817c : null);
            return Unit.f64582a;
            c19329c = (C19329C) objM25654c;
            if (c19329c == null) {
                C19336J c19336j2 = C19336J.f61848a;
                this.f44077a = null;
                this.f44079c = 2;
                objM25655d = c19336j2.m25655d(c19328b, this);
            } else {
                String unused2 = ConcertHubViewModel.TAG;
                Objects.toString(c19329c);
                C19458r c19458r4 = C19458r.f62485a;
                this.f44077a = c19329c;
                this.f44079c = 3;
                c19458r4.getClass();
                objM25680e = C19458r.m25810f().m25680e(C19458r.f62486b, Boolean.FALSE, this);
                if (objM25680e != enumC18475a) {
                    zBooleanValue = ((Boolean) objM25680e).booleanValue();
                    C19458r c19458r5 = C19458r.f62485a;
                    this.f44077a = c19329c;
                    this.f44078b = zBooleanValue;
                    this.f44079c = 4;
                    objM25815d = c19458r5.m25815d(this);
                    if (objM25815d != enumC18475a) {
                        C19328B c19328b7 = (C19328B) objM25815d;
                        concertHubViewModel = this.f44081e;
                        if (zBooleanValue) {
                        }
                        interfaceC4871j0 = concertHubViewModel._showToolTipStateFlow;
                        this.f44077a = c19329c;
                        this.f44079c = 5;
                        if (interfaceC4871j0.emit(null, this) != enumC18475a) {
                            c19329c2 = c19329c;
                            if (c19329c2 != null) {
                                c19328b2 = c19329c2.f61815a;
                            } else {
                                c19328b2 = null;
                            }
                            C19458r.m25812h(c19328b2, c19329c2 != null ? c19329c2.f61817c : null);
                            return Unit.f64582a;
                        }
                    }
                }
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConcertHubViewModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void checkLocationPermissionState(Context context) {
        C15564i.f52666a.getClass();
        C19981l.m26525g(context, "context");
        if (C20117a.m26661a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return;
        }
        C19458r.m25812h(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void determineShowTooltip(C19329C nearbyLocation, C19328B prevNearbyCoordinate) {
        C19336J c19336j = C19336J.f61848a;
        C19328B nearby = nearbyLocation.f61815a;
        c19336j.getClass();
        C19981l.m26525g(prevNearbyCoordinate, "target");
        C19981l.m26525g(nearby, "nearby");
        float[] fArr = new float[1];
        Location.distanceBetween(prevNearbyCoordinate.f61811a, prevNearbyCoordinate.f61812b, nearby.f61811a, nearby.f61812b, fArr);
        boolean z10 = ((double) fArr[0]) * 6.21371E-4d >= 100.0d;
        Log.m20250d(C19336J.f61849b, "isFarAway = " + z10);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12239b(z10, this, nearbyLocation, null), 3);
    }

    private final void getCurrentLocation(C4617a locationClient) {
        C7191a c7191a = this.cancellationTokenSource;
        if (c7191a != null) {
            c7191a.m9684a();
        }
        C7191a c7191a2 = new C7191a();
        this.cancellationTokenSource = c7191a2;
        C7190F c7190fM6909e = locationClient.m6909e(c7191a2.f24504a);
        C1415b c1415b = new C1415b(new C0304a0(this, 9), 8);
        c7190fM6909e.getClass();
        c7190fM6909e.mo9667g(C7203m.f24507a, c1415b);
        c7190fM6909e.mo9664d(new C2497f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getCurrentLocation$lambda$4(ConcertHubViewModel concertHubViewModel, Location location) {
        if (location != null) {
            concertHubViewModel.updateShowTooltip(location);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCurrentLocation$lambda$6(Exception result) {
        C19981l.m26525g(result, "result");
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
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        C19920a<C19920a.d.c> c19920a = C4619c.f15598a;
        C4617a c4617a = new C4617a(context, null, C4619c.f15598a, C19920a.d.f64473G, new AbstractC19925f.a(new C1151k0(9), Looper.getMainLooper()));
        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
        aVarM26842a.f66090a = new C0242c(c4617a, i10);
        aVarM26842a.f66093d = 2414;
        C7190F c7190fM26404d = c4617a.m26404d(0, aVarM26842a.m26843a());
        C2589K c2589k = new C2589K(new C0310d0(this, 4, c4617a), i10);
        c7190fM26404d.getClass();
        c7190fM26404d.mo9667g(C7203m.f24507a, c2589k);
        c7190fM26404d.mo9664d(new C2585J0(this, c4617a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initShowTooltip$lambda$1(ConcertHubViewModel concertHubViewModel, C4617a c4617a, Location location) {
        if (location != null) {
            concertHubViewModel.updateShowTooltip(location);
        } else {
            concertHubViewModel.getCurrentLocation(c4617a);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initShowTooltip$lambda$3(ConcertHubViewModel concertHubViewModel, C4617a c4617a, Exception result) {
        C19981l.m26525g(result, "result");
        result.printStackTrace();
        concertHubViewModel.getCurrentLocation(c4617a);
    }

    private final void updateShowTooltip(Location nearbyLocation) {
        Objects.toString(nearbyLocation);
        try {
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12253p(nearbyLocation, this, null), 3);
        } catch (SecurityException e10) {
            e10.printStackTrace();
        }
    }

    public final void dismissGenresBottomSheet() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12240c(null), 3);
    }

    public final void dismissLocationTooltip(C19329C newNearbyLocation) {
        C19981l.m26525g(newNearbyLocation, "newNearbyLocation");
        newNearbyLocation.toString();
        C19458r.m25812h(newNearbyLocation.f61815a, newNearbyLocation.f61817c);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12241d(null), 3);
    }

    public final InterfaceC4899x0<MediaEntity[]> getAllGenres() {
        return this.allGenres;
    }

    public final String getDateRangeParam() {
        Pair<String, String> pair;
        C19361x value = this.selectedDateRangeStateFlow.getValue();
        if (value == null || (pair = value.f61928d) == null) {
            return null;
        }
        return ((Object) pair.getFirst()) + ".." + ((Object) pair.getSecond());
    }

    public final String getGenresParam() {
        Set<C19327A> value = this.selectedGenresStateFlow.getValue();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(((C19327A) it.next()).f61809a);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return C10083v.m14454j0(arrayList, ",", null, null, null, 62);
    }

    public final InterfaceC4899x0<C19361x> getSelectedDateRangeStateFlow() {
        return this.selectedDateRangeStateFlow;
    }

    public final InterfaceC4899x0<Set<C19327A>> getSelectedGenresStateFlow() {
        return this.selectedGenresStateFlow;
    }

    public final InterfaceC4899x0<C19329C> getSelectedLocationStateFlow() {
        return this.selectedLocationStateFlow;
    }

    public final InterfaceC4899x0<InterfaceC12278y> getShelvesUiStateFlow() {
        return this.shelvesUiStateFlow;
    }

    public final InterfaceC25623t0<Boolean> getShowDateBottomSheetState() {
        return this.showDateBottomSheetState;
    }

    public final InterfaceC4899x0<C19329C> getShowTooltipStateFlow() {
        return this.showTooltipStateFlow;
    }

    public final void initUIStates(Context context) {
        C19981l.m26525g(context, "context");
        checkLocationPermissionState(context);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12242e(null), 3);
    }

    /* JADX INFO: renamed from: isLocationHydrated, reason: from getter */
    public final boolean getIsLocationHydrated() {
        return this.isLocationHydrated;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        C7191a c7191a = this.cancellationTokenSource;
        if (c7191a != null) {
            c7191a.m9684a();
        }
        super.onCleared();
    }

    public final void reloadShelves() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12243f(null), 3);
    }

    public final void removeFilters() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12244g(null), 3);
    }

    public final void showGenresBottomSheet() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12248k(null), 3);
    }

    public final void updateDates(C19361x dateRange) {
        Objects.toString(dateRange);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12250m(dateRange, null), 3);
    }

    public final void updateGenres(Set<C19327A> genres) {
        Objects.toString(genres);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12251n(genres, null), 3);
    }

    public final void updateSelectedLocation(C19329C locationOption) {
        C19981l.m26525g(locationOption, "locationOption");
        locationOption.toString();
        C19458r.m25814j(locationOption.f61815a, locationOption.f61817c);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12252o(locationOption, null), 3);
    }

    public /* synthetic */ ConcertHubViewModel(C19358u c19358u, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new C19358u() : c19358u);
    }

    public ConcertHubViewModel(C19358u dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.dataSource = dataSource;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._selectedLocationStateFlow = c4901y0M7132a;
        C4875l0 c4875l0M16676f = C12947Q0.m16676f(c4901y0M7132a);
        this.selectedLocationStateFlow = c4875l0M16676f;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._selectedDateRangeStateFlow = c4901y0M7132a2;
        C4875l0 c4875l0M16676f2 = C12947Q0.m16676f(c4901y0M7132a2);
        this.selectedDateRangeStateFlow = c4875l0M16676f2;
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(C10087z.f36821a);
        this._selectedGenresStateFlow = c4901y0M7132a3;
        C4875l0 c4875l0M16676f3 = C12947Q0.m16676f(c4901y0M7132a3);
        this.selectedGenresStateFlow = c4875l0M16676f3;
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(null);
        this._allGenres = c4901y0M7132a4;
        this.allGenres = C12947Q0.m16676f(c4901y0M7132a4);
        this.showDateBottomSheetState = C0558f.m1093h(Boolean.FALSE);
        C4901y0 c4901y0M7132a5 = C4903z0.m7132a(null);
        this._showToolTipStateFlow = c4901y0M7132a5;
        this.showTooltipStateFlow = c4901y0M7132a5;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadShelves = c4677cM6971a;
        this.shelvesUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(new C4861e0(new InterfaceC4864g[]{C12947Q0.m16666D(c4677cM6971a), c4875l0M16676f, c4875l0M16676f2, c4875l0M16676f3}, new C12245h(5, null)), new C12246i(null)), new C12249l(null)), C9161c0.m12808a(this), InterfaceC4893u0.a.f16419b, InterfaceC12278y.d.f44106a);
    }

    public static /* synthetic */ void getShelvesUiStateFlow$annotations() {
    }
}
