package p040bg;

import com.google.crypto.tink.shaded.protobuf.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<PrimitiveT, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p040bg.f<KeyProtoT> f36122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<PrimitiveT> f36123b;

    public d(p040bg.f<KeyProtoT> r3, java.lang.Class<PrimitiveT> r4) {
            r2 = this;
            r2.<init>()
            java.util.Map<java.lang.Class<?>, bg.f$b<?, KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P>> r0 = r3.f36128b
            java.util.Set r0 = r0.keySet()
            boolean r0 = r0.contains(r4)
            if (r0 != 0) goto L2e
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L18
            goto L2e
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = r4.getName()
            java.lang.String r0 = "Given internalKeyMananger "
            java.lang.String r1 = " does not support primitive class "
            java.lang.String r3 = J4.C1480w1.d(r0, r3, r1, r4)
            r2.<init>(r3)
            throw r2
        L2e:
            r2.f36122a = r3
            r2.f36123b = r4
            return
    }

    public final p187ig.y a(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r4) throws java.security.GeneralSecurityException {
            r3 = this;
            bg.f<KeyProtoT extends com.google.crypto.tink.shaded.protobuf.P> r3 = r3.f36122a
            bg.f$a r0 = r3.c()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            com.google.crypto.tink.shaded.protobuf.P r4 = r0.b(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            r0.c(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            java.lang.Object r4 = r0.a(r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            com.google.crypto.tink.shaded.protobuf.P r4 = (com.google.crypto.tink.shaded.protobuf.P) r4     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y$b r0 = p187ig.y.x()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            java.lang.String r1 = r3.a()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            r0.h()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y r2 = (p187ig.y) r2     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            p187ig.y.q(r2, r1)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            com.google.crypto.tink.shaded.protobuf.h$f r4 = r4.toByteString()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            r0.h()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r1 = r0.f55534b     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y r1 = (p187ig.y) r1     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            p187ig.y.r(r1, r4)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y$c r3 = r3.d()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            r0.h()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r0.f55534b     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y r4 = (p187ig.y) r4     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            p187ig.y.s(r4, r3)     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            com.google.crypto.tink.shaded.protobuf.w r3 = r0.f()     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            ig.y r3 = (p187ig.y) r3     // Catch: com.google.crypto.tink.shaded.protobuf.C4874z -> L48
            return r3
        L48:
            r3 = move-exception
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException
            java.lang.String r0 = "Unexpected proto"
            r4.<init>(r0, r3)
            throw r4
    }
}
