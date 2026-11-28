package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9095i0 extends C9097j0<C9116t.b<Object>, Object> {
    @Override // androidx.glance.appwidget.protobuf.C9097j0
    /* JADX INFO: renamed from: h */
    public final void mo12534h() {
        if (!this.f31780c) {
            for (int i10 = 0; i10 < this.f31778a.size(); i10++) {
                m12583c(i10).getKey().getClass();
            }
            Iterator it = m12584d().iterator();
            while (it.hasNext()) {
                ((C9116t.b) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.mo12534h();
    }

    @Override // androidx.glance.appwidget.protobuf.C9097j0, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return put((Comparable) obj, obj2);
    }
}
