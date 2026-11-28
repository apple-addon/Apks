package p660gk;

import dk.InterfaceC18177e;
import hk.C18992Z;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p296O2.C4315j;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m26487d2 = {"Lgk/D;", "", "T", "Lbk/c;", "tSerializer", "<init>", "(Lbk/c;)V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "Lbk/c;", "Ldk/e;", "getDescriptor", "()Ldk/e;", "descriptor", "kotlinx-serialization-json"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18805D<T> implements InterfaceC10091c<T> {
    private final InterfaceC10091c<T> tSerializer;

    public AbstractC18805D(InterfaceC10091c<T> tSerializer) {
        C19981l.m26525g(tSerializer, "tSerializer");
        this.tSerializer = tSerializer;
    }

    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816kM6547b = C4315j.m6547b(decoder);
        return (T) interfaceC18816kM6547b.mo25058g().m25050a(this.tSerializer, transformDeserialize(interfaceC18816kM6547b.mo25057A()));
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return this.tSerializer.getDescriptor();
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC18821p interfaceC18821pM6548c = C4315j.m6548c(encoder);
        interfaceC18821pM6548c.mo25075E(transformSerialize(C18992Z.m25204a(interfaceC18821pM6548c.mo25076g(), value, this.tSerializer)));
    }

    public AbstractC18817l transformDeserialize(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        return element;
    }

    public AbstractC18817l transformSerialize(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        return element;
    }
}
