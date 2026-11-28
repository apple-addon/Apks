package p506z0;

import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z0.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6954a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<Object> f85996a;

    public final boolean a(C6953a c6953a) {
        ArrayList<Object> arrayList = this.f85996a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                if (l.c(obj, c6953a)) {
                    return true;
                }
                if ((obj instanceof C6954a0) && ((C6954a0) obj).a(c6953a)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C6954a0 b() {
        Object obj;
        ArrayList<Object> arrayList = this.f85996a;
        if (arrayList == null) {
            obj = null;
            break;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                obj = null;
                break;
            }
            obj = arrayList.get(size);
            if (obj instanceof C6954a0) {
                ((C6954a0) obj).getClass();
                break;
            }
            size--;
        }
        C6954a0 c6954a0 = obj instanceof C6954a0 ? (C6954a0) obj : null;
        return c6954a0 != null ? c6954a0.b() : this;
    }

    public final boolean c(C6953a c6953a) {
        ArrayList<Object> arrayList = this.f85996a;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof C6953a) {
                    if (l.c(obj, c6953a)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof C6954a0) && !((C6954a0) obj).c(c6953a)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.f85996a = null;
                return false;
            }
        }
        return true;
    }
}
