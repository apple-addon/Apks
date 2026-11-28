package gk;

import J3.C1344j;
import Vb.N;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0017\u001a\u00020\u0016H$¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lgk/j;", "", "T", "Lbk/c;", "Lvi/d;", "baseClass", "<init>", "(Lvi/d;)V", "subClass", "", "throwSubtypeNotRegistered", "(Lvi/d;Lvi/d;)Ljava/lang/Void;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "Lvi/d;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class j<T> implements p044bk.c<T> {
    private final p445vi.d<T> baseClass;
    private final p088dk.e descriptor;

    public j(p445vi.d<T> baseClass) {
        kotlin.jvm.internal.l.g(baseClass, "baseClass");
        this.baseClass = baseClass;
        this.descriptor = p088dk.h.c("JsonContentPolymorphicSerializer<" + baseClass.i() + '>', dk.c.b.f56951a, new p088dk.e[0], new N(4));
    }

    private final Void throwSubtypeNotRegistered(p445vi.d<?> subClass, p445vi.d<?> baseClass) {
        String strI = subClass.i();
        if (strI == null) {
            strI = String.valueOf(subClass);
        }
        throw new p044bk.i(C1344j.e("Class '", strI, "' is not registered for polymorphic serialization ", "in the scope of '" + baseClass.i() + '\'', ".\nMark the base class as 'sealed' or register the serializer explicitly."));
    }

    @Override // p044bk.b
    public final T deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        k kVarB = O2.j.b(decoder);
        l lVarA = kVarB.A();
        p044bk.b<T> bVarSelectDeserializer = selectDeserializer(lVarA);
        kotlin.jvm.internal.l.e(bVarSelectDeserializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.json.JsonContentPolymorphicSerializer>");
        return (T) kVarB.g().a((p044bk.c) bVarSelectDeserializer, lVarA);
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
        return this.descriptor;
    }

    public abstract p044bk.b<T> selectDeserializer(l element);

    @Override // p044bk.j
    public final void serialize(ek.d encoder, T value) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        p044bk.j jVarS0 = encoder.a().S0(this.baseClass, value);
        if (jVarS0 == null) {
            Class<?> cls = value.getClass();
            H h3 = G.f62970a;
            jVarS0 = Eg.b.g(h3.b(cls));
            if (jVarS0 == null) {
                throwSubtypeNotRegistered(h3.b(value.getClass()), this.baseClass);
                throw new p020ai.h();
            }
        }
        ((p044bk.c) jVarS0).serialize(encoder, value);
    }
}
