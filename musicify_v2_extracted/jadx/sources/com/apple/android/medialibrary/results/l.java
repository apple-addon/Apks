package com.apple.android.medialibrary.results;

import android.os.SystemClock;
import android.util.LruCache;
import com.apple.android.medialibrary.javanative.medialibrary.query.Section;
import com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SVQueryResultsNative.SVMediaLibraryQueryResultsPtr f37826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, Z6.f.a> f37827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f37828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f37829e;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NONE(0),
        ITEMS(1),
        ALBUMS(2),
        ARTISTS(3),
        ITEM_ARTIST(4),
        PLAYLISTS(5),
        GENRES(6),
        COMPOSERS(7),
        PLAYLIST_ITEMS(8),
        ENTITIES(9),
        PERSONS(10),
        REACTIONS(11),
        COLLABORATORS(12),
        COLLECTION(100);

        private static a[] allValues = values();
        private final int type;

        a(int i10) {
            this.type = i10;
        }

        public final int a() {
            return this.type;
        }
    }

    public l(a aVar, SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, int i10, String str) {
        this.f37825a = aVar;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (sVMediaLibraryQueryResultsPtr == null || sVMediaLibraryQueryResultsPtr.get() == null || mediaLibraryD0 == null) {
            this.f37826b = null;
            this.f37829e = true;
            return;
        }
        this.f37826b = sVMediaLibraryQueryResultsPtr;
        this.f37827c = new HashMap<>();
        if (i10 > 0) {
            m mVar = new m();
            mVar.f37830a = new LruCache<>(i10);
            this.f37828d = mVar;
        }
        O6.a aVar2 = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37781j;
        synchronized (aVar2) {
            try {
                if (!((ConcurrentHashMap) aVar2.f14777a).containsKey(Integer.valueOf(hashCode()))) {
                    SystemClock.elapsedRealtime();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aVar2.f14777a;
                    Integer numValueOf = Integer.valueOf(hashCode());
                    O6.b bVar = new O6.b();
                    bVar.f14778a = new WeakReference<>(this);
                    concurrentHashMap.put(numValueOf, bVar);
                    ((ConcurrentHashMap) aVar2.f14777a).size();
                }
                if (((ConcurrentHashMap) aVar2.f14777a).size() > 7) {
                    aVar2.b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f37829e = false;
    }

    public abstract B6.f a(int i10);

    @Override // Z6.c, Z6.f
    public final synchronized void addObserver(Z6.f.a aVar) {
        int iHashCode = aVar.hashCode();
        if (!this.f37827c.containsKey(Integer.valueOf(iHashCode))) {
            this.f37827c.put(Integer.valueOf(iHashCode), aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    public final synchronized long[] b() {
        long[] jArr;
        try {
            if (h()) {
                jArr = null;
            } else {
                Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs = this.f37826b.get().getItemsSubscriptionStoreIDs();
                Int64Vector.Int64VectorPtr itemsPersistentIDs = this.f37826b.get().getItemsPersistentIDs();
                if (itemsSubscriptionStoreIDs == null || itemsSubscriptionStoreIDs.get() == null) {
                    jArr = null;
                } else {
                    int size = (int) itemsSubscriptionStoreIDs.get().size();
                    jArr = new long[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        long j10 = i10;
                        long j11 = itemsSubscriptionStoreIDs.get().get(j10);
                        if (j11 > 0) {
                            jArr[i10] = j11;
                        } else {
                            long j12 = itemsPersistentIDs.get().get(j10);
                            if (j12 < 0) {
                                throw new RuntimeException("some items do not have store id use persistent Id instead ");
                            }
                            jArr[i10] = j12;
                        }
                    }
                    itemsSubscriptionStoreIDs.deallocate();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jArr;
    }

    public synchronized int c(long j10) {
        return !h() ? this.f37826b.get().indexAtPersistentID(j10) : -1;
    }

    public final boolean f() {
        return this.f37828d != null;
    }

    public final void finalize() throws Throwable {
        release();
        super.finalize();
    }

    @Override // Z6.c, Z6.f
    public abstract CollectionItemView getItemAtIndex(int i10);

    @Override // Z6.c, Z6.f
    public final synchronized int getItemCount() {
        return !h() ? this.f37826b.get().numOfItems() : 0;
    }

    public final synchronized boolean h() {
        return this.f37829e;
    }

    public final synchronized long[] i() {
        long[] jArr;
        Int64Vector.Int64VectorPtr itemsPersistentIDs;
        try {
            if (h() || (itemsPersistentIDs = this.f37826b.get().getItemsPersistentIDs()) == null || itemsPersistentIDs.get() == null) {
                jArr = null;
            } else {
                int size = (int) itemsPersistentIDs.get().size();
                jArr = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    jArr[i10] = itemsPersistentIDs.get().get(i10);
                }
                itemsPersistentIDs.deallocate();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jArr;
    }

    public final synchronized long[] j() {
        long[] jArr;
        Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs;
        try {
            if (h() || (itemsSubscriptionStoreIDs = this.f37826b.get().getItemsSubscriptionStoreIDs()) == null || itemsSubscriptionStoreIDs.get() == null) {
                jArr = null;
            } else {
                int size = (int) itemsSubscriptionStoreIDs.get().size();
                jArr = new long[size];
                for (int i10 = 0; i10 < size; i10++) {
                    jArr[i10] = itemsSubscriptionStoreIDs.get().get(i10);
                }
                itemsSubscriptionStoreIDs.deallocate();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jArr;
    }

    public final int k() {
        if (h()) {
            return 0;
        }
        return this.f37826b.get().downloadRevision();
    }

    public final int l() {
        if (h()) {
            return 0;
        }
        return this.f37826b.get().cloudRevision();
    }

    public final synchronized SVQueryResultsNative.SVMediaLibraryQueryResultsPtr m() {
        return this.f37826b;
    }

    public synchronized Vector<N6.k> n() {
        Vector<N6.k> vector;
        if (!h()) {
            SectionVector.SectionVectorNative sections = this.f37826b.get().getSections();
            long size = sections.size();
            vector = new Vector<>((int) size);
            int i10 = 0;
            while (true) {
                long j10 = i10;
                if (j10 >= size) {
                    break;
                }
                Section.SectionNative sectionNative = sections.get(j10);
                N6.k kVar = new N6.k();
                kVar.f13203a = sectionNative.localizedTitle();
                kVar.f13204b = sectionNative.range().location();
                kVar.f13205c = sectionNative.range().offset();
                vector.add(i10, kVar);
                sectionNative.deallocate();
                i10++;
            }
        } else {
            vector = null;
        }
        return vector;
    }

    @Override // Z6.c
    public synchronized void release() {
        try {
            if (!this.f37829e) {
                this.f37829e = true;
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    O6.a aVar = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37781j;
                    synchronized (aVar) {
                        int iHashCode = hashCode();
                        if (((ConcurrentHashMap) aVar.f14777a).containsKey(Integer.valueOf(iHashCode))) {
                            ((ConcurrentHashMap) aVar.f14777a).remove(Integer.valueOf(iHashCode));
                            ((ConcurrentHashMap) aVar.f14777a).size();
                        }
                    }
                }
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr = this.f37826b;
                if (sVMediaLibraryQueryResultsPtr != null) {
                    sVMediaLibraryQueryResultsPtr.deallocate();
                    this.f37826b = null;
                    m mVar = this.f37828d;
                    if (mVar != null) {
                        mVar.f37830a.evictAll();
                        this.f37828d = null;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Z6.c, Z6.f
    public final synchronized void removeObserver(Z6.f.a aVar) {
        int iHashCode = aVar.hashCode();
        if (this.f37827c.containsKey(Integer.valueOf(iHashCode))) {
            this.f37827c.remove(Integer.valueOf(iHashCode));
        }
    }
}
