package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J extends hk.AbstractC5023e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.LinkedHashMap f59278g;

    public J(gk.AbstractC5005c r2, p308oi.l<? super gk.l, kotlin.Unit> r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nodeConsumer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>(r2, r3)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f59278g = r2
            return
    }

    @Override // hk.AbstractC5023e
    public gk.l C() {
            r1 = this;
            gk.y r0 = new gk.y
            java.util.LinkedHashMap r1 = r1.f59278g
            r0.<init>(r1)
            return r0
    }

    @Override // hk.AbstractC5023e
    public void F(gk.l r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r1 = r1.f59278g
            r1.put(r3, r2)
            return
    }

    @Override // I.Q0, ek.b
    public final <T> void Z(p088dk.e r2, int r3, p044bk.j<? super T> r4, T r5) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r4, r0)
            if (r5 != 0) goto L14
            gk.i r0 = r1.f59345d
            boolean r0 = r0.f58925e
            if (r0 == 0) goto L13
            goto L14
        L13:
            return
        L14:
            super.Z(r2, r3, r4, r5)
            return
    }
}
