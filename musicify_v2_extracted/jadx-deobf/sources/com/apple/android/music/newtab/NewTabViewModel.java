package com.apple.android.music.newtab;

import ai.C8537n;
import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10075n;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.C12947Q0;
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
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p303O9.C4413e;
import p303O9.C4414f;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4682h;
import p347Qb.C4777a;
import p355Qj.C4863f0;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p376Rj.C5496k;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19418a1;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R$\u0010'\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R#\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*8\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0015\u001a\u0004\b.\u0010/¨\u00061"}, m26487d2 = {"Lcom/apple/android/music/newtab/NewTabViewModel;", "Landroidx/lifecycle/b0;", "LO9/f;", "dataSource", "<init>", "(LO9/f;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "editorialElements", "prepareMainContentData", "(Ljava/util/List;)Ljava/util/List;", "element", "", "isEditorialIncluded", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "fcKind", "isValidFcKind", "(I)Z", "", "reload", "()V", "LO9/f;", "LPj/h;", "loadPage", "LPj/h;", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "fcStructureTypeAdapter", "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;", "", Event.PAGE_ID, "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "pageRecoId", "getPageRecoId", "setPageRecoId", "rootUrl", "getRootUrl", "setRootUrl", "LQj/x0;", "Lcom/apple/android/music/newtab/f;", "newTabUiStateFlow", "LQj/x0;", "getNewTabUiStateFlow", "()LQj/x0;", "getNewTabUiStateFlow$annotations", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NewTabViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final C4414f dataSource;
    private final FcStructureTypeAdapter fcStructureTypeAdapter;
    private final InterfaceC4682h<Unit> loadPage;
    private final InterfaceC4899x0<InterfaceC13436f> newTabUiStateFlow;
    private String pageId;
    private String pageRecoId;
    private String rootUrl;

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$1", m24904f = "NewTabViewModel.kt", m24905l = {61}, m24906m = "invokeSuspend")
    public static final class C13425a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46903a;

        public C13425a(Continuation<? super C13425a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewTabViewModel.this.new C13425a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4866h<? super Unit> interfaceC4866h, Continuation<? super Unit> continuation) {
            return ((C13425a) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46903a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = NewTabViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f46903a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$2", m24904f = "NewTabViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C13426b extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<? super Boolean>, Object> {
        public C13426b() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13426b(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Unit unit, Continuation<? super Boolean> continuation) {
            return ((C13426b) create(unit, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0020  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (C0767v.m1394e().m26791a().isLoggedIn()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j()) {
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

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$3", m24904f = "NewTabViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C13427c extends AbstractC18781i implements InterfaceC21238q<Boolean, String, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ boolean f46905a;

        /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f46906a;

            static {
                int[] iArr = new int[EnumC15595x.values().length];
                try {
                    iArr[EnumC15595x.NOT_CIP_ELIGIBLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC15595x.CIP_ELIGIBLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC15595x.CIP_CHECK_IN_PROGRESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC15595x.HAS_CIP_LINKED_INDICATOR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f46906a = iArr;
            }
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(Boolean bool, String str, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            C13427c c13427c = new C13427c(3, continuation);
            c13427c.f46905a = zBooleanValue;
            return c13427c.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            boolean z10 = this.f46905a;
            int i10 = a.f46906a[C15564i.m19436s().ordinal()];
            boolean z11 = true;
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4) {
                    throw new C8537n();
                }
            } else if (!z10) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$4$1", m24904f = "NewTabViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C13428d extends AbstractC18781i implements InterfaceC21237p<MediaApiResponse, Continuation<? super InterfaceC13436f>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f46907a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f46909c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13428d(boolean z10, Continuation<? super C13428d> continuation) {
            super(2, continuation);
            this.f46909c = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13428d c13428d = NewTabViewModel.this.new C13428d(this.f46909c, continuation);
            c13428d.f46907a = obj;
            return c13428d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(MediaApiResponse mediaApiResponse, Continuation<? super InterfaceC13436f> continuation) {
            return ((C13428d) create(mediaApiResponse, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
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
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f46907a;
            List listM14379m0 = null;
            String id2 = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(data)) == null) ? null : mediaEntity.getId();
            NewTabViewModel newTabViewModel = NewTabViewModel.this;
            newTabViewModel.setPageId(id2);
            newTabViewModel.setPageRecoId((mediaApiResponse == null || (meta = mediaApiResponse.getMeta()) == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            if (mediaApiResponse == null || !((errors2 = mediaApiResponse.getErrors()) == null || errors2.length == 0)) {
                if (mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    listM14379m0 = C10075n.m14379m0(errors);
                }
                return new InterfaceC13436f.a(listM14379m0);
            }
            MediaEntity[] data2 = mediaApiResponse.getData();
            MediaEntity mediaEntity2 = data2 != null ? (MediaEntity) C10075n.m14359S(data2) : null;
            if (mediaEntity2 == null || (href = mediaEntity2.getUrl()) == null) {
                href = mediaEntity2 != null ? mediaEntity2.getHref() : null;
            }
            newTabViewModel.setRootUrl(href);
            MediaEntity mediaEntity3 = (mediaEntity2 == null || (relationships2 = mediaEntity2.getRelationships()) == null || (relationship2 = relationships2.get(Grouping.Relationship.TABS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
            MediaEntity[] entities2 = (mediaEntity3 == null || (relationships = mediaEntity3.getRelationships()) == null || (relationship = relationships.get("children")) == null) ? null : relationship.getEntities();
            if (entities2 == null || entities2.length == 0) {
                return new InterfaceC13436f.a(null);
            }
            ArrayList arrayList = new ArrayList();
            for (MediaEntity mediaEntity4 : entities2) {
                if (newTabViewModel.isEditorialIncluded(mediaEntity4)) {
                    arrayList.add(mediaEntity4);
                }
            }
            return new InterfaceC13436f.c(newTabViewModel.prepareMainContentData(arrayList), this.f46909c);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$reload$1", m24904f = "NewTabViewModel.kt", m24905l = {125}, m24906m = "invokeSuspend")
    public static final class C13429e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46910a;

        public C13429e(Continuation<? super C13429e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewTabViewModel.this.new C13429e(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C13429e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46910a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4682h interfaceC4682h = NewTabViewModel.this.loadPage;
                Unit unit = Unit.f64582a;
                this.f46910a = 1;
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

    /* JADX INFO: renamed from: com.apple.android.music.newtab.NewTabViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabViewModel$special$$inlined$flatMapLatest$1", m24904f = "NewTabViewModel.kt", m24905l = {189}, m24906m = "invokeSuspend")
    public static final class C13430f extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super InterfaceC13436f>, Boolean, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f46912a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4866h f46913b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f46914c;

        public C13430f(Continuation continuation) {
            super(3, continuation);
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4866h<? super InterfaceC13436f> interfaceC4866h, Boolean bool, Continuation<? super Unit> continuation) {
            C13430f c13430f = NewTabViewModel.this.new C13430f(continuation);
            c13430f.f46913b = interfaceC4866h;
            c13430f.f46914c = bool;
            return c13430f.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f46912a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4866h interfaceC4866h = this.f46913b;
                boolean zBooleanValue = ((Boolean) this.f46914c).booleanValue();
                NewTabViewModel newTabViewModel = NewTabViewModel.this;
                newTabViewModel.dataSource.getClass();
                C4877m0 c4877m0 = new C4877m0(new C4413e(2, null));
                C7858c c7858c = C4087Y.f13770a;
                C5496k c5496kM16665C = C12947Q0.m16665C(C12947Q0.m16696z(c4877m0, ExecutorC7857b.f26834b), newTabViewModel.new C13428d(zBooleanValue, null));
                this.f46912a = 1;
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
                        if (C19981l.m26521c(mediaEntity2.getType(), Type.SONGS.getType())) {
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

    public final InterfaceC4899x0<InterfaceC13436f> getNewTabUiStateFlow() {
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
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C13429e(null), 3);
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

    public NewTabViewModel(C4414f c4414f, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new C4414f() : c4414f);
    }

    public NewTabViewModel(C4414f dataSource) {
        C19981l.m26525g(dataSource, "dataSource");
        this.dataSource = dataSource;
        C4677c c4677cM6971a = C4685k.m6971a(-1, 6, null);
        this.loadPage = c4677cM6971a;
        this.fcStructureTypeAdapter = new FcStructureTypeAdapter();
        C5496k c5496kM16665C = C12947Q0.m16665C(new C4900y(C12947Q0.m16666D(c4677cM6971a), new C13425a(null)), new C13426b(2, null));
        C19418a1.f62237a.getClass();
        this.newTabUiStateFlow = C12947Q0.m16667E(C12947Q0.m16670H(new C4863f0(c5496kM16665C, C19418a1.m25760a(), new C13427c(3, null)), new C13430f(null)), C9161c0.m12808a(this), InterfaceC4893u0.a.f16419b, InterfaceC13436f.b.f46925a);
    }

    public static /* synthetic */ void getNewTabUiStateFlow$annotations() {
    }
}
