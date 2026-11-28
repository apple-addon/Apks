package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: androidx.lifecycle.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9167f0 {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f32021a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m12816a() {
        LinkedHashMap linkedHashMap = this.f32021a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((AbstractC9159b0) it.next()).clear$lifecycle_viewmodel();
        }
        linkedHashMap.clear();
    }
}
