package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f38659e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BaseViewModel f38660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p413u3.a f38661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3338z f38662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, p398t8.c> f38663d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onAddToLibrarySuccessMLEvent$2", f = "CollectionFragmentHelper.kt", l = {70}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Set f38664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public B f38665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public AddToLibrarySuccessMLEvent f38666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Iterator f38667d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f38668e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ AddToLibrarySuccessMLEvent f38670g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38670g = addToLibrarySuccessMLEvent;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return B.this.new b(this.f38670g, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0043  */
        /* JADX WARN: Code duplicated, block: B:17:0x005b  */
        /* JADX WARN: Code duplicated, block: B:19:0x0063  */
        /* JADX WARN: Code duplicated, block: B:20:0x0068  */
        /* JADX WARN: Code duplicated, block: B:24:0x0076  */
        /* JADX WARN: Code duplicated, block: B:25:0x0078  */
        /* JADX WARN: Code duplicated, block: B:28:0x0094 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x009e  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x0055 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:11:0x003d->B:49:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r11v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r11v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r12v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r12v11, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r7v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r8v4, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0092 -> B:29:0x0095). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x0094
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.B.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onRemoveFromLibrarySuccessMLEvent$1", f = "CollectionFragmentHelper.kt", l = {BR.iconDrawable}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38671a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return B.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r5v3, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38671a;
            B b10 = B.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                b10.b();
                this.f38671a = 1;
                if (Nj.S.b(3000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            b10.f38660a.reloadData(false);
            b10.f38660a.invalidateOptionsMenu();
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B(com.apple.android.music.collection.mediaapi.viewmodel.g vm, p413u3.a aVar) {
        kotlin.jvm.internal.l.g(vm, "vm");
        this.f38660a = (BaseViewModel) vm;
        this.f38661b = aVar;
        this.f38662c = new C3338z(this);
        this.f38663d = new HashMap<>(10);
    }

    public static final p398t8.c a(B b10, String str, long j10) {
        HashMap<String, p398t8.c> map = b10.f38663d;
        if (map.containsKey(str)) {
            p398t8.c cVar = map.get(str);
            kotlin.jvm.internal.l.d(cVar);
            return cVar;
        }
        A a10 = new A(b10, str, j10);
        map.put(str, a10);
        return a10;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    public final void b() {
        MediaEntity data = this.f38660a.getData();
        CollectionItemView collectionItemView$default = data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null;
        BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
        if (com.apple.android.music.download.controller.a.l() && com.apple.android.music.download.controller.a.n(baseContentItem)) {
            if (baseContentItem != null) {
                baseContentItem.getTitle();
            }
            if (baseContentItem != null) {
                baseContentItem.getPersistentId();
            }
            com.apple.android.music.download.controller.a.p();
            com.apple.android.music.download.controller.a.b(baseContentItem);
            com.apple.android.music.download.controller.a.r();
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void c(AddToLibraryFailedMLEvent addToLibraryFailedMLEvent) {
        ?? r10 = this.f38660a;
        String str = addToLibraryFailedMLEvent.f3287a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(addToLibraryFailedMLEvent.f3288b)) {
            r10.reloadData(false);
            return;
        }
        Set<Integer> itemIndexesById = r10.getItemIndexesById(str);
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = r10.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes == null) {
                        Long persistentId = itemAtPos.getPersistentId();
                        libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                    }
                    libraryAttributes.setInMyLibrary(false);
                    libraryAttributes.setActionButtonState(0);
                    itemAtPos.setLibraryAttributes(libraryAttributes);
                    r10.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        r10.refreshData();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.b0, com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void d(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        ?? r10 = this.f38660a;
        if (r10.isCurrentCollection(addToLibrarySuccessMLEvent.f3287a) || r10.isCurrentCollection(addToLibrarySuccessMLEvent.f3288b)) {
            r10.onCollectionAddedToMediaLibrary();
            return;
        }
        p413u3.a aVarA = androidx.lifecycle.c0.a(r10);
        if (Nj.H.g(aVarA)) {
            C1699g.c(aVarA, new a(Nj.D.a.f13561a), null, new b(addToLibrarySuccessMLEvent, null), 2);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void e(RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent) {
        ?? r10 = this.f38660a;
        String str = removeFromLibraryFailedMLEvent.f3287a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeFromLibraryFailedMLEvent.f3288b)) {
            r10.reloadData(false);
            return;
        }
        Set<Integer> itemIndexesById = r10.getItemIndexesById(str);
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = r10.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes != null) {
                        libraryAttributes.setInMyLibrary(true);
                    }
                    LibraryAttributes libraryAttributes2 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.setActionButtonState(1);
                    }
                    r10.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        r10.refreshData();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void f(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        Set<Integer> itemIndexesById;
        LibraryAttributes libraryAttributes;
        ?? r10 = this.f38660a;
        String str = removeFromLibrarySuccessMLEvent.f3287a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeFromLibrarySuccessMLEvent.f3288b)) {
            if (r10.getLaunchMode() == 1) {
                b();
                r10.postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB));
                return;
            } else {
                if (r10.getData() instanceof Album) {
                    b();
                    r10.reloadData(false);
                    return;
                }
                r10.setForceCacheReload(true);
                p413u3.a aVar = this.f38661b;
                if (Nj.H.g(aVar)) {
                    Xj.c cVar = Nj.Y.f13596a;
                    C1699g.c(aVar, Uj.q.f22955a, null, new c(null), 2);
                    return;
                }
                return;
            }
        }
        if (r10.isUserCreatedPlaylist()) {
            Set<Integer> itemIndexesById2 = r10.getItemIndexesById(str);
            itemIndexesById = itemIndexesById2 != null ? p042bi.v.E0(itemIndexesById2, p086di.c.f56890a) : null;
        } else {
            itemIndexesById = r10.getItemIndexesById(str);
        }
        if (itemIndexesById != null) {
            Iterator it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = r10.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes2 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.setInMyLibrary(false);
                    }
                    LibraryAttributes libraryAttributes3 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes3 != null) {
                        libraryAttributes3.setDownloaded(false);
                    }
                    LibraryAttributes libraryAttributes4 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes4 != null) {
                        libraryAttributes4.setActionButtonState(0);
                    }
                    LibraryAttributes libraryAttributes5 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes5 != null) {
                        libraryAttributes5.setPersistentId(0L);
                    }
                    MediaEntity data = r10.getData();
                    LibraryAttributes libraryAttributes6 = data != null ? data.getLibraryAttributes() : null;
                    AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes6 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes6 : null;
                    if (albumLibraryAttributes != null) {
                        albumLibraryAttributes.setInMyLibrary(false);
                        albumLibraryAttributes.setLibraryItemCount(albumLibraryAttributes.getLibraryItemCount() - 1);
                        albumLibraryAttributes.setDownloadedItemCount(albumLibraryAttributes.getDownloadedItemCount() - 1);
                        if (albumLibraryAttributes.getLibraryItemCount() <= 0) {
                            albumLibraryAttributes.setInMyLibrary(false);
                            albumLibraryAttributes.setActionButtonState(0);
                        }
                    }
                    if (r10.getLaunchMode() == 1 && (r10.getData() instanceof Album)) {
                        Integer numValueOf = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
                        if (numValueOf != null && numValueOf.intValue() == 0) {
                            r10.postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB));
                        } else {
                            r10.reloadData(false);
                        }
                    } else if (r10.getLaunchMode() == 1 && (r10.getData() instanceof Playlist)) {
                        r10.removeItemFromEntities(itemAtPos, iIntValue, removeFromLibrarySuccessMLEvent.f45413d >= 0);
                    } else {
                        r10.updateItemInViewModelWhenRemovedFromLibrary(itemAtPos, iIntValue);
                    }
                    MediaEntity data2 = r10.getData();
                    if (data2 != null && (libraryAttributes = data2.getLibraryAttributes()) != null && libraryAttributes.getInMyLibrary()) {
                        r10.invalidateOptionsMenu();
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void g(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        ?? r10 = this.f38660a;
        String str = removeOfflineAvailableFailedMLEvent.f3287a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeOfflineAvailableFailedMLEvent.f3288b)) {
            MediaEntity data = r10.getData();
            if (data != null && (libraryAttributes2 = data.getLibraryAttributes()) != null) {
                libraryAttributes2.setDownloaded(true);
            }
            MediaEntity data2 = r10.getData();
            if (data2 != null && (libraryAttributes = data2.getLibraryAttributes()) != null) {
                libraryAttributes.setActionButtonState(3);
            }
            r10.reloadData(false);
            return;
        }
        Set<Integer> itemIndexesById = r10.getItemIndexesById(str);
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = r10.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes3 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes3 == null) {
                        Long persistentId = itemAtPos.getPersistentId();
                        libraryAttributes3 = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                    }
                    libraryAttributes3.setDownloaded(true);
                    libraryAttributes3.setActionButtonState(libraryAttributes3.getInMyLibrary() ? 3 : 0);
                    itemAtPos.setLibraryAttributes(libraryAttributes3);
                    r10.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        r10.refreshData();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX WARN: Type inference failed for: r8v10, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void h(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        LibraryAttributes libraryAttributes5;
        ?? r10 = this.f38660a;
        String str = removeOfflineAvailableSuccessMLEvent.f3287a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeOfflineAvailableSuccessMLEvent.f3288b)) {
            if (r10.getLaunchMode() == 1 && r10.getIsShowOfflineContentOnly()) {
                r10.postError(new com.apple.android.music.collection.mediaapi.viewmodel.i(com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB));
                return;
            }
            MediaEntity data = r10.getData();
            if (data != null && (libraryAttributes2 = data.getLibraryAttributes()) != null) {
                libraryAttributes2.setDownloaded(false);
            }
            MediaEntity data2 = r10.getData();
            if (data2 != null && (libraryAttributes = data2.getLibraryAttributes()) != null) {
                libraryAttributes.setActionButtonState(1);
            }
            MediaEntity data3 = r10.getData();
            LibraryAttributes libraryAttributes6 = data3 != null ? data3.getLibraryAttributes() : null;
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes6 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes6 : null;
            if (albumLibraryAttributes != null) {
                albumLibraryAttributes.setDownloadedItemCount(0);
            }
            r10.reloadData(false);
            r10.invalidateOptionsMenu();
            return;
        }
        Set<Integer> itemIndexesById = r10.getItemIndexesById(str);
        MediaEntity data4 = r10.getData();
        boolean z10 = (data4 == null || (libraryAttributes5 = data4.getLibraryAttributes()) == null || !libraryAttributes5.getIsDownloaded()) ? false : true;
        if (itemIndexesById != null) {
            Iterator<T> it = itemIndexesById.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                MediaEntity itemAtPos = r10.getItemAtPos(iIntValue);
                if (itemAtPos != null) {
                    LibraryAttributes libraryAttributes7 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes7 != null) {
                        libraryAttributes7.setDownloaded(false);
                    }
                    LibraryAttributes libraryAttributes8 = itemAtPos.getLibraryAttributes();
                    if (libraryAttributes8 != null) {
                        libraryAttributes8.setActionButtonState(1);
                    }
                    MediaEntity data5 = r10.getData();
                    if (data5 != null && (libraryAttributes4 = data5.getLibraryAttributes()) != null) {
                        libraryAttributes4.setDownloaded(false);
                    }
                    MediaEntity data6 = r10.getData();
                    if (data6 != null && (libraryAttributes3 = data6.getLibraryAttributes()) != null) {
                        libraryAttributes3.setActionButtonState(1);
                    }
                    MediaEntity data7 = r10.getData();
                    LibraryAttributes libraryAttributes9 = data7 != null ? data7.getLibraryAttributes() : null;
                    AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes9 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes9 : null;
                    if (albumLibraryAttributes2 != null) {
                        albumLibraryAttributes2.setDownloadedItemCount(albumLibraryAttributes2.getDownloadedItemCount() - 1);
                    }
                    if (r10.getIsShowOfflineContentOnly()) {
                        this.f38660a.removeItemFromEntities(itemAtPos, iIntValue, false);
                    } else {
                        r10.updateItemWithDownloadStateInViewModel(itemAtPos, iIntValue);
                    }
                }
            }
        }
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty()) {
            return;
        }
        if (z10) {
            r10.invalidateOptionsMenu();
        }
        r10.refreshData();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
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
    public final void i(UndoRemoveFromLibraryEvent undoRemoveFromLibraryEvent) {
        ?? r10 = this.f38660a;
        if (r10.isCurrentCollection(undoRemoveFromLibraryEvent.f3287a) || r10.isCurrentCollection(undoRemoveFromLibraryEvent.f3288b)) {
            r10.setForceCacheReload(true);
            r10.reloadData(false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
        }
    }
}
