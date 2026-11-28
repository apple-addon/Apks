package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y5.f.a f26747a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p257m6.d {
    }

    static {
            Y5.f$a r0 = new Y5.f$a
            r0.<init>()
            Y5.f.f26747a = r0
            return
    }

    public static final Y5.b a(java.lang.Object r4, X5.g r5, p308oi.l r6, p308oi.l r7, p252m1.InterfaceC5453k r8, int r9, p506z0.InterfaceC6988n r10) {
            r0 = 1645646697(0x62169369, float:6.944084E20)
            r10.z(r0)
            r0 = 952940650(0x38ccb86a, float:9.761828E-5)
            r10.z(r0)
            j6.d r0 = Y5.w.f26788b
            r0 = 1087186730(0x40cd272a, float:6.411031)
            r10.z(r0)
            boolean r0 = r4 instanceof p178i6.g
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 == 0) goto L20
            i6.g r4 = (p178i6.g) r4
            r10.N()
            goto L56
        L20:
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r10.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            r2 = 375474364(0x166148bc, float:1.8198306E-25)
            r10.z(r2)
            boolean r2 = r10.O(r0)
            boolean r3 = r10.O(r4)
            r2 = r2 | r3
            java.lang.Object r3 = r10.A()
            if (r2 != 0) goto L3f
            if (r3 != r1) goto L4d
        L3f:
            i6.g$a r2 = new i6.g$a
            r2.<init>(r0)
            r2.f59616c = r4
            i6.g r3 = r2.a()
            r10.t(r3)
        L4d:
            r4 = r3
            i6.g r4 = (p178i6.g) r4
            r10.N()
            r10.N()
        L56:
            java.lang.Object r0 = r4.f59591b
            boolean r2 = r0 instanceof i6.g.a
            if (r2 != 0) goto Lca
            boolean r2 = r0 instanceof V0.O
            r3 = 0
            if (r2 != 0) goto Lc4
            boolean r2 = r0 instanceof p025b1.d
            if (r2 != 0) goto Lbe
            boolean r0 = r0 instanceof Z0.c
            if (r0 != 0) goto Lb8
            k6.a r0 = r4.f59592c
            if (r0 != 0) goto Lb0
            r0 = 294038899(0x1186ad73, float:2.1248369E-28)
            r10.z(r0)
            java.lang.Object r0 = r10.A()
            if (r0 != r1) goto L81
            Y5.b r0 = new Y5.b
            r0.<init>(r4, r5)
            r10.t(r0)
        L81:
            Y5.b r0 = (Y5.b) r0
            r10.N()
            r0.f26725y = r6
            r0.f26712H = r7
            r0.f26713L = r8
            r0.f26714M = r9
            z0.E1 r6 = p312p1.H0.f67803a
            java.lang.Object r6 = r10.y(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r0.f26715Q = r6
            z0.C0 r6 = r0.f26718V
            r6.setValue(r5)
            z0.C0 r5 = r0.f26717U
            r5.setValue(r4)
            r0.d()
            r10.N()
            r10.N()
            return r0
        Lb0:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "request.target must be null."
            r4.<init>(r5)
            throw r4
        Lb8:
            java.lang.String r4 = "Painter"
            b(r4)
            throw r3
        Lbe:
            java.lang.String r4 = "ImageVector"
            b(r4)
            throw r3
        Lc4:
            java.lang.String r4 = "ImageBitmap"
            b(r4)
            throw r3
        Lca:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?"
            r4.<init>(r5)
            throw r4
    }

    public static void b(java.lang.String r4) {
            java.lang.String r0 = "If you wish to display this "
            java.lang.String r1 = ", use androidx.compose.foundation.Image."
            java.lang.String r0 = F9.j.c(r0, r4, r1)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unsupported type: "
            java.lang.String r3 = ". "
            java.lang.String r4 = J4.C1480w1.d(r2, r4, r3, r0)
            r1.<init>(r4)
            throw r1
    }
}
