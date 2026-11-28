package G3;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4610a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4611b = new ArrayList();

    public final void a(Object obj, String str) {
        HashMap map = this.f4610a;
        obj.getClass();
        map.put(str, obj);
        this.f4611b.remove(str);
    }
}
