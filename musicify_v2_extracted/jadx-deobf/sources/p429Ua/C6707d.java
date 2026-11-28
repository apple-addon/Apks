package p429Ua;

import bi.AbstractC10052D;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;
import si.AbstractC23209c;

/* JADX INFO: renamed from: Ua.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6707d {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f22714a;

    static {
        C23535f c23535fM29866n = C23539j.m29866n(0, 11);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
        Iterator<Integer> it = c23535fM29866n.iterator();
        while (((C23534e) it).f78737c) {
            ((AbstractC10052D) it).mo2110a();
            AbstractC23209c.f77436a.getClass();
            arrayList.add(Float.valueOf(((AbstractC23209c.f77437b.mo29503d().nextFloat() * 2) - 1) * 6));
        }
        f22714a = arrayList;
    }
}
