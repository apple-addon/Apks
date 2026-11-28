package com.apple.android.music.concerts;

import Nj.Y;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsViewModel;", "Landroidx/lifecycle/b0;", "", "concertId", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getConcertData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "concert", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lz0/t0;", "", "showTicketSheetState", "Lz0/t0;", "getShowTicketSheetState", "()Lz0/t0;", "setShowTicketSheetState", "(Lz0/t0;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/l;", "concertDetailsUiState", "LQj/x0;", "getConcertDetailsUiState", "()LQj/x0;", "getConcertDetailsUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertDetailsViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "ConcertDetailsViewModel";
    private final String artistId;
    private MediaEntity concert;
    private final x0<l> concertDetailsUiState;
    private final String concertId;
    private final Pj.h<Unit> loadPage;
    private InterfaceC7000t0<Boolean> showTicketSheetState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f42734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f42735b;

        public b(String str, String str2) {
            this.f42734a = str;
            this.f42735b = str2;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new ConcertDetailsViewModel(this.f42734a, this.f42735b, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$1", f = "ConcertDetailsViewModel.kt", l = {44}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42736a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertDetailsViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42736a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.h hVar = ConcertDetailsViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f42736a = 1;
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
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$2$1", f = "ConcertDetailsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<MediaApiResponse, Continuation<? super l>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f42738a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = ConcertDetailsViewModel.this.new d(continuation);
            dVar.f42738a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super l> continuation) {
            return ((d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            Views views;
            String[] order;
            DataProvider[] eventDataProviders;
            Ticket[] tickets;
            Relationship relationship;
            MediaEntity[] entities;
            Relationship relationship2;
            MediaEntity[] entities2;
            MediaEntity[] data;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f42738a;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
            Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
            if (mediaApiResponse == null || (!((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) || concert == null)) {
                List listM0 = null;
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM0 = p042bi.n.m0(errors);
                }
                return new l.a(listM0);
            }
            LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
            LocalDateTime endLocalDateTime = concert.getEndLocalDateTime();
            ZoneId zoneId = concert.getZoneId();
            MediaEntity artist = concert.getArtist();
            MediaEntity venue = concert.getVenue();
            ConcertDetailsViewModel concertDetailsViewModel = ConcertDetailsViewModel.this;
            if (startLocalDateTime == null || endLocalDateTime == null || zoneId == null || artist == null || venue == null) {
                String unused = ConcertDetailsViewModel.TAG;
                String unused2 = concertDetailsViewModel.concertId;
                Objects.toString(startLocalDateTime);
                Objects.toString(endLocalDateTime);
                Objects.toString(zoneId);
                Objects.toString(artist);
                Objects.toString(venue);
                return new l.a(null);
            }
            Map<String, Relationship> relationships = artist.getRelationships();
            MediaEntity mediaEntity2 = (relationships == null || (relationship2 = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null || (entities2 = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities2);
            Map<String, Relationship> relationships2 = concert.getRelationships();
            MediaEntity mediaEntity3 = (relationships2 == null || (relationship = relationships2.get("playlists")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            Attributes attributes = concert.getAttributes();
            List listM1 = (attributes == null || (tickets = attributes.getTickets()) == null) ? null : p042bi.n.m0(tickets);
            Attributes attributes2 = concert.getAttributes();
            DataProvider dataProvider = (attributes2 == null || (eventDataProviders = attributes2.getEventDataProviders()) == null) ? null : (DataProvider) p042bi.n.S(eventDataProviders);
            Map<String, Relationship> views2 = concert.getViews();
            ArrayList arrayList = new ArrayList();
            Meta meta = concert.getMeta();
            if (meta != null && (views = meta.getViews()) != null && (order = views.getOrder()) != null) {
                int length = order.length;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10;
                    String str = order[i11];
                    Relationship relationship3 = views2 != null ? views2.get(str) : null;
                    String[] strArr = order;
                    if (relationship3 != null) {
                        arrayList.add(new Pair(str, relationship3));
                    }
                    i10 = i11 + 1;
                    views2 = views2;
                    order = strArr;
                }
            }
            concertDetailsViewModel.concert = concert;
            return new l.c(concert.getTitle(), startLocalDateTime, endLocalDateTime, zoneId, artist, venue, mediaEntity2, mediaEntity3, listM1, dataProvider, concertDetailsViewModel.concertId, concert.getUrl(), arrayList);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.ConcertDetailsViewModel$special$$inlined$flatMapLatest$1", f = "ConcertDetailsViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<InterfaceC1833h<? super l>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f42740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f42741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f42742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p200j8.u f42743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ConcertDetailsViewModel f42744e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, p200j8.u uVar, ConcertDetailsViewModel concertDetailsViewModel) {
            super(3, continuation);
            this.f42743d = uVar;
            this.f42744e = concertDetailsViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super l> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f42743d, this.f42744e);
            eVar.f42741b = interfaceC1833h;
            eVar.f42742c = unit;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f42740a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f42741b;
                ConcertDetailsViewModel concertDetailsViewModel = this.f42744e;
                m0 m0Var = new m0(new p200j8.p(concertDetailsViewModel.concertId, null));
                Xj.c cVar = Y.f13596a;
                Rj.k kVarC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), concertDetailsViewModel.new d(null));
                this.f42740a = 1;
                if (Q0.q(interfaceC1833h, kVarC, this) == aVar) {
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

    public /* synthetic */ ConcertDetailsViewModel(String str, String str2, p200j8.u uVar, int i10, C5263g c5263g) {
        this(str, str2, (i10 & 4) != 0 ? new p200j8.u() : uVar);
    }

    /* JADX INFO: renamed from: getConcertData, reason: from getter */
    public final MediaEntity getConcert() {
        return this.concert;
    }

    public final x0<l> getConcertDetailsUiState() {
        return this.concertDetailsUiState;
    }

    public final InterfaceC7000t0<Boolean> getShowTicketSheetState() {
        return this.showTicketSheetState;
    }

    public final void setShowTicketSheetState(InterfaceC7000t0<Boolean> interfaceC7000t0) {
        kotlin.jvm.internal.l.g(interfaceC7000t0, "<set-?>");
        this.showTicketSheetState = interfaceC7000t0;
    }

    public ConcertDetailsViewModel(String str, String str2, p200j8.u dataSource) {
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.concertId = str;
        this.artistId = str2;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.showTicketSheetState = C4.f.h(Boolean.FALSE);
        this.concertDetailsUiState = Q0.E(Q0.H(new C1849y(Q0.D(cVarA), new c(null)), new e(null, dataSource, this)), c0.a(this), u0.a.a(2), new l.b(str2));
    }

    public static /* synthetic */ void getConcertDetailsUiState$annotations() {
    }
}
