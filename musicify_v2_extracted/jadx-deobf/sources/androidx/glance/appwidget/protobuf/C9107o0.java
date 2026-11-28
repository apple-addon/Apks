package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9107o0 extends AbstractC9103m0<C9105n0, C9105n0> {
    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: a */
    public final void mo12655a(int i10, int i11, Object obj) {
        ((C9105n0) obj).m12677c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: b */
    public final void mo12656b(int i10, long j10, Object obj) {
        ((C9105n0) obj).m12677c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: c */
    public final void mo12657c(C9105n0 c9105n0, int i10, C9105n0 c9105n1) {
        c9105n0.m12677c((i10 << 3) | 3, c9105n1);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: d */
    public final void mo12658d(C9105n0 c9105n0, int i10, AbstractC9094i abstractC9094i) {
        c9105n0.m12677c((i10 << 3) | 2, abstractC9094i);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: e */
    public final void mo12659e(int i10, long j10, Object obj) {
        ((C9105n0) obj).m12677c(i10 << 3, Long.valueOf(j10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: f */
    public final C9105n0 mo12660f(Object obj) {
        AbstractC9121x abstractC9121x = (AbstractC9121x) obj;
        C9105n0 c9105n0 = abstractC9121x.unknownFields;
        if (c9105n0 != C9105n0.f31813f) {
            return c9105n0;
        }
        C9105n0 c9105n1 = new C9105n0();
        abstractC9121x.unknownFields = c9105n1;
        return c9105n1;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: g */
    public final C9105n0 mo12661g(Object obj) {
        return ((AbstractC9121x) obj).unknownFields;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: h */
    public final int mo12662h(C9105n0 c9105n0) {
        return c9105n0.m12676b();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: i */
    public final int mo12663i(C9105n0 c9105n0) {
        C9105n0 c9105n1 = c9105n0;
        int i10 = c9105n1.f31817d;
        if (i10 != -1) {
            return i10;
        }
        int iM12615b = 0;
        for (int i11 = 0; i11 < c9105n1.f31814a; i11++) {
            int i12 = c9105n1.f31815b[i11] >>> 3;
            iM12615b += AbstractC9100l.m12615b(3, (AbstractC9094i) c9105n1.f31816c[i11]) + AbstractC9100l.m12622i(i12) + AbstractC9100l.m12621h(2) + (AbstractC9100l.m12621h(1) * 2);
        }
        c9105n1.f31817d = iM12615b;
        return iM12615b;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: j */
    public final void mo12664j(Object obj) {
        C9105n0 c9105n0 = ((AbstractC9121x) obj).unknownFields;
        if (c9105n0.f31818e) {
            c9105n0.f31818e = false;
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
    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: k */
    public final C9105n0 mo12665k(Object obj, Object obj2) {
        C9105n0 c9105n0 = (C9105n0) obj;
        C9105n0 c9105n1 = (C9105n0) obj2;
        C9105n0 c9105n2 = C9105n0.f31813f;
        if (c9105n2.equals(c9105n1)) {
            return c9105n0;
        }
        if (c9105n2.equals(c9105n0)) {
            int i10 = c9105n0.f31814a + c9105n1.f31814a;
            int[] iArrCopyOf = Arrays.copyOf(c9105n0.f31815b, i10);
            System.arraycopy(c9105n1.f31815b, 0, iArrCopyOf, c9105n0.f31814a, c9105n1.f31814a);
            Object[] objArrCopyOf = Arrays.copyOf(c9105n0.f31816c, i10);
            System.arraycopy(c9105n1.f31816c, 0, objArrCopyOf, c9105n0.f31814a, c9105n1.f31814a);
            return new C9105n0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        c9105n0.getClass();
        if (c9105n1.equals(c9105n2)) {
            return c9105n0;
        }
        if (!c9105n0.f31818e) {
            throw new UnsupportedOperationException();
        }
        int i11 = c9105n0.f31814a + c9105n1.f31814a;
        c9105n0.m12675a(i11);
        System.arraycopy(c9105n1.f31815b, 0, c9105n0.f31815b, c9105n0.f31814a, c9105n1.f31814a);
        System.arraycopy(c9105n1.f31816c, 0, c9105n0.f31816c, c9105n0.f31814a, c9105n1.f31814a);
        c9105n0.f31814a = i11;
        return c9105n0;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: m */
    public final C9105n0 mo12667m() {
        return new C9105n0();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: n */
    public final void mo12668n(Object obj, C9105n0 c9105n0) {
        ((AbstractC9121x) obj).unknownFields = c9105n0;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: o */
    public final void mo12669o(Object obj, C9105n0 c9105n0) {
        ((AbstractC9121x) obj).unknownFields = c9105n0;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: p */
    public final C9105n0 mo12670p(Object obj) {
        C9105n0 c9105n0 = (C9105n0) obj;
        if (c9105n0.f31818e) {
            c9105n0.f31818e = false;
        }
        return c9105n0;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: q */
    public final void mo12671q(C9105n0 c9105n0, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        C9105n0 c9105n1 = c9105n0;
        c9105n1.getClass();
        C9102m c9102m = (C9102m) interfaceC9117t0;
        c9102m.getClass();
        if (InterfaceC9117t0.a.ASCENDING == InterfaceC9117t0.a.DESCENDING) {
            for (int i10 = c9105n1.f31814a - 1; i10 >= 0; i10--) {
                c9102m.m12654c(c9105n1.f31815b[i10] >>> 3, c9105n1.f31816c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < c9105n1.f31814a; i11++) {
            c9102m.m12654c(c9105n1.f31815b[i11] >>> 3, c9105n1.f31816c[i11]);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9103m0
    /* JADX INFO: renamed from: r */
    public final void mo12672r(C9105n0 c9105n0, InterfaceC9117t0 interfaceC9117t0) throws IOException {
        c9105n0.m12678d(interfaceC9117t0);
    }
}
