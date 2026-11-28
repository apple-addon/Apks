package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends l0<m0, m0> {
    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void a(int i10, int i11, Object obj) {
        ((m0) obj).b((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void b(int i10, long j10, Object obj) {
        ((m0) obj).b((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void c(m0 m0Var, int i10, m0 m0Var2) {
        m0Var.b((i10 << 3) | 3, m0Var2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void d(m0 m0Var, int i10, AbstractC4857h abstractC4857h) {
        m0Var.b((i10 << 3) | 2, abstractC4857h);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void e(int i10, long j10, Object obj) {
        ((m0) obj).b(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 f(Object obj) {
        AbstractC4871w abstractC4871w = (AbstractC4871w) obj;
        m0 m0Var = abstractC4871w.unknownFields;
        if (m0Var != m0.f55493f) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        abstractC4871w.unknownFields = m0Var2;
        return m0Var2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 g(Object obj) {
        return ((AbstractC4871w) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final int h(m0 m0Var) {
        return m0Var.a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final int i(m0 m0Var) {
        m0 m0Var2 = m0Var;
        int i10 = m0Var2.f55497d;
        if (i10 != -1) {
            return i10;
        }
        int iH1 = 0;
        for (int i11 = 0; i11 < m0Var2.f55494a; i11++) {
            int i12 = m0Var2.f55495b[i11] >>> 3;
            iH1 += AbstractC4860k.h1(3, (AbstractC4857h) m0Var2.f55496c[i11]) + AbstractC4860k.r1(2, i12) + (AbstractC4860k.q1(1) * 2);
        }
        m0Var2.f55497d = iH1;
        return iH1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void j(Object obj) {
        ((AbstractC4871w) obj).unknownFields.f55498e = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 k(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        m0 m0Var2 = (m0) obj2;
        if (m0Var2.equals(m0.f55493f)) {
            return m0Var;
        }
        int i10 = m0Var.f55494a + m0Var2.f55494a;
        int[] iArrCopyOf = Arrays.copyOf(m0Var.f55495b, i10);
        System.arraycopy(m0Var2.f55495b, 0, iArrCopyOf, m0Var.f55494a, m0Var2.f55494a);
        Object[] objArrCopyOf = Arrays.copyOf(m0Var.f55496c, i10);
        System.arraycopy(m0Var2.f55496c, 0, objArrCopyOf, m0Var.f55494a, m0Var2.f55494a);
        return new m0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 m() {
        return new m0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void n(Object obj, m0 m0Var) {
        ((AbstractC4871w) obj).unknownFields = m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void o(AbstractC4871w abstractC4871w, Object obj) {
        abstractC4871w.unknownFields = (m0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final m0 p(Object obj) {
        m0 m0Var = (m0) obj;
        m0Var.f55498e = false;
        return m0Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void q(m0 m0Var, t0 t0Var) throws IOException {
        m0 m0Var2 = m0Var;
        m0Var2.getClass();
        C4861l c4861l = (C4861l) t0Var;
        c4861l.getClass();
        if (t0.a.ASCENDING == t0.a.DESCENDING) {
            for (int i10 = m0Var2.f55494a - 1; i10 >= 0; i10--) {
                c4861l.l(m0Var2.f55495b[i10] >>> 3, m0Var2.f55496c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < m0Var2.f55494a; i11++) {
            c4861l.l(m0Var2.f55495b[i11] >>> 3, m0Var2.f55496c[i11]);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l0
    public final void r(m0 m0Var, t0 t0Var) throws IOException {
        m0Var.c(t0Var);
    }
}
