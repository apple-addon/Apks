package Mj;

import java.util.Map;
import kotlin.jvm.internal.l;
import p042bi.AbstractC3144h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static boolean a(AbstractC3144h abstractC3144h, Map.Entry element) {
        l.g(element, "element");
        V v9 = abstractC3144h.get(element.getKey());
        if (v9 != 0) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && abstractC3144h.containsKey(element.getKey());
    }
}
