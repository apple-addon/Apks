package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y<T> implements p044bk.c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p044bk.c<T> f58292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f58293b;

    public Y(p044bk.c<T> serializer) {
        kotlin.jvm.internal.l.g(serializer, "serializer");
        this.f58292a = serializer;
        this.f58293b = new j0(serializer.getDescriptor());
    }

    @Override // p044bk.b
    public final T deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        if (decoder.t0()) {
            return (T) decoder.a0(this.f58292a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Y.class == obj.getClass() && kotlin.jvm.internal.l.c(this.f58292a, ((Y) obj).f58292a);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return this.f58293b;
    }

    public final int hashCode() {
        return this.f58292a.hashCode();
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T t9) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        if (t9 == null) {
            encoder.b0();
        } else {
            encoder.m0();
            encoder.P(this.f58292a, t9);
        }
    }
}
