package com.apple.android.music.newtab;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Pj.h;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import Qj.f0;
import Qj.m0;
import Qj.u0;
import Qj.x0;
import Rj.k;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.typeadapter.FcStructureTypeAdapter;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p150gi.i;
import p202ja.a1;
import p308oi.p;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0015\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/apple/android/music/newtab/NewTabViewModel;", "Landroidx/lifecycle/b0;", "LO9/f;", "dataSource", "<init>", "(LO9/f;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "editorialElements", "prepareMainContentData", "(Ljava/util/List;)Ljava/util/List;", "element", "", "isEditorialIncluded", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "fcKind", "isValidFcKind", "(I)Z", "", "reload", "()V", "LO9/f;", "LPj/h;", "loadPage", "LPj/h;", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "fcStructureTypeAdapter", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "", Event.PAGE_ID, "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "pageRecoId", "getPageRecoId", "setPageRecoId", "rootUrl", "getRootUrl", "setRootUrl", "LQj/x0;", "Lcom/apple/android/music/newtab/f;", "newTabUiStateFlow", "LQj/x0;", "getNewTabUiStateFlow", "()LQj/x0;", "getNewTabUiStateFlow$annotations", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewTabViewModel extends b0 {
    public static final int $stable = 8;
    private final O9.f dataSource;
    private final FcStructureTypeAdapter fcStructureTypeAdapter;
    private final h<Unit> loadPage;
    private final x0<com.apple.android.music.newtab.f> newTabUiStateFlow;
    private String pageId;
    private String pageRecoId;
    private String rootUrl;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$1", f = "NewTabViewModel.kt", l = {61}, m = "invokeSuspend")
    public static final class a extends i implements p<InterfaceC1833h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45654a;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewTabViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super Unit> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45654a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = NewTabViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f45654a = 1;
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
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$2", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements p<Unit, Continuation<? super Boolean>, Object> {
        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((b) create(unit, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (v.e().a().isLoggedIn()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$3", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements q<Boolean, String, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f45656a;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f45657a;

            static {
                int[] iArr = new int[EnumC4182x.values().length];
                try {
                    iArr[EnumC4182x.NOT_CIP_ELIGIBLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4182x.CIP_ELIGIBLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4182x.CIP_CHECK_IN_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4182x.HAS_CIP_LINKED_INDICATOR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f45657a = iArr;
            }
        }

        @Override // p308oi.q
        public final Object invoke(Boolean bool, String str, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            c cVar = new c(3, continuation);
            cVar.f45656a = zBooleanValue;
            return cVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            boolean z10 = this.f45656a;
            int i10 = a.f45657a[C4153i.s().ordinal()];
            boolean z11 = true;
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new n();
                }
            } else if (!z10) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$4$1", f = "NewTabViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<MediaApiResponse, Continuation<? super com.apple.android.music.newtab.f>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f45658a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f45660c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f45660c = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = NewTabViewModel.this.new d(this.f45660c, continuation);
            dVar.f45658a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super com.apple.android.music.newtab.f> continuation) {
            return ((d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Error[] errors;
            Error[] errors2;
            String href;
            Map<String, Relationship> relationships;
            Relationship relationship;
            Map<String, Relationship> relationships2;
            Relationship relationship2;
            MediaEntity[] entities;
            Meta meta;
            Metrics metrics;
            MediaEntity[] data;
            MediaEntity mediaEntity;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f45658a;
            List listM0 = null;
            String id2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) p042bi.n.S(data)) == null) ? null : mediaEntity.getId();
            NewTabViewModel newTabViewModel = NewTabViewModel.this;
            newTabViewModel.setPageId(id2);
            newTabViewModel.setPageRecoId((mediaApiResponse == null || (meta = mediaApiResponse.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM0 = p042bi.n.m0(errors);
                }
                return new com.apple.android.music.newtab.f.a(listM0);
            }
            MediaEntity[] data2 = mediaApiResponse.getData();
            MediaEntity mediaEntity2 = data2 != null ? (MediaEntity) p042bi.n.S(data2) : null;
            if (mediaEntity2 == null || (href = mediaEntity2.getUrl()) == null) {
                href = mediaEntity2 != null ? mediaEntity2.getHref() : null;
            }
            newTabViewModel.setRootUrl(href);
            MediaEntity mediaEntity3 = (mediaEntity2 == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
            MediaEntity[] entities2 = (mediaEntity3 == null || (relationships = mediaEntity3.getRelationships()) == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
            if (entities2 == null || entities2.length == 0) {
                return new com.apple.android.music.newtab.f.a(null);
            }
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity4 : entities2) {
                if (newTabViewModel.isEditorialIncluded(mediaEntity4)) {
                    arrayList.add(mediaEntity4);
                }
            }
            return new com.apple.android.music.newtab.f.c(newTabViewModel.prepareMainContentData(arrayList), this.f45660c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$reload$1", f = "NewTabViewModel.kt", l = {125}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45661a;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewTabViewModel.this.new e(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45661a;
            if (i10 == 0) {
                r.b(obj);
                h hVar = NewTabViewModel.this.loadPage;
                Unit unit = Unit.f62964a;
                this.f45661a = 1;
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
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabViewModel$special$$inlined$flatMapLatest$1", f = "NewTabViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends i implements q<InterfaceC1833h<? super com.apple.android.music.newtab.f>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC1833h f45664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f45665c;

        public f(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p308oi.q
        public final Object invoke(InterfaceC1833h<? super com.apple.android.music.newtab.f> interfaceC1833h, Boolean bool, Continuation<? super Unit> continuation) {
            f fVar = NewTabViewModel.this.new f(continuation);
            fVar.f45664b = interfaceC1833h;
            fVar.f45665c = bool;
            return fVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45663a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = this.f45664b;
                boolean zBooleanValue = ((Boolean) this.f45665c).booleanValue();
                NewTabViewModel newTabViewModel = NewTabViewModel.this;
                newTabViewModel.dataSource.getClass();
                m0 m0Var = new m0(new O9.e(2, null));
                Xj.c cVar = Y.f13596a;
                k kVarC = Q0.C(Q0.z(m0Var, Xj.b.f26480b), newTabViewModel.new d(zBooleanValue, null));
                this.f45663a = 1;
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

    public NewTabViewModel() {
        this(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isEditorialIncluded(MediaEntity element) {
        String kind = element.getKind();
        Integer numValueOf = kind != null ? Integer.valueOf(Integer.parseInt(kind)) : null;
        return (element instanceof EditorialElement) && numValueOf != null && isValidFcKind(numValueOf.intValue()) && !((EditorialElement) element).shouldExclude();
    }

    private final boolean isValidFcKind(int fcKind) {
        if (fcKind == 322 || fcKind == 323) {
            return false;
        }
        return this.fcStructureTypeAdapter.isValidFcKind(fcKind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final List<MediaEntity> prepareMainContentData(List<? extends MediaEntity> editorialElements) {
        String editorialElementKind;
        ArrayList arrayList;
        Relationship relationship;
        Relationship relationship2;
        for (MediaEntity mediaEntity : editorialElements) {
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            MediaEntity[] entities = (relationships == null || (relationship2 = relationships.get("contents")) == null) ? null : relationship2.getEntities();
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes != null && (editorialElementKind = attributes.getEditorialElementKind()) != null && Integer.parseInt(editorialElementKind) == 327) {
                if (entities != null) {
                    arrayList = new ArrayList();
                    for (MediaEntity mediaEntity2 : entities) {
                        if (l.c(mediaEntity2.getType(), Type.SONGS.getType())) {
                            arrayList.add(mediaEntity2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
                if (relationships2 != null && (relationship = relationships2.get("contents")) != null) {
                    relationship.setEntities(arrayList != null ? (MediaEntity[]) arrayList.toArray(new MediaEntity[0]) : null);
                }
            }
        }
        return editorialElements;
    }

    public final x0<com.apple.android.music.newtab.f> getNewTabUiStateFlow() {
        return this.newTabUiStateFlow;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageRecoId() {
        return this.pageRecoId;
    }

    public final String getRootUrl() {
        return this.rootUrl;
    }

    public final void reload() {
        C1699g.c(c0.a(this), null, null, new e(null), 3);
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setPageRecoId(String str) {
        this.pageRecoId = str;
    }

    public final void setRootUrl(String str) {
        this.rootUrl = str;
    }

    public NewTabViewModel(O9.f fVar, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new O9.f() : fVar);
    }

    public NewTabViewModel(O9.f dataSource) {
        l.g(dataSource, "dataSource");
        this.dataSource = dataSource;
        Pj.c cVarA = Pj.k.a(-1, 6, null);
        this.loadPage = cVarA;
        this.fcStructureTypeAdapter = new FcStructureTypeAdapter();
        k kVarC = Q0.C(new C1849y(Q0.D(cVarA), new a(null)), new b(2, null));
        a1.f60659a.getClass();
        this.newTabUiStateFlow = Q0.E(Q0.H(new f0(kVarC, a1.a(), new c(3, null)), new f(null)), c0.a(this), u0.a.f16219b, com.apple.android.music.newtab.f.b.f45676a);
    }

    public static /* synthetic */ void getNewTabUiStateFlow$annotations() {
    }
}
