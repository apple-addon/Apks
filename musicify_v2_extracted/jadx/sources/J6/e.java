package J6;

import Gj.A;
import com.apple.android.music.model.CollectionItemView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet<String> f9180a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, HashMap<String, CollectionItemView>> f9181b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f9182c = new r();

    public final void a() {
        this.f9180a.clear();
        this.f9181b.clear();
        this.f9182c.f9234a.clear();
    }

    public final void b(String storeIDParam, long j10, String str, CollectionItemView collectionItemView) {
        kotlin.jvm.internal.l.g(storeIDParam, "storeIDParam");
        HashSet<String> hashSet = this.f9180a;
        hashSet.size();
        hashSet.add(storeIDParam);
        if (str == null) {
            str = storeIDParam;
        }
        hashSet.size();
        LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = this.f9181b;
        HashMap<String, CollectionItemView> linkedHashMap2 = linkedHashMap.get(str);
        if (linkedHashMap2 == null || linkedHashMap2.isEmpty()) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        linkedHashMap2.size();
        if (A.Q(storeIDParam) || storeIDParam.equals("0")) {
            storeIDParam = String.valueOf(j10);
        }
        linkedHashMap2.put(storeIDParam, collectionItemView);
        if (j10 > 0) {
            this.f9182c.b(true, storeIDParam, j10);
        }
        linkedHashMap2.size();
        linkedHashMap.put(str, linkedHashMap2);
    }
}
