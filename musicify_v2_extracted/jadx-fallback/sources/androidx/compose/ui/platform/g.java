package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.h f30164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f30165b;

    public g(androidx.compose.ui.platform.h r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.f30164a = r1
            r0.f30165b = r2
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = r9 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r9 = r9 & r2
            boolean r9 = r8.s(r9, r0)
            if (r9 == 0) goto Laa
            androidx.compose.ui.platform.h r9 = r7.f30164a
            androidx.compose.ui.platform.a r0 = r9.f30166a
            r1 = 2131363475(0x7f0a0693, float:1.834676E38)
            java.lang.Object r0 = r0.getTag(r1)
            boolean r3 = kotlin.jvm.internal.J.g(r0)
            r4 = 0
            if (r3 == 0) goto L2d
            java.util.Set r0 = (java.util.Set) r0
            goto L2e
        L2d:
            r0 = r4
        L2e:
            androidx.compose.ui.platform.a r3 = r9.f30166a
            if (r0 != 0) goto L50
            android.view.ViewParent r0 = r3.getParent()
            boolean r5 = r0 instanceof android.view.View
            if (r5 == 0) goto L3d
            android.view.View r0 = (android.view.View) r0
            goto L3e
        L3d:
            r0 = r4
        L3e:
            if (r0 == 0) goto L45
            java.lang.Object r0 = r0.getTag(r1)
            goto L46
        L45:
            r0 = r4
        L46:
            boolean r1 = kotlin.jvm.internal.J.g(r0)
            if (r1 == 0) goto L4f
            java.util.Set r0 = (java.util.Set) r0
            goto L50
        L4f:
            r0 = r4
        L50:
            if (r0 == 0) goto L5c
            N0.e r1 = r8.B()
            r0.add(r1)
            r8.v()
        L5c:
            boolean r1 = r8.C(r9)
            java.lang.Object r5 = r8.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L6a
            if (r5 != r6) goto L72
        L6a:
            androidx.compose.ui.platform.d r5 = new androidx.compose.ui.platform.d
            r5.<init>(r9, r4)
            r8.t(r5)
        L72:
            oi.p r5 = (p308oi.p) r5
            p506z0.V.g(r3, r5, r8)
            boolean r1 = r8.C(r9)
            java.lang.Object r5 = r8.A()
            if (r1 != 0) goto L83
            if (r5 != r6) goto L8b
        L83:
            androidx.compose.ui.platform.e r5 = new androidx.compose.ui.platform.e
            r5.<init>(r9, r4)
            r8.t(r5)
        L8b:
            oi.p r5 = (p308oi.p) r5
            p506z0.V.g(r3, r5, r8)
            z0.E1 r1 = N0.m.f12656a
            z0.P0 r0 = r1.b(r0)
            androidx.compose.ui.platform.f r1 = new androidx.compose.ui.platform.f
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r7 = r7.f30165b
            r1.<init>(r9, r7)
            r7 = -280240369(0xffffffffef4bdf0f, float:-6.309512E28)
            H0.h r7 = H0.i.c(r7, r2, r1, r8)
            r9 = 56
            p506z0.F.a(r0, r7, r8, r9)
            goto Lad
        Laa:
            r8.I()
        Lad:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
