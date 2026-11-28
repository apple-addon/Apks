package N0;

import java.util.ArrayList;
import p506z0.C6953a;
import p506z0.C6954a0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12644a = new ArrayList();

    public final boolean a(int i10, C6954a0 c6954a0, Object obj) {
        ArrayList<Object> arrayList = c6954a0.f85996a;
        if (arrayList == null) {
            b(i10, c6954a0, null);
            return true;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = arrayList.get(i11);
            if (obj2 instanceof C6953a) {
                if (kotlin.jvm.internal.l.c(obj2, obj)) {
                    b(0, c6954a0, obj2);
                    return true;
                }
            } else {
                if (!(obj2 instanceof C6954a0)) {
                    throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
                }
                if (a(i10, (C6954a0) obj2, obj)) {
                    b(0, c6954a0, obj2);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(int i10, C6954a0 c6954a0, Object obj) {
        this.f12644a.add(new d(i10, null, null));
    }

    public final void c(int i10, Object obj, C6954a0 c6954a0, Object obj2) {
        if (c6954a0 != null || kotlin.jvm.internal.l.c(obj, InterfaceC6988n.a.f86081a)) {
            if (obj2 == null || c6954a0 == null) {
                b(i10, c6954a0, null);
            } else {
                if (a(i10, c6954a0, obj2)) {
                    return;
                }
                b(i10, c6954a0, obj2);
            }
        }
    }
}
