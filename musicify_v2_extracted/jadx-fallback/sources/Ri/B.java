package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f18310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f18311c;

    public /* synthetic */ B(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18309a = r2
            r0.f18310b = r1
            r0.f18311c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            int r0 = r8.f18309a
            switch(r0) {
                case 0: goto L2b;
                default: goto L5;
            }
        L5:
            Vi.Z$a$a r9 = (Vi.Z.a.C0253a) r9
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r9, r0)
            Vi.h r0 = Vi.Q.f24268a
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Object r1 = r8.f18310b
            java.lang.String r1 = (java.lang.String) r1
            r9.a(r1, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h r1 = Vi.Q.f24270c
            Vi.h[] r0 = new Vi.C2611h[]{r0, r1}
            java.lang.Object r8 = r8.f18311c
            java.lang.String r8 = (java.lang.String) r8
            r9.b(r8, r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L2b:
            Ri.C$a r9 = (Ri.C.a) r9
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r9, r0)
            dj.b r0 = new dj.b
            java.lang.Object r1 = r8.f18310b
            Ri.C r1 = (Ri.C) r1
            Ri.z r2 = r1.f18313o
            dj.c r2 = r2.f6418e
            dj.f r3 = r9.f18316a
            r0.<init>(r2, r3)
            java.lang.Object r8 = r8.f18311c
            Qi.i r8 = (Qi.i) r8
            Qi.c r2 = r8.f15907a
            Ui.g r9 = r9.f18317b
            if (r9 == 0) goto L56
            cj.e r3 = r1.w()
            Ji.g r4 = r2.f15876c
            Wi.s$a$b r3 = r4.b(r9, r3)
            goto L60
        L56:
            cj.e r3 = r1.w()
            Ji.g r4 = r2.f15876c
            Wi.s$a$b r3 = r4.a(r0, r3)
        L60:
            r4 = 0
            if (r3 == 0) goto L66
            Ji.f r3 = r3.f25148a
            goto L67
        L66:
            r3 = r4
        L67:
            if (r3 == 0) goto L70
            java.lang.Class<?> r5 = r3.f9412a
            dj.b r5 = Ki.C1633f.a(r5)
            goto L71
        L70:
            r5 = r4
        L71:
            if (r5 == 0) goto L7f
            boolean r6 = r5.g()
            if (r6 != 0) goto L19f
            boolean r5 = r5.f56895c
            if (r5 == 0) goto L7f
            goto L19f
        L7f:
            if (r3 != 0) goto L84
            Ri.C$b$b r3 = Ri.C.b.C0188b.f18319a
            goto Lbb
        L84:
            Xi.a r5 = r3.f9413b
            Xi.a$a r5 = r5.f26433a
            Xi.a$a r6 = Xi.a.EnumC0281a.CLASS
            if (r5 != r6) goto Lb9
            Qi.i r5 = r1.f18337b
            Qi.c r5 = r5.f15907a
            Wi.m r5 = r5.f15877d
            r5.getClass()
            qj.h r6 = r5.f(r3)
            if (r6 != 0) goto L9d
            r3 = r4
            goto Lad
        L9d:
            qj.l r5 = r5.c()
            java.lang.Class<?> r3 = r3.f9412a
            dj.b r3 = Ki.C1633f.a(r3)
            qj.j r5 = r5.f74459t
            Ei.e r3 = r5.a(r3, r6)
        Lad:
            if (r3 == 0) goto Lb6
            Ri.C$b$a r5 = new Ri.C$b$a
            r5.<init>(r3)
            r3 = r5
            goto Lbb
        Lb6:
            Ri.C$b$b r3 = Ri.C.b.C0188b.f18319a
            goto Lbb
        Lb9:
            Ri.C$b$c r3 = Ri.C.b.c.f18320a
        Lbb:
            boolean r5 = r3 instanceof Ri.C.b.a
            if (r5 == 0) goto Lc5
            Ri.C$b$a r3 = (Ri.C.b.a) r3
            Ei.e r4 = r3.f18318a
            goto L19f
        Lc5:
            boolean r5 = r3 instanceof Ri.C.b.c
            if (r5 == 0) goto Lcb
            goto L19f
        Lcb:
            boolean r3 = r3 instanceof Ri.C.b.C0188b
            if (r3 == 0) goto L1a0
            if (r9 != 0) goto L117
            Ji.d r9 = r2.f15875b
            r9.getClass()
            dj.c r3 = r0.f56894b
            dj.d r3 = r3.f56897a
            java.lang.String r3 = r3.f56900a
            r5 = 46
            r6 = 36
            java.lang.String r3 = Gj.w.C(r3, r5, r6)
            dj.c r6 = r0.f56893a
            dj.d r7 = r6.f56897a
            boolean r7 = r7.c()
            if (r7 == 0) goto Lef
            goto L105
        Lef:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            dj.d r6 = r6.f56897a
            java.lang.String r6 = r6.f56900a
            r7.append(r6)
            r7.append(r5)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
        L105:
            java.lang.Object r9 = r9.f9410a
            java.lang.ClassLoader r9 = (java.lang.ClassLoader) r9
            java.lang.Class r9 = Ji.e.i(r9, r3)
            if (r9 == 0) goto L116
            Ki.t r3 = new Ki.t
            r3.<init>(r9)
            r9 = r3
            goto L117
        L116:
            r9 = r4
        L117:
            Ui.B r3 = Ui.B.BINARY
            if (r3 != 0) goto L173
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: "
            r3.<init>(r5)
            r3.append(r9)
            java.lang.String r5 = "\nClassId: "
            r3.append(r5)
            r3.append(r0)
            java.lang.String r5 = "\nfindKotlinClass(JavaClass) = "
            r3.append(r5)
            cj.e r5 = r1.w()
            java.lang.String r6 = "<this>"
            Ji.g r7 = r2.f15876c
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "javaClass"
            kotlin.jvm.internal.l.g(r9, r6)
            java.lang.String r6 = "jvmMetadataVersion"
            kotlin.jvm.internal.l.g(r5, r6)
            Wi.s$a$b r9 = r7.b(r9, r5)
            if (r9 == 0) goto L151
            Ji.f r4 = r9.f25148a
        L151:
            r3.append(r4)
            java.lang.String r9 = "\nfindKotlinClass(ClassId) = "
            r3.append(r9)
            cj.e r9 = r1.w()
            Ji.g r1 = r2.f15876c
            Wi.u r9 = Wi.t.a(r1, r0, r9)
            r3.append(r9)
            r9 = 10
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            r8.<init>(r9)
            throw r8
        L173:
            if (r9 == 0) goto L17a
            dj.c r0 = r9.c()
            goto L17b
        L17a:
            r0 = r4
        L17b:
            if (r0 == 0) goto L19f
            dj.d r3 = r0.f56897a
            boolean r3 = r3.c()
            if (r3 != 0) goto L19f
            dj.c r0 = r0.b()
            Ri.z r1 = r1.f18313o
            dj.c r3 = r1.f6418e
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L194
            goto L19f
        L194:
            Ri.n r0 = new Ri.n
            r0.<init>(r8, r1, r9, r4)
            Ni.p r8 = r2.f15891s
            r8.getClass()
            r4 = r0
        L19f:
            return r4
        L1a0:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
    }
}
