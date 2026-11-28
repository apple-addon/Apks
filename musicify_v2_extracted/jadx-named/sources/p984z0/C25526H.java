package p984z0;

import kotlin.jvm.internal.C19981l;
import p151H0.C1856l;

/* JADX INFO: renamed from: z0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25526H {
    /* JADX INFO: renamed from: a */
    public static final <T> T m31688a(InterfaceC25533J0 interfaceC25533J0, AbstractC25511C<T> abstractC25511C) {
        C19981l.m26523e(abstractC25511C, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        InterfaceC25531I1<T> interfaceC25531I1Mo31677a = (InterfaceC25531I1<T>) interfaceC25533J0.get(abstractC25511C);
        if (interfaceC25531I1Mo31677a == null) {
            interfaceC25531I1Mo31677a = abstractC25511C.mo31677a();
        }
        return (T) interfaceC25531I1Mo31677a.mo31685a(interfaceC25533J0);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC25533J0 m31689b(C25545P0<?>[] c25545p0Arr, InterfaceC25533J0 interfaceC25533J0, InterfaceC25533J0 interfaceC25533J1) {
        C1856l.a aVar = new C1856l.a(C1856l.f5995d);
        for (C25545P0<?> c25545p0 : c25545p0Arr) {
            AbstractC25543O0 abstractC25543O0 = c25545p0.f87815a;
            if (c25545p0.f87820f || !interfaceC25533J0.containsKey(abstractC25543O0)) {
                aVar.put(abstractC25543O0, abstractC25543O0.m31703c(c25545p0, (InterfaceC25531I1) interfaceC25533J1.get(abstractC25543O0)));
            }
        }
        return aVar.mo1604f();
    }
}
