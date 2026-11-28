package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends i0<C2845s.b<Object>, Object> {
    @Override // androidx.datastore.preferences.protobuf.i0
    public final void h() {
        if (!this.f30694c) {
            for (int i10 = 0; i10 < this.f30692a.size(); i10++) {
                c(i10).getKey().getClass();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((C2845s.b) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.h();
    }

    @Override // androidx.datastore.preferences.protobuf.i0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
