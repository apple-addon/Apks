package p688i6;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import p292Nj.C4068O;

/* JADX INFO: renamed from: i6.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19112q {

    /* JADX INFO: renamed from: a */
    public final Object f61234a;

    public C19112q(int i10) {
        this.f61234a = new ArrayList(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m25320a(Object obj) {
        ((ArrayList) this.f61234a).add(obj);
    }

    /* JADX INFO: renamed from: b */
    public void m25321b(Object obj) {
        if (obj == null) {
            return;
        }
        boolean z10 = obj instanceof Object[];
        ArrayList arrayList = (ArrayList) this.f61234a;
        if (z10) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            arrayList.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        } else {
            if (!(obj instanceof Iterator)) {
                throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
            }
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
        }
    }

    public C19112q(View view, C4068O c4068o) {
        this.f61234a = view;
    }
}
