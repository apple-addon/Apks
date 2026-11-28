package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends m0<n0, n0> {
    @Override // androidx.glance.appwidget.protobuf.m0
    public final void a(int i10, int i11, Object obj) {
        ((n0) obj).c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void b(int i10, long j10, Object obj) {
        ((n0) obj).c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void c(n0 n0Var, int i10, n0 n0Var2) {
        n0Var.c((i10 << 3) | 3, n0Var2);
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void d(n0 n0Var, int i10, AbstractC2886i abstractC2886i) {
        n0Var.c((i10 << 3) | 2, abstractC2886i);
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void e(int i10, long j10, Object obj) {
        ((n0) obj).c(i10 << 3, Long.valueOf(j10));
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final n0 f(Object obj) {
        AbstractC2900x abstractC2900x = (AbstractC2900x) obj;
        n0 n0Var = abstractC2900x.unknownFields;
        if (n0Var != n0.f31348f) {
            return n0Var;
        }
        n0 n0Var2 = new n0();
        abstractC2900x.unknownFields = n0Var2;
        return n0Var2;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final n0 g(Object obj) {
        return ((AbstractC2900x) obj).unknownFields;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final int h(n0 n0Var) {
        return n0Var.b();
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final int i(n0 n0Var) {
        n0 n0Var2 = n0Var;
        int i10 = n0Var2.f31352d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < n0Var2.f31349a; i11++) {
            int i12 = n0Var2.f31350b[i11] >>> 3;
            iB += AbstractC2889l.b(3, (AbstractC2886i) n0Var2.f31351c[i11]) + AbstractC2889l.i(i12) + AbstractC2889l.h(2) + (AbstractC2889l.h(1) * 2);
        }
        n0Var2.f31352d = iB;
        return iB;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void j(Object obj) {
        n0 n0Var = ((AbstractC2900x) obj).unknownFields;
        if (n0Var.f31353e) {
            n0Var.f31353e = false;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.glance.appwidget.protobuf.m0
    public final n0 k(Object obj, Object obj2) {
        n0 n0Var = (n0) obj;
        n0 n0Var2 = (n0) obj2;
        n0 n0Var3 = n0.f31348f;
        if (n0Var3.equals(n0Var2)) {
            return n0Var;
        }
        if (n0Var3.equals(n0Var)) {
            int i10 = n0Var.f31349a + n0Var2.f31349a;
            int[] iArrCopyOf = Arrays.copyOf(n0Var.f31350b, i10);
            System.arraycopy(n0Var2.f31350b, 0, iArrCopyOf, n0Var.f31349a, n0Var2.f31349a);
            Object[] objArrCopyOf = Arrays.copyOf(n0Var.f31351c, i10);
            System.arraycopy(n0Var2.f31351c, 0, objArrCopyOf, n0Var.f31349a, n0Var2.f31349a);
            return new n0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        n0Var.getClass();
        if (n0Var2.equals(n0Var3)) {
            return n0Var;
        }
        if (!n0Var.f31353e) {
            throw new UnsupportedOperationException();
        }
        int i11 = n0Var.f31349a + n0Var2.f31349a;
        n0Var.a(i11);
        System.arraycopy(n0Var2.f31350b, 0, n0Var.f31350b, n0Var.f31349a, n0Var2.f31349a);
        System.arraycopy(n0Var2.f31351c, 0, n0Var.f31351c, n0Var.f31349a, n0Var2.f31349a);
        n0Var.f31349a = i11;
        return n0Var;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final n0 m() {
        return new n0();
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void n(Object obj, n0 n0Var) {
        ((AbstractC2900x) obj).unknownFields = n0Var;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void o(Object obj, n0 n0Var) {
        ((AbstractC2900x) obj).unknownFields = n0Var;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final n0 p(Object obj) {
        n0 n0Var = (n0) obj;
        if (n0Var.f31353e) {
            n0Var.f31353e = false;
        }
        return n0Var;
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void q(n0 n0Var, t0 t0Var) throws IOException {
        n0 n0Var2 = n0Var;
        n0Var2.getClass();
        C2890m c2890m = (C2890m) t0Var;
        c2890m.getClass();
        if (t0.a.ASCENDING == t0.a.DESCENDING) {
            for (int i10 = n0Var2.f31349a - 1; i10 >= 0; i10--) {
                c2890m.c(n0Var2.f31350b[i10] >>> 3, n0Var2.f31351c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < n0Var2.f31349a; i11++) {
            c2890m.c(n0Var2.f31350b[i11] >>> 3, n0Var2.f31351c[i11]);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.m0
    public final void r(n0 n0Var, t0 t0Var) throws IOException {
        n0Var.d(t0Var);
    }
}
