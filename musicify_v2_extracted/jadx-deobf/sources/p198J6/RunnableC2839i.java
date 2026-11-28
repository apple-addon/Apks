package p198J6;

import bi.C10056H;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: J6.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2839i implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9305c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f9306d;

    public /* synthetic */ RunnableC2839i(Object obj, Object obj2, Object obj3, int i10) {
        this.f9303a = i10;
        this.f9304b = obj;
        this.f9305c = obj2;
        this.f9306d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9303a) {
            case 0:
                final C2847q c2847q = (C2847q) this.f9304b;
                c2847q.getClass();
                final AbstractC10525l abstractC10525l = (AbstractC10525l) this.f9305c;
                final CollectionItemView collectionItemView = (CollectionItemView) this.f9306d;
                c2847q.f9339i.submit(new Runnable() { // from class: J6.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        String id2;
                        C2833c c2833c = C2833c.f9289a;
                        C2847q c2847q2 = c2847q;
                        boolean z10 = c2847q2.f9332b;
                        AbstractC10525l abstractC10525l2 = abstractC10525l;
                        for (String storeID : c2833c.m4685a(abstractC10525l2, 0, z10).f9283a) {
                            C2835e c2835e = c2847q2.f9336f;
                            c2835e.getClass();
                            C19981l.m26525g(storeID, "storeID");
                            HashSet<String> hashSet = c2835e.f9291a;
                            hashSet.remove(storeID);
                            hashSet.size();
                            CollectionItemView collectionItemView2 = collectionItemView;
                            if (collectionItemView2 == null || (id2 = collectionItemView2.getId()) == null) {
                                id2 = storeID;
                            }
                            LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = c2835e.f9292b;
                            HashMap<String, CollectionItemView> map = (HashMap) C10056H.m14322q(id2, linkedHashMap);
                            if (map != null && !map.isEmpty()) {
                                map.size();
                                map.remove(storeID);
                                map.size();
                                linkedHashMap.put(id2, map);
                            }
                        }
                        c2847q2.f9342l.remove(abstractC10525l2);
                    }
                });
                break;
            default:
                PlaybackLeaseManagerImpl.requestLeaseAsync$lambda$5((String) this.f9304b, (PlaybackLeaseManagerImpl) this.f9305c, (Runnable) this.f9306d);
                break;
        }
    }
}
