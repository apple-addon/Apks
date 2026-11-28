package C3;

import android.net.wifi.WifiManager;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.mediaservices.javanative.common.StringIntUnorderedMap;
import com.apple.android.music.model.CollectionItemView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1788c;

    public /* synthetic */ m0(Object obj, int i10, Object obj2) {
        this.f1786a = i10;
        this.f1787b = obj;
        this.f1788c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WifiManager.WifiLock wifiLock;
        LookupItem.LookupItemPtr lookupItemPtrA;
        switch (this.f1786a) {
            case 0:
                n0.a aVar = (n0.a) this.f1787b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1788c;
                synchronized (aVar) {
                    if (atomicBoolean.get() && (wifiLock = aVar.f1797b) != null) {
                        wifiLock.release();
                    }
                    break;
                }
                return;
            default:
                J6.q qVar = (J6.q) this.f1787b;
                if (!qVar.c()) {
                    J6.q.d("importItems");
                    return;
                }
                System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                List<CollectionItemView> list = (List) this.f1788c;
                for (CollectionItemView collectionItemView : list) {
                    if (collectionItemView.getPersistentId() == 0 && (lookupItemPtrA = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(collectionItemView)) != null) {
                        arrayList.add(lookupItemPtrA);
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
                StringIntUnorderedMap.StringIntUnorderedMapPtr stringIntUnorderedMapPtrImportItems = qVar.f9226g.get().importItems(new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length)));
                long size = stringIntUnorderedMapPtrImportItems.get().size();
                stringIntUnorderedMapPtrImportItems.get().size();
                if (size > 0) {
                    for (CollectionItemView collectionItemView2 : list) {
                        try {
                            long jAt = stringIntUnorderedMapPtrImportItems.get().at(collectionItemView2.getId());
                            String id2 = collectionItemView2.getId();
                            if (id2 != null) {
                                J6.d dVar = qVar.f9231m;
                                dVar.getClass();
                                dVar.f9179a.f9176e.b(false, id2, jAt);
                                Unit unit = Unit.f62964a;
                            }
                        } catch (Exception e10) {
                            String str = "Exception while trying to get the persistentId of the item imported " + collectionItemView2.getId() + " " + e10;
                            if (str != null && FirebaseCrashlytics.getInstance() != null) {
                                FirebaseCrashlytics.getInstance().log(str);
                            }
                            Unit unit2 = Unit.f62964a;
                        }
                    }
                }
                System.currentTimeMillis();
                Thread.currentThread().getName();
                return;
        }
    }
}
