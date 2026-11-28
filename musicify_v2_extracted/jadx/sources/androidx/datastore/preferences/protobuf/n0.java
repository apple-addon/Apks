package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends l0<m0, m0> {
    @Override // androidx.datastore.preferences.protobuf.l0
    public final void a(int i10, int i11, Object obj) {
        ((m0) obj).c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void b(int i10, long j10, Object obj) {
        ((m0) obj).c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void c(m0 m0Var, int i10, m0 m0Var2) {
        m0Var.c((i10 << 3) | 3, m0Var2);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void d(m0 m0Var, int i10, AbstractC2835h abstractC2835h) {
        m0Var.c((i10 << 3) | 2, abstractC2835h);
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void e(int i10, long j10, Object obj) {
        ((m0) obj).c(i10 << 3, Long.valueOf(j10));
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final m0 f(Object obj) {
        AbstractC2849w abstractC2849w = (AbstractC2849w) obj;
        m0 m0Var = abstractC2849w.unknownFields;
        if (m0Var != m0.f30728f) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        abstractC2849w.unknownFields = m0Var2;
        return m0Var2;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final m0 g(Object obj) {
        return ((AbstractC2849w) obj).unknownFields;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final int h(m0 m0Var) {
        return m0Var.b();
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final int i(m0 m0Var) {
        m0 m0Var2 = m0Var;
        int i10 = m0Var2.f30732d;
        if (i10 != -1) {
            return i10;
        }
        int iB = 0;
        for (int i11 = 0; i11 < m0Var2.f30729a; i11++) {
            int i12 = m0Var2.f30730b[i11] >>> 3;
            iB += AbstractC2838k.b(3, (AbstractC2835h) m0Var2.f30731c[i11]) + AbstractC2838k.i(i12) + AbstractC2838k.h(2) + (AbstractC2838k.h(1) * 2);
        }
        m0Var2.f30732d = iB;
        return iB;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void j(Object obj) {
        m0 m0Var = ((AbstractC2849w) obj).unknownFields;
        if (m0Var.f30733e) {
            m0Var.f30733e = false;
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
    @Override // androidx.datastore.preferences.protobuf.l0
    public final m0 k(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        m0 m0Var2 = (m0) obj2;
        m0 m0Var3 = m0.f30728f;
        if (m0Var3.equals(m0Var2)) {
            return m0Var;
        }
        if (m0Var3.equals(m0Var)) {
            int i10 = m0Var.f30729a + m0Var2.f30729a;
            int[] iArrCopyOf = Arrays.copyOf(m0Var.f30730b, i10);
            System.arraycopy(m0Var2.f30730b, 0, iArrCopyOf, m0Var.f30729a, m0Var2.f30729a);
            Object[] objArrCopyOf = Arrays.copyOf(m0Var.f30731c, i10);
            System.arraycopy(m0Var2.f30731c, 0, objArrCopyOf, m0Var.f30729a, m0Var2.f30729a);
            return new m0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        m0Var.getClass();
        if (m0Var2.equals(m0Var3)) {
            return m0Var;
        }
        if (!m0Var.f30733e) {
            throw new UnsupportedOperationException();
        }
        int i11 = m0Var.f30729a + m0Var2.f30729a;
        m0Var.a(i11);
        System.arraycopy(m0Var2.f30730b, 0, m0Var.f30730b, m0Var.f30729a, m0Var2.f30729a);
        System.arraycopy(m0Var2.f30731c, 0, m0Var.f30731c, m0Var.f30729a, m0Var2.f30729a);
        m0Var.f30729a = i11;
        return m0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final m0 m() {
        return new m0();
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void n(Object obj, m0 m0Var) {
        ((AbstractC2849w) obj).unknownFields = m0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void o(Object obj, m0 m0Var) {
        ((AbstractC2849w) obj).unknownFields = m0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final m0 p(Object obj) {
        m0 m0Var = (m0) obj;
        if (m0Var.f30733e) {
            m0Var.f30733e = false;
        }
        return m0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void q(m0 m0Var, s0 s0Var) throws IOException {
        m0 m0Var2 = m0Var;
        m0Var2.getClass();
        C2839l c2839l = (C2839l) s0Var;
        c2839l.getClass();
        if (s0.a.ASCENDING == s0.a.DESCENDING) {
            for (int i10 = m0Var2.f30729a - 1; i10 >= 0; i10--) {
                c2839l.c(m0Var2.f30730b[i10] >>> 3, m0Var2.f30731c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < m0Var2.f30729a; i11++) {
            c2839l.c(m0Var2.f30730b[i11] >>> 3, m0Var2.f30731c[i11]);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void r(m0 m0Var, s0 s0Var) throws IOException {
        m0Var.d(s0Var);
    }
}
