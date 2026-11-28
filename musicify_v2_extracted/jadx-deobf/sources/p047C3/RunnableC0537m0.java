package p047C3;

import android.net.wifi.WifiManager;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap;
import com.apple.android.music.model.CollectionItemView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p198J6.C2834d;
import p198J6.C2847q;

/* JADX INFO: renamed from: C3.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0537m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1781b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1782c;

    public /* synthetic */ RunnableC0537m0(Object obj, int i10, Object obj2) {
        this.f1780a = i10;
        this.f1781b = obj;
        this.f1782c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager.WifiLock wifiLock;
        LookupItem.LookupItemPtr lookupItemPtrM15057a;
        switch (this.f1780a) {
            case 0:
                C0539n0.a aVar = (C0539n0.a) this.f1781b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1782c;
                synchronized (aVar) {
                    if (atomicBoolean.get() && (wifiLock = aVar.f1791b) != null) {
                        wifiLock.release();
                    }
                    break;
                }
                return;
            default:
                C2847q c2847q = (C2847q) this.f1781b;
                if (!c2847q.m4695c()) {
                    C2847q.m4692d("importItems");
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                List<CollectionItemView> list = (List) this.f1782c;
                for (CollectionItemView collectionItemView : list) {
                    if (collectionItemView.getPersistentId() == 0 && (lookupItemPtrM15057a = C10492a.m15057a(collectionItemView)) != null) {
                        arrayList.add(lookupItemPtrM15057a);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
                StringIntUnorderedMap.StringIntUnorderedMapPtr stringIntUnorderedMapPtrImportItems = c2847q.f9337g.get().importItems(new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length)));
                long size = stringIntUnorderedMapPtrImportItems.get().size();
                stringIntUnorderedMapPtrImportItems.get().size();
                if (size > 0) {
                    for (CollectionItemView collectionItemView2 : list) {
                        try {
                            long jM15172at = stringIntUnorderedMapPtrImportItems.get().m15172at(collectionItemView2.getId());
                            String id2 = collectionItemView2.getId();
                            if (id2 != null) {
                                C2834d c2834d = c2847q.f9343m;
                                c2834d.getClass();
                                c2834d.f9290a.f9287e.m4698b(false, id2, jM15172at);
                                Unit unit = Unit.f64582a;
                            }
                        } catch (Exception e10) {
                            String str = "Exception while trying to get the persistentId of the item imported " + collectionItemView2.getId() + " " + e10;
                            if (str != null && FirebaseCrashlytics.getInstance() != null) {
                                FirebaseCrashlytics.getInstance().log(str);
                            }
                            Unit unit2 = Unit.f64582a;
                        }
                    }
                }
                System.currentTimeMillis();
                Thread.currentThread().getName();
                return;
        }
    }
}
