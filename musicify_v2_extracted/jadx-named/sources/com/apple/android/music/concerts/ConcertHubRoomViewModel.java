package com.apple.android.music.concerts;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.Containers;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.ConcertHubResults;
import com.apple.android.music.mediaapi.repository.MediaApiConcertHubResultsResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19328B;
import p710j8.C19336J;
import p710j8.C19355r;
import p710j8.C19358u;
import p712ja.C19458r;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/concerts/ConcertHubRoomViewModel;", "Landroidx/lifecycle/b0;", "", "containerId", "", "queryParams", "Lj8/u;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;Lj8/u;)V", "Lj8/u;", "LPj/h;", "", "loadShelves", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/concerts/x;", "shelvesUiStateFlow", "LQj/x0;", "getShelvesUiStateFlow", "()LQj/x0;", "getShelvesUiStateFlow$annotations", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ConcertHubRoomViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final C19358u dataSource;
    private final InterfaceC4682h<Unit> loadShelves;
    private final InterfaceC4899x0<InterfaceC12277x> shelvesUiStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12234a implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f44020a;

        /* JADX INFO: renamed from: b */
        public final Object f44021b;

        public C12234a(String str, Map<String, String> queryParams) {
            C19981l.m26525g(queryParams, "queryParams");
            this.f44020a = str;
            this.f44021b = queryParams;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Map] */
        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new ConcertHubRoomViewModel(this.f44020a, this.f44021b, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$1", m24904f = "ConcertHubRoomViewModel.kt", m24905l = {30}, m24906m = "invokeSuspend")
    public static final class C12235b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44022a;

        public C12235b(Continuation<? super C12235b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConcertHubRoomViewModel.this.new C12235b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12235b) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44022a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = ConcertHubRoomViewModel.this.loadShelves;
                Unit unit = Unit.f64582a;
                this.f44022a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$shelvesUiStateFlow$2$1", m24904f = "ConcertHubRoomViewModel.kt", m24905l = {35, 48, 51, 85}, m24906m = "invokeSuspend")
    public static final class C12236c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super InterfaceC12277x>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44024a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f44025b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44026c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ConcertHubRoomViewModel f44027d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Map<String, String> f44028e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12236c(ConcertHubRoomViewModel concertHubRoomViewModel, String str, Map map, Continuation continuation) {
            super(2, continuation);
            this.f44026c = str;
            this.f44027d = concertHubRoomViewModel;
            this.f44028e = map;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12236c c12236c = new C12236c(this.f44027d, this.f44026c, this.f44028e, continuation);
            c12236c.f44025b = obj;
            return c12236c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super InterfaceC12277x> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C12236c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC12277x aVar;
            ?? r10;
            InterfaceC4866h interfaceC4866h;
            InterfaceC4866h interfaceC4866h2;
            MediaApiConcertHubResultsResponse mediaApiConcertHubResultsResponse;
            List listM14379m0;
            Error[] errors;
            Error[] errors2;
            Meta meta;
            Containers containers;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44024a;
            String str = this.f44026c;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC4866h interfaceC4866h3 = (InterfaceC4866h) this.f44025b;
                    if (str == null) {
                        InterfaceC12277x.a aVar2 = new InterfaceC12277x.a(null);
                        this.f44024a = 1;
                    } else {
                        this.f44025b = interfaceC4866h3;
                        this.f44024a = 2;
                        obj = C19458r.m25807a(this);
                        interfaceC4866h = interfaceC4866h3;
                        if (obj != enumC18475a) {
                            String strM25651f = C19336J.m25651f((C19328B) obj);
                            C19358u c19358u = this.f44027d.dataSource;
                            Map<String, String> map = this.f44028e;
                            this.f44025b = interfaceC4866h;
                            this.f44024a = 3;
                            c19358u.getClass();
                            C7858c c7858c = C4087Y.f13770a;
                            obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C19355r(map, strM25651f, str, null), this);
                            interfaceC4866h2 = interfaceC4866h;
                            if (obj != enumC18475a) {
                                mediaApiConcertHubResultsResponse = (MediaApiConcertHubResultsResponse) obj;
                                if (mediaApiConcertHubResultsResponse == null) {
                                    if (mediaApiConcertHubResultsResponse != null) {
                                        listM14379m0 = null;
                                    } else {
                                        listM14379m0 = null;
                                    }
                                    aVar = new InterfaceC12277x.a(listM14379m0);
                                    r10 = interfaceC4866h2;
                                } else {
                                    if (mediaApiConcertHubResultsResponse != null) {
                                        listM14379m0 = null;
                                    } else {
                                        listM14379m0 = null;
                                    }
                                    aVar = new InterfaceC12277x.a(listM14379m0);
                                    r10 = interfaceC4866h2;
                                }
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        InterfaceC4866h interfaceC4866h4 = (InterfaceC4866h) this.f44025b;
                        C8541r.m11034b(obj);
                        interfaceC4866h = interfaceC4866h4;
                        String strM25651f2 = C19336J.m25651f((C19328B) obj);
                        C19358u c19358u2 = this.f44027d.dataSource;
                        Map<String, String> map2 = this.f44028e;
                        this.f44025b = interfaceC4866h;
                        this.f44024a = 3;
                        c19358u2.getClass();
                        C7858c c7858c2 = C4087Y.f13770a;
                        obj = C4101g.m6224f(ExecutorC7857b.f26834b, new C19355r(map2, strM25651f2, str, null), this);
                        interfaceC4866h2 = interfaceC4866h;
                        if (obj != enumC18475a) {
                        }
                        return enumC18475a;
                    }
                    if (i10 == 3) {
                        InterfaceC4866h interfaceC4866h5 = (InterfaceC4866h) this.f44025b;
                        C8541r.m11034b(obj);
                        interfaceC4866h2 = interfaceC4866h5;
                    } else if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mediaApiConcertHubResultsResponse = (MediaApiConcertHubResultsResponse) obj;
                    if (mediaApiConcertHubResultsResponse == null && ((errors2 = mediaApiConcertHubResultsResponse.getErrors()) == null || errors2.length == 0)) {
                        ConcertHubResults results = mediaApiConcertHubResultsResponse.getResults();
                        String[] order = (results == null || (meta = results.getMeta()) == null || (containers = meta.getContainers()) == null) ? null : containers.getOrder();
                        ConcertHubResults results2 = mediaApiConcertHubResultsResponse.getResults();
                        Map<String, Relationship> containers2 = results2 != null ? results2.getContainers() : null;
                        if (order == null || order.length == 0 || containers2 == null || containers2.isEmpty()) {
                            aVar = new InterfaceC12277x.a(null);
                            r10 = interfaceC4866h2;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            for (String str2 : order) {
                                Relationship relationship = containers2.get(str2);
                                if (relationship != null) {
                                    arrayList.add(new Pair(str2, relationship));
                                }
                            }
                            aVar = new InterfaceC12277x.c(arrayList);
                            r10 = interfaceC4866h2;
                        }
                    } else {
                        if (mediaApiConcertHubResultsResponse != null || (errors = mediaApiConcertHubResultsResponse.getErrors()) == null) {
                            listM14379m0 = null;
                        } else {
                            listM14379m0 = C10075n.m14379m0(errors);
                        }
                        aVar = new InterfaceC12277x.a(listM14379m0);
                        r10 = interfaceC4866h2;
                    }
                }
                C8541r.m11034b(obj);
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Throwable unused) {
                aVar = new InterfaceC12277x.a(null);
                r10 = i10;
            }
            this.f44025b = null;
            this.f44024a = 4;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.concerts.ConcertHubRoomViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.ConcertHubRoomViewModel$special$$inlined$flatMapLatest$1", m24904f = "ConcertHubRoomViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C12237d extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC12277x>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44029a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f44030b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f44031c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f44032d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConcertHubRoomViewModel f44033e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Map f44034f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12237d(ConcertHubRoomViewModel concertHubRoomViewModel, String str, Map map, Continuation continuation) {
            super(3, continuation);
            this.f44032d = str;
            this.f44033e = concertHubRoomViewModel;
            this.f44034f = map;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC12277x> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            Map map = this.f44034f;
            C12237d c12237d = new C12237d(this.f44033e, this.f44032d, map, continuation);
            c12237d.f44030b = interfaceC4866h;
            c12237d.f44031c = unit;
            return c12237d.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44029a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f44030b;
                C4877m0 c4877m0 = new C4877m0(new C12236c(this.f44033e, this.f44032d, this.f44034f, null));
                this.f44029a = 1;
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

    public /* synthetic */ ConcertHubRoomViewModel(String str, Map map, C19358u c19358u, int i10, C19976g c19976g) {
        this(str, map, (i10 & 4) != 0 ? new C19358u() : c19358u);
    }

    public final InterfaceC4899x0<InterfaceC12277x> getShelvesUiStateFlow() {
        return this.shelvesUiStateFlow;
    }

    public ConcertHubRoomViewModel(String str, Map<String, String> queryParams, C19358u dataSource) {
        C19981l.m26525g(queryParams, "queryParams");
        C19981l.m26525g(dataSource, "dataSource");
        this.dataSource = dataSource;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadShelves = c4677cM6971a;
        this.shelvesUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C12235b(null)), new C12237d(this, str, queryParams, null)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), InterfaceC12277x.b.f44101a);
    }

    public static /* synthetic */ void getShelvesUiStateFlow$annotations() {
    }
}
