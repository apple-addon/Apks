package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8931h0 extends C8933i0<C8952s.b<Object>, Object> {
    @Override // androidx.datastore.preferences.protobuf.C8933i0
    /* JADX INFO: renamed from: h */
    public final void mo11855h() {
        if (!this.f31150c) {
            for (int i10 = 0; i10 < this.f31148a.size(); i10++) {
                m11902c(i10).getKey().getClass();
            }
            Iterator it = m11903d().iterator();
            while (it.hasNext()) {
                ((C8952s.b) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.mo11855h();
    }

    @Override // androidx.datastore.preferences.protobuf.C8933i0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
