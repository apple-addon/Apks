package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.ConcurrentHashMap f85741a = null;

    static {
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            p503yi.i0.f85741a = r0
            return
    }

    public static final Ji.j a(java.lang.Class<?> r35) {
            r1 = 2
            r2 = 0
            java.lang.String r3 = "<this>"
            r4 = r35
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.ClassLoader r3 = Ki.C1633f.d(r4)
            yi.q0 r4 = new yi.q0
            r4.<init>(r3)
            java.util.concurrent.ConcurrentHashMap r5 = p503yi.i0.f85741a
            java.lang.Object r6 = r5.get(r4)
            java.lang.ref.WeakReference r6 = (java.lang.ref.WeakReference) r6
            if (r6 == 0) goto L28
            java.lang.Object r7 = r6.get()
            Ji.j r7 = (Ji.j) r7
            if (r7 == 0) goto L25
            return r7
        L25:
            r5.remove(r4, r6)
        L28:
            Ji.g r11 = new Ji.g
            r11.<init>(r3)
            Ji.g r6 = new Ji.g
            java.lang.Class<kotlin.Unit> r7 = kotlin.Unit.class
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.String r8 = "getClassLoader(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r6.<init>(r7)
            Ji.d r10 = new Ji.d
            r10.<init>(r3)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "runtime module for "
            r7.<init>(r8)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            Ji.i r18 = Ji.i.f9417b
            Ji.k r17 = Ji.k.f9420a
            java.lang.String r7 = "moduleName"
            kotlin.jvm.internal.l.g(r3, r7)
            tj.c r9 = new tj.c
            java.lang.String r7 = "DeserializationComponentsForJava.ModuleData"
            r9.<init>(r7)
            Di.k r7 = new Di.k
            Di.k$a r8 = Di.k.a.FROM_DEPENDENCIES
            r7.<init>(r9, r8)
            Hi.N r14 = new Hi.N
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r12 = "<"
            r8.<init>(r12)
            r8.append(r3)
            r3 = 62
            r8.append(r3)
            java.lang.String r3 = r8.toString()
            dj.f r3 = p087dj.f.q(r3)
            r8 = 56
            r14.<init>(r3, r9, r7, r8)
            tj.k r3 = r9.f76300a
            r3.lock()
            Hi.N r8 = r7.f1461a     // Catch: java.lang.Throwable -> L259
            if (r8 != 0) goto L236
            r7.f1461a = r14     // Catch: java.lang.Throwable -> L259
            r3.unlock()
            Di.i r3 = new Di.i
            r3.<init>(r14, r2)
            r7.f2935f = r3
            Wi.m r12 = new Wi.m
            r12.<init>()
            sa.d r3 = new sa.d
            r3.<init>(r1)
            Ei.H r8 = new Ei.H
            r8.<init>(r9, r14)
            Wi.z$a r19 = Wi.z.a.f25153a
            Qi.c r13 = new Qi.c
            r15 = r13
            Oi.n$a r13 = Oi.n.f15188a
            r16 = r15
            Oi.i r15 = Oi.i.f15180a
            r33 = 1
            W.K r0 = new W.K
            bi.x r31 = p042bi.x.f36258a
            r0.<init>(r9)
            Ei.e0$a r20 = Ei.e0.a.f3436a
            Mi.b r21 = Mi.b.f12590a
            r34 = r2
            Bi.r r2 = new Bi.r
            r2.<init>(r14, r8)
            Ni.c r1 = new Ni.c
            r35 = r0
            Ni.w r0 = Ni.w.f13545d
            r23 = r2
            java.lang.String r2 = "javaTypeEnhancementState"
            kotlin.jvm.internal.l.g(r0, r2)
            r1.<init>(r0)
            Vi.Y r25 = new Vi.Y
            Qi.d r27 = Qi.d.f15896a
            r25.<init>()
            Ni.p r26 = Ni.p.f13524a
            vj.n$a r2 = vj.n.f77922b
            r2.getClass()
            vj.o r28 = vj.n.a.f77924b
            Re.M r2 = new Re.M
            r29 = r0
            r0 = 3
            r2.<init>(r0)
            r24 = r1
            r30 = r2
            r0 = r8
            r22 = r14
            r8 = r16
            r14 = r18
            r16 = r35
            r18 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r15 = r8
            r1 = r12
            r2 = r18
            r25 = r28
            r18 = r14
            r14 = r22
            Qi.h r3 = new Qi.h
            r3.<init>(r15)
            cj.e r8 = p065cj.e.f37353g
            java.lang.String r10 = "jvmMetadataVersion"
            kotlin.jvm.internal.l.g(r8, r10)
            Wi.n r15 = new Wi.n
            r15.<init>(r11, r1)
            Wi.j r10 = new Wi.j
            r10.<init>(r14, r0, r9, r11)
            r10.f25103f = r8
            uj.m r8 = p426uj.C6321m.f77064a
            java.util.List r27 = Bd.c.l(r8)
            Bi.m r8 = r14.f6405d
            boolean r12 = r8 instanceof Di.k
            if (r12 == 0) goto L133
            Di.k r8 = (Di.k) r8
            goto L134
        L133:
            r8 = 0
        L134:
            qj.l r12 = new qj.l
            Wi.o r19 = Wi.o.f25132a
            if (r8 == 0) goto L143
            Di.t r13 = r8.L()
            if (r13 == 0) goto L143
        L140:
            r22 = r13
            goto L146
        L143:
            Gi.a$a r13 = Gi.a.C0059a.f5507a
            goto L140
        L146:
            if (r8 == 0) goto L151
            Di.t r8 = r8.L()
            if (r8 == 0) goto L151
        L14e:
            r23 = r8
            goto L154
        L151:
            Gi.c$b r8 = Gi.c.b.f5509a
            goto L14e
        L154:
            ej.f r24 = p065cj.h.f37361a
            W.K r8 = new W.K
            r8.<init>(r9)
            qj.u r28 = p348qj.u.f74483a
            r21 = r0
            r17 = r3
            r26 = r8
            r13 = r9
            r16 = r10
            r20 = r31
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r1.f25129a = r12
            L3.p r8 = new L3.p
            r8.<init>(r3)
            r2.f75504b = r8
            Di.x r2 = new Di.x
            Di.t r8 = r7.L()
            Di.t r7 = r7.L()
            W.K r10 = new W.K
            r10.<init>(r9)
            java.lang.String r13 = "additionalClassPartsProvider"
            kotlin.jvm.internal.l.g(r8, r13)
            java.lang.String r13 = "platformDependentDeclarationFilter"
            kotlin.jvm.internal.l.g(r7, r13)
            r2.<init>(r9, r6, r14)
            qj.l r19 = new qj.l
            com.google.android.gms.internal.cast.B0 r6 = new com.google.android.gms.internal.cast.B0
            r6.<init>(r2)
            qj.e r13 = new qj.e
            rj.a r15 = p369rj.a.f75149m
            r13.<init>(r14, r0, r15)
            r21 = r0
            Ci.a r0 = new Ci.a
            r0.<init>(r9, r14)
            r35 = r0
            Di.g r0 = new Di.g
            r0.<init>(r9, r14)
            r16 = r0
            r24 = r2
            r0 = 2
            Gi.b[] r2 = new Gi.b[r0]
            r2[r34] = r35
            r2[r33] = r16
            java.util.List r0 = p042bi.o.t(r2)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            ej.f r2 = r15.f68615a
            r32 = 262144(0x40000, float:3.67342E-40)
            r29 = r2
            r22 = r6
            r28 = r7
            r27 = r8
            r20 = r9
            r31 = r10
            r23 = r13
            r26 = r21
            r30 = r25
            r25 = r0
            r21 = r14
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            r2 = r19
            r0 = r24
            r0.f74425d = r2
            Hi.N[] r2 = new Hi.N[]{r14}
            java.util.List r2 = p042bi.n.m0(r2)
            Hi.K r6 = new Hi.K
            r7 = r34
            r6.<init>(r2, r7)
            r14.f6408g = r6
            Hi.r r2 = new Hi.r
            r6 = 2
            Ei.O[] r6 = new Ei.O[r6]
            r6[r7] = r3
            r6[r33] = r0
            java.util.List r0 = p042bi.o.t(r6)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "CompositeProvider@RuntimeModuleData for "
            r3.<init>(r6)
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            r2.<init>(r0, r3)
            r14.f6409h = r2
            Ji.j r0 = new Ji.j
            Ji.a r2 = new Ji.a
            r2.<init>(r11, r1)
            r0.<init>(r12, r2)
        L21b:
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r0)
            java.lang.Object r1 = r5.putIfAbsent(r4, r1)
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            if (r1 != 0) goto L229
            return r0
        L229:
            java.lang.Object r2 = r1.get()
            Ji.j r2 = (Ji.j) r2
            if (r2 == 0) goto L232
            return r2
        L232:
            r5.remove(r4, r1)
            goto L21b
        L236:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L259
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L259
            java.lang.String r2 = "Built-ins module is already set: "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L259
            Hi.N r2 = r7.f1461a     // Catch: java.lang.Throwable -> L259
            r1.append(r2)     // Catch: java.lang.Throwable -> L259
            java.lang.String r2 = " (attempting to reset to "
            r1.append(r2)     // Catch: java.lang.Throwable -> L259
            r1.append(r14)     // Catch: java.lang.Throwable -> L259
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch: java.lang.Throwable -> L259
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L259
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L259
            throw r0     // Catch: java.lang.Throwable -> L259
        L259:
            r0 = move-exception
            tj.c$d$a r1 = r9.f76301b     // Catch: java.lang.Throwable -> L260
            r1.getClass()     // Catch: java.lang.Throwable -> L260
            throw r0     // Catch: java.lang.Throwable -> L260
        L260:
            r0 = move-exception
            r3.unlock()
            throw r0
    }
}
