package gk;

import hk.Z;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lgk/D;", "", "T", "Lbk/c;", "tSerializer", "<init>", "(Lbk/c;)V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "Lbk/c;", "Ldk/e;", "getDescriptor", "()Ldk/e;", "descriptor", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class D<T> implements p044bk.c<T> {
    private final p044bk.c<T> tSerializer;

    public D(p044bk.c<T> tSerializer) {
        kotlin.jvm.internal.l.g(tSerializer, "tSerializer");
        this.tSerializer = tSerializer;
    }

    @Override // p044bk.b
    public final T deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        k kVarB = O2.j.b(decoder);
        return (T) kVarB.g().a(this.tSerializer, transformDeserialize(kVarB.A()));
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        p pVarC = O2.j.c(encoder);
        pVarC.E(transformSerialize(Z.a(pVarC.g(), value, this.tSerializer)));
    }

    public l transformDeserialize(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        return element;
    }

    public l transformSerialize(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        return element;
    }
}
