package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z<T> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.Unit f58294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f58295b;

    public Z(kotlin.Unit r3) {
            r2 = this;
            java.lang.String r0 = "objectInstance"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f58294a = r3
            ai.m r3 = p020ai.m.PUBLICATION
            Ba.J r0 = new Ba.J
            r1 = 8
            r0.<init>(r2, r1)
            ai.k r3 = p020ai.l.a(r3, r0)
            r2.f58295b = r3
            return
    }

    @Override // p044bk.b
    public final T deserialize(ek.c r4) {
            r3 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r4, r0)
            dk.e r0 = r3.getDescriptor()
            ek.a r4 = r4.e(r0)
            dk.e r1 = r3.getDescriptor()
            int r1 = r4.v0(r1)
            r2 = -1
            if (r1 != r2) goto L20
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r4.c(r0)
            kotlin.Unit r3 = r3.f58294a
            return r3
        L20:
            bk.i r3 = new bk.i
            java.lang.String r4 = "Unexpected index "
            java.lang.String r4 = F9.c.a(r1, r4)
            r3.<init>(r4)
            throw r3
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            java.lang.Object r0 = r0.f58295b
            java.lang.Object r0 = r0.getValue()
            dk.e r0 = (p088dk.e) r0
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r2, T r3) {
            r1 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            dk.e r3 = r1.getDescriptor()
            ek.b r2 = r2.mo562e(r3)
            dk.e r1 = r1.getDescriptor()
            r2.c(r1)
            return
    }
}
