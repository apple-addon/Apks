package com.apple.android.music.room2;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9165e0;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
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
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0110p;
import p010Aa.C0111q;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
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
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/room2/PathRoomViewModel;", "Landroidx/lifecycle/b0;", "", "path", "", "queryParams", "LAa/q;", "dataSource", "<init>", "(Ljava/lang/String;Ljava/util/Map;LAa/q;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "isTrackRoom", "(Ljava/util/List;)Z", "prepareEntities", "(Ljava/util/List;)Ljava/util/List;", "", "reloadPage", "()V", "LPj/h;", "loadPage", "LPj/h;", "LQj/x0;", "Lcom/apple/android/music/room2/b;", "roomUiStateFlow", "LQj/x0;", "getRoomUiStateFlow", "()LQj/x0;", "getRoomUiStateFlow$annotations", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class PathRoomViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final InterfaceC4682h<Unit> loadPage;
    private final InterfaceC4899x0<InterfaceC14612b> roomUiStateFlow;

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14606a implements C9165e0.c {

        /* JADX INFO: renamed from: a */
        public final String f50037a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f50038b;

        public C14606a(String str, Map<String, String> queryParams) {
            C19981l.m26525g(queryParams, "queryParams");
            this.f50037a = str;
            this.f50038b = queryParams;
        }

        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: a */
        public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
            return new PathRoomViewModel(this.f50037a, this.f50038b, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room2.PathRoomViewModel$reloadPage$1", m24904f = "PathRoomViewModel.kt", m24905l = {132}, m24906m = "invokeSuspend")
    public static final class C14607b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50039a;

        public C14607b(Continuation<? super C14607b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PathRoomViewModel.this.new C14607b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14607b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50039a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = PathRoomViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f50039a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$1", m24904f = "PathRoomViewModel.kt", m24905l = {41}, m24906m = "invokeSuspend")
    public static final class C14608c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50041a;

        public C14608c(Continuation<? super C14608c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PathRoomViewModel.this.new C14608c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C14608c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50041a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = PathRoomViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f50041a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room2.PathRoomViewModel$roomUiStateFlow$2$1", m24904f = "PathRoomViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14609d extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC14612b>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50043a;

        public C14609d(Continuation<? super C14609d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14609d c14609d = PathRoomViewModel.this.new C14609d(continuation);
            c14609d.f50043a = obj;
            return c14609d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC14612b> continuation) {
            return ((C14609d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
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
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f50043a;
            List listM14379m0 = null;
            listM14379m0 = null;
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM14379m0 = C10075n.m14379m0(errors);
                }
                return new InterfaceC14612b.a(listM14379m0);
            }
            MediaEntity[] data = mediaApiResponse.getData();
            boolean z10 = (data != null ? (MediaEntity) C10075n.m14359S(data) : null) instanceof Room;
            PathRoomViewModel pathRoomViewModel = PathRoomViewModel.this;
            if (z10) {
                MediaEntity[] data2 = mediaApiResponse.getData();
                MediaEntity mediaEntity = data2 != null ? (MediaEntity) C10075n.m14359S(data2) : null;
                List<MediaEntity> listPrepareEntities = pathRoomViewModel.prepareEntities((mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities));
                List<MediaEntity> list = listPrepareEntities;
                if (list == null || list.isEmpty()) {
                    return new InterfaceC14612b.a(null);
                }
                return new InterfaceC14612b.c((mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay(), null, null, listPrepareEntities, mediaEntity != null ? mediaEntity.getId() : null, ((mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null || (resourceTypes = attributes2.getResourceTypes()) == null) ? 0 : resourceTypes.length) > 1);
            }
            MediaEntity[] data3 = mediaApiResponse.getData();
            List<MediaEntity> listPrepareEntities2 = pathRoomViewModel.prepareEntities(data3 != null ? C10075n.m14379m0(data3) : null);
            List<MediaEntity> list2 = listPrepareEntities2;
            if (list2 == null || list2.isEmpty()) {
                return new InterfaceC14612b.a(null);
            }
            List<MediaEntity> list3 = listPrepareEntities2;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaEntity) it.next()).getType());
            }
            int size = C10083v.m14433R0(arrayList).size();
            RoomAttributes attributes3 = mediaApiResponse.getAttributes();
            String shortTitle = attributes3 != null ? attributes3.getShortTitle() : null;
            RoomAttributes attributes4 = mediaApiResponse.getAttributes();
            String shortTitle2 = attributes4 != null ? attributes4.getShortTitle() : null;
            RoomAttributes attributes5 = mediaApiResponse.getAttributes();
            return new InterfaceC14612b.c(shortTitle, shortTitle2, attributes5 != null ? attributes5.getSubtitle() : null, listPrepareEntities2, null, size > 1);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room2.PathRoomViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.room2.PathRoomViewModel$special$$inlined$flatMapLatest$1", m24904f = "PathRoomViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C14610e extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC14612b>, Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50045a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f50046b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f50047c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C0111q f50048d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f50049e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Map f50050f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ PathRoomViewModel f50051g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14610e(Continuation continuation, C0111q c0111q, String str, Map map, PathRoomViewModel pathRoomViewModel) {
            super(3, continuation);
            this.f50048d = c0111q;
            this.f50049e = str;
            this.f50050f = map;
            this.f50051g = pathRoomViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC14612b> interfaceC4866h, Unit unit, Continuation<? super Unit> continuation) {
            C14610e c14610e = new C14610e(continuation, this.f50048d, this.f50049e, this.f50050f, this.f50051g);
            c14610e.f50046b = interfaceC4866h;
            c14610e.f50047c = unit;
            return c14610e.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50045a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f50046b;
                C4877m0 c4877m0 = new C4877m0(new C0110p(this.f50049e, this.f50050f, null));
                C7858c c7858c = C4087Y.f13770a;
                C5496k c5496kM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), this.f50051g.new C14609d(null));
                this.f50045a = 1;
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

    public PathRoomViewModel(String str, Map map, C0111q c0111q, int i10, C19976g c19976g) {
        this(str, map, (i10 & 4) != 0 ? new C0111q() : c0111q);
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
                if (C19981l.m26521c(((MediaEntity) it.next()).getType(), Type.SONGS.getType()) && (i10 = i10 + 1) < 0) {
                    C10076o.m14395y();
                    throw null;
                }
            }
        }
        return i10 > entities.size() / 2;
    }

    public final InterfaceC4899x0<InterfaceC14612b> getRoomUiStateFlow() {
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
            if (C19981l.m26521c(((MediaEntity) obj).getType(), Type.SONGS.getType())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void reloadPage() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14607b(null), 3);
    }

    public PathRoomViewModel(String str, Map<String, String> queryParams, C0111q dataSource) {
        C19981l.m26525g(queryParams, "queryParams");
        C19981l.m26525g(dataSource, "dataSource");
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.roomUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C14608c(null)), new C14610e(null, dataSource, str, queryParams, this)), C9161c0.m12808a(this), InterfaceC4893u0.a.m7129a(2), InterfaceC14612b.b.f50054a);
    }

    public static /* synthetic */ void getRoomUiStateFlow$annotations() {
    }
}
