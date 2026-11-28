package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements com.google.crypto.tink.shaded.protobuf.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.crypto.tink.shaded.protobuf.P f55425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f55426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object[] f55427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55428d;

    public d0(com.google.crypto.tink.shaded.protobuf.P r4, java.lang.String r5, java.lang.Object[] r6) {
            r3 = this;
            r3.<init>()
            r3.f55425a = r4
            r3.f55426b = r5
            r3.f55427c = r6
            r4 = 0
            char r4 = r5.charAt(r4)
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r4 >= r6) goto L16
            r3.f55428d = r4
            return
        L16:
            r4 = r4 & 8191(0x1fff, float:1.1478E-41)
            r0 = 1
            r1 = 13
        L1b:
            int r2 = r0 + 1
            char r0 = r5.charAt(r0)
            if (r0 < r6) goto L2b
            r0 = r0 & 8191(0x1fff, float:1.1478E-41)
            int r0 = r0 << r1
            r4 = r4 | r0
            int r1 = r1 + 13
            r0 = r2
            goto L1b
        L2b:
            int r5 = r0 << r1
            r4 = r4 | r5
            r3.f55428d = r4
            return
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final boolean a() {
            r1 = this;
            int r1 = r1.f55428d
            r0 = 2
            r1 = r1 & r0
            if (r1 != r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final com.google.crypto.tink.shaded.protobuf.P b() {
            r0 = this;
            com.google.crypto.tink.shaded.protobuf.P r0 = r0.f55425a
            return r0
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public final com.google.crypto.tink.shaded.protobuf.a0 c() {
            r1 = this;
            int r1 = r1.f55428d
            r0 = 1
            r1 = r1 & r0
            if (r1 != r0) goto L9
            com.google.crypto.tink.shaded.protobuf.a0 r1 = com.google.crypto.tink.shaded.protobuf.a0.PROTO2
            return r1
        L9:
            com.google.crypto.tink.shaded.protobuf.a0 r1 = com.google.crypto.tink.shaded.protobuf.a0.PROTO3
            return r1
    }
}
