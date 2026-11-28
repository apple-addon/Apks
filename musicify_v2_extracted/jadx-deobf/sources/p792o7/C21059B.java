package p792o7;

import ai.C8541r;
import android.view.View;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15515P0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p053C9.C0584G;
import p087E.C0911a;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p177I6.AbstractC2287V;
import p177I6.C2288a;
import p177I6.C2294g;
import p201J9.InterfaceC2854a;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p566b8.C9848c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: o7.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C21059B implements InterfaceC21058A {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f68542k = 0;

    /* JADX INFO: renamed from: a */
    public final BaseViewModel f68543a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9131C f68544b;

    /* JADX INFO: renamed from: c */
    public final boolean f68545c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC2854a f68546d;

    /* JADX INFO: renamed from: e */
    public final C9848c f68547e;

    /* JADX INFO: renamed from: f */
    public View f68548f;

    /* JADX INFO: renamed from: g */
    public View f68549g;

    /* JADX INFO: renamed from: h */
    public View f68550h;

    /* JADX INFO: renamed from: i */
    public PlaylistSuggestionData f68551i;

    /* JADX INFO: renamed from: j */
    public final C21061D f68552j;

    /* JADX INFO: renamed from: o7.B$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addCoverRecipeToSession$1", m24904f = "CollectionAdapterCallbacksImpl.kt", m24905l = {C13449BR.isPageHeader}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f68553a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CoverArtworkRecipe f68555c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoverArtworkRecipe coverArtworkRecipe, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68555c = coverArtworkRecipe;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C21059B.this.new a(this.f68555c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AbstractC25927m abstractC25927mM32286e;
            Long persistentId;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f68553a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.isReady()) {
                        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                        C3651d.b bVar = C3651d.b.ID_TYPE_PID;
                        MediaEntity data = C21059B.this.f68543a.getData();
                        C3651d c3651d = new C3651d(enumC10500e, bVar, (data == null || (persistentId = data.getPersistentId()) == null) ? 0L : persistentId.longValue());
                        String artworkRecipe = this.f68555c.pack();
                        if (c10503a.isReady()) {
                            int i11 = C2294g.f7373i;
                            SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                            C19981l.m26525g(library, "library");
                            C19981l.m26525g(artworkRecipe, "artworkRecipe");
                            C1002a operationManager = c10503a.f38368d;
                            C19981l.m26525g(operationManager, "operationManager");
                            C1000b idGenerator = c10503a.f38369e;
                            C19981l.m26525g(idGenerator, "idGenerator");
                            C2294g c2294g = new C2294g(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, c10503a, artworkRecipe);
                            ExecutorService executorService = AbstractC2287V.f7345e;
                            C4518o c4518o = C7482a.f25397a;
                            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2294g.m32296l(new C4507d(executorService)), new C1570i(c2294g, operationManager)), new C1569h(c2294g, operationManager)), new C1571j(c2294g, operationManager));
                        } else {
                            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("addItemToPlaylist error, state = " + c10503a.f38372h));
                        }
                        this.f68553a = 1;
                        if (C15515P0.m19376a(abstractC25927mM32286e, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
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

    /* JADX INFO: renamed from: o7.B$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.CollectionAdapterCallbacksImpl$addImageCoverToSession$1", m24904f = "CollectionAdapterCallbacksImpl.kt", m24905l = {C13449BR.isSeeAllVisible}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f68556a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f68558c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f68558c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C21059B.this.new b(this.f68558c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AbstractC25927m abstractC25927mM32286e;
            Long persistentId;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f68556a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                    if (c10503a.isReady()) {
                        MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                        C3651d.b bVar = C3651d.b.ID_TYPE_PID;
                        MediaEntity data = C21059B.this.f68543a.getData();
                        C3651d c3651d = new C3651d(enumC10500e, bVar, (data == null || (persistentId = data.getPersistentId()) == null) ? 0L : persistentId.longValue());
                        String str = this.f68558c;
                        if (c10503a.isReady()) {
                            int i11 = C2288a.f7348i;
                            SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                            C19981l.m26525g(library, "library");
                            C1002a operationManager = c10503a.f38368d;
                            C19981l.m26525g(operationManager, "operationManager");
                            C1000b idGenerator = c10503a.f38369e;
                            C19981l.m26525g(idGenerator, "idGenerator");
                            C2288a c2288a = new C2288a(((AtomicInteger) idGenerator.f3199a).getAndIncrement(), c3651d, library, c10503a, str);
                            ExecutorService executorService = AbstractC2287V.f7345e;
                            C4518o c4518o = C7482a.f25397a;
                            abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c2288a.m32296l(new C4507d(executorService)), new C1570i(c2288a, operationManager)), new C1569h(c2288a, operationManager)), new C1571j(c2288a, operationManager));
                        } else {
                            abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("addArtworkURLToPlaylist error, state = " + c10503a.f38372h));
                        }
                        this.f68556a = 1;
                        if (C15515P0.m19376a(abstractC25927mM32286e, this) == enumC18475a) {
                            return enumC18475a;
                        }
                    }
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

    /* JADX WARN: Multi-variable type inference failed */
    public C21059B(InterfaceC11153g viewModel, InterfaceC9131C viewLifecycleOwner, boolean z10, InterfaceC2854a interfaceC2854a, C9848c c9848c) {
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.f68543a = (BaseViewModel) viewModel;
        this.f68544b = viewLifecycleOwner;
        this.f68545c = z10;
        this.f68546d = interfaceC2854a;
        this.f68547e = c9848c;
        this.f68552j = new C21061D(InterfaceC4046D.a.f13735a);
    }

    /* JADX INFO: renamed from: q */
    public static void m27825q(MediaEntity mediaEntity, int i10) {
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
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: a */
    public final void mo27811a(MediaEntity mediaEntity, MediaEntity containerMediaEntity, int i10) {
        ?? r10;
        Set<String> selectedItemIds;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (selectedItemIds = (r10 = this.f68543a).getSelectedItemIds()) == null || !selectedItemIds.contains(id2)) {
            return;
        }
        InterfaceC2854a interfaceC2854a = this.f68546d;
        if (interfaceC2854a != null) {
            interfaceC2854a.mo3689n(mediaEntity, containerMediaEntity);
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
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: b */
    public final void mo27812b() {
        ?? r10 = this.f68543a;
        r10.setLaunchMode(0);
        r10.reloadData(false);
        r10.setShowOfflineContentOnly(false);
        r10.invalidateOptionsMenu();
        r10.setOfflineBannerVisible(false);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: c */
    public final void mo27813c(MediaEntity item) {
        Integer trackCount;
        Relationship relationship;
        LibraryAttributes libraryAttributes;
        C19981l.m26525g(item, "item");
        LibraryAttributes libraryAttributes2 = item.getLibraryAttributes();
        boolean inMyLibrary = libraryAttributes2 != null ? libraryAttributes2.getInMyLibrary() : false;
        m27825q(item, item.getContentType());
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
                            m27825q(mediaEntity, mediaEntity.getContentType());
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
        this.f68543a.refreshData();
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: d */
    public final Boolean mo27814d(Album container) {
        C19981l.m26525g(container, "container");
        if (!this.f68545c) {
            return Boolean.FALSE;
        }
        InterfaceC2854a interfaceC2854a = this.f68546d;
        if (interfaceC2854a != null) {
            return Boolean.valueOf(interfaceC2854a.mo3666D(container));
        }
        return null;
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: e */
    public void mo15453e(MediaEntity item) {
        C19981l.m26525g(item, "item");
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
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: f */
    public final void mo27815f(MediaEntity item, int i10) {
        C9848c c9848c;
        C19981l.m26525g(item, "item");
        ?? r10 = this.f68543a;
        if (r10.getPreviewPlaybackItem() != null) {
            MediaEntity previewPlaybackItem = r10.getPreviewPlaybackItem();
            if (C19981l.m26521c(item.getId(), previewPlaybackItem != null ? previewPlaybackItem.getId() : null) && (c9848c = this.f68547e) != null) {
                c9848c.f35937b.pause();
                c9848c.m14167c();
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
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: g */
    public final void mo27816g(MediaApiResponse pageResponse, MediaEntity containerMediaEntity) {
        Map<String, Set<Integer>> idsToIndex;
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        C19981l.m26525g(pageResponse, "pageResponse");
        InterfaceC2854a interfaceC2854a = this.f68546d;
        if (interfaceC2854a != null) {
            interfaceC2854a.mo3663A(pageResponse);
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        Set setKeySet = C0584G.m1150h(relationship != null ? relationship.getEntities() : null, new C11003m0(this, 8)).keySet();
        ?? r10 = this.f68543a;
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

    @Override // p792o7.InterfaceC21058A
    public final View getRoot() {
        return this.f68550h;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    public final int getSearchItemPos(MediaEntity mediaEntity) {
        return this.f68543a.getSearchItemPos(mediaEntity);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    public final List<MediaEntity> getSearchResultItems() {
        return this.f68543a.getSearchResultItems();
    }

    @Override // p792o7.InterfaceC21058A
    public final InterfaceC9131C getViewLifecycleOwner() {
        return this.f68544b;
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: h */
    public final View mo27817h() {
        return this.f68548f;
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: i */
    public final View mo27818i() {
        return this.f68549g;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        Set<String> selectedItemIds;
        String id2 = mediaEntity.getId();
        if (id2 != null && this.f68545c) {
            ?? r10 = this.f68543a;
            Set<String> selectedItemIds2 = r10.getSelectedItemIds();
            if (selectedItemIds2 != null && selectedItemIds2.contains(id2)) {
                return Boolean.TRUE;
            }
            InterfaceC2854a interfaceC2854a = this.f68546d;
            if (interfaceC2854a != null) {
                Boolean boolValueOf = Boolean.valueOf(interfaceC2854a.mo3681f(mediaEntity));
                if (C19981l.m26521c(boolValueOf, Boolean.TRUE) && (selectedItemIds = r10.getSelectedItemIds()) != null) {
                    selectedItemIds.add(id2);
                }
                return boolValueOf;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    public final boolean isShowOfflineContentOnly() {
        return this.f68543a.getIsShowOfflineContentOnly();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: j */
    public final InterfaceC11153g mo27819j() {
        return this.f68543a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: k */
    public final void mo27820k(MediaEntity item) {
        PlaylistSuggestionData playlistSuggestionData;
        C19981l.m26525g(item, "item");
        ?? r10 = this.f68543a;
        MediaEntity previewPlaybackItem = r10.getPreviewPlaybackItem();
        boolean z10 = this.f68545c;
        if (!z10 && ((previewPlaybackItem == null || C19981l.m26521c(previewPlaybackItem.getId(), item.getId())) && (playlistSuggestionData = this.f68551i) != null)) {
            playlistSuggestionData.addSuggestionPreviewed(item, true, PlaylistSuggestionData.SuggestedSongsSourceName.SUGGESTED.getTitle());
        }
        InterfaceC9131C interfaceC9131C = this.f68544b;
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
            C9190x c9190xM1575g = C0911a.m1575g(interfaceC9131C);
            C7858c c7858c = C4087Y.f13770a;
            C4101g.m6221c(c9190xM1575g, ExecutorC7857b.f26834b, null, new C21060C(item, this, null), 2);
        } else {
            boolean zM26521c = C19981l.m26521c(previewPlaybackItem.getId(), item.getId());
            C9848c c9848c = this.f68547e;
            if (zM26521c) {
                Attributes attributes3 = previewPlaybackItem.getAttributes();
                if (attributes3 != null) {
                    attributes3.setPreviewPlaying(Boolean.FALSE);
                }
                Attributes attributes4 = previewPlaybackItem.getAttributes();
                if (attributes4 != null) {
                    attributes4.setPreviewProgress(Float.valueOf(0.0f));
                }
                r10.updatePreviewPlaybackItem(null);
                if (c9848c != null) {
                    c9848c.f35937b.stop();
                    c9848c.m14167c();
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
                if (c9848c != null) {
                    c9848c.f35937b.stop();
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
                C9190x c9190xM1575g2 = C0911a.m1575g(interfaceC9131C);
                C7858c c7858c2 = C4087Y.f13770a;
                C4101g.m6221c(c9190xM1575g2, ExecutorC7857b.f26834b, null, new C21060C(item, this, null), 2);
            }
        }
        if (!z10) {
            r10.updateCollectionPageExtraSection();
        } else if (r10.updateItemInViewModel(item)) {
            r10.refreshData();
        }
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: l */
    public final void mo27821l(CoverArtworkRecipe coverArtworkRecipe) {
        C4101g.m6221c(C0911a.m1575g(this.f68544b), this.f68552j, null, new a(coverArtworkRecipe, null), 2);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: n */
    public final void mo27822n(MediaApiResponse pageResponse, MediaEntity containerMediaEntity) {
        Set<String> selectedItemIds;
        Map<String, Set<Integer>> idsToIndex;
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        C19981l.m26525g(pageResponse, "pageResponse");
        InterfaceC2854a interfaceC2854a = this.f68546d;
        if (interfaceC2854a != null) {
            interfaceC2854a.mo3682g(pageResponse);
        }
        Map<String, Relationship> relationships = containerMediaEntity.getRelationships();
        Set<String> setKeySet = null;
        Relationship relationship = relationships != null ? relationships.get("tracks") : null;
        if (relationship != null && (idsToIndex = relationship.getIdsToIndex()) != null) {
            setKeySet = idsToIndex.keySet();
        }
        ?? r10 = this.f68543a;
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
    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: o */
    public final void mo27823o(MediaEntity mediaEntity, MediaEntity containerMediaEntity, int i10) {
        ?? r10;
        Set<String> selectedItemIds;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(containerMediaEntity, "containerMediaEntity");
        String id2 = mediaEntity.getId();
        if (id2 == null || (selectedItemIds = (r10 = this.f68543a).getSelectedItemIds()) == null || selectedItemIds.contains(id2)) {
            return;
        }
        Set<String> selectedItemIds2 = r10.getSelectedItemIds();
        if (selectedItemIds2 != null) {
            selectedItemIds2.add(id2);
        }
        InterfaceC2854a interfaceC2854a = this.f68546d;
        if (interfaceC2854a != null) {
            InterfaceC2854a.m4701e(interfaceC2854a, mediaEntity, containerMediaEntity, i10, 8);
        }
        if (mediaEntity instanceof Album) {
            r10.refreshState();
        } else {
            r10.updateItemAtPosition(mediaEntity, i10);
            r10.refreshData();
        }
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: p */
    public final void mo27824p(String str) {
        C4101g.m6221c(C0911a.m1575g(this.f68544b), this.f68552j, null, new b(str, null), 2);
    }

    @Override // p792o7.InterfaceC21058A
    /* JADX INFO: renamed from: m */
    public void mo15454m() {
    }
}
