package p984z0;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;

/* JADX INFO: renamed from: z0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25625u {

    /* JADX INFO: renamed from: a */
    public static final C25619s f88099a = new C25619s();

    /* JADX INFO: renamed from: a */
    public static final void m31955a(ArrayList arrayList, int i10, int i11) {
        int iM31957c = m31957c(i10, arrayList);
        if (iM31957c < 0) {
            iM31957c = -(iM31957c + 1);
        }
        while (iM31957c < arrayList.size() && ((C25569b0) arrayList.get(iM31957c)).f87909b < i11) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m31956b(C25597k1 c25597k1, ArrayList arrayList, int i10) {
        if (c25597k1.m31777l(i10)) {
            arrayList.add(c25597k1.m31779n(i10));
            return;
        }
        int[] iArr = c25597k1.f87959b;
        int i11 = iArr[(i10 * 5) + 3] + i10;
        for (int i12 = i10 + 1; i12 < i11; i12 += iArr[(i12 * 5) + 3]) {
            m31956b(c25597k1, arrayList, i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m31957c(int i10, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iM26526h = C19981l.m26526h(((C25569b0) arrayList.get(i12)).f87909b, i10);
            if (iM26526h < 0) {
                i11 = i12 + 1;
            } else {
                if (iM26526h <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m31958d(Object obj, C4292f c4292f, C4292f c4292f2) {
        C25575d0 c25575d0 = obj instanceof C25575d0 ? (C25575d0) obj : null;
        if (c25575d0 == null) {
            return null;
        }
        Comparable comparable = c25575d0.f87914a;
        boolean zEquals = comparable.equals(c4292f);
        Object obj2 = c25575d0.f87915b;
        if (zEquals && C19981l.m26521c(obj2, c4292f2)) {
            return obj;
        }
        Object objM31958d = m31958d(comparable, c4292f, c4292f2);
        return objM31958d == null ? m31958d(obj2, c4292f, c4292f2) : objM31958d;
    }

    /* JADX INFO: renamed from: e */
    public static final void m31959e(C25609o1 c25609o1, int i10, Object obj) {
        int iM31878h = c25609o1.m31878h(i10);
        Object[] objArr = c25609o1.f88000c;
        Object obj2 = objArr[iM31878h];
        objArr[iM31878h] = InterfaceC25604n.a.f87992a;
        if (obj == obj2) {
            return;
        }
        C25628v.m31960a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }
}
