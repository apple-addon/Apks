package com.apple.android.music.room2;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Pj.h;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import Rj.k;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import androidx.lifecycle.e0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Room;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.n;
import p042bi.o;
import p042bi.v;
import p150gi.i;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/room2/PathRoomViewModel;", "Landroidx/lifecycle/b0;", "", "path", "", "queryParams", "LAa/q;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;LAa/q;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "isTrackRoom", "(Ljava/util/List;)Z", "prepareEntities", "(Ljava/util/List;)Ljava/util/List;", "", "reloadPage", "()V", "LPj/h;", "loadPage", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/room2/b;", "roomUiStateFlow", "LQj/x0;", "getRoomUiStateFlow", "()LQj/x0;", "getRoomUiStateFlow$annotations", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PathRoomViewModel extends b0 {
    public static final int $stable = 8;
    private final h<Unit> loadPage;
    private final x0<com.apple.android.music.room2.b> roomUiStateFlow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f48677b;

        public a(String str, Map<String, String> queryParams) {
            l.g(queryParams, "queryParams");
            this.f48676a = str;
            this.f48677b = queryParams;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new PathRoomViewModel(this.f48676a, this.f48677b, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$reloadPage$1", f = "PathRoomViewModel.kt", l = {132}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48678a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PathRoomViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48678a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = PathRoomViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48678a = 1;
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
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$1", f = "PathRoomViewModel.kt", l = {41}, m = "invokeSuspend")
    public static final class c extends i implements p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48680a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PathRoomViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48680a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = PathRoomViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f48680a = 1;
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
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$2$1", f = "PathRoomViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<MediaApiResponse, Continuation<? super com.apple.android.music.room2.b>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48682a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = PathRoomViewModel.this.new d(continuation);
            dVar.f48682a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super com.apple.android.music.room2.b> continuation) {
            return ((d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            Attributes attributes;
            Title title;
            Attributes attributes2;
            String[] resourceTypes;
            Map<String, Relationship> relationships;
            Relationship relationship;
            MediaEntity[] entities;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f48682a;
            List listM0 = null;
            listM0 = null;
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM0 = n.m0(errors);
                }
                return new com.apple.android.music.room2.b.a(listM0);
            }
            MediaEntity[] data = mediaApiResponse.getData();
            boolean z10 = (data != null ? (MediaEntity) n.S(data) : null) instanceof Room;
            PathRoomViewModel pathRoomViewModel = PathRoomViewModel.this;
            if (z10) {
                MediaEntity[] data2 = mediaApiResponse.getData();
                MediaEntity mediaEntity = data2 != null ? (MediaEntity) n.S(data2) : null;
                List<MediaEntity> listPrepareEntities = pathRoomViewModel.prepareEntities((mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) ? null : n.m0(entities));
                List<MediaEntity> list = listPrepareEntities;
                if (list == null || list.isEmpty()) {
                    return new com.apple.android.music.room2.b.a(null);
                }
                return new com.apple.android.music.room2.b.c((mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay(), null, null, listPrepareEntities, mediaEntity != null ? mediaEntity.getId() : null, ((mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null || (resourceTypes = attributes2.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1);
            }
            MediaEntity[] data3 = mediaApiResponse.getData();
            List<MediaEntity> listPrepareEntities2 = pathRoomViewModel.prepareEntities(data3 != null ? n.m0(data3) : null);
            List<MediaEntity> list2 = listPrepareEntities2;
            if (list2 == null || list2.isEmpty()) {
                return new com.apple.android.music.room2.b.a(null);
            }
            List<MediaEntity> list3 = listPrepareEntities2;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaEntity) it.next()).getType());
            }
            int size = v.R0(arrayList).size();
            RoomAttributes attributes3 = mediaApiResponse.getAttributes();
            String shortTitle = attributes3 != null ? attributes3.getShortTitle() : null;
            RoomAttributes attributes4 = mediaApiResponse.getAttributes();
            String shortTitle2 = attributes4 != null ? attributes4.getShortTitle() : null;
            RoomAttributes attributes5 = mediaApiResponse.getAttributes();
            return new com.apple.android.music.room2.b.c(shortTitle, shortTitle2, attributes5 != null ? attributes5.getSubtitle() : null, listPrepareEntities2, null, size > 1);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room2.PathRoomViewModel$special$$inlined$flatMapLatest$1", f = "PathRoomViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class e extends i implements q<InterfaceC1833h<? super com.apple.android.music.room2.b>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f48685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Aa.q f48687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f48688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Map f48689f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ PathRoomViewModel f48690g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Continuation continuation, Aa.q qVar, String str, Map map, PathRoomViewModel pathRoomViewModel) {
            super(3, continuation);
            this.f48687d = qVar;
            this.f48688e = str;
            this.f48689f = map;
            this.f48690g = pathRoomViewModel;
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.room2.b> interfaceC1833h, Unit unit, Continuation<? super Unit> continuation) {
            e eVar = new e(continuation, this.f48687d, this.f48688e, this.f48689f, this.f48690g);
            eVar.f48685b = interfaceC1833h;
            eVar.f48686c = unit;
            return eVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48684a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f48685b;
                m0 m0Var = new m0(new Aa.p(this.f48688e, this.f48689f, null));
                Xj.c cVar = Y.f13596a;
                k kVarC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), this.f48690g.new d(null));
                this.f48684a = 1;
                if (Q0.q(interfaceC1833h, kVarC, this) == aVar) {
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

    public PathRoomViewModel(String str, Map map, Aa.q qVar, int i10, C5263g c5263g) {
        this(str, map, (i10 & 4) != 0 ? new Aa.q() : qVar);
    }

    private final boolean isTrackRoom(List<? extends MediaEntity> entities) {
        int i10;
        List<? extends MediaEntity> list = entities;
        if ((list instanceof Collection) && list.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it = list.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (l.c(((MediaEntity) it.next()).getType(), Type.SONGS.getType()) && (i10 = i10 + 1) < 0) {
                    o.y();
                    throw null;
                }
            }
        }
        return i10 > entities.size() / 2;
    }

    public final x0<com.apple.android.music.room2.b> getRoomUiStateFlow() {
        return this.roomUiStateFlow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<MediaEntity> prepareEntities(List<? extends MediaEntity> entities) {
        List<? extends MediaEntity> list = entities;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (!isTrackRoom(entities)) {
            return entities;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : entities) {
            if (l.c(((MediaEntity) obj).getType(), Type.SONGS.getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void reloadPage() {
        C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    public PathRoomViewModel(String str, Map<String, String> queryParams, Aa.q dataSource) {
        l.g(queryParams, "queryParams");
        l.g(dataSource, "dataSource");
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.roomUiStateFlow = Q0.E(Q0.H(new C1849y(Q0.D(cVarA), new c(null)), new e(null, dataSource, str, queryParams, this)), c0.a(this), u0.a.a(2), com.apple.android.music.room2.b.C0566b.f48693a);
    }

    public static /* synthetic */ void getRoomUiStateFlow$annotations() {
    }
}
