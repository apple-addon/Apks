package com.apple.android.music.profiles;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.RecordLabel;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.utils.C4170q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/profiles/RecordLabelViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecordLabelViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC1721r0 job;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.RecordLabelViewModel$getPageResponse$1", f = "RecordLabelViewModel.kt", l = {78}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f47668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecordLabelViewModel f47669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ GenericProfileViewModel.a f47670d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.RecordLabelViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0556a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RecordLabelViewModel f47671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GenericProfileViewModel.a f47672b;

            public C0556a(RecordLabelViewModel recordLabelViewModel, GenericProfileViewModel.a aVar) {
                this.f47671a = recordLabelViewModel;
                this.f47672b = aVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f47671a.handleProfileRequestResponse(mediaApiResponse, this.f47672b);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, RecordLabelViewModel recordLabelViewModel, GenericProfileViewModel.a aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f47668b = str;
            this.f47669c = recordLabelViewModel;
            this.f47670d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f47668b, this.f47669c, this.f47670d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47667a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                RecordLabel recordLabel = new RecordLabel();
                recordLabel.setId(this.f47668b);
                Map<String, String> mapS = p042bi.H.s(new Pair("views", "top-releases,latest-releases"), new Pair("limit[top-releases]", "15"), new Pair("limit[latest-releases]", "15"));
                recordLabel.setType(Type.RECORD_LABEL.getType());
                InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(new MediaApiQueryCmd.Builder().forEntity(recordLabel).withUrlQueryParams(mapS).withSources(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)})).build());
                C0556a c0556a = new C0556a(this.f47669c, this.f47670d);
                this.f47667a = 1;
                if (interfaceC1832gQueryEntityWithFlow.collect(c0556a, this) == aVar) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordLabelViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public d0 createProfileHeaderData(MediaEntity entity) {
        Description description;
        kotlin.jvm.internal.l.g(entity, "entity");
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(entity, Artwork.EditorialFlavor.BANNER_UBER, false, 2, null);
        String url = editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null;
        boolean z10 = !(url == null || url.length() == 0);
        String id2 = entity.getId();
        Attributes attributes = entity.getAttributes();
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = entity.getAttributes();
        return new d0(id2, name, (attributes2 == null || (description = attributes2.getDescription()) == null) ? null : description.getStandard(), url, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, null, isHeroImageDark(editorialArtwork$default));
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public List<o0> extractShelves(MediaEntity entity) {
        Iterable<String> iterableM0;
        Set<String> setKeySet;
        MediaEntity[] entities;
        Views views;
        String[] order;
        kotlin.jvm.internal.l.g(entity, "entity");
        Meta meta = entity.getMeta();
        if (meta == null || (views = meta.getViews()) == null || (order = views.getOrder()) == null) {
            Map<String, Relationship> views2 = entity.getViews();
            iterableM0 = (views2 == null || (setKeySet = views2.keySet()) == null) ? p042bi.x.f36258a : p042bi.v.M0(setKeySet);
        } else {
            iterableM0 = p042bi.n.m0(order);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableM0) {
            Map<String, Relationship> views3 = entity.getViews();
            Object o0Var = null;
            Relationship relationship = views3 != null ? views3.get(str) : null;
            List listM0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : p042bi.n.m0(entities);
            List list = listM0;
            if (list != null && !list.isEmpty()) {
                String title = relationship.getTitle();
                W8.c cVar = kotlin.jvm.internal.l.c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? W8.c.f24804a : W8.c.f24807b;
                int i10 = kotlin.jvm.internal.l.c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? 3 : 2;
                Attributes attributes = relationship.getAttributes();
                o0Var = new o0(str, title, listM0, cVar, i10, relationship.getNext(), C4170q0.a(relationship), kotlin.jvm.internal.l.c(attributes != null ? attributes.getDisplayStyle() : null, EditorialElement.DisplayStyle.EXPANDED), 13984);
            }
            if (o0Var != null) {
                arrayList.add(o0Var);
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.a requestProfileType) {
        InterfaceC1721r0 interfaceC1721r0;
        kotlin.jvm.internal.l.g(requestProfileType, "requestProfileType");
        String id2 = getId();
        if (id2 == null) {
            return;
        }
        InterfaceC1721r0 interfaceC1721r1 = this.job;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.job) != null) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        this.job = C1699g.c(aVarA, Xj.b.f26480b.plus(getGenericProfileErrorHandler()), null, new a(id2, this, requestProfileType, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "label_page";
    }
}
