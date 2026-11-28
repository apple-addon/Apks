package p169hi;

import java.lang.Enum;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<E extends java.lang.Enum<E>> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<E> f59253a;

    public c(E[] r2) {
            r1 = this;
            java.lang.String r0 = "entries"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r2 = r2.getComponentType()
            kotlin.jvm.internal.l.d(r2)
            r1.f59253a = r2
            return
    }

    private final java.lang.Object readResolve() {
            r1 = this;
            java.lang.Class<E extends java.lang.Enum<E>> r1 = r1.f59253a
            java.lang.Object[] r1 = r1.getEnumConstants()
            java.lang.String r0 = "getEnumConstants(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Enum[] r1 = (java.lang.Enum[]) r1
            hi.b r1 = com.google.android.gms.internal.measurement.C4609h0.e(r1)
            return r1
    }
}
