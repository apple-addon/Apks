package com.apple.android.music.concerts;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C12947Q0;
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
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p292Nj.C4087Y;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19353p;
import p710j8.C19358u;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002$%B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsViewModel;", "Landroidx/lifecycle/b0;", "", "concertId", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lj8/u;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getConcertData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "concert", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lz0/t0;", "", "showTicketSheetState", "Lz0/t0;", "getShowTicketSheetState", "()Lz0/t0;", "setShowTicketSheetState", "(Lz0/t0;)V", "LQj/x0;", "Lcom/apple/android/music/concerts/l;", "concertDetailsUiState", "LQj/x0;", "getConcertDetailsUiState", "()LQj/x0;", "getConcertDetailsUiState$annotations", "()V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertDetailsViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "ConcertDetailsViewModel";
    private final String artistId;
    private MediaEntity concert;
    private final InterfaceC4899x0<InterfaceC12265l> concertDetailsUiState;
    private final String concertId;
    private final InterfaceC4682h<Unit> loadPage;
    private InterfaceC25623t0<Boolean> showTicketSheetState;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12198b implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f43941a;

        /* JADX INFO: renamed from: b */
        public final String f43942b;

        public C12198b(String str, String str2) {
            this.f43941a = str;
            this.f43942b = str2;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new ConcertDetailsViewModel(this.f43941a, this.f43942b, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$1", m24904f = "ConcertDetailsViewModel.kt", m24905l = {44}, m24906m = "invokeSuspend")
    public static final class C12199c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43943a;

        public C12199c(Continuation<? super C12199c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertDetailsViewModel.this.new C12199c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12199c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43943a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ConcertDetailsViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f43943a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertDetailsViewModel$concertDetailsUiState$2$1", m24904f = "ConcertDetailsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12200d extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC12265l>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f43945a;

        public C12200d(Continuation<? super C12200d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12200d c12200d = ConcertDetailsViewModel.this.new C12200d(continuation);
            c12200d.f43945a = obj;
            return c12200d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC12265l> continuation) {
            return ((C12200d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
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
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f43945a;
            MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
            Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
            if (mediaApiResponse == null || (!((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0) || concert == null)) {
                List listM14379m0 = null;
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM14379m0 = C10075n.m14379m0(errors);
                }
                return new InterfaceC12265l.a(listM14379m0);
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
                return new InterfaceC12265l.a(null);
            }
            Map<String, Relationship> relationships = artist.getRelationships();
            MediaEntity mediaEntity2 = (relationships == null || (relationship2 = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null || (entities2 = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities2);
            Map<String, Relationship> relationships2 = concert.getRelationships();
            MediaEntity mediaEntity3 = (relationships2 == null || (relationship = relationships2.get("playlists")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            Attributes attributes = concert.getAttributes();
            List listM14379m1 = (attributes == null || (tickets = attributes.getTickets()) == null) ? null : C10075n.m14379m0(tickets);
            Attributes attributes2 = concert.getAttributes();
            DataProvider dataProvider = (attributes2 == null || (eventDataProviders = attributes2.getEventDataProviders()) == null) ? null : (DataProvider) C10075n.m14359S(eventDataProviders);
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
            return new InterfaceC12265l.c(concert.getTitle(), startLocalDateTime, endLocalDateTime, zoneId, artist, venue, mediaEntity2, mediaEntity3, listM14379m1, dataProvider, concertDetailsViewModel.concertId, concert.getUrl(), arrayList);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertDetailsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertDetailsViewModel$special$$inlined$flatMapLatest$1", m24904f = "ConcertDetailsViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12201e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12265l>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f43947a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f43948b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f43949c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19358u f43950d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConcertDetailsViewModel f43951e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12201e(Continuation continuation, C19358u c19358u, ConcertDetailsViewModel concertDetailsViewModel) {
            super(3, continuation);
            this.f43950d = c19358u;
            this.f43951e = concertDetailsViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12265l> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C12201e c12201e = new C12201e(continuation, this.f43950d, this.f43951e);
            c12201e.f43948b = interfaceC4866h;
            c12201e.f43949c = unit;
            return c12201e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f43947a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f43948b;
                ConcertDetailsViewModel concertDetailsViewModel = this.f43951e;
                C4877m0 c4877m0 = new C4877m0(new C19353p(concertDetailsViewModel.concertId, null));
                C7858c c7858c = C4087Y.f13770a;
                C5496k c5496kM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), concertDetailsViewModel.new C12200d(null));
                this.f43947a = 1;
                if (C12947Q0.m16687q(interfaceC4866h, c5496kM16665C, this) == enumC18475a) {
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

    public /* synthetic */ ConcertDetailsViewModel(String str, String str2, C19358u c19358u, int i10, C19976g c19976g) {
        this(str, str2, (i10 & 4) != 0 ? new C19358u() : c19358u);
    }

    /* JADX INFO: renamed from: getConcertData, reason: from getter */
    public final MediaEntity getConcert() {
        return this.concert;
    }

    public final InterfaceC4899x0<InterfaceC12265l> getConcertDetailsUiState() {
        return this.concertDetailsUiState;
    }

    public final InterfaceC25623t0<Boolean> getShowTicketSheetState() {
        return this.showTicketSheetState;
    }

    public final void setShowTicketSheetState(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        C19981l.m26525g(interfaceC25623t0, "<set-?>");
        this.showTicketSheetState = interfaceC25623t0;
    }

    public ConcertDetailsViewModel(String str, String str2, C19358u dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.concertId = str;
        this.artistId = str2;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.showTicketSheetState = C0558f.m1093h(Boolean.FALSE);
        this.concertDetailsUiState = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C12199c(null)), new C12201e(null, dataSource, this)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), new InterfaceC12265l.b(str2));
    }

    public static /* synthetic */ void getConcertDetailsUiState$annotations() {
    }
}
