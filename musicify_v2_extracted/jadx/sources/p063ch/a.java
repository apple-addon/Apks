package p063ch;

import D9.l;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final List<p326pg.a<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (p326pg.a<?> aVar : componentRegistrar.getComponents()) {
            String str = aVar.f68555a;
            if (str != null) {
                l lVar = new l(str, aVar);
                aVar = new p326pg.a<>(str, aVar.f68556b, aVar.f68557c, aVar.f68558d, aVar.f68559e, lVar, aVar.f68561g);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }
}
