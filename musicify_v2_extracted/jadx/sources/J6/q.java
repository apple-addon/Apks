package J6;

import C3.J;
import C3.m0;
import Gj.A;
import Gj.C1150b;
import I6.E;
import I6.V;
import J4.N1;
import J4.Z0;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f9219o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.medialibrary.library.a f9222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public E6.a f9223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E5.b f9224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f9225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVPlaylistSessionNative.SVPlaylistSessionSRef f9226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Xh.b f9227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ExecutorService f9228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ExecutorService f9229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MutableLiveData<com.apple.android.medialibrary.playlist.events.f> f9230k;
    public ArrayList<com.apple.android.medialibrary.results.l> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f9231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9232n;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements Dh.g {
        public a() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            SVPlaylistSessionNative.SVPlaylistSessionSRef s10 = (SVPlaylistSessionNative.SVPlaylistSessionSRef) obj;
            kotlin.jvm.internal.l.g(s10, "s");
            q qVar = q.this;
            qVar.getClass();
            Thread.currentThread().getName();
            ExecutorService executorService = qVar.f9229j;
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(30L, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            d dVar = qVar.f9231m;
            b bVar = dVar.f9179a;
            List<String> list = bVar.f9172a;
            int size = list.size();
            List<Long> list2 = bVar.f9173b;
            int size2 = list2.size();
            int size3 = bVar.f9175d.size();
            if (list2.size() != size || size2 != size3) {
                throw new RuntimeException("Trying to save but sizes of ids do not match ");
            }
            ListIterator<Long> listIterator = list2.listIterator();
            int i10 = 0;
            while (listIterator.hasNext()) {
                if (listIterator.next().longValue() == 0) {
                    String storeId = list.get(i10);
                    kotlin.jvm.internal.l.g(storeId, "storeId");
                    long jA = dVar.f9179a.f9176e.a(storeId);
                    if (jA <= 0) {
                        throw new RuntimeException(J.b(jA, "We must have a pid by now  "));
                    }
                    listIterator.remove();
                    listIterator.add(Long.valueOf(jA));
                }
                i10++;
            }
            List<? extends CollectionItemView> list3 = E.f7225g;
            E5.b bVar2 = qVar.f9224e;
            kotlin.jvm.internal.l.d(bVar2);
            b bVar3 = dVar.f9179a;
            List<Long> persistentIDsToSave = bVar3.f9173b;
            SVPlaylistSessionNative.SVPlaylistSessionSRef playlistSessionSRef = qVar.f9226g;
            kotlin.jvm.internal.l.g(playlistSessionSRef, "playlistSessionSRef");
            com.apple.android.medialibrary.library.a stateProvider = qVar.f9222c;
            kotlin.jvm.internal.l.g(stateProvider, "stateProvider");
            kotlin.jvm.internal.l.g(persistentIDsToSave, "persistentIDsToSave");
            List<CollectionItemView> playlistItemsToSave = bVar3.f9175d;
            kotlin.jvm.internal.l.g(playlistItemsToSave, "playlistItemsToSave");
            E e10 = new E(playlistSessionSRef, stateProvider, ((AtomicInteger) bVar2.f3194a).getAndIncrement(), persistentIDsToSave, playlistItemsToSave);
            ExecutorService executorService2 = V.f7270e;
            Oh.o oVar = Wh.a.f25060a;
            Mh.o oVarL = e10.l(new Oh.d(executorService2));
            E6.a aVar = qVar.f9223d;
            return new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(e10, aVar)), new G6.h(e10, aVar)), new G6.j(e10, aVar));
        }
    }

    public q(SVMediaLibrary.SVMediaLibraryPtr library, com.apple.android.medialibrary.results.l collectionQueryResults, int i10, com.apple.android.medialibrary.library.a aVar, E6.a operationManager, E5.b idGenerator) throws A6.b {
        kotlin.jvm.internal.l.g(library, "library");
        kotlin.jvm.internal.l.g(collectionQueryResults, "collectionQueryResults");
        kotlin.jvm.internal.l.g(operationManager, "operationManager");
        kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
        this.f9225f = new e();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f9228i = executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        kotlin.jvm.internal.l.f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.f9229j = executorServiceNewSingleThreadExecutor2;
        this.f9230k = new MutableLiveData<>();
        ArrayList<com.apple.android.medialibrary.results.l> arrayList = new ArrayList<>();
        this.l = arrayList;
        this.f9231m = new d(0);
        if (collectionQueryResults.f37825a == com.apple.android.medialibrary.results.l.a.COLLECTION) {
            throw new A6.b("Wrong results obj type");
        }
        f9219o = false;
        this.f9220a = i10;
        this.f9222c = aVar;
        this.f9223d = operationManager;
        this.f9224e = idGenerator;
        this.f9225f = new e();
        this.f9227h = new Xh.b();
        com.apple.android.medialibrary.results.d dVar = (com.apple.android.medialibrary.results.d) collectionQueryResults;
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrM = collectionQueryResults.m();
        CollectionItemView collectionItemView = dVar.f37818f;
        if (sVMediaLibraryQueryResultsPtrM == null || collectionQueryResults.m().get() == null) {
            this.f9226g = SVPlaylistSessionNative.SVPlaylistEditSession.create(library, collectionItemView.getPersistentId());
        } else {
            Playlist playlist = collectionItemView instanceof Playlist ? (Playlist) collectionItemView : null;
            boolean zIsSmart = playlist != null ? playlist.isSmart() : false;
            this.f9221b = zIsSmart;
            this.f9226g = SVPlaylistSessionNative.SVPlaylistEditSession.create(library, collectionItemView.getPersistentId(), SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(collectionQueryResults.m()));
            arrayList.add(collectionQueryResults);
            if (!f9219o) {
                com.apple.android.medialibrary.results.l lVar = dVar.f37819g;
                kotlin.jvm.internal.l.e(lVar, "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVItemsQueryResults");
                b bVarA = c.f9178a.a((com.apple.android.medialibrary.results.i) lVar, 10, zIsSmart);
                d dVar2 = new d();
                dVar2.f9179a = bVarA;
                this.f9231m = dVar2;
            }
        }
        if (!f9219o) {
            this.f9226g.get().init();
        }
        f9219o = false;
    }

    public static void d(String str) {
        String strConcat = "playlist session ref is invalid release ".concat(str);
        if (strConcat == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(strConcat);
    }

    public final void a(final List<? extends CollectionItemView> list, final CollectionItemView collectionItemView) {
        list.size();
        d dVar = this.f9231m;
        dVar.f9179a.f9172a.size();
        Thread.currentThread().getName();
        this.f9229j.submit(new m0(this, 1, list));
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        List<? extends CollectionItemView> list2 = list;
        for (CollectionItemView collectionItemView2 : list2) {
            long persistentId = collectionItemView2.getPersistentId();
            String id2 = collectionItemView2.getId();
            if (id2 == null || A.Q(id2)) {
                throw new RuntimeException("Store id is null in pledit session " + collectionItemView2.getTitle() + " " + collectionItemView2.getContentType());
            }
            if (dVar.a(id2)) {
                linkedList.add(Long.valueOf(persistentId));
            } else {
                linkedList2.add(collectionItemView2);
            }
        }
        linkedList.size();
        linkedList2.size();
        Pair pair = new Pair(Integer.valueOf(linkedList.size()), linkedList2);
        if (((Number) pair.getFirst()).intValue() <= 0) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                b(new J6.a((CollectionItemView) it.next(), collectionItemView));
            }
            e();
            return;
        }
        final Semaphore semaphore = new Semaphore(0);
        final List list3 = (List) pair.getSecond();
        OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(list3.size(), list.size(), new OnDuplicatesDialogEvent.a() { // from class: J6.p
            @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.a
            public final void a(boolean z10) {
                q qVar = this.f9214a;
                qVar.getClass();
                Thread.currentThread().getName();
                CollectionItemView collectionItemView3 = collectionItemView;
                if (z10) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        qVar.b(new a((CollectionItemView) it2.next(), collectionItemView3));
                    }
                } else {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        qVar.b(new a((CollectionItemView) it3.next(), collectionItemView3));
                    }
                }
                qVar.e();
                semaphore.release();
            }
        });
        Thread.currentThread().getName();
        this.f9227h.c(onDuplicatesDialogEvent);
        this.f9230k.postValue(onDuplicatesDialogEvent);
        semaphore.acquire();
    }

    @Override // J6.f
    public final void addEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemViewList, "collectionItemViewList");
        this.f9228i.submit(new g(this, collectionItemViewList, collectionItemView, 0));
    }

    @Override // J6.f
    public final void addEntity(M6.d itemInfo, LookupItem.LookupItemPtr lookupItem) {
        kotlin.jvm.internal.l.g(itemInfo, "itemInfo");
        kotlin.jvm.internal.l.g(lookupItem, "lookupItem");
        m mVar = new m(this, itemInfo, lookupItem, 0);
        if (!f9219o) {
            this.f9228i.submit(mVar);
        }
        f9219o = false;
    }

    public final void b(J6.a aVar) {
        e eVar = this.f9225f;
        eVar.getClass();
        CollectionItemView collectionItemViewB = aVar.b();
        CollectionItemView collectionItemView = aVar.f9171b;
        String strA = new J6.a(collectionItemViewB, collectionItemView).a();
        if (collectionItemViewB.getContentType() == 1 || collectionItemViewB.getContentType() == 2 || collectionItemViewB.getContentType() == 36) {
            eVar.b(strA, collectionItemViewB.getPersistentId(), collectionItemView != null ? collectionItemView.getId() : null, collectionItemViewB);
        } else {
            collectionItemViewB.getContentType();
        }
    }

    public final boolean c() {
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f9226g;
        return (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) ? false : true;
    }

    @Override // J6.f
    public final void discardActiveSession() {
        this.f9225f.a();
    }

    public final void e() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (HashMap<String, CollectionItemView> map : this.f9225f.f9181b.values()) {
            kotlin.jvm.internal.l.f(map, "next(...)");
            HashMap<String, CollectionItemView> map2 = map;
            linkedList.addAll(map2.values());
            linkedList2.addAll(map2.keySet());
        }
        Pair pair = new Pair(linkedList2, linkedList);
        ((LinkedList) pair.getFirst()).size();
        com.apple.android.medialibrary.playlist.events.c cVar = new com.apple.android.medialibrary.playlist.events.c(((LinkedList) pair.getFirst()).size() + this.f9231m.f9179a.f9172a.size());
        this.f9227h.c(cVar);
        this.f9230k.postValue(cVar);
    }

    public final void finalize() throws Throwable {
        release();
    }

    @Override // J6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex;
        d dVar = this.f9231m;
        b bVar = dVar.f9179a;
        List<CollectionItemView> list = bVar.f9175d;
        if (i10 >= list.size() || list.get(i10) == null) {
            String storeId = bVar.f9172a.get(i10);
            kotlin.jvm.internal.l.g(storeId, "storeId");
            long jA = dVar.f9179a.f9176e.a(storeId);
            if (jA == 0) {
                throw new RuntimeException("Pid cannot be 0 here storeId  ".concat(storeId));
            }
            Iterator<com.apple.android.medialibrary.results.l> it = this.l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    throw new RuntimeException("No pid in the original playlist item results!!!!");
                }
                com.apple.android.medialibrary.results.l next = it.next();
                int iC = next.c(jA);
                next.getItemCount();
                if (iC > -1 && (itemAtIndex = next.getItemAtIndex(iC)) != null) {
                    if (i10 < list.size()) {
                        dVar.f9179a.f9175d.set(i10, itemAtIndex);
                        break;
                    }
                    dVar.f9179a.f9175d.add(i10, itemAtIndex);
                    break;
                }
            }
        }
        CollectionItemView collectionItemView = list.get(i10);
        if (!this.f9221b) {
            b bVar2 = dVar.f9179a;
            long jLongValue = i10 < bVar2.f9174c.size() ? bVar2.f9174c.get(i10).longValue() : 0L;
            if (jLongValue <= 0) {
                b bVar3 = dVar.f9179a;
                long j10 = bVar3.f9177f;
                bVar3.f9174c.add(Long.valueOf(j10));
                bVar3.f9177f++;
                jLongValue = j10;
            }
            if (jLongValue > 0 && collectionItemView != null) {
                collectionItemView.setPlaylistItemPersistentId(jLongValue);
            }
        }
        list.size();
        if (collectionItemView != null) {
            collectionItemView.getPlaylistItemPersistentId();
        }
        return collectionItemView;
    }

    @Override // J6.f
    public final int getItemsSizeFromCurrentSession() {
        int size = 0;
        for (HashMap<String, CollectionItemView> map : this.f9225f.f9181b.values()) {
            kotlin.jvm.internal.l.f(map, "next(...)");
            size += map.keySet().size();
        }
        return size;
    }

    @Override // J6.f
    public final List<Long> getPlaylistItemsIdsToSave() {
        return this.f9231m.f9179a.f9173b;
    }

    @Override // J6.f
    public final String getPlaylistProperty(f.a propertyType) {
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        propertyType.toString();
        if (!c()) {
            d("getPlaylistProperty");
            return "";
        }
        Data.DataPtr playlistProperty = this.f9226g.get().getPlaylistProperty(propertyType.a());
        if ((playlistProperty != null ? playlistProperty.get() : null) == null || playlistProperty.get().getLength() <= 0) {
            return "";
        }
        String string = playlistProperty.get().toString();
        playlistProperty.deallocate();
        return string;
    }

    @Override // J6.f
    public final boolean isPlaylistVisible() {
        if (c()) {
            return this.f9226g.get().isPlaylistVisible();
        }
        d("isPlaylistVisible");
        return false;
    }

    @Override // J6.f
    public final boolean isSaved() {
        if (c()) {
            return this.f9226g.get().isSaved();
        }
        d("isSaved");
        return false;
    }

    @Override // J6.f
    public final void makePlaylistVisible(boolean z10) {
        if (c()) {
            this.f9226g.get().makePlaylistVisible(z10);
        } else {
            d("makePlaylistVisible");
        }
    }

    @Override // J6.f
    public final SVMediaError moveItemToIdx(int i10, int i11) {
        b bVar = this.f9231m.f9179a;
        Math.abs(i10 - i11);
        SVMediaError sVMediaError = new SVMediaError(0);
        try {
            d.b(i10, i11, bVar.f9172a);
            d.b(i10, i11, bVar.f9173b);
            d.b(i10, i11, bVar.f9175d);
            d.b(i10, i11, bVar.f9174c);
            return sVMediaError;
        } catch (Exception e10) {
            e10.getMessage();
            return new SVMediaError(SVMediaError.a.OutOfBounds);
        }
    }

    @Override // J6.f
    public final int numOfItems() {
        return this.f9231m.f9179a.f9172a.size();
    }

    @Override // J6.f
    public final long playlistPersistentID() {
        if (c()) {
            return this.f9226g.get().persistentID();
        }
        d("playlistPersistentID returning 0 as pid");
        return 0L;
    }

    @Override // J6.f
    public final void release() {
        f9219o = true;
        boolean zC = c();
        ExecutorService executorService = this.f9228i;
        if (zC) {
            executorService.submit(new Z0(this, 1));
        } else {
            d("release");
        }
        this.f9225f.a();
        executorService.shutdown();
        ExecutorService executorService2 = this.f9229j;
        if (executorService2.isShutdown()) {
            return;
        }
        executorService2.shutdown();
    }

    @Override // J6.f
    public final void removeEntities(com.apple.android.medialibrary.results.l entitySvQueryResults, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(entitySvQueryResults, "entitySvQueryResults");
        this.f9228i.submit(new i(this, entitySvQueryResults, collectionItemView, 0));
    }

    @Override // J6.f
    public final void removeEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
        LinkedList linkedList = new LinkedList();
        linkedList.add(collectionItemView);
        removeEntities(linkedList, collectionItemView2);
    }

    @Override // J6.f
    public final SVMediaError removeItemAtIdx(int i10) {
        b bVar = this.f9231m.f9179a;
        if (bVar.f9172a.size() > i10) {
            List<Long> list = bVar.f9173b;
            if (list.size() > i10) {
                List<String> list2 = bVar.f9172a;
                String storeId = list2.get(i10);
                r rVar = bVar.f9176e;
                rVar.getClass();
                kotlin.jvm.internal.l.g(storeId, "storeId");
                HashMap<String, r.a> map = rVar.f9234a;
                r.a aVar = map.get(storeId);
                if (aVar == null) {
                    throw new RuntimeException("Trying to remove an item that does not exist");
                }
                int i11 = aVar.f9236b - 1;
                if (i11 < 0) {
                    throw new RuntimeException("Counter is below 0");
                }
                map.put(storeId, new r.a(aVar.f9235a, i11));
                list2.remove(i10);
                list.remove(i10);
                bVar.f9175d.remove(i10);
                List<Long> list3 = bVar.f9174c;
                if (list3.size() > i10) {
                    list3.remove(i10);
                }
                return new SVMediaError(SVMediaError.a.NoError);
            }
        }
        return new SVMediaError(SVMediaError.a.OutOfBounds);
    }

    @Override // J6.f
    public final p522zh.m<com.apple.android.medialibrary.results.c> save() {
        Thread.currentThread().getName();
        com.apple.android.medialibrary.library.a aVar = this.f9222c;
        if (aVar.isReady() && !this.f9232n) {
            this.f9232n = true;
            Mh.k kVarG = p522zh.m.g(this.f9226g);
            ExecutorService executorService = this.f9228i;
            Oh.o oVar = Wh.a.f25060a;
            return new Mh.c(kVarG.l(new Oh.d(executorService)).f(new a()), new Dh.a() { // from class: J6.n
                @Override // Dh.a
                public final void run() {
                    q qVar = this.f9210a;
                    qVar.getClass();
                    qVar.f9232n = false;
                }
            });
        }
        String str = "save error, state = " + aVar.f37779h;
        if (this.f9232n) {
            str = "save error because there is already a saving playlist task in progress on playlist ";
        }
        Mh.h hVarA = A6.m.a(str);
        this.f9232n = false;
        return hVarA;
    }

    @Override // J6.f
    public final void saveActiveSession() {
        List<Long> list;
        r rVar;
        e eVar = this.f9225f;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList();
        for (HashMap<String, CollectionItemView> map : eVar.f9181b.values()) {
            kotlin.jvm.internal.l.f(map, "next(...)");
            HashMap<String, CollectionItemView> map2 = map;
            arrayList.addAll(map2.values());
            linkedList.addAll(map2.keySet());
        }
        new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        r smartItemsDataResult = eVar.f9182c;
        kotlin.jvm.internal.l.g(smartItemsDataResult, "smartItemsDataResult");
        Iterator it = linkedList2.iterator();
        long j10 = 0;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue > j10) {
                j10 = jLongValue;
            }
        }
        d dVar = this.f9231m;
        dVar.getClass();
        linkedList.size();
        arrayList.size();
        b bVar = dVar.f9179a;
        bVar.f9172a.addAll(linkedList);
        int size = linkedList.size();
        int i10 = 0;
        while (true) {
            list = bVar.f9173b;
            if (i10 >= size) {
                break;
            }
            list.add(0L);
            i10++;
        }
        Iterator it2 = linkedList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            rVar = bVar.f9176e;
            if (!zHasNext) {
                break;
            }
            String str = (String) it2.next();
            rVar.b(true, str, smartItemsDataResult.a(str));
        }
        List<CollectionItemView> list2 = bVar.f9175d;
        list2.addAll(arrayList);
        List<String> list3 = bVar.f9172a;
        if (list3.size() != list.size() || list2.size() != list3.size()) {
            throw new RuntimeException("Sizes should be the same in all the collections.");
        }
        list3.size();
        list.size();
        list2.size();
        rVar.f9234a.size();
        eVar.a();
    }

    @Override // J6.f
    public final int sessionID() {
        return this.f9220a;
    }

    @Override // J6.f
    public final H<com.apple.android.medialibrary.playlist.events.f> sessionLiveData() {
        return this.f9230k;
    }

    @Override // J6.f
    public final e sessionRegistry() {
        return this.f9225f;
    }

    @Override // J6.f
    public final f.b sessionType() {
        if (!c()) {
            d("sessionType");
            return f.b.CREATE_PLIST_SESSION;
        }
        f.b.a aVar = f.b.Companion;
        int iSessionType = this.f9226g.get().sessionType();
        aVar.getClass();
        return f.b.allValues[iSessionType];
    }

    @Override // J6.f
    public final SVMediaError setPlaylistProperty(f.a propertyType, String str) {
        kotlin.jvm.internal.l.g(propertyType, "propertyType");
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.a.NoError);
        if (str != null) {
            if (c()) {
                byte[] bytes = str.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                Data.DataPtr dataPtrCreate = Data.DataPtr.create(bytes, bytes.length, true);
                MediaErr.MediaError playlistProperty = this.f9226g.get().setPlaylistProperty(propertyType.a(), dataPtrCreate);
                dataPtrCreate.deallocate();
                return new SVMediaError(playlistProperty.errorCode());
            }
            d("setPlaylistProperty");
        }
        return sVMediaError;
    }

    @Override // J6.f
    public final boolean wasChanged() {
        if (c()) {
            return this.f9226g.get().wasChanged();
        }
        d("wasChanged");
        return false;
    }

    @Override // J6.f
    public final void addEntities(final com.apple.android.medialibrary.results.l entitySvQueryResults, final CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(entitySvQueryResults, "entitySvQueryResults");
        this.f9228i.submit(new Runnable() { // from class: J6.l
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = this.f9203a;
                qVar.getClass();
                qVar.f9228i.submit(new N1(qVar, entitySvQueryResults, collectionItemView, 1));
            }
        });
    }

    @Override // J6.f
    public final void removeEntities(final List<? extends CollectionItemView> collectionItemViewList, final CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(collectionItemViewList, "collectionItemViewList");
        this.f9228i.submit(new Runnable() { // from class: J6.k
            @Override // java.lang.Runnable
            public final void run() {
                q qVar = this.f9200a;
                qVar.getClass();
                Thread.currentThread().getName();
                Iterator it = collectionItemViewList.iterator();
                while (it.hasNext()) {
                    a aVar = new a((CollectionItemView) it.next(), collectionItemView);
                    Objects.toString(aVar);
                    e eVar = qVar.f9225f;
                    eVar.getClass();
                    aVar.b().getPersistentId();
                    String storeID = aVar.a();
                    CollectionItemView collectionItemView2 = aVar.f9171b;
                    kotlin.jvm.internal.l.d(collectionItemView2);
                    kotlin.jvm.internal.l.d(collectionItemView2.getId());
                    kotlin.jvm.internal.l.g(storeID, "storeID");
                    HashSet<String> hashSet = eVar.f9180a;
                    hashSet.remove(storeID);
                    hashSet.size();
                    if (aVar.b().getContentType() == 1 || aVar.b().getContentType() == 2) {
                        aVar.b().getPersistentId();
                        String strA = aVar.a();
                        CollectionItemView collectionItemView3 = aVar.f9171b;
                        kotlin.jvm.internal.l.d(collectionItemView3);
                        String id2 = collectionItemView3.getId();
                        kotlin.jvm.internal.l.d(id2);
                        if (aVar.b() instanceof BaseContentItem) {
                            ((BaseContentItem) aVar.b()).getTrackCount();
                        }
                        LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = eVar.f9181b;
                        HashMap<String, CollectionItemView> map = (HashMap) p042bi.H.q(id2, linkedHashMap);
                        if (map != null && !map.isEmpty()) {
                            map.size();
                            map.remove(strA);
                            map.size();
                            linkedHashMap.put(id2, map);
                        }
                    }
                }
                qVar.e();
            }
        });
    }

    @Override // J6.f
    public final void addEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        kotlin.jvm.internal.l.g(collectionItemView, "collectionItemView");
        LinkedList linkedList = new LinkedList();
        linkedList.add(collectionItemView);
        this.f9228i.submit(new j(this, linkedList, collectionItemView2, 0));
    }
}
