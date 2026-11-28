package Uj;

import F7.C1129h;
import Nj.M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f22905a = new y("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f22906b = new A(0, (byte) 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1129h f22907c = new C1129h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f22908d = new B(0);

    public static final void a(p108ei.e eVar, Object obj) {
        if (obj == f22905a) {
            return;
        }
        if (!(obj instanceof H)) {
            Object objFold = eVar.fold(null, f22907c);
            kotlin.jvm.internal.l.e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((M0) objFold).v(obj);
            return;
        }
        H h3 = (H) obj;
        M0<Object>[] m0Arr = h3.f22917c;
        int length = m0Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            M0<Object> m10 = m0Arr[length];
            kotlin.jvm.internal.l.d(m10);
            m10.v(h3.f22916b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    public static final Object b(p108ei.e eVar) {
        Object objFold = eVar.fold(0, f22906b);
        kotlin.jvm.internal.l.d(objFold);
        return objFold;
    }

    public static final Object c(p108ei.e eVar, Object obj) {
        if (obj == null) {
            obj = b(eVar);
        }
        if (obj == 0) {
            return f22905a;
        }
        return obj instanceof Integer ? eVar.fold(new H(((Number) obj).intValue(), eVar), f22908d) : ((M0) obj).f0(eVar);
    }
}
