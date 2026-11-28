package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends hk.AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public gk.l f59270g;

    public E(gk.AbstractC5005c r2, p308oi.l<? super gk.l, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nodeConsumer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.lang.Object r1 = r1.f6668a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            java.lang.String r2 = "primitive"
            r1.add(r2)
            return
    }

    @Override // hk.AbstractC5023e
    public final gk.l C() {
            r1 = this;
            gk.l r1 = r1.f59270g
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?"
            r1.<init>(r0)
            throw r1
    }

    @Override // hk.AbstractC5023e
    public final void F(gk.l r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "primitive"
            if (r3 != r0) goto L22
            gk.l r3 = r1.f59270g
            if (r3 != 0) goto L1a
            r1.f59270g = r2
            oi.l<gk.l, kotlin.Unit> r1 = r1.f59344c
            r1.invoke(r2)
            return
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Primitive element was already recorded. Does call to .encodeXxx happen more than once?"
            r1.<init>(r2)
            throw r1
        L22:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "This output can only consume primitives with 'primitive' tag"
            r1.<init>(r2)
            throw r1
    }
}
