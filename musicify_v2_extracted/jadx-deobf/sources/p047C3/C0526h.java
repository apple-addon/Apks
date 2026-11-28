package p047C3;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: C3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0526h {
    /* JADX INFO: renamed from: a */
    public static C6809l0 m1019a(InterfaceC6463e interfaceC6463e, List list) {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Bundle bundle = (Bundle) list.get(i10);
            bundle.getClass();
            aVar.m9111c(interfaceC6463e.apply(bundle));
        }
        return aVar.m9128g();
    }

    /* JADX INFO: renamed from: b */
    public static <T> ArrayList<Bundle> m1020b(Collection<T> collection, InterfaceC6463e<T, Bundle> interfaceC6463e) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC6463e.apply(it.next()));
        }
        return arrayList;
    }
}
