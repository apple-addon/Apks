package C3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: C3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0990h {
    public static Uf.l0 a(Tf.e eVar, List list) {
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Bundle bundle = (Bundle) list.get(i10);
            bundle.getClass();
            aVar.c(eVar.apply(bundle));
        }
        return aVar.g();
    }

    public static <T> ArrayList<Bundle> b(Collection<T> collection, Tf.e<T, Bundle> eVar) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(eVar.apply(it.next()));
        }
        return arrayList;
    }
}
