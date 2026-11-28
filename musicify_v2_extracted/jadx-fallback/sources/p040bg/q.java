package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f36149a = 0;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset.forName(r0)
            return
    }

    public static p187ig.D a(p187ig.C r5) {
            ig.D$b r0 = p187ig.D.t()
            int r1 = r5.v()
            r0.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b
            ig.D r2 = (p187ig.D) r2
            p187ig.D.q(r2, r1)
            java.util.List r5 = r5.u()
            java.util.Iterator r5 = r5.iterator()
        L1a:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L77
            java.lang.Object r1 = r5.next()
            ig.C$c r1 = (ig.C.c) r1
            ig.D$c$a r2 = ig.D.c.v()
            ig.y r3 = r1.u()
            java.lang.String r3 = r3.v()
            r2.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r2.f55534b
            ig.D$c r4 = (ig.D.c) r4
            ig.D.c.q(r4, r3)
            ig.z r3 = r1.x()
            r2.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r2.f55534b
            ig.D$c r4 = (ig.D.c) r4
            ig.D.c.s(r4, r3)
            ig.I r3 = r1.w()
            r2.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r4 = r2.f55534b
            ig.D$c r4 = (ig.D.c) r4
            ig.D.c.r(r4, r3)
            int r1 = r1.v()
            r2.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r3 = r2.f55534b
            ig.D$c r3 = (ig.D.c) r3
            ig.D.c.t(r3, r1)
            com.google.crypto.tink.shaded.protobuf.w r1 = r2.f()
            ig.D$c r1 = (ig.D.c) r1
            r0.h()
            MessageType extends com.google.crypto.tink.shaded.protobuf.w<MessageType, BuilderType> r2 = r0.f55534b
            ig.D r2 = (p187ig.D) r2
            p187ig.D.r(r2, r1)
            goto L1a
        L77:
            com.google.crypto.tink.shaded.protobuf.w r5 = r0.f()
            ig.D r5 = (p187ig.D) r5
            return r5
    }
}
