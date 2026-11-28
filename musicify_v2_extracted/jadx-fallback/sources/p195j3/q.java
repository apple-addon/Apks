package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p195j3.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashMap f60104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p195j3.r f60105b;

    public q(p195j3.r r1) {
            r0 = this;
            r0.<init>()
            r0.f60105b = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f60104a = r1
            return
    }

    @Override // p195j3.t
    public final kotlin.Unit a(java.lang.String r2) {
            r1 = this;
            java.util.LinkedHashMap r1 = r1.f60104a
            java.lang.Object r1 = r1.remove(r2)
            j3.j r1 = (p195j3.AbstractC5090j) r1
            if (r1 == 0) goto L19
            Pj.c r2 = r1.f60085d
            r0 = 0
            r2.H(r0)
            java.util.concurrent.atomic.AtomicBoolean r2 = r1.f60083b
            r0 = 0
            r2.set(r0)
            r1.b()
        L19:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // p195j3.t
    public final java.lang.Object b(p195j3.AbstractC5090j r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof p195j3.o
            if (r0 == 0) goto L13
            r0 = r10
            j3.o r0 = (p195j3.o) r0
            int r1 = r0.f60099c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60099c = r1
            goto L18
        L13:
            j3.o r0 = new j3.o
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f60097a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60099c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r10)
            goto L72
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p020ai.r.b(r10)
            goto La4
        L37:
            p020ai.r.b(r10)
            Pj.c r10 = r9.f60085d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L41:
            java.lang.Object r6 = r10.B()
            java.lang.Object r7 = Pj.l.b(r6)
            if (r7 == 0) goto L4e
            r2.add(r7)
        L4e:
            boolean r6 = r6 instanceof Pj.l.b
            if (r6 == 0) goto L41
            java.util.concurrent.atomic.AtomicBoolean r10 = r9.f60083b
            boolean r6 = r10.get()
            java.util.concurrent.atomic.AtomicBoolean r7 = r9.f60084c
            if (r6 == 0) goto L90
            boolean r6 = r7.get()
            if (r6 != 0) goto L90
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L69
            goto L90
        L69:
            r0.f60099c = r4
            java.lang.Object r10 = r9.h(r2, r0)
            if (r10 != r1) goto L72
            goto La3
        L72:
            r9 = r10
            j3.j r9 = (p195j3.AbstractC5090j) r9
            java.util.LinkedHashMap r8 = r8.f60104a
            java.lang.String r0 = r9.f60082a
            java.lang.Object r8 = r8.put(r0, r9)
            j3.j r8 = (p195j3.AbstractC5090j) r8
            if (r8 == 0) goto L8f
            Pj.c r9 = r8.f60085d
            r9.H(r3)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.f60083b
            r0 = 0
            r9.set(r0)
            r8.b()
        L8f:
            return r10
        L90:
            r10.get()
            r7.get()
            r2.toString()
            r0.f60099c = r5
            java.lang.String r9 = r9.f60082a
            kotlin.Unit r8 = r8.a(r9)
            if (r8 != r1) goto La4
        La3:
            return r1
        La4:
            return r3
    }

    @Override // p195j3.t
    @android.annotation.SuppressLint({"ListIterator"})
    public final java.lang.Object c(android.content.Context r5, java.lang.String r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof p195j3.n
            if (r0 == 0) goto L13
            r0 = r7
            j3.n r0 = (p195j3.n) r0
            int r1 = r0.f60096d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60096d = r1
            goto L18
        L13:
            j3.n r0 = new j3.n
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f60094b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60096d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r6 = r0.f60093a
            p020ai.r.b(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r7)
            j3.r r7 = r4.f60105b
            j3.K$a r7 = r7.f60108c
            r0.f60093a = r6
            r0.f60096d = r3
            java.lang.Object r7 = r7.b(r5, r6, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r5 = r7.booleanValue()
            java.util.LinkedHashMap r4 = r4.f60104a
            java.lang.Object r4 = r4.get(r6)
            j3.j r4 = (p195j3.AbstractC5090j) r4
            r6 = 0
            if (r4 == 0) goto L5b
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.f60083b
            boolean r4 = r4.get()
            goto L5c
        L5b:
            r4 = r6
        L5c:
            if (r4 == 0) goto L61
            if (r5 == 0) goto L61
            goto L62
        L61:
            r3 = r6
        L62:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
    }

    @Override // p195j3.t
    public final p195j3.AbstractC5090j d(java.lang.String r1) {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f60104a
            java.lang.Object r0 = r0.get(r1)
            j3.j r0 = (p195j3.AbstractC5090j) r0
            return r0
    }

    @Override // p195j3.t
    public final java.lang.Object e(android.content.Context r26, Z2.C2764l r27, p150gi.c r28) {
            r25 = this;
            r0 = r25
            r1 = r27
            r2 = r28
            boolean r3 = r2 instanceof p195j3.p
            if (r3 == 0) goto L1a
            r3 = r2
            j3.p r3 = (p195j3.p) r3
            int r4 = r3.f60103d
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1a
            int r4 = r4 - r5
            r3.f60103d = r4
        L18:
            r9 = r3
            goto L20
        L1a:
            j3.p r3 = new j3.p
            r3.<init>(r0, r2)
            goto L18
        L20:
            java.lang.Object r2 = r9.f60101b
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r9.f60103d
            r10 = 0
            r11 = 2
            r5 = 1
            j3.r r12 = r0.f60105b
            if (r4 == 0) goto L45
            if (r4 == r5) goto L3e
            if (r4 != r11) goto L36
            p020ai.r.b(r2)
            goto Le8
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3e:
            android.content.Context r0 = r9.f60100a
            p020ai.r.b(r2)
            r5 = r0
            goto L92
        L45:
            p020ai.r.b(r2)
            java.util.LinkedHashMap r0 = r0.f60104a
            java.lang.String r2 = r1.f60082a
            java.lang.Object r0 = r0.put(r2, r1)
            j3.j r0 = (p195j3.AbstractC5090j) r0
            if (r0 == 0) goto L62
            Pj.c r2 = r0.f60085d
            r2.H(r10)
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.f60083b
            r4 = 0
            r2.set(r4)
            r0.b()
        L62:
            M5.u$a r0 = new M5.u$a
            java.lang.Class<? extends androidx.work.c> r2 = r12.f60106a
            r0.<init>(r2)
            j3.l r2 = r12.f60107b
            java.lang.Object r2 = r2.invoke(r12, r1)
            androidx.work.b r2 = (androidx.work.b) r2
            U5.z r4 = r0.f12244b
            r4.f22173e = r2
            M5.E r0 = r0.a()
            r8 = r0
            M5.u r8 = (M5.u) r8
            M5.j r7 = M5.j.REPLACE
            r0 = r26
            r9.f60100a = r0
            r9.f60103d = r5
            java.lang.String r6 = r1.f60082a
            j3.K$a r4 = r12.f60108c
            r5 = r0
            java.lang.Object r0 = r4.a(r5, r6, r7, r8, r9)
            if (r0 != r3) goto L90
            goto Le7
        L90:
            r5 = r26
        L92:
            r9.f60100a = r10
            r9.f60103d = r11
            r12.getClass()
            M5.j r7 = M5.j.KEEP
            M5.u$a r0 = new M5.u$a
            java.lang.Class<? extends androidx.work.c> r1 = r12.f60106a
            r0.<init>(r1)
            r1 = 3650(0xe42, double:1.8033E-320)
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.DAYS
            M5.E$a r0 = r0.d(r1, r4)
            M5.u$a r0 = (M5.u.a) r0
            androidx.work.impl.utils.h r14 = new androidx.work.impl.utils.h
            r14.<init>(r10)
            M5.s r15 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Set r24 = p042bi.v.R0(r1)
            M5.e r13 = new M5.e
            r17 = 0
            r20 = -1
            r16 = 1
            r18 = 0
            r19 = 0
            r22 = r20
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r22, r24)
            U5.z r1 = r0.f12244b
            r1.f22178j = r13
            M5.E r0 = r0.a()
            r8 = r0
            M5.u r8 = (M5.u) r8
            j3.K$a r4 = r12.f60108c
            java.lang.String r6 = "sessionWorkerKeepEnabled"
            java.lang.Object r0 = r4.a(r5, r6, r7, r8, r9)
            if (r0 != r3) goto Le3
            goto Le5
        Le3:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        Le5:
            if (r0 != r3) goto Le8
        Le7:
            return r3
        Le8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
