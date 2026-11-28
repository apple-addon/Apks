package com.apple.android.music.profiles;

import ai.C8541r;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import bi.C10075n;
import bi.C10083v;
import bi.C10085x;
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
import com.apple.android.music.utils.C15582q0;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p466W8.EnumC7426c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/profiles/RecordLabelViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LNj/r0;", "job", "LNj/r0;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecordLabelViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC4124r0 job;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.RecordLabelViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles.RecordLabelViewModel$getPageResponse$1", m24904f = "RecordLabelViewModel.kt", m24905l = {78}, m24906m = "invokeSuspend")
    public static final class C14069a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f48955a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f48956b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecordLabelViewModel f48957c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48958d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles.RecordLabelViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordLabelViewModel f48959a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GenericProfileViewModel.EnumC14055a f48960b;

            public a(RecordLabelViewModel recordLabelViewModel, GenericProfileViewModel.EnumC14055a enumC14055a) {
                this.f48959a = recordLabelViewModel;
                this.f48960b = enumC14055a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f48959a.handleProfileRequestResponse(mediaApiResponse, this.f48960b);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14069a(String str, RecordLabelViewModel recordLabelViewModel, GenericProfileViewModel.EnumC14055a enumC14055a, Continuation<? super C14069a> continuation) {
            super(2, continuation);
            this.f48956b = str;
            this.f48957c = recordLabelViewModel;
            this.f48958d = enumC14055a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14069a(this.f48956b, this.f48957c, this.f48958d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14069a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f48955a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                RecordLabel recordLabel = new RecordLabel();
                recordLabel.setId(this.f48956b);
                Map<String, String> mapM14324s = C10056H.m14324s(new Pair("views", "top-releases,latest-releases"), new Pair("limit[top-releases]", "15"), new Pair("limit[latest-releases]", "15"));
                recordLabel.setType(Type.RECORD_LABEL.getType());
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(new MediaApiQueryCmd.Builder().forEntity(recordLabel).withUrlQueryParams(mapM14324s).withSources(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8)})).build());
                a aVar = new a(this.f48957c, this.f48958d);
                this.f48955a = 1;
                if (interfaceC4864gQueryEntityWithFlow.collect(aVar, this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordLabelViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public C14085d0 createProfileHeaderData(MediaEntity entity) {
        Description description;
        C19981l.m26525g(entity, "entity");
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(entity, Artwork.EditorialFlavor.BANNER_UBER, false, 2, null);
        String url = editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null;
        boolean z10 = !(url == null || url.length() == 0);
        String id2 = entity.getId();
        Attributes attributes = entity.getAttributes();
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = entity.getAttributes();
        return new C14085d0(id2, name, (attributes2 == null || (description = attributes2.getDescription()) == null) ? null : description.getStandard(), url, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, null, isHeroImageDark(editorialArtwork$default));
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public List<C14107o0> extractShelves(MediaEntity entity) {
        Iterable<String> iterableM14426M0;
        Set<String> setKeySet;
        MediaEntity[] entities;
        Views views;
        String[] order;
        C19981l.m26525g(entity, "entity");
        Meta meta = entity.getMeta();
        if (meta == null || (views = meta.getViews()) == null || (order = views.getOrder()) == null) {
            Map<String, Relationship> views2 = entity.getViews();
            iterableM14426M0 = (views2 == null || (setKeySet = views2.keySet()) == null) ? C10085x.f36819a : C10083v.m14426M0(setKeySet);
        } else {
            iterableM14426M0 = C10075n.m14379m0(order);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableM14426M0) {
            Map<String, Relationship> views3 = entity.getViews();
            Object c14107o0 = null;
            Relationship relationship = views3 != null ? views3.get(str) : null;
            List listM14379m0 = (relationship == null || (entities = relationship.getEntities()) == null) ? null : C10075n.m14379m0(entities);
            List list = listM14379m0;
            if (list != null && !list.isEmpty()) {
                String title = relationship.getTitle();
                EnumC7426c enumC7426c = C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? EnumC7426c.f25134a : EnumC7426c.f25137b;
                int i10 = C19981l.m26521c(str, BaseProfileEpoxyController.RL_LATEST_RELEASES) ? 3 : 2;
                Attributes attributes = relationship.getAttributes();
                c14107o0 = new C14107o0(str, title, listM14379m0, enumC7426c, i10, relationship.getNext(), C15582q0.m19466a(relationship), C19981l.m26521c(attributes != null ? attributes.getDisplayStyle() : null, EditorialElement.DisplayStyle.EXPANDED), 13984);
            }
            if (c14107o0 != null) {
                arrayList.add(c14107o0);
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.EnumC14055a requestProfileType) {
        InterfaceC4124r0 interfaceC4124r0;
        C19981l.m26525g(requestProfileType, "requestProfileType");
        String id2 = getId();
        if (id2 == null) {
            return;
        }
        InterfaceC4124r0 interfaceC4124r1 = this.job;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.job) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.job = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(getGenericProfileErrorHandler()), null, new C14069a(id2, this, requestProfileType, null), 2);
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "label_page";
    }
}
