package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z {
    public static final <T> gk.l a(gk.AbstractC5005c r4, T r5, p044bk.j<? super T> r6) {
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r6, r0)
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            hk.J r1 = new hk.J
            K.F r2 = new K.F
            r3 = 6
            r2.<init>(r0, r3)
            r1.<init>(r4, r2)
            r1.P(r6, r5)
            T r4 = r0.f62969a
            if (r4 == 0) goto L24
            gk.l r4 = (gk.l) r4
            return r4
        L24:
            java.lang.String r4 = "result"
            kotlin.jvm.internal.l.m(r4)
            r4 = 0
            throw r4
    }
}
