package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p132g0.B f58386a = null;

    static {
            g0.B r0 = new g0.B
            r0.<init>()
            p132g0.B.f58386a = r0
            return
    }

    public final void a(android.graphics.drawable.Drawable r6, p506z0.InterfaceC6988n r7, int r8) {
            r5 = this;
            r0 = 257732500(0xf5caf94, float:1.08806526E-29)
            z0.q r7 = r7.i(r0)
            boolean r0 = r7.C(r6)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r8
            r2 = r0 & 3
            r3 = 0
            r4 = 1
            if (r2 == r1) goto L1a
            r1 = r4
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0 = r0 & r4
            boolean r0 = r7.s(r0, r1)
            if (r0 == 0) goto L4c
            O0.i$a r0 = O0.i.a.f14365a
            float r1 = N.h.f12617j
            O0.i r0 = S.C2062f1.n(r0, r1)
            boolean r1 = r7.C(r6)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L38
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L42
        L38:
            O4.D r2 = new O4.D
            r1 = 9
            r2.<init>(r6, r1)
            r7.t(r2)
        L42:
            oi.l r2 = (p308oi.l) r2
            O0.i r0 = S0.l.a(r0, r2)
            S.C2076l.a(r0, r7, r3)
            goto L4f
        L4c:
            r7.I()
        L4f:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L5c
            g0.z r0 = new g0.z
            r0.<init>(r5, r6, r8)
            r7.f85921d = r0
        L5c:
            return
    }

    public final void b(android.graphics.drawable.Icon r5, p506z0.InterfaceC6988n r6, int r7) {
            r4 = this;
            r0 = 2116504409(0x7e274b59, float:5.5593076E37)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.C(r5)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r7
            r1 = r0 & 19
            r2 = 18
            r3 = 1
            if (r1 == r2) goto L1a
            r1 = r3
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r0 = r0 & r3
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L5d
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r6.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            boolean r1 = r6.O(r5)
            boolean r2 = r6.O(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L3d
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L44
        L3d:
            android.graphics.drawable.Drawable r2 = r5.loadDrawable(r0)
            r6.t(r2)
        L44:
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            if (r2 != 0) goto L57
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L6e
            cb.k1 r0 = new cb.k1
            r1 = 2
            r0.<init>(r7, r1, r4, r5)
            r6.f85921d = r0
            return
        L57:
            r0 = 48
            r4.a(r2, r6, r0)
            goto L60
        L5d:
            r6.I()
        L60:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L6e
            Sb.a2 r0 = new Sb.a2
            r1 = 2
            r0.<init>(r7, r1, r4, r5)
            r6.f85921d = r0
        L6e:
            return
    }
}
