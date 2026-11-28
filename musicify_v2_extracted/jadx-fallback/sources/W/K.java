package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24422a = 0;

    public K(p408tj.c r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.ConcurrentHashMap r2 = new java.util.concurrent.ConcurrentHashMap
            r3 = 1065353216(0x3f800000, float:1.0)
            r0 = 2
            r1 = 3
            r2.<init>(r1, r3, r0)
            return
    }

    public static final void b(W.L r6, java.lang.Object r7, int r8, java.lang.Object r9, p506z0.InterfaceC6988n r10, int r11) {
            r0 = 1439843069(0x55d242fd, float:2.8898144E13)
            z0.q r10 = r10.i(r0)
            boolean r0 = r10.O(r6)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r11
            boolean r1 = r10.O(r7)
            if (r1 == 0) goto L1a
            r1 = 32
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r0 = r0 | r1
            boolean r1 = r10.e(r8)
            if (r1 == 0) goto L26
            r1 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r1 = 128(0x80, float:1.8E-43)
        L28:
            r0 = r0 | r1
            boolean r1 = r10.O(r9)
            if (r1 == 0) goto L32
            r1 = 2048(0x800, float:2.87E-42)
            goto L34
        L32:
            r1 = 1024(0x400, float:1.435E-42)
        L34:
            r0 = r0 | r1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r2 = 1170(0x492, float:1.64E-42)
            r3 = 1
            if (r1 == r2) goto L3e
            r1 = r3
            goto L3f
        L3e:
            r1 = 0
        L3f:
            r0 = r0 & r3
            boolean r0 = r10.s(r0, r1)
            if (r0 == 0) goto L5b
            r0 = r7
            L0.f r0 = (L0.f) r0
            W.I r1 = new W.I
            r1.<init>(r8, r6, r9)
            r2 = 980966366(0x3a785bde, float:9.4741385E-4)
            H0.h r1 = H0.i.c(r2, r3, r1, r10)
            r2 = 48
            r0.e(r9, r1, r10, r2)
            goto L5e
        L5b:
            r10.I()
        L5e:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L70
            W.J r0 = new W.J
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f85921d = r0
        L70:
            return
    }

    public static byte c(long r4) {
            r0 = 8
            long r0 = r4 >> r0
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            java.lang.String r1 = "out of range: %s"
            F3.m.o(r0, r1, r4)
            int r4 = (int) r4
            byte r4 = (byte) r4
            return r4
    }

    public static final p218k5.e d(android.view.View r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
        L5:
            r0 = 0
            if (r3 == 0) goto L27
            r1 = 2131364705(0x7f0a0b61, float:1.8349255E38)
            java.lang.Object r1 = r3.getTag(r1)
            boolean r2 = r1 instanceof p218k5.e
            if (r2 == 0) goto L16
            k5.e r1 = (p218k5.e) r1
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 == 0) goto L1a
            return r1
        L1a:
            android.view.ViewParent r3 = N5.b0.f(r3)
            boolean r1 = r3 instanceof android.view.View
            if (r1 == 0) goto L25
            android.view.View r3 = (android.view.View) r3
            goto L5
        L25:
            r3 = r0
            goto L5
        L27:
            return r0
    }

    public static int e(int r0, android.content.Context r1, boolean r2) {
            if (r2 == 0) goto L11
            r2 = 2
            if (r0 != r2) goto L11
            android.content.res.Resources r0 = r1.getResources()
            r1 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r0 = r0.getInteger(r1)
            return r0
        L11:
            int r0 = com.apple.android.music.utils.f1.e(r1)
            return r0
    }

    public static final boolean f(android.view.KeyEvent r1) {
            int r0 = r1.getAction()
            if (r0 != 0) goto L12
            int r1 = r1.getUnicodeChar()
            boolean r1 = java.lang.Character.isISOControl(r1)
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static final p110f.j g(p171i.e r13, p308oi.l r14, p506z0.InterfaceC6988n r15) {
            z0.t0 r0 = C4.f.j(r13, r15)
            z0.t0 r6 = C4.f.j(r14, r15)
            r14 = 0
            java.lang.Object[] r7 = new java.lang.Object[r14]
            r8 = 0
            f.c r9 = p110f.c.f57445a
            r11 = 3072(0xc00, float:4.305E-42)
            r12 = 6
            r10 = r15
            java.lang.Object r14 = L0.d.c(r7, r8, r9, r10, r11, r12)
            r4 = r14
            java.lang.String r4 = (java.lang.String) r4
            z0.T r14 = p110f.h.f57460a
            java.lang.Object r14 = r10.y(r14)
            h.i r14 = (p152h.i) r14
            if (r14 != 0) goto L48
            r14 = 1006590171(0x3bff58db, float:0.007792575)
            r10.P(r14)
            z0.E1 r14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r14 = r10.y(r14)
            android.content.Context r14 = (android.content.Context) r14
        L31:
            boolean r15 = r14 instanceof android.content.ContextWrapper
            if (r15 == 0) goto L41
            boolean r15 = r14 instanceof p152h.i
            if (r15 == 0) goto L3a
            goto L42
        L3a:
            android.content.ContextWrapper r14 = (android.content.ContextWrapper) r14
            android.content.Context r14 = r14.getBaseContext()
            goto L31
        L41:
            r14 = 0
        L42:
            h.i r14 = (p152h.i) r14
        L44:
            r10.J()
            goto L4f
        L48:
            r15 = 1006589303(0x3bff5577, float:0.0077921706)
            r10.P(r15)
            goto L44
        L4f:
            if (r14 == 0) goto Laa
            h.e r3 = r14.e()
            java.lang.Object r14 = r10.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r15) goto L65
            f.a r14 = new f.a
            r14.<init>()
            r10.t(r14)
        L65:
            r2 = r14
            f.a r2 = (p110f.a) r2
            java.lang.Object r14 = r10.A()
            if (r14 != r15) goto L76
            f.j r14 = new f.j
            r14.<init>(r2, r0)
            r10.t(r14)
        L76:
            f.j r14 = (p110f.j) r14
            boolean r0 = r10.C(r2)
            boolean r1 = r10.C(r3)
            r0 = r0 | r1
            boolean r1 = r10.O(r4)
            r0 = r0 | r1
            boolean r1 = r10.C(r13)
            r0 = r0 | r1
            boolean r1 = r10.O(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r10.A()
            if (r0 != 0) goto L9b
            if (r1 != r15) goto L99
            goto L9b
        L99:
            r5 = r13
            goto La4
        L9b:
            f.b r1 = new f.b
            r5 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            r10.t(r1)
        La4:
            oi.l r1 = (p308oi.l) r1
            p506z0.V.b(r3, r4, r5, r1, r10)
            return r14
        Laa:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner"
            r13.<init>(r14)
            throw r13
    }

    public static final void h(android.view.View r1, p218k5.e r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 2131364705(0x7f0a0b61, float:1.8349255E38)
            r1.setTag(r0, r2)
            return
    }

    @Override // p405tg.a
    public void a(android.os.Bundle r1) {
            r0 = this;
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }
}
