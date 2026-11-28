package com.apple.android.music.profiles;

import C3.C0984b;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C4170q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\rJ\"\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/apple/android/music/profiles/CuratorViewModel;", "Lcom/apple/android/music/profiles/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "fetchAppleCuratorGrouping", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCuratorIDFromLibrary", "LM6/d;", "itemInfo", "", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Lcom/apple/android/music/profiles/d0;", "createProfileHeaderData", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/profiles/d0;", "", "Lcom/apple/android/music/profiles/o0;", "extractShelves", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/r0;", "curatorPageRequestJob", "LNj/r0;", "", "params", "Ljava/util/Map;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CuratorViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private InterfaceC1721r0 curatorPageRequestJob;
    private final Map<String, String> params;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {124}, m = "fetchAppleCuratorGrouping")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CuratorViewModel f47566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f47567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f47568c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47570e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47568c = obj;
            this.f47570e |= Integer.MIN_VALUE;
            return CuratorViewModel.this.fetchAppleCuratorGrouping(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements p308oi.l<Artwork, Boolean> {
        @Override // p308oi.l
        public final Boolean invoke(Artwork artwork) {
            return Boolean.valueOf(((CuratorViewModel) this.receiver).isHeroImageDark(artwork));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {BR.isExplanationVisible}, m = "getCuratorIDFromLibrary")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CuratorViewModel f47571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47572b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47574d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47572b = obj;
            this.f47574d |= Integer.MIN_VALUE;
            return CuratorViewModel.this.getCuratorIDFromLibrary(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel$getPageResponse$2", f = "CuratorViewModel.kt", l = {64, 98}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiRepository f47575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f47577c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ GenericProfileViewModel.a f47579e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ CuratorViewModel f47580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GenericProfileViewModel.a f47581b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Nj.G f47582c;

            public a(CuratorViewModel curatorViewModel, GenericProfileViewModel.a aVar, Nj.G g10) {
                this.f47580a = curatorViewModel;
                this.f47581b = aVar;
                this.f47582c = g10;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    MediaEntity[] data = mediaApiResponse.getData();
                    CuratorViewModel curatorViewModel = this.f47580a;
                    if (data != null) {
                        if (!(data.length == 0)) {
                            curatorViewModel.handleProfileRequestResponse(mediaApiResponse, this.f47581b);
                        }
                    }
                    kotlin.jvm.internal.l.g(this.f47582c, "<this>");
                    Object objFetchAppleCuratorGrouping = curatorViewModel.fetchAppleCuratorGrouping(continuation);
                    return objFetchAppleCuratorGrouping == p129fi.a.COROUTINE_SUSPENDED ? objFetchAppleCuratorGrouping : Unit.f62964a;
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(GenericProfileViewModel.a aVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f47579e = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = CuratorViewModel.this.new d(this.f47579e, continuation);
            dVar.f47577c = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        
            if (r12 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00ed, code lost:
        
            if (r12.collect(r1, r11) == r0) goto L22;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 243
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles.CuratorViewModel.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles.CuratorViewModel", f = "CuratorViewModel.kt", l = {BR.isPageHeader}, m = "queryLibraryEntityMetadata")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47584b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47586d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47584b = obj;
            this.f47586d |= Integer.MIN_VALUE;
            return CuratorViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CuratorViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.params = p042bi.H.t(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork"), new Pair("include", "playlists"), new Pair("relate[playlists]", "curator"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object fetchAppleCuratorGrouping(Continuation<? super Unit> continuation) {
        a aVar;
        CuratorViewModel curatorViewModel;
        String str;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity[] data;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f47570e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f47570e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f47568c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f47570e;
        if (i11 == 0) {
            p020ai.r.b(obj);
            String id2 = getId();
            if (id2 == null) {
                setUiState(new W.a(null));
                getMGenericProfileResult().postValue(new T0<>(U0.FAIL, null, null));
                return Unit.f62964a;
            }
            MediaApiQueryCmd.Builder builderWithGroup = new MediaApiQueryCmd.Builder().withGroup(MediaApiRepository.GroupType.APPLE_CURATOR_ID, id2);
            HashMap mapA = X8.r.a(p042bi.G.o(new Pair("include", Relationship.GROUPING_RELATIONSHIP_KEY)));
            MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            MediaApiQueryCmd mediaApiQueryCmdBuild = builderWithGroup.build();
            aVar.f47566a = this;
            aVar.f47567b = id2;
            aVar.f47570e = 1;
            Object groupResponse = companion.getGroupResponse(mediaApiQueryCmdBuild, mapA, aVar);
            if (groupResponse == aVar2) {
                return aVar2;
            }
            curatorViewModel = this;
            str = id2;
            obj = groupResponse;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = aVar.f47567b;
            CuratorViewModel curatorViewModel2 = aVar.f47566a;
            p020ai.r.b(obj);
            curatorViewModel = curatorViewModel2;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
        MediaEntity mediaEntity2 = (mediaEntity == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get(Relationship.GROUPING_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
        if (mediaEntity == null || mediaEntity2 == null) {
            C0984b.i(curatorViewModel, new p035bb.b(str, 2));
            curatorViewModel.setUiState(new W.a(null));
        } else {
            curatorViewModel.setData(mediaEntity);
            MediaEntity data2 = curatorViewModel.getData();
            curatorViewModel.setUrl(data2 != null ? data2.getUrl() : null);
            ArrayList arrayListF = C4009a.f47695a.f(mediaEntity2);
            d0 d0VarB = C4009a.b(mediaEntity, new b(1, curatorViewModel, CuratorViewModel.class, "isHeroImageDark", "isHeroImageDark(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Z", 0));
            ArrayList arrayListA = C4009a.a(arrayListF);
            String id3 = mediaEntity.getId();
            String shortName = mediaEntity.getShortName();
            if (shortName == null) {
                shortName = mediaEntity.getTitle();
            }
            MediaEntity mediaEntity3 = mediaEntity;
            curatorViewModel.setUiState(new W.d(id3, shortName, d0VarB, arrayListA, mediaEntity3));
            curatorViewModel.getMGenericProfileResult().postValue(new T0<>(U0.SUCCESS, mediaEntity3, null));
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchAppleCuratorGrouping$lambda$3(String str) {
        return A.b.e("CuratorViewModel fallback: Failed to get curator or grouping data for id=", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCuratorIDFromLibrary(Continuation<? super String> continuation) {
        c cVar;
        ArrayList arrayListU;
        M6.d dVar;
        boolean z10;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f47574d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f47574d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objQueryLibraryEntityMetadata = cVar.f47572b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f47574d;
        String id2 = null;
        if (i11 == 0) {
            p020ai.r.b(objQueryLibraryEntityMetadata);
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                if (persistentId.longValue() <= 0) {
                    persistentId = null;
                }
                if (persistentId != null) {
                    long jLongValue = persistentId.longValue();
                    Curator curator = new Curator();
                    curator.setType(Type.CURATORS.getType());
                    curator.setPersistentId(jLongValue);
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if ((mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) && (arrayListU = C9.G.u(curator)) != null && (dVar = (M6.d) p042bi.v.d0(arrayListU)) != null) {
                        cVar.f47571a = this;
                        cVar.f47574d = 1;
                        objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(dVar, false, cVar);
                        if (objQueryLibraryEntityMetadata == aVar) {
                            return aVar;
                        }
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = cVar.f47571a;
        p020ai.r.b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            z10 = data2.length == 0;
        }
        if (z10) {
            kotlin.jvm.internal.l.g(this, "<this>");
            return null;
        }
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(data)) != null) {
            id2 = mediaEntity.getId();
        }
        kotlin.jvm.internal.l.g(this, "<this>");
        return id2;
    }

    private static final String getCuratorIDFromLibrary$lambda$5(CuratorViewModel curatorViewModel) {
        return "getCuratorID() from persistentId " + curatorViewModel.getPersistentId();
    }

    private static final String getCuratorIDFromLibrary$lambda$9() {
        return "getCuratorId() ERROR MediaLibrary could not find the correct id";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(M6.d dVar, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f47586d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f47586d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objB = eVar.f47584b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f47586d;
        if (i11 == 0) {
            p020ai.r.b(objB);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return null;
            }
            p522zh.m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVar, null);
            eVar.f47583a = z10;
            eVar.f47586d = 1;
            objB = p515z9.j.b(mVarC, eVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = eVar.f47583a;
            p020ai.r.b(objB);
        }
        kotlin.jvm.internal.l.f(objB, "toSuspendable(...)");
        return C9.G.p((com.apple.android.medialibrary.results.l) objB, z10, null, 4);
    }

    private static final String queryLibraryEntityMetadata$lambda$10(M6.d dVar) {
        return "queryLibraryEntityMetadata() itemInfo: " + dVar;
    }

    @Override // com.apple.android.music.profiles.GenericProfileViewModel
    public d0 createProfileHeaderData(MediaEntity entity) {
        EditorialNotes editorialNotes;
        kotlin.jvm.internal.l.g(entity, "entity");
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(entity, Artwork.EditorialFlavor.SUBSCRIPTION_COVER, false, 2, null);
        String url = editorialArtwork$default != null ? editorialArtwork$default.getUrl() : null;
        boolean z10 = !(url == null || url.length() == 0);
        String id2 = entity.getId();
        Attributes attributes = entity.getAttributes();
        String name = attributes != null ? attributes.getName() : null;
        Attributes attributes2 = entity.getAttributes();
        return new d0(id2, name, (attributes2 == null || (editorialNotes = attributes2.getEditorialNotes()) == null) ? null : editorialNotes.getStandard(), url, editorialArtwork$default != null ? editorialArtwork$default.getBgColor() : null, z10, MediaEntity.getEditorialArtworkImageUrl$default(entity, Artwork.EditorialFlavor.BRAND_LOGO, false, 2, null), isHeroImageDark(editorialArtwork$default));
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
            Map<String, Relationship> relationships = entity.getRelationships();
            iterableM0 = (relationships == null || (setKeySet = relationships.keySet()) == null) ? p042bi.x.f36258a : p042bi.v.M0(setKeySet);
        } else {
            iterableM0 = p042bi.n.m0(order);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : iterableM0) {
            Map<String, Relationship> relationships2 = entity.getRelationships();
            Object o0Var = null;
            Relationship relationship = relationships2 != null ? relationships2.get(str) : null;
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
        kotlin.jvm.internal.l.g(requestProfileType, "requestProfileType");
        InterfaceC1721r0 interfaceC1721r0 = this.curatorPageRequestJob;
        if (interfaceC1721r0 != null && interfaceC1721r0.isActive()) {
            interfaceC1721r0.a(null);
        }
        p413u3.a aVarA = androidx.lifecycle.c0.a(this);
        Xj.c cVar = Nj.Y.f13596a;
        this.curatorPageRequestJob = C1699g.c(aVarA, Xj.b.f26480b.plus(getGenericProfileErrorHandler()), null, new d(requestProfileType, null), 2);
    }
}
