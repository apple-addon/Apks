package p984z0;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z0.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25566a0 {

    /* JADX INFO: renamed from: a */
    public ArrayList<Object> f87905a;

    /* JADX INFO: renamed from: a */
    public final boolean m31762a(C25565a c25565a) {
        ArrayList<Object> arrayList = this.f87905a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayList.get(i10);
                if (C19981l.m26521c(obj, c25565a)) {
                    return true;
                }
                if ((obj instanceof C25566a0) && ((C25566a0) obj).m31762a(c25565a)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final C25566a0 m31763b() {
        Object obj;
        ArrayList<Object> arrayList = this.f87905a;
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
            if (obj instanceof C25566a0) {
                ((C25566a0) obj).getClass();
                break;
            }
            size--;
        }
        C25566a0 c25566a0 = obj instanceof C25566a0 ? (C25566a0) obj : null;
        return c25566a0 != null ? c25566a0.m31763b() : this;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31764c(C25565a c25565a) {
        ArrayList<Object> arrayList = this.f87905a;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof C25565a) {
                    if (C19981l.m26521c(obj, c25565a)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof C25566a0) && !((C25566a0) obj).m31764c(c25565a)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.f87905a = null;
                return false;
            }
        }
        return true;
    }
}
