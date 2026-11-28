package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lgk/D;", "", "T", "Lbk/c;", "tSerializer", "<init>", "(Lbk/c;)V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "Lbk/c;", "Ldk/e;", "getDescriptor", "()Ldk/e;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class D<T> implements p044bk.c<T> {
    private final p044bk.c<T> tSerializer;

    public D(p044bk.c<T> r2) {
            r1 = this;
            java.lang.String r0 = "tSerializer"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.tSerializer = r2
            return
    }

    @Override // p044bk.b
    public final T deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.k r3 = O2.j.b(r3)
            gk.l r0 = r3.A()
            gk.c r3 = r3.g()
            bk.c<T> r1 = r2.tSerializer
            gk.l r2 = r2.transformDeserialize(r0)
            java.lang.Object r2 = r3.a(r1, r2)
            return r2
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            bk.c<T> r0 = r0.tSerializer
            dk.e r0 = r0.getDescriptor()
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r3, T r4) {
            r2 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r4, r0)
            gk.p r3 = O2.j.c(r3)
            gk.c r0 = r3.g()
            bk.c<T> r1 = r2.tSerializer
            gk.l r4 = hk.Z.a(r0, r4, r1)
            gk.l r2 = r2.transformSerialize(r4)
            r3.E(r2)
            return
    }

    public gk.l transformDeserialize(gk.l r1) {
            r0 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    public gk.l transformSerialize(gk.l r1) {
            r0 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }
}
