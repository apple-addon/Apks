package com.apple.android.medialibrary.results;

import android.os.SystemClock;
import android.util.LruCache;
import com.apple.android.medialibrary.javanative.medialibrary.query.Section;
import com.apple.android.medialibrary.javanative.medialibrary.query.SectionVector;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import p028B6.C0249f;
import p280N6.C3923k;
import p300O6.C4398a;
import p300O6.C4399b;
import p524Z6.C8236c;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10525l extends C8236c {

    /* JADX INFO: renamed from: a */
    public final a f38420a;

    /* JADX INFO: renamed from: b */
    public SVQueryResultsNative.SVMediaLibraryQueryResultsPtr f38421b;

    /* JADX INFO: renamed from: c */
    public final HashMap<Integer, InterfaceC8239f.a> f38422c;

    /* JADX INFO: renamed from: d */
    public ComponentCallbacksC10526m f38423d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f38424e;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.results.l$a */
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

        /* JADX INFO: renamed from: a */
        public final int m15168a() {
            return this.type;
        }
    }

    public AbstractC10525l(a aVar, SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr, int i10, String str) {
        this.f38420a = aVar;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (sVMediaLibraryQueryResultsPtr == null || sVMediaLibraryQueryResultsPtr.get() == null || mediaLibraryM15114d0 == null) {
            this.f38421b = null;
            this.f38424e = true;
            return;
        }
        this.f38421b = sVMediaLibraryQueryResultsPtr;
        this.f38422c = new HashMap<>();
        if (i10 > 0) {
            ComponentCallbacksC10526m componentCallbacksC10526m = new ComponentCallbacksC10526m();
            componentCallbacksC10526m.f38425a = new LruCache<>(i10);
            this.f38423d = componentCallbacksC10526m;
        }
        C4398a c4398a = ((C10503a) mediaLibraryM15114d0).f38374j;
        synchronized (c4398a) {
            try {
                if (!((ConcurrentHashMap) c4398a.f14966a).containsKey(Integer.valueOf(hashCode()))) {
                    SystemClock.elapsedRealtime();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c4398a.f14966a;
                    Integer numValueOf = Integer.valueOf(hashCode());
                    C4399b c4399b = new C4399b();
                    c4399b.f14967a = new WeakReference<>(this);
                    concurrentHashMap.put(numValueOf, c4399b);
                    ((ConcurrentHashMap) c4398a.f14966a).size();
                }
                if (((ConcurrentHashMap) c4398a.f14966a).size() > 7) {
                    c4398a.m6729b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f38424e = false;
    }

    /* JADX INFO: renamed from: a */
    public abstract C0249f mo15149a(int i10);

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized void addObserver(InterfaceC8239f.a aVar) {
        int iHashCode = aVar.hashCode();
        if (!this.f38422c.containsKey(Integer.valueOf(iHashCode))) {
            this.f38422c.put(Integer.valueOf(iHashCode), aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX INFO: renamed from: b */
    public final synchronized long[] m15160b() {
        long[] jArr;
        try {
            if (m15162h()) {
                jArr = null;
            } else {
                Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs = this.f38421b.get().getItemsSubscriptionStoreIDs();
                Int64Vector.Int64VectorPtr itemsPersistentIDs = this.f38421b.get().getItemsPersistentIDs();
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

    /* JADX INFO: renamed from: c */
    public synchronized int mo15152c(long j10) {
        return !m15162h() ? this.f38421b.get().indexAtPersistentID(j10) : -1;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m15161f() {
        return this.f38423d != null;
    }

    public final void finalize() throws Throwable {
        release();
        super.finalize();
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public abstract CollectionItemView getItemAtIndex(int i10);

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized int getItemCount() {
        return !m15162h() ? this.f38421b.get().numOfItems() : 0;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized boolean m15162h() {
        return this.f38424e;
    }

    /* JADX INFO: renamed from: i */
    public final synchronized long[] m15163i() {
        long[] jArr;
        Int64Vector.Int64VectorPtr itemsPersistentIDs;
        try {
            if (m15162h() || (itemsPersistentIDs = this.f38421b.get().getItemsPersistentIDs()) == null || itemsPersistentIDs.get() == null) {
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

    /* JADX INFO: renamed from: j */
    public final synchronized long[] m15164j() {
        long[] jArr;
        Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs;
        try {
            if (m15162h() || (itemsSubscriptionStoreIDs = this.f38421b.get().getItemsSubscriptionStoreIDs()) == null || itemsSubscriptionStoreIDs.get() == null) {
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

    /* JADX INFO: renamed from: k */
    public final int m15165k() {
        if (m15162h()) {
            return 0;
        }
        return this.f38421b.get().downloadRevision();
    }

    /* JADX INFO: renamed from: l */
    public final int m15166l() {
        if (m15162h()) {
            return 0;
        }
        return this.f38421b.get().cloudRevision();
    }

    /* JADX INFO: renamed from: m */
    public final synchronized SVQueryResultsNative.SVMediaLibraryQueryResultsPtr m15167m() {
        return this.f38421b;
    }

    /* JADX INFO: renamed from: n */
    public synchronized Vector<C3923k> mo15153n() {
        Vector<C3923k> vector;
        if (!m15162h()) {
            SectionVector.SectionVectorNative sections = this.f38421b.get().getSections();
            long size = sections.size();
            vector = new Vector<>((int) size);
            int i10 = 0;
            while (true) {
                long j10 = i10;
                if (j10 >= size) {
                    break;
                }
                Section.SectionNative sectionNative = sections.get(j10);
                C3923k c3923k = new C3923k();
                c3923k.f13370a = sectionNative.localizedTitle();
                c3923k.f13371b = sectionNative.range().location();
                c3923k.f13372c = sectionNative.range().offset();
                vector.add(i10, c3923k);
                sectionNative.deallocate();
                i10++;
            }
        } else {
            vector = null;
        }
        return vector;
    }

    @Override // p524Z6.C8236c
    public synchronized void release() {
        try {
            if (!this.f38424e) {
                this.f38424e = true;
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    C4398a c4398a = ((C10503a) mediaLibraryM15114d0).f38374j;
                    synchronized (c4398a) {
                        int iHashCode = hashCode();
                        if (((ConcurrentHashMap) c4398a.f14966a).containsKey(Integer.valueOf(iHashCode))) {
                            ((ConcurrentHashMap) c4398a.f14966a).remove(Integer.valueOf(iHashCode));
                            ((ConcurrentHashMap) c4398a.f14966a).size();
                        }
                    }
                }
                SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtr = this.f38421b;
                if (sVMediaLibraryQueryResultsPtr != null) {
                    sVMediaLibraryQueryResultsPtr.deallocate();
                    this.f38421b = null;
                    ComponentCallbacksC10526m componentCallbacksC10526m = this.f38423d;
                    if (componentCallbacksC10526m != null) {
                        componentCallbacksC10526m.f38425a.evictAll();
                        this.f38423d = null;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public final synchronized void removeObserver(InterfaceC8239f.a aVar) {
        int iHashCode = aVar.hashCode();
        if (this.f38422c.containsKey(Integer.valueOf(iHashCode))) {
            this.f38422c.remove(Integer.valueOf(iHashCode));
        }
    }
}
