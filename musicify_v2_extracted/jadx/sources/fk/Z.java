package fk;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z<T> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unit f58294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f58295b;

    public Z(Unit objectInstance) {
        kotlin.jvm.internal.l.g(objectInstance, "objectInstance");
        this.f58294a = objectInstance;
        this.f58295b = p020ai.l.a(p020ai.m.PUBLICATION, new Ba.J(this, 8));
    }

    @Override // p044bk.b
    public final T deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        p088dk.e descriptor = getDescriptor();
        ek.a aVarE = decoder.e(descriptor);
        int iV0 = aVarE.v0(getDescriptor());
        if (iV0 != -1) {
            throw new p044bk.i(F9.c.a(iV0, "Unexpected index "));
        }
        Unit unit = Unit.f62964a;
        aVarE.c(descriptor);
        return (T) this.f58294a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return (p088dk.e) this.f58295b.getValue();
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        encoder.mo562e(getDescriptor()).c(getDescriptor());
    }
}
