package Rd;

import Ed.e;
import F9.c;
import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<e> f17169a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<e, Integer> f17170b;

    static {
        HashMap<e, Integer> map = new HashMap<>();
        f17170b = map;
        map.put(e.DEFAULT, 0);
        map.put(e.VERY_LOW, 1);
        map.put(e.HIGHEST, 2);
        for (e eVar : map.keySet()) {
            f17169a.append(f17170b.get(eVar).intValue(), eVar);
        }
    }

    public static int a(e eVar) {
        Integer num = f17170b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    public static e b(int i10) {
        e eVar = f17169a.get(i10);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException(c.a(i10, "Unknown Priority for value "));
    }
}
