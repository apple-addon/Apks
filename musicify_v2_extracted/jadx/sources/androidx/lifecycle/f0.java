package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31556a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.f31556a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((b0) it.next()).clear$lifecycle_viewmodel();
        }
        linkedHashMap.clear();
    }
}
