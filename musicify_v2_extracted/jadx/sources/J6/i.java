package J6;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9195d;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i10) {
        this.f9192a = i10;
        this.f9193b = obj;
        this.f9194c = obj2;
        this.f9195d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9192a) {
            case 0:
                final q qVar = (q) this.f9193b;
                qVar.getClass();
                final com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) this.f9194c;
                final CollectionItemView collectionItemView = (CollectionItemView) this.f9195d;
                qVar.f9228i.submit(new Runnable() { // from class: J6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        String id2;
                        c cVar = c.f9178a;
                        q qVar2 = qVar;
                        boolean z10 = qVar2.f9221b;
                        com.apple.android.medialibrary.results.l lVar2 = lVar;
                        for (String storeID : cVar.a(lVar2, 0, z10).f9172a) {
                            e eVar = qVar2.f9225f;
                            eVar.getClass();
                            kotlin.jvm.internal.l.g(storeID, "storeID");
                            HashSet<String> hashSet = eVar.f9180a;
                            hashSet.remove(storeID);
                            hashSet.size();
                            CollectionItemView collectionItemView2 = collectionItemView;
                            if (collectionItemView2 == null || (id2 = collectionItemView2.getId()) == null) {
                                id2 = storeID;
                            }
                            LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = eVar.f9181b;
                            HashMap<String, CollectionItemView> map = (HashMap) H.q(id2, linkedHashMap);
                            if (map != null && !map.isEmpty()) {
                                map.size();
                                map.remove(storeID);
                                map.size();
                                linkedHashMap.put(id2, map);
                            }
                        }
                        qVar2.l.remove(lVar2);
                    }
                });
                break;
            default:
                PlaybackLeaseManagerImpl.requestLeaseAsync$lambda$5((String) this.f9193b, (PlaybackLeaseManagerImpl) this.f9194c, (Runnable) this.f9195d);
                break;
        }
    }
}
