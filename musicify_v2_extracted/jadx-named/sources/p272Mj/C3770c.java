package p272Mj;

import bi.AbstractC10069h;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Mj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3770c {
    /* JADX INFO: renamed from: a */
    public static boolean m5763a(AbstractC10069h abstractC10069h, Map.Entry element) {
        C19981l.m26525g(element, "element");
        V v9 = abstractC10069h.get(element.getKey());
        if (v9 != 0) {
            return v9.equals(element.getValue());
        }
        return element.getValue() == null && abstractC10069h.containsKey(element.getKey());
    }
}
