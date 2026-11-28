package bi;

import com.google.android.exoplayer2.util.Log;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p279N5.C3874b0;

/* JADX INFO: renamed from: bi.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C10055G extends C3874b0 {
    /* JADX INFO: renamed from: n */
    public static int m14317n(int i10) {
        if (i10 < 0) {
            return i10;
        }
        if (i10 < 3) {
            return i10 + 1;
        }
        return i10 < 1073741824 ? (int) ((i10 / 0.75f) + 1.0f) : Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: o */
    public static <K, V> Map<K, V> m14318o(Pair<? extends K, ? extends V> pair) {
        C19981l.m26525g(pair, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        C19981l.m26524f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    /* JADX INFO: renamed from: p */
    public static final <K, V> Map<K, V> m14319p(Map<? extends K, ? extends V> map) {
        C19981l.m26525g(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        C19981l.m26524f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
