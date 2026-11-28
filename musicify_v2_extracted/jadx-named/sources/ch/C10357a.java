package ch;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p075D9.C0835l;
import pg.C21639a;

/* JADX INFO: renamed from: ch.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10357a {
    /* JADX INFO: renamed from: a */
    public final List<C21639a<?>> m14822a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C21639a<?> c21639a : componentRegistrar.getComponents()) {
            String str = c21639a.f70246a;
            if (str != null) {
                C0835l c0835l = new C0835l(str, c21639a);
                c21639a = new C21639a<>(str, c21639a.f70247b, c21639a.f70248c, c21639a.f70249d, c21639a.f70250e, c0835l, c21639a.f70252g);
            }
            arrayList.add(c21639a);
        }
        return arrayList;
    }
}
