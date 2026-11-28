package p436Uj;

import java.util.ArrayList;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: Uj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C6882i<E> {
    /* JADX INFO: renamed from: a */
    public static final Object m9252a(Object obj, E e10) {
        if (obj == null) {
            return e10;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(e10);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e10);
        return arrayList;
    }
}
