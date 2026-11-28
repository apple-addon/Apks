package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final boolean a(android.content.Context r20, p308oi.l<? super c3.b.a, kotlin.Unit> r21) {
            r0 = 1
            java.util.concurrent.atomic.AtomicBoolean r1 = Z2.W.f27690a
            boolean r1 = r1.get()
            r2 = 0
            if (r1 != 0) goto L1c
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.lang.String r3 = "vivo"
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto L1b
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 35
            if (r1 >= r3) goto L1b
            goto L1c
        L1b:
            return r2
        L1c:
            c3.b$a r1 = p049c3.b.I()
            r3 = r21
            r3.invoke(r1)
            androidx.glance.appwidget.protobuf.x r1 = r1.c()
            c3.b r1 = (p049c3.b) r1
            java.lang.String r3 = "context"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r3)
            N5.Z r3 = N5.Z.f(r4)
            java.lang.String r4 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            M5.u$a r4 = new M5.u$a
            java.lang.Class<androidx.glance.appwidget.AsyncRequestWorker> r5 = androidx.glance.appwidget.AsyncRequestWorker.class
            r4.<init>(r5)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            r7 = 0
            int r8 = r1.e(r7)     // Catch: java.io.IOException -> Le3
            byte[] r9 = new byte[r8]     // Catch: java.io.IOException -> Le3
            java.util.logging.Logger r10 = androidx.glance.appwidget.protobuf.AbstractC2889l.f31335b     // Catch: java.io.IOException -> Le3
            androidx.glance.appwidget.protobuf.l$b r10 = new androidx.glance.appwidget.protobuf.l$b     // Catch: java.io.IOException -> Le3
            r10.<init>(r9, r8)     // Catch: java.io.IOException -> Le3
            r1.b(r10)     // Catch: java.io.IOException -> Le3
            int r10 = r10.D()     // Catch: java.io.IOException -> Le3
            if (r10 != 0) goto Ldb
            int r1 = M5.C1646f.f12266a
            java.lang.Byte[] r1 = new java.lang.Byte[r8]
        L62:
            if (r2 >= r8) goto L6e
            r10 = r9[r2]
            java.lang.Byte r10 = java.lang.Byte.valueOf(r10)
            r1[r2] = r10
            int r2 = r2 + r0
            goto L62
        L6e:
            java.lang.String r2 = "request"
            r6.put(r2, r1)
            androidx.work.b r1 = new androidx.work.b
            r1.<init>(r6)
            androidx.work.b.C0407b.c(r1)
            U5.z r2 = r4.f12244b
            r2.f22173e = r1
            M5.E r1 = r4.a()
            java.util.List r1 = Bd.c.l(r1)
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto Ld3
            N5.C r2 = new N5.C
            M5.j r4 = M5.j.KEEP
            r2.<init>(r3, r7, r4, r1)
            r2.h1()
            M5.u$a r1 = new M5.u$a
            r1.<init>(r5)
            r5 = 3650(0xe42, double:1.8033E-320)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.DAYS
            M5.E$a r1 = r1.d(r5, r2)
            M5.u$a r1 = (M5.u.a) r1
            androidx.work.impl.utils.h r9 = new androidx.work.impl.utils.h
            r9.<init>(r7)
            M5.s r10 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Set r19 = p042bi.v.R0(r2)
            M5.e r8 = new M5.e
            r12 = 0
            r15 = -1
            r11 = 1
            r13 = 0
            r14 = 0
            r17 = r15
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r17, r19)
            U5.z r2 = r1.f12244b
            r2.f22178j = r8
            M5.E r1 = r1.a()
            M5.u r1 = (M5.u) r1
            java.lang.String r2 = "updateRequestWorkerKeepEnabled"
            r3.a(r2, r4, r1)
            return r0
        Ld3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "enqueue needs at least one WorkRequest."
            r0.<init>(r1)
            throw r0
        Ldb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.io.IOException -> Le3
            java.lang.String r2 = "Did not write as much data as expected."
            r0.<init>(r2)     // Catch: java.io.IOException -> Le3
            throw r0     // Catch: java.io.IOException -> Le3
        Le3:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "byte array"
            java.lang.String r1 = r1.f(r3)
            r2.<init>(r1, r0)
            throw r2
    }
}
