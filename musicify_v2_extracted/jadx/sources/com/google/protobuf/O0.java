package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends L0<N0, N0> {
    @Override // com.google.protobuf.L0
    public final void a(int i10, int i11, Object obj) {
        ((N0) obj).c((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.protobuf.L0
    public final void b(int i10, long j10, Object obj) {
        ((N0) obj).c((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.L0
    public final void c(N0 n10, int i10, N0 n11) {
        n10.c((i10 << 3) | 3, n11);
    }

    @Override // com.google.protobuf.L0
    public final void d(N0 n10, int i10, AbstractC4890h abstractC4890h) {
        n10.c((i10 << 3) | 2, abstractC4890h);
    }

    @Override // com.google.protobuf.L0
    public final void e(int i10, long j10, Object obj) {
        ((N0) obj).c(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.protobuf.L0
    public final N0 f(Object obj) {
        H h3 = (H) obj;
        N0 n10 = h3.f55698b;
        if (n10 != N0.f55791f) {
            return n10;
        }
        N0 n11 = new N0();
        h3.f55698b = n11;
        return n11;
    }

    @Override // com.google.protobuf.L0
    public final N0 g(Object obj) {
        return ((H) obj).f55698b;
    }

    @Override // com.google.protobuf.L0
    public final int h(N0 n10) {
        return n10.b();
    }

    @Override // com.google.protobuf.L0
    public final int i(N0 n10) {
        N0 n11 = n10;
        int i10 = n11.f55795d;
        if (i10 != -1) {
            return i10;
        }
        int iC = 0;
        for (int i11 = 0; i11 < n11.f55792a; i11++) {
            int i12 = n11.f55793b[i11] >>> 3;
            iC += AbstractC4896k.c(3, (AbstractC4890h) n11.f55794c[i11]) + AbstractC4896k.r(2, i12) + (AbstractC4896k.q(1) * 2);
        }
        n11.f55795d = iC;
        return iC;
    }

    @Override // com.google.protobuf.L0
    public final void j(Object obj) {
        ((H) obj).f55698b.f55796e = false;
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
    @Override // com.google.protobuf.L0
    public final N0 k(N0 n10, N0 n11) {
        N0 n12 = n10;
        N0 n13 = n11;
        N0 n14 = N0.f55791f;
        if (n14.equals(n13)) {
            return n12;
        }
        if (n14.equals(n12)) {
            int i10 = n12.f55792a + n13.f55792a;
            int[] iArrCopyOf = Arrays.copyOf(n12.f55793b, i10);
            System.arraycopy(n13.f55793b, 0, iArrCopyOf, n12.f55792a, n13.f55792a);
            Object[] objArrCopyOf = Arrays.copyOf(n12.f55794c, i10);
            System.arraycopy(n13.f55794c, 0, objArrCopyOf, n12.f55792a, n13.f55792a);
            return new N0(i10, iArrCopyOf, objArrCopyOf, true);
        }
        n12.getClass();
        if (n13.equals(n14)) {
            return n12;
        }
        if (!n12.f55796e) {
            throw new UnsupportedOperationException();
        }
        int i11 = n12.f55792a + n13.f55792a;
        n12.a(i11);
        System.arraycopy(n13.f55793b, 0, n12.f55793b, n12.f55792a, n13.f55792a);
        System.arraycopy(n13.f55794c, 0, n12.f55794c, n12.f55792a, n13.f55792a);
        n12.f55792a = i11;
        return n12;
    }

    @Override // com.google.protobuf.L0
    public final N0 m() {
        return new N0();
    }

    @Override // com.google.protobuf.L0
    public final void n(Object obj, N0 n10) {
        ((H) obj).f55698b = n10;
    }

    @Override // com.google.protobuf.L0
    public final void o(Object obj, N0 n10) {
        ((H) obj).f55698b = n10;
    }

    @Override // com.google.protobuf.L0
    public final boolean p(y0 y0Var) {
        return false;
    }

    @Override // com.google.protobuf.L0
    public final N0 q(N0 n10) {
        N0 n11 = n10;
        n11.f55796e = false;
        return n11;
    }

    @Override // com.google.protobuf.L0
    public final void r(N0 n10, U0 u9) throws IOException {
        N0 n11 = n10;
        n11.getClass();
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        if (U0.a.ASCENDING == U0.a.DESCENDING) {
            for (int i10 = n11.f55792a - 1; i10 >= 0; i10--) {
                c4898l.o(n11.f55793b[i10] >>> 3, n11.f55794c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < n11.f55792a; i11++) {
            c4898l.o(n11.f55793b[i11] >>> 3, n11.f55794c[i11]);
        }
    }

    @Override // com.google.protobuf.L0
    public final void s(N0 n10, U0 u9) throws IOException {
        n10.d(u9);
    }
}
