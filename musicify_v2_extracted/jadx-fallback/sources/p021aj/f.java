package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final Yi.p a(Yi.p r3, p021aj.g r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.f27296c
            r1 = r0 & 256(0x100, float:3.59E-43)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 != r2) goto L10
            Yi.p r3 = r3.f27305y
            return r3
        L10:
            r1 = 512(0x200, float:7.17E-43)
            r0 = r0 & r1
            if (r0 != r1) goto L1c
            int r3 = r3.f27289H
            Yi.p r3 = r4.a(r3)
            return r3
        L1c:
            r3 = 0
            return r3
    }

    public static final Yi.p b(Yi.h r3, p021aj.g r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.f27170c
            r1 = r0 & 32
            r2 = 32
            if (r1 != r2) goto L15
            Yi.p r3 = r3.f27177k
            return r3
        L15:
            r1 = 64
            r0 = r0 & r1
            if (r0 != r1) goto L21
            int r3 = r3.l
            Yi.p r3 = r4.a(r3)
            return r3
        L21:
            r3 = 0
            return r3
    }

    public static final Yi.p c(Yi.h r3, p021aj.g r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.f27170c
            r1 = r0 & 8
            r2 = 8
            if (r1 != r2) goto L1a
            Yi.p r3 = r3.f27174g
            java.lang.String r4 = "getReturnType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L1a:
            r1 = 16
            r0 = r0 & r1
            if (r0 != r1) goto L26
            int r3 = r3.f27175h
            Yi.p r3 = r4.a(r3)
            return r3
        L26:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No returnType in ProtoBuf.Function"
            r3.<init>(r4)
            throw r3
    }

    public static final Yi.p d(Yi.m r3, p021aj.g r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.f27234c
            r1 = r0 & 8
            r2 = 8
            if (r1 != r2) goto L1a
            Yi.p r3 = r3.f27238g
            java.lang.String r4 = "getReturnType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L1a:
            r1 = 16
            r0 = r0 & r1
            if (r0 != r1) goto L26
            int r3 = r3.f27239h
            Yi.p r3 = r4.a(r3)
            return r3
        L26:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No returnType in ProtoBuf.Property"
            r3.<init>(r4)
            throw r3
    }

    public static final Yi.p e(Yi.t r3, p021aj.g r4) {
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.f27389c
            r1 = r0 & 4
            r2 = 4
            if (r1 != r2) goto L14
            Yi.p r3 = r3.f27392f
            java.lang.String r4 = "getType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L14:
            r1 = 8
            r0 = r0 & r1
            if (r0 != r1) goto L20
            int r3 = r3.f27393g
            Yi.p r3 = r4.a(r3)
            return r3
        L20:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "No type in ProtoBuf.ValueParameter"
            r3.<init>(r4)
            throw r3
    }
}
