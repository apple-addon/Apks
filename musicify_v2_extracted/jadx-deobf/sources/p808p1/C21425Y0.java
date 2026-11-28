package p808p1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p358R1.C4923b;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p985z1.C25659Q;

/* JADX INFO: renamed from: p1.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21425Y0 {
    /* JADX INFO: renamed from: a */
    public static final C21421W0 m28164a(int i10, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C21421W0) arrayList.get(i11)).f69547a == i10) {
                return (C21421W0) arrayList.get(i11);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final C25659Q m28165b(C24276q c24276q) {
        InterfaceC21233l interfaceC21233l;
        ArrayList arrayList = new ArrayList();
        C24260a c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81978a);
        if (c24260a == null || (interfaceC21233l = (InterfaceC21233l) c24260a.f81953b) == null || !((Boolean) interfaceC21233l.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (C25659Q) arrayList.get(0);
    }

    /* JADX INFO: renamed from: c */
    public static final C4923b m28166c(C21422X c21422x, int i10) {
        Object next;
        Iterator<T> it = c21422x.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C20956E) ((Map.Entry) next).getKey()).f68149b != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (C4923b) entry.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final String m28167d(int i10) {
        if (i10 == 0) {
            return "android.widget.Button";
        }
        if (i10 == 1) {
            return "android.widget.CheckBox";
        }
        if (i10 == 3) {
            return "android.widget.RadioButton";
        }
        if (i10 == 5) {
            return "android.widget.ImageView";
        }
        if (i10 == 6) {
            return "android.widget.Spinner";
        }
        if (i10 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
