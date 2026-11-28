package com.google.protobuf;

import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4876a.AbstractC0645a;
import com.google.protobuf.InterfaceC4895j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0<MType extends com.google.protobuf.AbstractC4876a, BType extends com.google.protobuf.AbstractC4876a.AbstractC0645a, IType extends com.google.protobuf.InterfaceC4895j0> implements com.google.protobuf.AbstractC4876a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.protobuf.AbstractC4876a.b f55632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BType f55633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MType f55634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f55635d;

    public C0(MType r2, com.google.protobuf.AbstractC4876a.b r3, boolean r4) {
            r1 = this;
            r1.<init>()
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r2.getClass()
            r1.f55634c = r2
            r1.f55632a = r3
            r1.f55635d = r4
            return
    }

    @Override // com.google.protobuf.AbstractC4876a.b
    public final void a() {
            r0 = this;
            r0.h()
            return
    }

    public final MType b() {
            r1 = this;
            r0 = 1
            r1.f55635d = r0
            com.google.protobuf.a r1 = r1.e()
            return r1
    }

    public final void c() {
            r1 = this;
            MType extends com.google.protobuf.a r0 = r1.f55634c
            if (r0 == 0) goto L9
            com.google.protobuf.d0 r0 = r0.getDefaultInstanceForType()
            goto Lf
        L9:
            BType extends com.google.protobuf.a$a r0 = r1.f55633b
            com.google.protobuf.d0 r0 = r0.getDefaultInstanceForType()
        Lf:
            com.google.protobuf.a r0 = (com.google.protobuf.AbstractC4876a) r0
            r1.f55634c = r0
            BType extends com.google.protobuf.a$a r0 = r1.f55633b
            if (r0 == 0) goto L1d
            r0.dispose()
            r0 = 0
            r1.f55633b = r0
        L1d:
            r1.h()
            r0 = 1
            r1.f55635d = r0
            return
    }

    public final BType d() {
            r2 = this;
            BType extends com.google.protobuf.a$a r0 = r2.f55633b
            if (r0 != 0) goto L18
            MType extends com.google.protobuf.a r0 = r2.f55634c
            com.google.protobuf.d0$a r0 = r0.newBuilderForType(r2)
            com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
            r2.f55633b = r0
            MType extends com.google.protobuf.a r1 = r2.f55634c
            r0.mergeFrom(r1)
            BType extends com.google.protobuf.a$a r0 = r2.f55633b
            r0.markClean()
        L18:
            BType extends com.google.protobuf.a$a r2 = r2.f55633b
            return r2
    }

    public final MType e() {
            r1 = this;
            MType extends com.google.protobuf.a r0 = r1.f55634c
            if (r0 != 0) goto Le
            BType extends com.google.protobuf.a$a r0 = r1.f55633b
            com.google.protobuf.d0 r0 = r0.buildPartial()
            com.google.protobuf.a r0 = (com.google.protobuf.AbstractC4876a) r0
            r1.f55634c = r0
        Le:
            MType extends com.google.protobuf.a r1 = r1.f55634c
            return r1
    }

    public final IType f() {
            r1 = this;
            BType extends com.google.protobuf.a$a r0 = r1.f55633b
            if (r0 == 0) goto L5
            return r0
        L5:
            MType extends com.google.protobuf.a r1 = r1.f55634c
            return r1
    }

    public final void g(com.google.protobuf.AbstractC4876a r3) {
            r2 = this;
            BType extends com.google.protobuf.a$a r0 = r2.f55633b
            if (r0 != 0) goto Lf
            MType extends com.google.protobuf.a r0 = r2.f55634c
            com.google.protobuf.d0 r1 = r0.getDefaultInstanceForType()
            if (r0 != r1) goto Lf
            r2.f55634c = r3
            goto L16
        Lf:
            com.google.protobuf.a$a r0 = r2.d()
            r0.mergeFrom(r3)
        L16:
            r2.h()
            return
    }

    public final void h() {
            r1 = this;
            BType extends com.google.protobuf.a$a r0 = r1.f55633b
            if (r0 == 0) goto L7
            r0 = 0
            r1.f55634c = r0
        L7:
            boolean r0 = r1.f55635d
            if (r0 == 0) goto L15
            com.google.protobuf.a$b r0 = r1.f55632a
            if (r0 == 0) goto L15
            r0.a()
            r0 = 0
            r1.f55635d = r0
        L15:
            return
    }

    public final void i(com.google.protobuf.AbstractC4876a r2) {
            r1 = this;
            java.nio.charset.Charset r0 = com.google.protobuf.K.f55772a
            r2.getClass()
            r1.f55634c = r2
            BType extends com.google.protobuf.a$a r2 = r1.f55633b
            if (r2 == 0) goto L11
            r2.dispose()
            r2 = 0
            r1.f55633b = r2
        L11:
            r1.h()
            return
    }
}
