package p044bk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<T> f36343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p044bk.c<?>> f36344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p088dk.b f36345c;

    public a(p445vi.d r4, p044bk.c[] r5) {
            r3 = this;
            java.lang.String r0 = "serializableClass"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f36343a = r4
            java.util.List r5 = p242la.C5335f0.d(r5)
            r3.f36344b = r5
            dk.i$a r5 = dk.i.a.f56974a
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            F7.e r1 = new F7.e
            r2 = 2
            r1.<init>(r3, r2)
            java.lang.String r2 = "kotlinx.serialization.ContextualSerializer"
            dk.f r5 = p088dk.h.c(r2, r5, r0, r1)
            dk.b r0 = new dk.b
            r0.<init>(r5, r4)
            r3.f36345c = r0
            return
    }

    @Override // p044bk.b
    public final T deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r3, r0)
            de.f r0 = r3.a()
            java.util.List<bk.c<?>> r1 = r2.f36344b
            vi.d<T> r2 = r2.f36343a
            bk.c r0 = r0.Q0(r2, r1)
            if (r0 == 0) goto L18
            java.lang.Object r2 = r3.a0(r0)
            return r2
        L18:
            fk.C4956a0.c(r2)
            r2 = 0
            throw r2
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.b r0 = r0.f36345c
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r3, T r4) {
            r2 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            de.f r0 = r3.a()
            java.util.List<bk.c<?>> r1 = r2.f36344b
            vi.d<T> r2 = r2.f36343a
            bk.c r0 = r0.Q0(r2, r1)
            if (r0 == 0) goto L1c
            r3.P(r0, r4)
            return
        L1c:
            fk.C4956a0.c(r2)
            r2 = 0
            throw r2
    }
}
