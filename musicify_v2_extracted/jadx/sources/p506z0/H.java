package p506z0;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final <T> T a(J0 j10, C<T> c10) {
        l.e(c10, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        I1<T> i1A = (I1<T>) j10.get(c10);
        if (i1A == null) {
            i1A = c10.a();
        }
        return (T) i1A.a(j10);
    }

    public static final J0 b(P0<?>[] p0Arr, J0 j10, J0 j11) {
        H0.l.a aVar = new H0.l.a(H0.l.f5949d);
        for (P0<?> p8 : p0Arr) {
            O0 o10 = p8.f85909a;
            if (p8.f85914f || !j10.containsKey(o10)) {
                aVar.put(o10, o10.c(p8, (I1) j11.get(o10)));
            }
        }
        return aVar.f();
    }
}
