package p312p1;

import R1.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p291o1.E;
import p308oi.l;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.r;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y0 {
    public static final W0 a(int i10, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((W0) arrayList.get(i11)).f67862a == i10) {
                return (W0) arrayList.get(i11);
            }
        }
        return null;
    }

    public static final Q b(C6562q c6562q) {
        l lVar;
        ArrayList arrayList = new ArrayList();
        C6546a c6546a = (C6546a) r.a(c6562q, C6561p.f80153a);
        if (c6546a == null || (lVar = (l) c6546a.f80128b) == null || !((Boolean) lVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (Q) arrayList.get(0);
    }

    public static final b c(X x10, int i10) {
        Object next;
        Iterator<T> it = x10.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((E) ((Map.Entry) next).getKey()).f66480b != i10);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (b) entry.getValue();
        }
        return null;
    }

    public static final String d(int i10) {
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
