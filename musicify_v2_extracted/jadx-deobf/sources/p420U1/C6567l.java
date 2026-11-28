package p420U1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p106Ei.C1151k0;
import p519Z1.C8042a;
import p573c2.C10111e;
import p649g1.C18623c;
import p757m1.C20464D;
import p757m1.InterfaceC20506Z;

/* JADX INFO: renamed from: U1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6567l {
    /* JADX INFO: renamed from: a */
    public static final void m8867a(C6553G c6553g, List<? extends InterfaceC20506Z> list) {
        ArrayList<String> arrayList;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC20506Z interfaceC20506Z = list.get(i10);
            Object objM27010a = C20464D.m27010a(interfaceC20506Z);
            if (objM27010a == null && (objM27010a = C1151k0.m1885h(interfaceC20506Z)) == null) {
                objM27010a = new C18623c(5);
            }
            C8042a c8042aM10596b = c6553g.m10596b(objM27010a.toString());
            if (c8042aM10596b != null) {
                c8042aM10596b.f27936g0 = interfaceC20506Z;
                C10111e c10111e = c8042aM10596b.f27938h0;
                if (c10111e != null) {
                    c10111e.f37009i0 = interfaceC20506Z;
                }
            }
            Object objMo27064d = interfaceC20506Z.mo27064d();
            InterfaceC6570o interfaceC6570o = objMo27064d instanceof InterfaceC6570o ? (InterfaceC6570o) objMo27064d : null;
            String strM8874b = interfaceC6570o != null ? interfaceC6570o.m8874b() : null;
            if (strM8874b != null && (objM27010a instanceof String)) {
                String str = (String) objM27010a;
                if (c6553g.m10596b(str) != null) {
                    HashMap<String, ArrayList<String>> map = c6553g.f27990e;
                    if (map.containsKey(strM8874b)) {
                        arrayList = map.get(strM8874b);
                    } else {
                        arrayList = new ArrayList<>();
                        map.put(strM8874b, arrayList);
                    }
                    arrayList.add(str);
                }
            }
        }
    }
}
