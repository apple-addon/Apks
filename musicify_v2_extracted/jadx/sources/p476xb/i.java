package p476xb;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final d a(ArrayList arrayList, d.c type) {
        Object next;
        l.g(type, "type");
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((d) next).type() != type);
        if (next instanceof d) {
            return (d) next;
        }
        return null;
    }
}
