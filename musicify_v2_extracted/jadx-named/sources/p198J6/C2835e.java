package p198J6;

import com.apple.android.music.model.CollectionItemView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: J6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2835e {

    /* JADX INFO: renamed from: a */
    public final HashSet<String> f9291a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap<String, HashMap<String, CollectionItemView>> f9292b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c */
    public final C2848r f9293c = new C2848r();

    /* JADX INFO: renamed from: a */
    public final void m4688a() {
        this.f9291a.clear();
        this.f9292b.clear();
        this.f9293c.f9346a.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m4689b(String storeIDParam, long j10, String str, CollectionItemView collectionItemView) {
        C19981l.m26525g(storeIDParam, "storeIDParam");
        HashSet<String> hashSet = this.f9291a;
        hashSet.size();
        hashSet.add(storeIDParam);
        if (str == null) {
            str = storeIDParam;
        }
        hashSet.size();
        LinkedHashMap<String, HashMap<String, CollectionItemView>> linkedHashMap = this.f9292b;
        HashMap<String, CollectionItemView> linkedHashMap2 = linkedHashMap.get(str);
        if (linkedHashMap2 == null || linkedHashMap2.isEmpty()) {
            linkedHashMap2 = new LinkedHashMap<>();
        }
        linkedHashMap2.size();
        if (C1708A.m2860Q(storeIDParam) || storeIDParam.equals("0")) {
            storeIDParam = String.valueOf(j10);
        }
        linkedHashMap2.put(storeIDParam, collectionItemView);
        if (j10 > 0) {
            this.f9293c.m4698b(true, storeIDParam, j10);
        }
        linkedHashMap2.size();
        linkedHashMap.put(str, linkedHashMap2);
    }
}
