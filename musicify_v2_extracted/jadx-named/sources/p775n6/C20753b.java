package p775n6;

import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: n6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20753b {
    /* JADX INFO: renamed from: a */
    public static final <T> List<T> m27344a(List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(C10083v.m14446b0(list));
        }
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: b */
    public static final <K, V> Map<K, V> m27345b(Map<K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return C10086y.f36820a;
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) C10083v.m14445a0(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
