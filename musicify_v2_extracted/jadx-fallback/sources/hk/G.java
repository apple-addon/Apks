package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {
    public static final java.lang.Object a(gk.r r7, p044bk.c r8, Hi.K r9) {
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r8, r0)
            hk.l r0 = hk.C5030l.f59357c
            r1 = 16384(0x4000, float:2.2959E-41)
            char[] r0 = r0.b(r1)
            hk.T r4 = R6.b.c(r7, r9, r0)
            hk.U r1 = new hk.U     // Catch: java.lang.Throwable -> L2e
            hk.a0 r3 = hk.a0.OBJ     // Catch: java.lang.Throwable -> L2e
            dk.e r5 = r8.getDescriptor()     // Catch: java.lang.Throwable -> L2e
            r6 = 0
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r7 = r1.a0(r8)     // Catch: java.lang.Throwable -> L2e
            r4.p()     // Catch: java.lang.Throwable -> L2e
            r4.F()
            return r7
        L2e:
            r0 = move-exception
            r7 = r0
            r4.F()
            throw r7
    }

    public static final void b(gk.AbstractC5005c r4, hk.H r5, p044bk.c r6, java.lang.Object r7) {
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r6, r0)
            hk.V r0 = new hk.V
            hk.a0 r1 = hk.a0.OBJ
            hi.a r2 = hk.a0.a()
            int r2 = r2.size()
            gk.p[] r2 = new gk.p[r2]
            java.lang.String r3 = "mode"
            kotlin.jvm.internal.l.g(r1, r3)
            gk.i r3 = r4.f58900a
            boolean r3 = r3.f58924d
            if (r3 == 0) goto L29
            hk.r r3 = new hk.r
            r3.<init>(r5, r4)
            goto L2e
        L29:
            hk.o r3 = new hk.o
            r3.<init>(r5)
        L2e:
            r0.<init>(r3, r4, r1, r2)
            r0.P(r6, r7)
            return
    }
}
