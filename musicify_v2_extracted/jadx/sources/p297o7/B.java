package p297o7;

import G6.h;
import G6.j;
import I6.C1305a;
import I6.C1311g;
import I6.V;
import M6.d;
import Mh.f;
import Mh.g;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Oh.o;
import android.view.View;
import androidx.lifecycle.C;
import androidx.lifecycle.C2925x;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.network.adapters.PlaylistSuggestionData;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.P0;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p032b8.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class B implements A {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f66868k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseViewModel f66869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f66870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J9.a f66872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f66873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f66874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f66875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f66876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PlaylistSuggestionData f66877i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D f66878j;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addCoverRecipeToSession$1", f = "CollectionAdapterCallbacksImpl.kt", l = {BR.isPageHeader}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66879a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CoverArtworkRecipe f66881c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoverArtworkRecipe coverArtworkRecipe, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66881c = coverArtworkRecipe;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return B.this.new a(this.f66881c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            m mVarE;
            Long persistentId;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f66879a;
            if (i10 == 0) {
                r.b(obj);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.isReady()) {
                        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
                        d.b bVar = d.b.ID_TYPE_PID;
                        MediaEntity data = B.this.f66869a.getData();
                        d dVar = new d(eVar, bVar, (data == null || (persistentId = data.getPersistentId()) == null) ? 0L : persistentId.longValue());
                        String artworkRecipe = this.f66881c.pack();
                        if (aVar2.isReady()) {
                            int i11 = C1311g.f7298i;
                            SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                            l.g(library, "library");
                            l.g(artworkRecipe, "artworkRecipe");
                            E6.a operationManager = aVar2.f37775d;
                            l.g(operationManager, "operationManager");
                            E5.b idGenerator = aVar2.f37776e;
                            l.g(idGenerator, "idGenerator");
                            C1311g c1311g = new C1311g(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, aVar2, artworkRecipe);
                            ExecutorService executorService = V.f7270e;
                            o oVar = Wh.a.f25060a;
                            mVarE = new g(new Mh.d(new f(c1311g.l(new Oh.d(executorService)), new G6.i(c1311g, operationManager)), new h(c1311g, operationManager)), new j(c1311g, operationManager));
                        } else {
                            mVarE = m.e(new A6.b("addItemToPlaylist error, state = " + aVar2.f37779h));
                        }
                        this.f66879a = 1;
                        if (P0.a(mVarE, this) == aVar) {
                            return aVar;
                        }
                    }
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
    @e(c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addImageCoverToSession$1", f = "CollectionAdapterCallbacksImpl.kt", l = {BR.isSeeAllVisible}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66882a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f66884c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f66884c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return B.this.new b(this.f66884c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            m mVarE;
            Long persistentId;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f66882a;
            if (i10 == 0) {
                r.b(obj);
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                    if (aVar2.isReady()) {
                        MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
                        d.b bVar = d.b.ID_TYPE_PID;
                        MediaEntity data = B.this.f66869a.getData();
                        d dVar = new d(eVar, bVar, (data == null || (persistentId = data.getPersistentId()) == null) ? 0L : persistentId.longValue());
                        String str = this.f66884c;
                        if (aVar2.isReady()) {
                            int i11 = C1305a.f7273i;
                            SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                            l.g(library, "library");
                            E6.a operationManager = aVar2.f37775d;
                            l.g(operationManager, "operationManager");
                            E5.b idGenerator = aVar2.f37776e;
                            l.g(idGenerator, "idGenerator");
                            C1305a c1305a = new C1305a(((AtomicInteger) idGenerator.f3194a).getAndIncrement(), dVar, library, aVar2, str);
                            ExecutorService executorService = V.f7270e;
                            o oVar = Wh.a.f25060a;
                            mVarE = new g(new Mh.d(new f(c1305a.l(new Oh.d(executorService)), new G6.i(c1305a, operationManager)), new h(c1305a, operationManager)), new j(c1305a, operationManager));
                        } else {
                            mVarE = m.e(new A6.b("addArtworkURLToPlaylist error, state = " + aVar2.f37779h));
                        }
                        this.f66882a = 1;
                        if (P0.a(mVarE, this) == aVar) {
                            return aVar;
                        }
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public B(com.apple.android.music.collection.mediaapi.viewmodel.g viewModel, C viewLifecycleOwner, boolean z10, J9.a aVar, c cVar) {
        l.g(viewModel, "viewModel");
        l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.f66869a = (BaseViewModel) viewModel;
        this.f66870b = viewLifecycleOwner;
        this.f66871c = z10;
        this.f66872d = aVar;
        this.f66873e = cVar;
        this.f66878j = new D(D.a.f13561a);
    }

    public static void q(MediaEntity mediaEntity, int i10) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
        boolean inMyLibrary = libraryAttributes2 != null ? libraryAttributes2.getInMyLibrary() : false;
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes == null) {
                Long persistentId = mediaEntity.getPersistentId();
                libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
            }
        } else {
            libraryAttributes = null;
        }
        if (inMyLibrary) {
            if (libraryAttributes != null) {
                libraryAttributes.setActionButtonState(2);
            }
        } else if (libraryAttributes != null) {
            libraryAttributes.setActionButtonState(4);
        }
        mediaEntity.setLibraryAttributes(libraryAttributes);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p297o7.A
    public final void a(MediaEntity mediaEntity, MediaEntity containerMediaEntity, int i10) {
        ?? r10;
        Set<String> selectedItemIds;
        l.g(mediaEntity, "mediaEntity");
        l.g(containerMediaEntity, "containerMediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (selectedItemIds = (r10 = this.f66869a).getSelectedItemIds()) == null || !selectedItemIds.contains(id2)) {
            return;
        }
        J9.a aVar = this.f66872d;
        if (aVar != null) {
            aVar.n(mediaEntity, containerMediaEntity);
        }
        Set<String> selectedItemIds2 = r10.getSelectedItemIds();
        if (selectedItemIds2 != null) {
            selectedItemIds2.remove(id2);
        }
        if (mediaEntity instanceof Album) {
            r10.refreshState();
        } else {
            r10.updateItemAtPosition(mediaEntity, i10);
            r10.refreshData();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final void b() {
        ?? r10 = this.f66869a;
        r10.setLaunchMode(0);
        r10.reloadData(false);
        r10.setShowOfflineContentOnly(false);
        r10.invalidateOptionsMenu();
        r10.setOfflineBannerVisible(false);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final void c(MediaEntity item) {
        Integer trackCount;
        Relationship relationship;
        LibraryAttributes libraryAttributes;
        l.g(item, "item");
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        boolean inMyLibrary = libraryAttributes2 != null ? libraryAttributes2.getInMyLibrary() : false;
        q(item, item.getContentType());
        if (inMyLibrary && (libraryAttributes = item.getLibraryAttributes()) != null) {
            libraryAttributes.setActionButtonState(2);
        }
        item.getTitle();
        item.getId();
        item.getContentType();
        if (item.getContentType() == 3) {
            Map<String, Relationship> relationships = item.getRelationships();
            if ((relationships != null ? relationships.entrySet() : null) != null) {
                Map<String, Relationship> relationships2 = item.getRelationships();
                MediaEntity[] entities = (relationships2 == null || (relationship = relationships2.get("tracks")) == null) ? null : relationship.getEntities();
                if (entities != null) {
                    for (MediaEntity mediaEntity : entities) {
                        if (mediaEntity.isAvailable()) {
                            q(mediaEntity, mediaEntity.getContentType());
                        }
                    }
                }
            }
        }
        if (item.getContentType() == 3 && !inMyLibrary) {
            LibraryAttributes libraryAttributes3 = item.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes3 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes3 : null;
            int libraryItemCount = albumLibraryAttributes != null ? albumLibraryAttributes.getLibraryItemCount() : 0;
            LibraryAttributes libraryAttributes4 = item.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes4 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes4 : null;
            if (albumLibraryAttributes2 != null) {
                Attributes attributes = item.getAttributes();
                if (attributes != null && (trackCount = attributes.getTrackCount()) != null) {
                    libraryItemCount = trackCount.intValue();
                }
                albumLibraryAttributes2.setLibraryItemCount(libraryItemCount);
            }
        }
        this.f66869a.refreshData();
    }

    @Override // p297o7.A
    public final Boolean d(Album container) {
        l.g(container, "container");
        if (!this.f66871c) {
            return Boolean.FALSE;
        }
        J9.a aVar = this.f66872d;
        if (aVar != null) {
            return Boolean.valueOf(aVar.D(container));
        }
        return null;
    }

    @Override // p297o7.A
    public void e(MediaEntity item) {
        l.g(item, "item");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p297o7.A
    public final void f(MediaEntity item, int i10) {
        c cVar;
        l.g(item, "item");
        ?? r10 = this.f66869a;
        if (r10.getPreviewPlaybackItem() != null) {
            MediaEntity previewPlaybackItem = r10.getPreviewPlaybackItem();
            if (l.c(item.getId(), previewPlaybackItem != null ? previewPlaybackItem.getId() : null) && (cVar = this.f66873e) != null) {
                cVar.f35390b.pause();
                cVar.c();
            }
        }
        r10.addItemToEntities(item, i10);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p297o7.A
    public final void g(MediaApiResponse pageResponse, MediaEntity containerMediaEntity) {
        Map<String, Set<Integer>> idsToIndex;
        l.g(containerMediaEntity, "containerMediaEntity");
        l.g(pageResponse, "pageResponse");
        J9.a aVar = this.f66872d;
        if (aVar != null) {
            aVar.A(pageResponse);
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        Set setKeySet = C9.G.h(relationship != null ? relationship.getEntities() : null, new C3301m0(this, 8)).keySet();
        ?? r10 = this.f66869a;
        if (relationship != null && (idsToIndex = relationship.getIdsToIndex()) != null) {
            r10.setFilteredOutItemCount(idsToIndex.size() - setKeySet.size());
        }
        Set<String> selectedItemIds = r10.getSelectedItemIds();
        if (selectedItemIds != null) {
            selectedItemIds.addAll(setKeySet);
        }
        if (containerMediaEntity instanceof Album) {
            r10.refreshData();
        } else {
            r10.reloadData(false);
        }
    }

    @Override // p297o7.A
    public final View getRoot() {
        return this.f66876h;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final int getSearchItemPos(MediaEntity mediaEntity) {
        return this.f66869a.getSearchItemPos(mediaEntity);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final List<MediaEntity> getSearchResultItems() {
        return this.f66869a.getSearchResultItems();
    }

    @Override // p297o7.A
    public final C getViewLifecycleOwner() {
        return this.f66870b;
    }

    @Override // p297o7.A
    public final View h() {
        return this.f66874f;
    }

    @Override // p297o7.A
    public final View i() {
        return this.f66875g;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        Set<String> selectedItemIds;
        String id2 = mediaEntity.getId();
        if (id2 != null && this.f66871c) {
            ?? r10 = this.f66869a;
            Set<String> selectedItemIds2 = r10.getSelectedItemIds();
            if (selectedItemIds2 != null && selectedItemIds2.contains(id2)) {
                return Boolean.TRUE;
            }
            J9.a aVar = this.f66872d;
            if (aVar != null) {
                Boolean boolValueOf = Boolean.valueOf(aVar.f(mediaEntity));
                if (l.c(boolValueOf, Boolean.TRUE) && (selectedItemIds = r10.getSelectedItemIds()) != null) {
                    selectedItemIds.add(id2);
                }
                return boolValueOf;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final boolean isShowOfflineContentOnly() {
        return this.f66869a.getIsShowOfflineContentOnly();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final com.apple.android.music.collection.mediaapi.viewmodel.g j() {
        return this.f66869a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final void k(MediaEntity item) {
        PlaylistSuggestionData playlistSuggestionData;
        l.g(item, "item");
        ?? r10 = this.f66869a;
        MediaEntity previewPlaybackItem = r10.getPreviewPlaybackItem();
        boolean z10 = this.f66871c;
        if (!z10 && ((previewPlaybackItem == null || l.c(previewPlaybackItem.getId(), item.getId())) && (playlistSuggestionData = this.f66877i) != null)) {
            playlistSuggestionData.addSuggestionPreviewed(item, true, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
        }
        C c10 = this.f66870b;
        if (previewPlaybackItem == null) {
            Attributes attributes = item.getAttributes();
            if (attributes != null) {
                attributes.setPreviewPlaying(Boolean.TRUE);
            }
            Attributes attributes2 = item.getAttributes();
            if (attributes2 != null) {
                attributes2.setPreviewProgress(Float.valueOf(0.1f));
            }
            r10.updatePreviewPlaybackItem(item);
            C2925x c2925xG = E.a.g(c10);
            Xj.c cVar = Y.f13596a;
            C1699g.c(c2925xG, Xj.b.f26480b, null, new C(item, this, null), 2);
        } else {
            boolean zC = l.c(previewPlaybackItem.getId(), item.getId());
            c cVar2 = this.f66873e;
            if (zC) {
                Attributes attributes3 = previewPlaybackItem.getAttributes();
                if (attributes3 != null) {
                    attributes3.setPreviewPlaying(Boolean.FALSE);
                }
                Attributes attributes4 = previewPlaybackItem.getAttributes();
                if (attributes4 != null) {
                    attributes4.setPreviewProgress(Float.valueOf(0.0f));
                }
                r10.updatePreviewPlaybackItem(null);
                if (cVar2 != null) {
                    cVar2.f35390b.stop();
                    cVar2.c();
                }
            } else {
                Attributes attributes5 = previewPlaybackItem.getAttributes();
                if (attributes5 != null) {
                    attributes5.setPreviewPlaying(Boolean.FALSE);
                }
                Attributes attributes6 = previewPlaybackItem.getAttributes();
                if (attributes6 != null) {
                    attributes6.setPreviewProgress(Float.valueOf(0.0f));
                }
                r10.updateItemInViewModel(previewPlaybackItem);
                if (cVar2 != null) {
                    cVar2.f35390b.stop();
                }
                Attributes attributes7 = item.getAttributes();
                if (attributes7 != null) {
                    attributes7.setPreviewPlaying(Boolean.TRUE);
                }
                Attributes attributes8 = item.getAttributes();
                if (attributes8 != null) {
                    attributes8.setPreviewProgress(Float.valueOf(0.0f));
                }
                r10.updatePreviewPlaybackItem(item);
                C2925x c2925xG2 = E.a.g(c10);
                Xj.c cVar3 = Y.f13596a;
                C1699g.c(c2925xG2, Xj.b.f26480b, null, new C(item, this, null), 2);
            }
        }
        if (!z10) {
            r10.updateCollectionPageExtraSection();
        } else if (r10.updateItemInViewModel(item)) {
            r10.refreshData();
        }
    }

    @Override // p297o7.A
    public final void l(CoverArtworkRecipe coverArtworkRecipe) {
        C1699g.c(E.a.g(this.f66870b), this.f66878j, null, new a(coverArtworkRecipe, null), 2);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p297o7.A
    public final void n(MediaApiResponse pageResponse, MediaEntity containerMediaEntity) {
        Set<String> selectedItemIds;
        Map<String, Set<Integer>> idsToIndex;
        l.g(containerMediaEntity, "containerMediaEntity");
        l.g(pageResponse, "pageResponse");
        J9.a aVar = this.f66872d;
        if (aVar != null) {
            aVar.g(pageResponse);
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Set<String> setKeySet = null;
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        if (relationship != null && (idsToIndex = relationship.getIdsToIndex()) != null) {
            setKeySet = idsToIndex.keySet();
        }
        ?? r10 = this.f66869a;
        if (setKeySet != null && (selectedItemIds = r10.getSelectedItemIds()) != null) {
            selectedItemIds.removeAll(setKeySet);
        }
        if (containerMediaEntity instanceof Album) {
            r10.refreshData();
        } else {
            r10.reloadData(false);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p297o7.A
    public final void o(MediaEntity mediaEntity, MediaEntity containerMediaEntity, int i10) {
        ?? r10;
        Set<String> selectedItemIds;
        l.g(mediaEntity, "mediaEntity");
        l.g(containerMediaEntity, "containerMediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (selectedItemIds = (r10 = this.f66869a).getSelectedItemIds()) == null || selectedItemIds.contains(id2)) {
            return;
        }
        Set<String> selectedItemIds2 = r10.getSelectedItemIds();
        if (selectedItemIds2 != null) {
            selectedItemIds2.add(id2);
        }
        J9.a aVar = this.f66872d;
        if (aVar != null) {
            J9.a.e(aVar, mediaEntity, containerMediaEntity, i10, 8);
        }
        if (mediaEntity instanceof Album) {
            r10.refreshState();
        } else {
            r10.updateItemAtPosition(mediaEntity, i10);
            r10.refreshData();
        }
    }

    @Override // p297o7.A
    public final void p(String str) {
        C1699g.c(E.a.g(this.f66870b), this.f66878j, null, new b(str, null), 2);
    }

    @Override // p297o7.A
    public void m() {
    }
}
