package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17958O0 extends AbstractC17952L0<C17956N0, C17956N0> {
    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: a */
    public final void mo23292a(int i10, int i11, Object obj) {
        ((C17956N0) obj).m23331c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: b */
    public final void mo23293b(int i10, long j10, Object obj) {
        ((C17956N0) obj).m23331c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: c */
    public final void mo23294c(C17956N0 c17956n0, int i10, C17956N0 c17956n1) {
        c17956n0.m23331c((i10 << 3) | 3, c17956n1);
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: d */
    public final void mo23295d(C17956N0 c17956n0, int i10, AbstractC17989h abstractC17989h) {
        c17956n0.m23331c((i10 << 3) | 2, abstractC17989h);
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: e */
    public final void mo23296e(int i10, long j10, Object obj) {
        ((C17956N0) obj).m23331c(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: f */
    public final C17956N0 mo23297f(Object obj) {
        AbstractC17943H abstractC17943H = (AbstractC17943H) obj;
        C17956N0 c17956n0 = abstractC17943H.f57175b;
        if (c17956n0 != C17956N0.f57269f) {
            return c17956n0;
        }
        C17956N0 c17956n1 = new C17956N0();
        abstractC17943H.f57175b = c17956n1;
        return c17956n1;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: g */
    public final C17956N0 mo23298g(Object obj) {
        return ((AbstractC17943H) obj).f57175b;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: h */
    public final int mo23299h(C17956N0 c17956n0) {
        return c17956n0.m23330b();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: i */
    public final int mo23300i(C17956N0 c17956n0) {
        C17956N0 c17956n1 = c17956n0;
        int i10 = c17956n1.f57273d;
        if (i10 != -1) {
            return i10;
        }
        int iM23560c = 0;
        for (int i11 = 0; i11 < c17956n1.f57270a; i11++) {
            int i12 = c17956n1.f57271b[i11] >>> 3;
            iM23560c += AbstractC17995k.m23560c(3, (AbstractC17989h) c17956n1.f57272c[i11]) + AbstractC17995k.m23575r(2, i12) + (AbstractC17995k.m23574q(1) * 2);
        }
        c17956n1.f57273d = iM23560c;
        return iM23560c;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: j */
    public final void mo23301j(Object obj) {
        ((AbstractC17943H) obj).f57175b.f57274e = false;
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
    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: k */
    public final C17956N0 mo23302k(C17956N0 c17956n0, C17956N0 c17956n1) {
        C17956N0 c17956n2 = c17956n0;
        C17956N0 c17956n3 = c17956n1;
        C17956N0 c17956n4 = C17956N0.f57269f;
        if (c17956n4.equals(c17956n3)) {
            return c17956n2;
        }
        if (c17956n4.equals(c17956n2)) {
            int i10 = c17956n2.f57270a + c17956n3.f57270a;
            int[] iArrCopyOf = Arrays.copyOf(c17956n2.f57271b, i10);
            System.arraycopy(c17956n3.f57271b, 0, iArrCopyOf, c17956n2.f57270a, c17956n3.f57270a);
            Object[] objArrCopyOf = Arrays.copyOf(c17956n2.f57272c, i10);
            System.arraycopy(c17956n3.f57272c, 0, objArrCopyOf, c17956n2.f57270a, c17956n3.f57270a);
            return new C17956N0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        c17956n2.getClass();
        if (c17956n3.equals(c17956n4)) {
            return c17956n2;
        }
        if (!c17956n2.f57274e) {
            throw new UnsupportedOperationException();
        }
        int i11 = c17956n2.f57270a + c17956n3.f57270a;
        c17956n2.m23329a(i11);
        System.arraycopy(c17956n3.f57271b, 0, c17956n2.f57271b, c17956n2.f57270a, c17956n3.f57270a);
        System.arraycopy(c17956n3.f57272c, 0, c17956n2.f57272c, c17956n2.f57270a, c17956n3.f57270a);
        c17956n2.f57270a = i11;
        return c17956n2;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: m */
    public final C17956N0 mo23304m() {
        return new C17956N0();
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: n */
    public final void mo23305n(Object obj, C17956N0 c17956n0) {
        ((AbstractC17943H) obj).f57175b = c17956n0;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: o */
    public final void mo23306o(Object obj, C17956N0 c17956n0) {
        ((AbstractC17943H) obj).f57175b = c17956n0;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: p */
    public final boolean mo23307p(InterfaceC18024y0 interfaceC18024y0) {
        return false;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: q */
    public final C17956N0 mo23308q(C17956N0 c17956n0) {
        C17956N0 c17956n1 = c17956n0;
        c17956n1.f57274e = false;
        return c17956n1;
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: r */
    public final void mo23309r(C17956N0 c17956n0, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        C17956N0 c17956n1 = c17956n0;
        c17956n1.getClass();
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        if (InterfaceC17969U0.a.ASCENDING == InterfaceC17969U0.a.DESCENDING) {
            for (int i10 = c17956n1.f57270a - 1; i10 >= 0; i10--) {
                c17997l.m23642o(c17956n1.f57271b[i10] >>> 3, c17956n1.f57272c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < c17956n1.f57270a; i11++) {
            c17997l.m23642o(c17956n1.f57271b[i11] >>> 3, c17956n1.f57272c[i11]);
        }
    }

    @Override // com.google.protobuf.AbstractC17952L0
    /* JADX INFO: renamed from: s */
    public final void mo23310s(C17956N0 c17956n0, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        c17956n0.m23332d(interfaceC17969U0);
    }
}
