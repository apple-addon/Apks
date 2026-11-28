package p750le;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import ke.C19921b;
import p452Ve.C7202l;

/* JADX INFO: renamed from: le.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20378r {

    /* JADX INFO: renamed from: a */
    public final Map f66095a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final Map f66096b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: a */
    public final void m26844a(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = this.f66095a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.f66096b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m20347e(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C7202l) entry2.getKey()).m9687c(new C19921b(status));
            }
        }
    }
}
