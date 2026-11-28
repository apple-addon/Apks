package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17759n0 extends AbstractC17755l0<C17757m0, C17757m0> {
    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: a */
    public final void mo22904a(int i10, int i11, Object obj) {
        ((C17757m0) obj).m22925b((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: b */
    public final void mo22905b(int i10, long j10, Object obj) {
        ((C17757m0) obj).m22925b((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: c */
    public final void mo22906c(C17757m0 c17757m0, int i10, C17757m0 c17757m1) {
        c17757m0.m22925b((i10 << 3) | 3, c17757m1);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: d */
    public final void mo22907d(C17757m0 c17757m0, int i10, AbstractC17746h abstractC17746h) {
        c17757m0.m22925b((i10 << 3) | 2, abstractC17746h);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: e */
    public final void mo22908e(int i10, long j10, Object obj) {
        ((C17757m0) obj).m22925b(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: f */
    public final C17757m0 mo22909f(Object obj) {
        AbstractC17774w abstractC17774w = (AbstractC17774w) obj;
        C17757m0 c17757m0 = abstractC17774w.unknownFields;
        if (c17757m0 != C17757m0.f56967f) {
            return c17757m0;
        }
        C17757m0 c17757m1 = new C17757m0();
        abstractC17774w.unknownFields = c17757m1;
        return c17757m1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: g */
    public final C17757m0 mo22910g(Object obj) {
        return ((AbstractC17774w) obj).unknownFields;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: h */
    public final int mo22911h(C17757m0 c17757m0) {
        return c17757m0.m22924a();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: i */
    public final int mo22912i(C17757m0 c17757m0) {
        C17757m0 c17757m1 = c17757m0;
        int i10 = c17757m1.f56971d;
        if (i10 != -1) {
            return i10;
        }
        int iM22857h1 = 0;
        for (int i11 = 0; i11 < c17757m1.f56968a; i11++) {
            int i12 = c17757m1.f56969b[i11] >>> 3;
            iM22857h1 += AbstractC17752k.m22857h1(3, (AbstractC17746h) c17757m1.f56970c[i11]) + AbstractC17752k.m22866r1(2, i12) + (AbstractC17752k.m22865q1(1) * 2);
        }
        c17757m1.f56971d = iM22857h1;
        return iM22857h1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: j */
    public final void mo22913j(Object obj) {
        ((AbstractC17774w) obj).unknownFields.f56972e = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: k */
    public final C17757m0 mo22914k(Object obj, Object obj2) {
        C17757m0 c17757m0 = (C17757m0) obj;
        C17757m0 c17757m1 = (C17757m0) obj2;
        if (c17757m1.equals(C17757m0.f56967f)) {
            return c17757m0;
        }
        int i10 = c17757m0.f56968a + c17757m1.f56968a;
        int[] iArrCopyOf = Arrays.copyOf(c17757m0.f56969b, i10);
        System.arraycopy(c17757m1.f56969b, 0, iArrCopyOf, c17757m0.f56968a, c17757m1.f56968a);
        Object[] objArrCopyOf = Arrays.copyOf(c17757m0.f56970c, i10);
        System.arraycopy(c17757m1.f56970c, 0, objArrCopyOf, c17757m0.f56968a, c17757m1.f56968a);
        return new C17757m0(i10, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: m */
    public final C17757m0 mo22916m() {
        return new C17757m0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: n */
    public final void mo22917n(Object obj, C17757m0 c17757m0) {
        ((AbstractC17774w) obj).unknownFields = c17757m0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: o */
    public final void mo22918o(AbstractC17774w abstractC17774w, Object obj) {
        abstractC17774w.unknownFields = (C17757m0) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: p */
    public final C17757m0 mo22919p(Object obj) {
        C17757m0 c17757m0 = (C17757m0) obj;
        c17757m0.f56972e = false;
        return c17757m0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: q */
    public final void mo22920q(C17757m0 c17757m0, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        C17757m0 c17757m1 = c17757m0;
        c17757m1.getClass();
        C17754l c17754l = (C17754l) interfaceC17771t0;
        c17754l.getClass();
        if (InterfaceC17771t0.a.ASCENDING == InterfaceC17771t0.a.DESCENDING) {
            for (int i10 = c17757m1.f56968a - 1; i10 >= 0; i10--) {
                c17754l.m22897l(c17757m1.f56969b[i10] >>> 3, c17757m1.f56970c[i10]);
            }
            return;
        }
        for (int i11 = 0; i11 < c17757m1.f56968a; i11++) {
            c17754l.m22897l(c17757m1.f56969b[i11] >>> 3, c17757m1.f56970c[i11]);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17755l0
    /* JADX INFO: renamed from: r */
    public final void mo22921r(C17757m0 c17757m0, InterfaceC17771t0 interfaceC17771t0) throws IOException {
        c17757m0.m22926c(interfaceC17771t0);
    }
}
