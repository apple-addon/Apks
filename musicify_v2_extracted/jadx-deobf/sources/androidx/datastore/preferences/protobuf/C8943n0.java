package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8943n0 extends AbstractC8939l0<C8941m0, C8941m0> {
    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: a */
    public final void mo11979a(int i10, int i11, Object obj) {
        ((C8941m0) obj).m12001c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: b */
    public final void mo11980b(int i10, long j10, Object obj) {
        ((C8941m0) obj).m12001c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: c */
    public final void mo11981c(C8941m0 c8941m0, int i10, C8941m0 c8941m1) {
        c8941m0.m12001c((i10 << 3) | 3, c8941m1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: d */
    public final void mo11982d(C8941m0 c8941m0, int i10, AbstractC8930h abstractC8930h) {
        c8941m0.m12001c((i10 << 3) | 2, abstractC8930h);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: e */
    public final void mo11983e(int i10, long j10, Object obj) {
        ((C8941m0) obj).m12001c(i10 << 3, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: f */
    public final C8941m0 mo11984f(Object obj) {
        AbstractC8957w abstractC8957w = (AbstractC8957w) obj;
        C8941m0 c8941m0 = abstractC8957w.unknownFields;
        if (c8941m0 != C8941m0.f31184f) {
            return c8941m0;
        }
        C8941m0 c8941m1 = new C8941m0();
        abstractC8957w.unknownFields = c8941m1;
        return c8941m1;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: g */
    public final C8941m0 mo11985g(Object obj) {
        return ((AbstractC8957w) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: h */
    public final int mo11986h(C8941m0 c8941m0) {
        return c8941m0.m12000b();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: i */
    public final int mo11987i(C8941m0 c8941m0) {
        C8941m0 c8941m1 = c8941m0;
        int i10 = c8941m1.f31188d;
        if (i10 != -1) {
            return i10;
        }
        int iM11935b = 0;
        for (int i11 = 0; i11 < c8941m1.f31185a; i11++) {
            int i12 = c8941m1.f31186b[i11] >>> 3;
            iM11935b += AbstractC8936k.m11935b(3, (AbstractC8930h) c8941m1.f31187c[i11]) + AbstractC8936k.m11942i(i12) + AbstractC8936k.m11941h(2) + (AbstractC8936k.m11941h(1) * 2);
        }
        c8941m1.f31188d = iM11935b;
        return iM11935b;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: j */
    public final void mo11988j(Object obj) {
        C8941m0 c8941m0 = ((AbstractC8957w) obj).unknownFields;
        if (c8941m0.f31189e) {
            c8941m0.f31189e = false;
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
    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: k */
    public final C8941m0 mo11989k(Object obj, Object obj2) {
        C8941m0 c8941m0 = (C8941m0) obj;
        C8941m0 c8941m1 = (C8941m0) obj2;
        C8941m0 c8941m2 = C8941m0.f31184f;
        if (c8941m2.equals(c8941m1)) {
            return c8941m0;
        }
        if (c8941m2.equals(c8941m0)) {
            int i10 = c8941m0.f31185a + c8941m1.f31185a;
            int[] iArrCopyOf = Arrays.copyOf(c8941m0.f31186b, i10);
            System.arraycopy(c8941m1.f31186b, 0, iArrCopyOf, c8941m0.f31185a, c8941m1.f31185a);
            Object[] objArrCopyOf = Arrays.copyOf(c8941m0.f31187c, i10);
            System.arraycopy(c8941m1.f31187c, 0, objArrCopyOf, c8941m0.f31185a, c8941m1.f31185a);
            return new C8941m0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        c8941m0.getClass();
        if (c8941m1.equals(c8941m2)) {
            return c8941m0;
        }
        if (!c8941m0.f31189e) {
            throw new UnsupportedOperationException();
        }
        int i11 = c8941m0.f31185a + c8941m1.f31185a;
        c8941m0.m11999a(i11);
        System.arraycopy(c8941m1.f31186b, 0, c8941m0.f31186b, c8941m0.f31185a, c8941m1.f31185a);
        System.arraycopy(c8941m1.f31187c, 0, c8941m0.f31187c, c8941m0.f31185a, c8941m1.f31185a);
        c8941m0.f31185a = i11;
        return c8941m0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: m */
    public final C8941m0 mo11991m() {
        return new C8941m0();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: n */
    public final void mo11992n(Object obj, C8941m0 c8941m0) {
        ((AbstractC8957w) obj).unknownFields = c8941m0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: o */
    public final void mo11993o(Object obj, C8941m0 c8941m0) {
        ((AbstractC8957w) obj).unknownFields = c8941m0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: p */
    public final C8941m0 mo11994p(Object obj) {
        C8941m0 c8941m0 = (C8941m0) obj;
        if (c8941m0.f31189e) {
            c8941m0.f31189e = false;
        }
        return c8941m0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: q */
    public final void mo11995q(C8941m0 c8941m0, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        C8941m0 c8941m1 = c8941m0;
        c8941m1.getClass();
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        if (InterfaceC8953s0.a.ASCENDING == InterfaceC8953s0.a.DESCENDING) {
            for (int i10 = c8941m1.f31185a - 1; i10 >= 0; i10--) {
                c8938l.m11978c(c8941m1.f31186b[i10] >>> 3, c8941m1.f31187c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < c8941m1.f31185a; i11++) {
            c8938l.m11978c(c8941m1.f31186b[i11] >>> 3, c8941m1.f31187c[i11]);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8939l0
    /* JADX INFO: renamed from: r */
    public final void mo11996r(C8941m0 c8941m0, InterfaceC8953s0 interfaceC8953s0) throws IOException {
        c8941m0.m12002d(interfaceC8953s0);
    }
}
