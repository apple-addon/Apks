package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0.A f20678b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final T0.A f20679c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T0.A f20680d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<T0.E> f20681a;

    static {
            T0.A r0 = new T0.A
            r0.<init>()
            T0.A.f20678b = r0
            T0.A r0 = new T0.A
            r0.<init>()
            T0.A.f20679c = r0
            T0.A r0 = new T0.A
            r0.<init>()
            T0.A.f20680d = r0
            return
    }

    public A() {
            r3 = this;
            r3.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            T0.E[] r1 = new T0.E[r1]
            r2 = 0
            r0.<init>(r2, r1)
            r3.f20681a = r0
            return
    }

    public static boolean a(T0.A r13) {
            r13.getClass()
            T0.A r0 = T0.A.f20678b
            java.lang.String r1 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r13 == r0) goto Lca
            T0.A r0 = T0.A.f20679c
            if (r13 == r0) goto Lc4
            B0.c<T0.E> r13 = r13.f20681a
            int r0 = r13.f757c
            r1 = 0
            if (r0 != 0) goto L1c
            java.lang.String r13 = "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r13)
            return r1
        L1c:
            T[] r13 = r13.f755a
            r2 = r1
            r3 = r2
        L20:
            if (r2 >= r0) goto Lc3
            r4 = r13[r2]
            T0.E r4 = (T0.E) r4
            O0.i$c r5 = r4.g()
            boolean r5 = r5.f14366H
            if (r5 != 0) goto L33
            java.lang.String r5 = "visitChildren called on an unattached node"
            p234l1.a.b(r5)
        L33:
            B0.c r5 = new B0.c
            r6 = 16
            O0.i$c[] r7 = new O0.i.c[r6]
            r5.<init>(r1, r7)
            O0.i$c r7 = r4.g()
            O0.i$c r7 = r7.f14372f
            if (r7 != 0) goto L4c
            O0.i$c r4 = r4.g()
            p291o1.C5571k.a(r5, r4)
            goto L4f
        L4c:
            r5.e(r7)
        L4f:
            int r4 = r5.f757c
            if (r4 == 0) goto Lbf
            int r4 = r4 + (-1)
            java.lang.Object r4 = r5.t(r4)
            O0.i$c r4 = (O0.i.c) r4
            int r7 = r4.f14370d
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 != 0) goto L65
            p291o1.C5571k.a(r5, r4)
            goto L4f
        L65:
            if (r4 == 0) goto L4f
            int r7 = r4.f14369c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto Lbc
            r7 = 0
            r8 = r7
        L6f:
            if (r4 == 0) goto L4f
            boolean r9 = r4 instanceof T0.J
            r10 = 1
            if (r9 == 0) goto L81
            T0.J r4 = (T0.J) r4
            r9 = 7
            boolean r4 = r4.v(r9)
            if (r4 == 0) goto Lb7
            r3 = r10
            goto Lbf
        L81:
            int r9 = r4.f14369c
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto Lb7
            boolean r9 = r4 instanceof p291o1.AbstractC5575m
            if (r9 == 0) goto Lb7
            r9 = r4
            o1.m r9 = (p291o1.AbstractC5575m) r9
            O0.i$c r9 = r9.f66782M
            r11 = r1
        L91:
            if (r9 == 0) goto Lb4
            int r12 = r9.f14369c
            r12 = r12 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto Lb1
            int r11 = r11 + 1
            if (r11 != r10) goto L9f
            r4 = r9
            goto Lb1
        L9f:
            if (r8 != 0) goto La8
            B0.c r8 = new B0.c
            O0.i$c[] r12 = new O0.i.c[r6]
            r8.<init>(r1, r12)
        La8:
            if (r4 == 0) goto Lae
            r8.e(r4)
            r4 = r7
        Lae:
            r8.e(r9)
        Lb1:
            O0.i$c r9 = r9.f14372f
            goto L91
        Lb4:
            if (r11 != r10) goto Lb7
            goto L6f
        Lb7:
            O0.i$c r4 = p291o1.C5571k.b(r8)
            goto L6f
        Lbc:
            O0.i$c r4 = r4.f14372f
            goto L65
        Lbf:
            int r2 = r2 + 1
            goto L20
        Lc3:
            return r3
        Lc4:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r1)
            throw r13
        Lca:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            r13.<init>(r1)
            throw r13
    }
}
