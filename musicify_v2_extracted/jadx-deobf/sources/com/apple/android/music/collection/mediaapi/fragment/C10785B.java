package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8541r;
import androidx.lifecycle.C9161c0;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p608di.C18161c;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p881t8.InterfaceC23302c;
import p890u3.C23408a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10785B {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f39830e = 0;

    /* JADX INFO: renamed from: a */
    public final BaseViewModel f39831a;

    /* JADX INFO: renamed from: b */
    public final C23408a f39832b;

    /* JADX INFO: renamed from: c */
    public final C11041z f39833c;

    /* JADX INFO: renamed from: d */
    public final HashMap<String, InterfaceC23302c> f39834d;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onAddToLibrarySuccessMLEvent$2", m24904f = "CollectionFragmentHelper.kt", m24905l = {70}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Set f39835a;

        /* JADX INFO: renamed from: b */
        public C10785B f39836b;

        /* JADX INFO: renamed from: c */
        public AddToLibrarySuccessMLEvent f39837c;

        /* JADX INFO: renamed from: d */
        public Iterator f39838d;

        /* JADX INFO: renamed from: e */
        public int f39839e;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AddToLibrarySuccessMLEvent f39841g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39841g = addToLibrarySuccessMLEvent;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C10785B.this.new b(this.f39841g, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.C10785B.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.fragment.CollectionFragmentHelper$onRemoveFromLibrarySuccessMLEvent$1", m24904f = "CollectionFragmentHelper.kt", m24905l = {C13449BR.iconDrawable}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f39842a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C10785B.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        /* JADX WARN: Type inference failed for: r5v3, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f39842a;
            C10785B c10785b = C10785B.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c10785b.m15456b();
                this.f39842a = 1;
                if (C4075S.m6178b(3000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c10785b.f39831a.reloadData(false);
            c10785b.f39831a.invalidateOptionsMenu();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10785B(InterfaceC11153g vm, C23408a c23408a) {
        C19981l.m26525g(vm, "vm");
        this.f39831a = (BaseViewModel) vm;
        this.f39832b = c23408a;
        this.f39833c = new C11041z(this);
        this.f39834d = new HashMap<>(10);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC23302c m15455a(C10785B c10785b, String str, long j10) {
        HashMap<String, InterfaceC23302c> map = c10785b.f39834d;
        if (map.containsKey(str)) {
            InterfaceC23302c interfaceC23302c = map.get(str);
            C19981l.m26522d(interfaceC23302c);
            return interfaceC23302c;
        }
        C10750A c10750a = new C10750A(c10785b, str, j10);
        map.put(str, c10750a);
        return c10750a;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.apple.android.music.collection.mediaapi.viewmodel.g, com.apple.android.music.common.BaseViewModel] */
    /* JADX INFO: renamed from: b */
    public final void m15456b() {
        MediaEntity data = this.f39831a.getData();
        CollectionItemView collectionItemView$default = data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null;
        BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
        if (C12357a.m16316l() && C12357a.m16318n(baseContentItem)) {
            if (baseContentItem != null) {
                baseContentItem.getTitle();
            }
            if (baseContentItem != null) {
                baseContentItem.getPersistentId();
            }
            C12357a.m16320p();
            C12357a.m16306b(baseContentItem);
            C12357a.m16322r();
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
    /* JADX INFO: renamed from: c */
    public final void m15457c(AddToLibraryFailedMLEvent addToLibraryFailedMLEvent) {
        ?? r10 = this.f39831a;
        String str = addToLibraryFailedMLEvent.f3293a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(addToLibraryFailedMLEvent.f3294b)) {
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
    /* JADX INFO: renamed from: d */
    public final void m15458d(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        ?? r10 = this.f39831a;
        if (r10.isCurrentCollection(addToLibrarySuccessMLEvent.f3293a) || r10.isCurrentCollection(addToLibrarySuccessMLEvent.f3294b)) {
            r10.onCollectionAddedToMediaLibrary();
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(r10);
        if (C4054H.m6148g(c23408aM12808a)) {
            C4101g.m6221c(c23408aM12808a, new a(InterfaceC4046D.a.f13735a), null, new b(addToLibrarySuccessMLEvent, null), 2);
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
    /* JADX INFO: renamed from: e */
    public final void m15459e(RemoveFromLibraryFailedMLEvent removeFromLibraryFailedMLEvent) {
        ?? r10 = this.f39831a;
        String str = removeFromLibraryFailedMLEvent.f3293a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeFromLibraryFailedMLEvent.f3294b)) {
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
    /* JADX INFO: renamed from: f */
    public final void m15460f(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        Set<Integer> itemIndexesById;
        LibraryAttributes libraryAttributes;
        ?? r10 = this.f39831a;
        String str = removeFromLibrarySuccessMLEvent.f3293a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeFromLibrarySuccessMLEvent.f3294b)) {
            if (r10.getLaunchMode() == 1) {
                m15456b();
                r10.postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
                return;
            } else {
                if (r10.getData() instanceof Album) {
                    m15456b();
                    r10.reloadData(false);
                    return;
                }
                r10.setForceCacheReload(true);
                C23408a c23408a = this.f39832b;
                if (C4054H.m6148g(c23408a)) {
                    C7858c c7858c = C4087Y.f13770a;
                    C4101g.m6221c(c23408a, C6890q.f23247a, null, new c(null), 2);
                    return;
                }
                return;
            }
        }
        if (r10.isUserCreatedPlaylist()) {
            Set<Integer> itemIndexesById2 = r10.getItemIndexesById(str);
            itemIndexesById = itemIndexesById2 != null ? C10083v.m14418E0(itemIndexesById2, C18161c.f58399a) : null;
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
                            r10.postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
                        } else {
                            r10.reloadData(false);
                        }
                    } else if (r10.getLaunchMode() == 1 && (r10.getData() instanceof Playlist)) {
                        r10.removeItemFromEntities(itemAtPos, iIntValue, removeFromLibrarySuccessMLEvent.f46655d >= 0);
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
    /* JADX INFO: renamed from: g */
    public final void m15461g(RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent removeOfflineAvailableFailedMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        ?? r10 = this.f39831a;
        String str = removeOfflineAvailableFailedMLEvent.f3293a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeOfflineAvailableFailedMLEvent.f3294b)) {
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
    /* JADX INFO: renamed from: h */
    public final void m15462h(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        LibraryAttributes libraryAttributes;
        LibraryAttributes libraryAttributes2;
        LibraryAttributes libraryAttributes3;
        LibraryAttributes libraryAttributes4;
        LibraryAttributes libraryAttributes5;
        ?? r10 = this.f39831a;
        String str = removeOfflineAvailableSuccessMLEvent.f3293a;
        if (r10.isCurrentCollection(str) || r10.isCurrentCollection(removeOfflineAvailableSuccessMLEvent.f3294b)) {
            if (r10.getLaunchMode() == 1 && r10.getIsShowOfflineContentOnly()) {
                r10.postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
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
                        this.f39831a.removeItemFromEntities(itemAtPos, iIntValue, false);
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
    /* JADX INFO: renamed from: i */
    public final void m15463i(UndoRemoveFromLibraryEvent undoRemoveFromLibraryEvent) {
        ?? r10 = this.f39831a;
        if (r10.isCurrentCollection(undoRemoveFromLibraryEvent.f3293a) || r10.isCurrentCollection(undoRemoveFromLibraryEvent.f3294b)) {
            r10.setForceCacheReload(true);
            r10.reloadData(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
        }
    }
}
