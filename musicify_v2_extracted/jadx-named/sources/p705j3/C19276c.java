package p705j3;

/* JADX INFO: renamed from: j3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19276c {
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:27:0x007d, B:29:0x0085, B:30:0x0090, B:39:0x00a3, B:24:0x006c, B:41:0x00a6, B:42:0x00aa, B:43:0x00ab, B:44:0x00ac, B:23:0x0066, B:31:0x0091, B:33:0x0097), top: B:60:0x0021, outer: #4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {, blocks: (B:31:0x0091, B:33:0x0097), top: B:58:0x0091, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:27:0x007d, B:29:0x0085, B:30:0x0090, B:39:0x00a3, B:24:0x006c, B:41:0x00a6, B:42:0x00aa, B:43:0x00ab, B:44:0x00ac, B:23:0x0066, B:31:0x0091, B:33:0x0097), top: B:60:0x0021, outer: #4, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:33:0x0097, B:36:0x009f], limit reached: 61 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007a -> B:27:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m25625a(gi.AbstractC18775c r10) {
        /*
            r0 = 1
            boolean r1 = r10 instanceof p705j3.C19275b
            if (r1 == 0) goto L14
            r1 = r10
            j3.b r1 = (p705j3.C19275b) r1
            int r2 = r1.f61617f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L14
            int r2 = r2 - r3
            r1.f61617f = r2
            goto L19
        L14:
            j3.b r1 = new j3.b
            r1.<init>(r10)
        L19:
            java.lang.Object r10 = r1.f61616e
            fi.a r2 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r3 = r1.f61617f
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L3c
            if (r3 != r0) goto L34
            Pj.j r3 = r1.f61615d
            Pj.v r6 = r1.f61614c
            M0.e r7 = r1.f61613b
            java.util.concurrent.atomic.AtomicBoolean r8 = r1.f61612a
            ai.C8541r.m11034b(r10)     // Catch: java.lang.Throwable -> L31
            goto L7d
        L31:
            r10 = move-exception
            goto Lb7
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L3c:
            ai.C8541r.m11034b(r10)
            r10 = 6
            Pj.c r6 = p334Pj.C4685k.m6971a(r0, r10, r5)
            java.util.concurrent.atomic.AtomicBoolean r10 = new java.util.concurrent.atomic.AtomicBoolean
            r10.<init>(r4)
            U5.i r3 = new U5.i
            r3.<init>(r10, r0, r6)
            java.lang.Object r7 = p253M0.C3581n.f12048c
            monitor-enter(r7)
            java.lang.Object r8 = p253M0.C3581n.f12054i     // Catch: java.lang.Throwable -> Lc2
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> Lc2
            java.util.ArrayList r8 = bi.C10083v.m14466v0(r3, r8)     // Catch: java.lang.Throwable -> Lc2
            p253M0.C3581n.f12054i = r8     // Catch: java.lang.Throwable -> Lc2
            kotlin.Unit r8 = kotlin.Unit.f64582a     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r7)
            p253M0.C3581n.m5528a()
            I3.W r7 = new I3.W
            r7.<init>(r3, r0)
            Pj.c$a r3 = new Pj.c$a     // Catch: java.lang.Throwable -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L31
            r8 = r10
        L6c:
            r1.f61612a = r8     // Catch: java.lang.Throwable -> L31
            r1.f61613b = r7     // Catch: java.lang.Throwable -> L31
            r1.f61614c = r6     // Catch: java.lang.Throwable -> L31
            r1.f61615d = r3     // Catch: java.lang.Throwable -> L31
            r1.f61617f = r0     // Catch: java.lang.Throwable -> L31
            java.lang.Object r10 = r3.mo6969a(r1)     // Catch: java.lang.Throwable -> L31
            if (r10 != r2) goto L7d
            return r2
        L7d:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L31
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r10 == 0) goto Lac
            java.lang.Object r10 = r3.next()     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r10 = (kotlin.Unit) r10     // Catch: java.lang.Throwable -> L31
            r8.set(r4)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r10 = p253M0.C3581n.f12048c     // Catch: java.lang.Throwable -> L31
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L31
            M0.a r9 = p253M0.C3581n.f12055j     // Catch: java.lang.Throwable -> La1
            F.L<M0.w> r9 = r9.f12008h     // Catch: java.lang.Throwable -> La1
            if (r9 == 0) goto L9f
            boolean r9 = r9.m2082c()     // Catch: java.lang.Throwable -> La1
            if (r9 != r0) goto L9f
            r9 = r0
            goto La3
        L9f:
            r9 = r4
            goto La3
        La1:
            r0 = move-exception
            goto Laa
        La3:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L31
            if (r9 == 0) goto L6c
            p253M0.C3581n.m5528a()     // Catch: java.lang.Throwable -> L31
            goto L6c
        Laa:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L31
            throw r0     // Catch: java.lang.Throwable -> L31
        Lac:
            kotlin.Unit r10 = kotlin.Unit.f64582a     // Catch: java.lang.Throwable -> L31
            r6.mo6949a(r5)     // Catch: java.lang.Throwable -> Lbd
            r7.dispose()
            kotlin.Unit r10 = kotlin.Unit.f64582a
            return r10
        Lb7:
            throw r10     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r0 = move-exception
            p190Ij.C2430b.m3829c(r6, r10)     // Catch: java.lang.Throwable -> Lbd
            throw r0     // Catch: java.lang.Throwable -> Lbd
        Lbd:
            r10 = move-exception
            r7.dispose()
            throw r10
        Lc2:
            r10 = move-exception
            monitor-exit(r7)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p705j3.C19276c.m25625a(gi.c):java.lang.Object");
    }
}
