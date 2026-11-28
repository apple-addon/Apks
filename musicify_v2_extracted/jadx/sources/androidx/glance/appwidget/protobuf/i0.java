package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends j0<C2896t.b<Object>, Object> {
    @Override // androidx.glance.appwidget.protobuf.j0
    public final void h() {
        if (!this.f31315c) {
            for (int i10 = 0; i10 < this.f31313a.size(); i10++) {
                c(i10).getKey().getClass();
            }
            Iterator it = d().iterator();
            while (it.hasNext()) {
                ((C2896t.b) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.h();
    }

    @Override // androidx.glance.appwidget.protobuf.j0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
