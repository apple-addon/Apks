package p198J6;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.playlist.events.C10509c;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.medialibrary.results.C10522i;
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
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p006A6.C0087m;
import p047C3.C0496J;
import p047C3.RunnableC0537m0;
import p083Dh.InterfaceC0869a;
import p083Dh.InterfaceC0875g;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p177I6.AbstractC2287V;
import p177I6.C2271E;
import p196J4.RunnableC2606N1;
import p196J4.RunnableC2664Z0;
import p259M6.C3651d;
import p270Mh.C3749c;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3754h;
import p270Mh.C3757k;
import p270Mh.C3761o;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;

/* JADX INFO: renamed from: J6.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2847q implements InterfaceC2836f {

    /* JADX INFO: renamed from: o */
    public static boolean f9330o;

    /* JADX INFO: renamed from: a */
    public int f9331a;

    /* JADX INFO: renamed from: b */
    public final boolean f9332b;

    /* JADX INFO: renamed from: c */
    public C10503a f9333c;

    /* JADX INFO: renamed from: d */
    public C1002a f9334d;

    /* JADX INFO: renamed from: e */
    public C1000b f9335e;

    /* JADX INFO: renamed from: f */
    public C2835e f9336f;

    /* JADX INFO: renamed from: g */
    public SVPlaylistSessionNative.SVPlaylistSessionSRef f9337g;

    /* JADX INFO: renamed from: h */
    public C7846b f9338h;

    /* JADX INFO: renamed from: i */
    public ExecutorService f9339i;

    /* JADX INFO: renamed from: j */
    public ExecutorService f9340j;

    /* JADX INFO: renamed from: k */
    public MutableLiveData<C10512f> f9341k;

    /* JADX INFO: renamed from: l */
    public ArrayList<AbstractC10525l> f9342l;

    /* JADX INFO: renamed from: m */
    public C2834d f9343m;

    /* JADX INFO: renamed from: n */
    public boolean f9344n;

    /* JADX INFO: renamed from: J6.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> implements InterfaceC0875g {
        public a() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            SVPlaylistSessionNative.SVPlaylistSessionSRef s10 = (SVPlaylistSessionNative.SVPlaylistSessionSRef) obj;
            C19981l.m26525g(s10, "s");
            C2847q c2847q = C2847q.this;
            c2847q.getClass();
            Thread.currentThread().getName();
            ExecutorService executorService = c2847q.f9340j;
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(30L, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                }
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            C2834d c2834d = c2847q.f9343m;
            C2832b c2832b = c2834d.f9290a;
            List<String> list = c2832b.f9283a;
            int size = list.size();
            List<Long> list2 = c2832b.f9284b;
            int size2 = list2.size();
            int size3 = c2832b.f9286d.size();
            if (list2.size() != size || size2 != size3) {
                throw new RuntimeException("Trying to save but sizes of ids do not match ");
            }
            ListIterator<Long> listIterator = list2.listIterator();
            int i10 = 0;
            while (listIterator.hasNext()) {
                if (listIterator.next().longValue() == 0) {
                    String storeId = list.get(i10);
                    C19981l.m26525g(storeId, "storeId");
                    long jM4697a = c2834d.f9290a.f9287e.m4697a(storeId);
                    if (jM4697a <= 0) {
                        throw new RuntimeException(C0496J.m865b(jM4697a, "We must have a pid by now  "));
                    }
                    listIterator.remove();
                    listIterator.add(Long.valueOf(jM4697a));
                }
                i10++;
            }
            List<? extends CollectionItemView> list3 = C2271E.f7299g;
            C1000b c1000b = c2847q.f9335e;
            C19981l.m26522d(c1000b);
            C2832b c2832b2 = c2834d.f9290a;
            List<Long> persistentIDsToSave = c2832b2.f9284b;
            SVPlaylistSessionNative.SVPlaylistSessionSRef playlistSessionSRef = c2847q.f9337g;
            C19981l.m26525g(playlistSessionSRef, "playlistSessionSRef");
            C10503a stateProvider = c2847q.f9333c;
            C19981l.m26525g(stateProvider, "stateProvider");
            C19981l.m26525g(persistentIDsToSave, "persistentIDsToSave");
            List<CollectionItemView> playlistItemsToSave = c2832b2.f9286d;
            C19981l.m26525g(playlistItemsToSave, "playlistItemsToSave");
            C2271E c2271e = new C2271E(playlistSessionSRef, stateProvider, ((AtomicInteger) c1000b.f3199a).getAndIncrement(), persistentIDsToSave, playlistItemsToSave);
            ExecutorService executorService2 = AbstractC2287V.f7345e;
            C4518o c4518o = C7482a.f25397a;
            C3761o c3761oM32296l = c2271e.m32296l(new C4507d(executorService2));
            C1002a c1002a = c2847q.f9334d;
            return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2271e, c1002a)), new C1569h(c2271e, c1002a)), new C1571j(c2271e, c1002a));
        }
    }

    public C2847q(SVMediaLibrary.SVMediaLibraryPtr library, AbstractC10525l collectionQueryResults, int i10, C10503a c10503a, C1002a operationManager, C1000b idGenerator) throws C0076b {
        C19981l.m26525g(library, "library");
        C19981l.m26525g(collectionQueryResults, "collectionQueryResults");
        C19981l.m26525g(operationManager, "operationManager");
        C19981l.m26525g(idGenerator, "idGenerator");
        this.f9336f = new C2835e();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f9339i = executorServiceNewSingleThreadExecutor;
        ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor();
        C19981l.m26524f(executorServiceNewSingleThreadExecutor2, "newSingleThreadExecutor(...)");
        this.f9340j = executorServiceNewSingleThreadExecutor2;
        this.f9341k = new MutableLiveData<>();
        ArrayList<AbstractC10525l> arrayList = new ArrayList<>();
        this.f9342l = arrayList;
        this.f9343m = new C2834d(0);
        if (collectionQueryResults.f38420a == AbstractC10525l.a.COLLECTION) {
            throw new C0076b("Wrong results obj type");
        }
        f9330o = false;
        this.f9331a = i10;
        this.f9333c = c10503a;
        this.f9334d = operationManager;
        this.f9335e = idGenerator;
        this.f9336f = new C2835e();
        this.f9338h = new C7846b();
        C10517d c10517d = (C10517d) collectionQueryResults;
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrM15167m = collectionQueryResults.m15167m();
        CollectionItemView collectionItemView = c10517d.f38413f;
        if (sVMediaLibraryQueryResultsPtrM15167m == null || collectionQueryResults.m15167m().get() == null) {
            this.f9337g = SVPlaylistSessionNative.SVPlaylistEditSession.create(library, collectionItemView.getPersistentId());
        } else {
            Playlist playlist = collectionItemView instanceof Playlist ? (Playlist) collectionItemView : null;
            boolean zIsSmart = playlist != null ? playlist.isSmart() : false;
            this.f9332b = zIsSmart;
            this.f9337g = SVPlaylistSessionNative.SVPlaylistEditSession.create(library, collectionItemView.getPersistentId(), SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(collectionQueryResults.m15167m()));
            arrayList.add(collectionQueryResults);
            if (!f9330o) {
                AbstractC10525l abstractC10525l = c10517d.f38414g;
                C19981l.m26523e(abstractC10525l, "null cannot be cast to non-null type com.apple.android.medialibrary.results.SVItemsQueryResults");
                C2832b c2832bM4685a = C2833c.f9289a.m4685a((C10522i) abstractC10525l, 10, zIsSmart);
                C2834d c2834d = new C2834d();
                c2834d.f9290a = c2832bM4685a;
                this.f9343m = c2834d;
            }
        }
        if (!f9330o) {
            this.f9337g.get().init();
        }
        f9330o = false;
    }

    /* JADX INFO: renamed from: d */
    public static void m4692d(String str) {
        String strConcat = "playlist session ref is invalid release ".concat(str);
        if (strConcat == null || FirebaseCrashlytics.getInstance() == null) {
            return;
        }
        FirebaseCrashlytics.getInstance().log(strConcat);
    }

    /* JADX INFO: renamed from: a */
    public final void m4693a(final List<? extends CollectionItemView> list, final CollectionItemView collectionItemView) {
        list.size();
        C2834d c2834d = this.f9343m;
        c2834d.f9290a.f9283a.size();
        Thread.currentThread().getName();
        this.f9340j.submit(new RunnableC0537m0(this, 1, list));
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        List<? extends CollectionItemView> list2 = list;
        for (CollectionItemView collectionItemView2 : list2) {
            long persistentId = collectionItemView2.getPersistentId();
            String id2 = collectionItemView2.getId();
            if (id2 == null || C1708A.m2860Q(id2)) {
                throw new RuntimeException("Store id is null in pledit session " + collectionItemView2.getTitle() + " " + collectionItemView2.getContentType());
            }
            if (c2834d.m4687a(id2)) {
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
                m4694b(new C2831a((CollectionItemView) it.next(), collectionItemView));
            }
            m4696e();
            return;
        }
        final Semaphore semaphore = new Semaphore(0);
        final List list3 = (List) pair.getSecond();
        OnDuplicatesDialogEvent onDuplicatesDialogEvent = new OnDuplicatesDialogEvent(list3.size(), list.size(), new OnDuplicatesDialogEvent.InterfaceC10506a() { // from class: J6.p
            @Override // com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent.InterfaceC10506a
            /* JADX INFO: renamed from: a */
            public final void mo3650a(boolean z10) {
                C2847q c2847q = this.f9325a;
                c2847q.getClass();
                Thread.currentThread().getName();
                CollectionItemView collectionItemView3 = collectionItemView;
                if (z10) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        c2847q.m4694b(new C2831a((CollectionItemView) it2.next(), collectionItemView3));
                    }
                } else {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        c2847q.m4694b(new C2831a((CollectionItemView) it3.next(), collectionItemView3));
                    }
                }
                c2847q.m4696e();
                semaphore.release();
            }
        });
        Thread.currentThread().getName();
        this.f9338h.mo1744c(onDuplicatesDialogEvent);
        this.f9341k.postValue(onDuplicatesDialogEvent);
        semaphore.acquire();
    }

    @Override // p198J6.InterfaceC2836f
    public final void addEntities(List<? extends CollectionItemView> collectionItemViewList, CollectionItemView collectionItemView) {
        C19981l.m26525g(collectionItemViewList, "collectionItemViewList");
        this.f9339i.submit(new RunnableC2837g(this, collectionItemViewList, collectionItemView, 0));
    }

    @Override // p198J6.InterfaceC2836f
    public final void addEntity(C3651d itemInfo, LookupItem.LookupItemPtr lookupItem) {
        C19981l.m26525g(itemInfo, "itemInfo");
        C19981l.m26525g(lookupItem, "lookupItem");
        RunnableC2843m runnableC2843m = new RunnableC2843m(this, itemInfo, lookupItem, 0);
        if (!f9330o) {
            this.f9339i.submit(runnableC2843m);
        }
        f9330o = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m4694b(C2831a c2831a) {
        C2835e c2835e = this.f9336f;
        c2835e.getClass();
        CollectionItemView collectionItemViewM4684b = c2831a.m4684b();
        CollectionItemView collectionItemView = c2831a.f9282b;
        String strM4683a = new C2831a(collectionItemViewM4684b, collectionItemView).m4683a();
        if (collectionItemViewM4684b.getContentType() == 1 || collectionItemViewM4684b.getContentType() == 2 || collectionItemViewM4684b.getContentType() == 36) {
            c2835e.m4689b(strM4683a, collectionItemViewM4684b.getPersistentId(), collectionItemView != null ? collectionItemView.getId() : null, collectionItemViewM4684b);
        } else {
            collectionItemViewM4684b.getContentType();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m4695c() {
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f9337g;
        return (sVPlaylistSessionSRef.isNull() || sVPlaylistSessionSRef.get() == null) ? false : true;
    }

    @Override // p198J6.InterfaceC2836f
    public final void discardActiveSession() {
        this.f9336f.m4688a();
    }

    /* JADX INFO: renamed from: e */
    public final void m4696e() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        for (HashMap<String, CollectionItemView> map : this.f9336f.f9292b.values()) {
            C19981l.m26524f(map, "next(...)");
            HashMap<String, CollectionItemView> map2 = map;
            linkedList.addAll(map2.values());
            linkedList2.addAll(map2.keySet());
        }
        Pair pair = new Pair(linkedList2, linkedList);
        ((LinkedList) pair.getFirst()).size();
        C10509c c10509c = new C10509c(((LinkedList) pair.getFirst()).size() + this.f9343m.f9290a.f9283a.size());
        this.f9338h.mo1744c(c10509c);
        this.f9341k.postValue(c10509c);
    }

    public final void finalize() throws Throwable {
        release();
    }

    @Override // p198J6.InterfaceC2836f
    public final CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex;
        C2834d c2834d = this.f9343m;
        C2832b c2832b = c2834d.f9290a;
        List<CollectionItemView> list = c2832b.f9286d;
        if (i10 >= list.size() || list.get(i10) == null) {
            String storeId = c2832b.f9283a.get(i10);
            C19981l.m26525g(storeId, "storeId");
            long jM4697a = c2834d.f9290a.f9287e.m4697a(storeId);
            if (jM4697a == 0) {
                throw new RuntimeException("Pid cannot be 0 here storeId  ".concat(storeId));
            }
            Iterator<AbstractC10525l> it = this.f9342l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    throw new RuntimeException("No pid in the original playlist item results!!!!");
                }
                AbstractC10525l next = it.next();
                int iMo15152c = next.mo15152c(jM4697a);
                next.getItemCount();
                if (iMo15152c > -1 && (itemAtIndex = next.getItemAtIndex(iMo15152c)) != null) {
                    if (i10 < list.size()) {
                        c2834d.f9290a.f9286d.set(i10, itemAtIndex);
                        break;
                    }
                    c2834d.f9290a.f9286d.add(i10, itemAtIndex);
                    break;
                }
            }
        }
        CollectionItemView collectionItemView = list.get(i10);
        if (!this.f9332b) {
            C2832b c2832b2 = c2834d.f9290a;
            long jLongValue = i10 < c2832b2.f9285c.size() ? c2832b2.f9285c.get(i10).longValue() : 0L;
            if (jLongValue <= 0) {
                C2832b c2832b3 = c2834d.f9290a;
                long j10 = c2832b3.f9288f;
                c2832b3.f9285c.add(Long.valueOf(j10));
                c2832b3.f9288f++;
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

    @Override // p198J6.InterfaceC2836f
    public final int getItemsSizeFromCurrentSession() {
        int size = 0;
        for (HashMap<String, CollectionItemView> map : this.f9336f.f9292b.values()) {
            C19981l.m26524f(map, "next(...)");
            size += map.keySet().size();
        }
        return size;
    }

    @Override // p198J6.InterfaceC2836f
    public final List<Long> getPlaylistItemsIdsToSave() {
        return this.f9343m.f9290a.f9284b;
    }

    @Override // p198J6.InterfaceC2836f
    public final String getPlaylistProperty(InterfaceC2836f.a propertyType) {
        C19981l.m26525g(propertyType, "propertyType");
        propertyType.toString();
        if (!m4695c()) {
            m4692d("getPlaylistProperty");
            return "";
        }
        Data.DataPtr playlistProperty = this.f9337g.get().getPlaylistProperty(propertyType.m4690a());
        if ((playlistProperty != null ? playlistProperty.get() : null) == null || playlistProperty.get().getLength() <= 0) {
            return "";
        }
        String string = playlistProperty.get().toString();
        playlistProperty.deallocate();
        return string;
    }

    @Override // p198J6.InterfaceC2836f
    public final boolean isPlaylistVisible() {
        if (m4695c()) {
            return this.f9337g.get().isPlaylistVisible();
        }
        m4692d("isPlaylistVisible");
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public final boolean isSaved() {
        if (m4695c()) {
            return this.f9337g.get().isSaved();
        }
        m4692d("isSaved");
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public final void makePlaylistVisible(boolean z10) {
        if (m4695c()) {
            this.f9337g.get().makePlaylistVisible(z10);
        } else {
            m4692d("makePlaylistVisible");
        }
    }

    @Override // p198J6.InterfaceC2836f
    public final SVMediaError moveItemToIdx(int i10, int i11) {
        C2832b c2832b = this.f9343m.f9290a;
        Math.abs(i10 - i11);
        SVMediaError sVMediaError = new SVMediaError(0);
        try {
            C2834d.m4686b(i10, i11, c2832b.f9283a);
            C2834d.m4686b(i10, i11, c2832b.f9284b);
            C2834d.m4686b(i10, i11, c2832b.f9286d);
            C2834d.m4686b(i10, i11, c2832b.f9285c);
            return sVMediaError;
        } catch (Exception e10) {
            e10.getMessage();
            return new SVMediaError(SVMediaError.EnumC10513a.OutOfBounds);
        }
    }

    @Override // p198J6.InterfaceC2836f
    public final int numOfItems() {
        return this.f9343m.f9290a.f9283a.size();
    }

    @Override // p198J6.InterfaceC2836f
    public final long playlistPersistentID() {
        if (m4695c()) {
            return this.f9337g.get().persistentID();
        }
        m4692d("playlistPersistentID returning 0 as pid");
        return 0L;
    }

    @Override // p198J6.InterfaceC2836f
    public final void release() {
        f9330o = true;
        boolean zM4695c = m4695c();
        ExecutorService executorService = this.f9339i;
        if (zM4695c) {
            executorService.submit(new RunnableC2664Z0(this, 1));
        } else {
            m4692d("release");
        }
        this.f9336f.m4688a();
        executorService.shutdown();
        ExecutorService executorService2 = this.f9340j;
        if (executorService2.isShutdown()) {
            return;
        }
        executorService2.shutdown();
    }

    @Override // p198J6.InterfaceC2836f
    public final void removeEntities(AbstractC10525l entitySvQueryResults, CollectionItemView collectionItemView) {
        C19981l.m26525g(entitySvQueryResults, "entitySvQueryResults");
        this.f9339i.submit(new RunnableC2839i(this, entitySvQueryResults, collectionItemView, 0));
    }

    @Override // p198J6.InterfaceC2836f
    public final void removeEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        C19981l.m26525g(collectionItemView, "collectionItemView");
        LinkedList linkedList = new LinkedList();
        linkedList.add(collectionItemView);
        removeEntities(linkedList, collectionItemView2);
    }

    @Override // p198J6.InterfaceC2836f
    public final SVMediaError removeItemAtIdx(int i10) {
        C2832b c2832b = this.f9343m.f9290a;
        if (c2832b.f9283a.size() > i10) {
            List<Long> list = c2832b.f9284b;
            if (list.size() > i10) {
                List<String> list2 = c2832b.f9283a;
                String storeId = list2.get(i10);
                C2848r c2848r = c2832b.f9287e;
                c2848r.getClass();
                C19981l.m26525g(storeId, "storeId");
                HashMap<String, C2848r.a> map = c2848r.f9346a;
                C2848r.a aVar = map.get(storeId);
                if (aVar == null) {
                    throw new RuntimeException("Trying to remove an item that does not exist");
                }
                int i11 = aVar.f9348b - 1;
                if (i11 < 0) {
                    throw new RuntimeException("Counter is below 0");
                }
                map.put(storeId, new C2848r.a(aVar.f9347a, i11));
                list2.remove(i10);
                list.remove(i10);
                c2832b.f9286d.remove(i10);
                List<Long> list3 = c2832b.f9285c;
                if (list3.size() > i10) {
                    list3.remove(i10);
                }
                return new SVMediaError(SVMediaError.EnumC10513a.NoError);
            }
        }
        return new SVMediaError(SVMediaError.EnumC10513a.OutOfBounds);
    }

    @Override // p198J6.InterfaceC2836f
    public final AbstractC25927m<C10516c> save() {
        Thread.currentThread().getName();
        C10503a c10503a = this.f9333c;
        if (c10503a.isReady() && !this.f9344n) {
            this.f9344n = true;
            C3757k c3757kM32287g = AbstractC25927m.m32287g(this.f9337g);
            ExecutorService executorService = this.f9339i;
            C4518o c4518o = C7482a.f25397a;
            return new C3749c(c3757kM32287g.m32296l(new C4507d(executorService)).m32292f(new a()), new InterfaceC0869a() { // from class: J6.n
                @Override // p083Dh.InterfaceC0869a
                public final void run() {
                    C2847q c2847q = this.f9321a;
                    c2847q.getClass();
                    c2847q.f9344n = false;
                }
            });
        }
        String str = "save error, state = " + c10503a.f38372h;
        if (this.f9344n) {
            str = "save error because there is already a saving playlist task in progress on playlist ";
        }
        C3754h c3754hM225a = C0087m.m225a(str);
        this.f9344n = false;
        return c3754hM225a;
    }

    @Override // p198J6.InterfaceC2836f
    public final void saveActiveSession() {
        List<Long> list;
        C2848r c2848r;
        C2835e c2835e = this.f9336f;
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList();
        for (HashMap<String, CollectionItemView> map : c2835e.f9292b.values()) {
            C19981l.m26524f(map, "next(...)");
            HashMap<String, CollectionItemView> map2 = map;
            arrayList.addAll(map2.values());
            linkedList.addAll(map2.keySet());
        }
        new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        C2848r smartItemsDataResult = c2835e.f9293c;
        C19981l.m26525g(smartItemsDataResult, "smartItemsDataResult");
        Iterator it = linkedList2.iterator();
        long j10 = 0;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue > j10) {
                j10 = jLongValue;
            }
        }
        C2834d c2834d = this.f9343m;
        c2834d.getClass();
        linkedList.size();
        arrayList.size();
        C2832b c2832b = c2834d.f9290a;
        c2832b.f9283a.addAll(linkedList);
        int size = linkedList.size();
        int i10 = 0;
        while (true) {
            list = c2832b.f9284b;
            if (i10 >= size) {
                break;
            }
            list.add(0L);
            i10++;
        }
        Iterator it2 = linkedList.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            c2848r = c2832b.f9287e;
            if (!zHasNext) {
                break;
            }
            String str = (String) it2.next();
            c2848r.m4698b(true, str, smartItemsDataResult.m4697a(str));
        }
        List<CollectionItemView> list2 = c2832b.f9286d;
        list2.addAll(arrayList);
        List<String> list3 = c2832b.f9283a;
        if (list3.size() != list.size() || list2.size() != list3.size()) {
            throw new RuntimeException("Sizes should be the same in all the collections.");
        }
        list3.size();
        list.size();
        list2.size();
        c2848r.f9346a.size();
        c2835e.m4688a();
    }

    @Override // p198J6.InterfaceC2836f
    public final int sessionID() {
        return this.f9331a;
    }

    @Override // p198J6.InterfaceC2836f
    public final AbstractC9138H<C10512f> sessionLiveData() {
        return this.f9341k;
    }

    @Override // p198J6.InterfaceC2836f
    public final C2835e sessionRegistry() {
        return this.f9336f;
    }

    @Override // p198J6.InterfaceC2836f
    public final InterfaceC2836f.b sessionType() {
        if (!m4695c()) {
            m4692d("sessionType");
            return InterfaceC2836f.b.CREATE_PLIST_SESSION;
        }
        InterfaceC2836f.b.a aVar = InterfaceC2836f.b.Companion;
        int iSessionType = this.f9337g.get().sessionType();
        aVar.getClass();
        return InterfaceC2836f.b.allValues[iSessionType];
    }

    @Override // p198J6.InterfaceC2836f
    public final SVMediaError setPlaylistProperty(InterfaceC2836f.a propertyType, String str) {
        C19981l.m26525g(propertyType, "propertyType");
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.EnumC10513a.NoError);
        if (str != null) {
            if (m4695c()) {
                byte[] bytes = str.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
                Data.DataPtr dataPtrCreate = Data.DataPtr.create(bytes, bytes.length, true);
                MediaErr.MediaError playlistProperty = this.f9337g.get().setPlaylistProperty(propertyType.m4690a(), dataPtrCreate);
                dataPtrCreate.deallocate();
                return new SVMediaError(playlistProperty.errorCode());
            }
            m4692d("setPlaylistProperty");
        }
        return sVMediaError;
    }

    @Override // p198J6.InterfaceC2836f
    public final boolean wasChanged() {
        if (m4695c()) {
            return this.f9337g.get().wasChanged();
        }
        m4692d("wasChanged");
        return false;
    }

    @Override // p198J6.InterfaceC2836f
    public final void addEntities(final AbstractC10525l entitySvQueryResults, final CollectionItemView collectionItemView) {
        C19981l.m26525g(entitySvQueryResults, "entitySvQueryResults");
        this.f9339i.submit(new Runnable() { // from class: J6.l
            @Override // java.lang.Runnable
            public final void run() {
                C2847q c2847q = this.f9314a;
                c2847q.getClass();
                c2847q.f9339i.submit(new RunnableC2606N1(c2847q, entitySvQueryResults, collectionItemView, 1));
            }
        });
    }

    @Override // p198J6.InterfaceC2836f
    public final void removeEntities(final List<? extends CollectionItemView> collectionItemViewList, final CollectionItemView collectionItemView) {
        C19981l.m26525g(collectionItemViewList, "collectionItemViewList");
        this.f9339i.submit(new Runnable() { // from class: J6.k
            @Override // java.lang.Runnable
            public final void run() {
                C2847q c2847q = this.f9311a;
                c2847q.getClass();
                Thread.currentThread().getName();
                Iterator it = collectionItemViewList.iterator();
                while (it.hasNext()) {
                    C2831a c2831a = new C2831a((CollectionItemView) it.next(), collectionItemView);
                    Objects.toString(c2831a);
                    C2835e c2835e = c2847q.f9336f;
                    c2835e.getClass();
                    c2831a.m4684b().getPersistentId();
                    String storeID = c2831a.m4683a();
                    CollectionItemView collectionItemView2 = c2831a.f9282b;
                    C19981l.m26522d(collectionItemView2);
                    C19981l.m26522d(collectionItemView2.getId());
                    C19981l.m26525g(storeID, "storeID");
                    HashSet<String> hashSet = c2835e.f9291a;
                    hashSet.remove(storeID);
                    hashSet.size();
                    if (c2831a.m4684b().getContentType() == 1 || c2831a.m4684b().getContentType() == 2) {
                        c2831a.m4684b().getPersistentId();
                        String strM4683a = c2831a.m4683a();
                        CollectionItemView collectionItemView3 = c2831a.f9282b;
                        C19981l.m26522d(collectionItemView3);
                        String id2 = collectionItemView3.getId();
                        C19981l.m26522d(id2);
                        if (c2831a.m4684b() instanceof BaseContentItem) {
                            ((BaseContentItem) c2831a.m4684b()).getTrackCount();
                        }
                        LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = c2835e.f9292b;
                        HashMap<String, CollectionItemView> map = (HashMap) C10056H.m14322q(id2, linkedHashMap);
                        if (map != null && !map.isEmpty()) {
                            map.size();
                            map.remove(strM4683a);
                            map.size();
                            linkedHashMap.put(id2, map);
                        }
                    }
                }
                c2847q.m4696e();
            }
        });
    }

    @Override // p198J6.InterfaceC2836f
    public final void addEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        C19981l.m26525g(collectionItemView, "collectionItemView");
        LinkedList linkedList = new LinkedList();
        linkedList.add(collectionItemView);
        this.f9339i.submit(new RunnableC2840j(this, linkedList, collectionItemView2, 0));
    }
}
