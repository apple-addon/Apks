package com.google.firebase.concurrent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements com.google.firebase.components.ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p326pg.p<java.util.concurrent.ScheduledExecutorService> f55546a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p326pg.p<java.util.concurrent.ScheduledExecutorService> f55547b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p326pg.p<java.util.concurrent.ScheduledExecutorService> f55548c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p326pg.p<java.util.concurrent.ScheduledExecutorService> f55549d = null;

    static {
            pg.p r0 = new pg.p
            qg.k r1 = new qg.k
            r1.<init>()
            r0.<init>(r1)
            com.google.firebase.concurrent.ExecutorsRegistrar.f55546a = r0
            pg.p r0 = new pg.p
            qg.l r1 = new qg.l
            r1.<init>()
            r0.<init>(r1)
            com.google.firebase.concurrent.ExecutorsRegistrar.f55547b = r0
            pg.p r0 = new pg.p
            qg.m r1 = new qg.m
            r1.<init>()
            r0.<init>(r1)
            com.google.firebase.concurrent.ExecutorsRegistrar.f55548c = r0
            pg.p r0 = new pg.p
            qg.n r1 = new qg.n
            r1.<init>()
            r0.<init>(r1)
            com.google.firebase.concurrent.ExecutorsRegistrar.f55549d = r0
            return
    }

    public ExecutorsRegistrar() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final java.util.List<p326pg.a<?>> getComponents() {
            r24 = this;
            pg.u r0 = new pg.u
            java.lang.Class<og.a> r1 = p306og.a.class
            java.lang.Class<java.util.concurrent.ScheduledExecutorService> r2 = java.util.concurrent.ScheduledExecutorService.class
            r0.<init>(r1, r2)
            pg.u r3 = new pg.u
            java.lang.Class<java.util.concurrent.ExecutorService> r4 = java.util.concurrent.ExecutorService.class
            r3.<init>(r1, r4)
            pg.u r5 = new pg.u
            java.lang.Class<java.util.concurrent.Executor> r6 = java.util.concurrent.Executor.class
            r5.<init>(r1, r6)
            pg.u[] r1 = new p326pg.u[]{r3, r5}
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.HashSet r14 = new java.util.HashSet
            r14.<init>()
            r3.add(r0)
            int r0 = r1.length
            r11 = 0
            r7 = r11
        L30:
            java.lang.String r15 = "Null interface"
            if (r7 >= r0) goto L3c
            r8 = r1[r7]
            p423ue.a.d(r8, r15)
            int r7 = r7 + 1
            goto L30
        L3c:
            java.util.Collections.addAll(r3, r1)
            H6.c r13 = new H6.c
            r13.<init>()
            pg.a r7 = new pg.a
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>(r3)
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>(r5)
            r8 = 0
            r12 = r11
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            pg.u r0 = new pg.u
            java.lang.Class<og.b> r1 = p306og.b.class
            r0.<init>(r1, r2)
            pg.u r3 = new pg.u
            r3.<init>(r1, r4)
            pg.u r5 = new pg.u
            r5.<init>(r1, r6)
            pg.u[] r1 = new p326pg.u[]{r3, r5}
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            java.util.HashSet r23 = new java.util.HashSet
            r23.<init>()
            r3.add(r0)
            int r0 = r1.length
            r20 = 0
            r8 = r20
        L81:
            if (r8 >= r0) goto L8b
            r9 = r1[r8]
            p423ue.a.d(r9, r15)
            int r8 = r8 + 1
            goto L81
        L8b:
            java.util.Collections.addAll(r3, r1)
            H6.d r0 = new H6.d
            r1 = 5
            r0.<init>(r1)
            pg.a r16 = new pg.a
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r3)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>(r5)
            r17 = 0
            r21 = r20
            r22 = r0
            r18 = r1
            r19 = r3
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r0 = r16
            pg.u r1 = new pg.u
            java.lang.Class<og.c> r3 = p306og.c.class
            r1.<init>(r3, r2)
            pg.u r2 = new pg.u
            r2.<init>(r3, r4)
            pg.u r4 = new pg.u
            r4.<init>(r3, r6)
            pg.u[] r2 = new p326pg.u[]{r2, r4}
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            java.util.HashSet r23 = new java.util.HashSet
            r23.<init>()
            r3.add(r1)
            int r1 = r2.length
            r20 = 0
            r5 = r20
        Ldb:
            if (r5 >= r1) goto Le5
            r8 = r2[r5]
            p423ue.a.d(r8, r15)
            int r5 = r5 + 1
            goto Ldb
        Le5:
            java.util.Collections.addAll(r3, r2)
            I6.P r22 = new I6.P
            r22.<init>()
            pg.a r16 = new pg.a
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r3)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>(r4)
            r17 = 0
            r21 = r20
            r18 = r1
            r19 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r1 = r16
            pg.u r2 = new pg.u
            java.lang.Class<og.d> r3 = p306og.d.class
            r2.<init>(r3, r6)
            pg.a$a r2 = p326pg.a.b(r2)
            J3.x r3 = new J3.x
            r3.<init>()
            r2.f68567f = r3
            pg.a r2 = r2.b()
            pg.a[] r0 = new p326pg.a[]{r7, r0, r1, r2}
            java.util.List r0 = java.util.Arrays.asList(r0)
            return r0
    }
}
