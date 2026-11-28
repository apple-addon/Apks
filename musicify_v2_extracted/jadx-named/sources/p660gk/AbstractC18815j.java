package p660gk;

import ai.C8531h;
import dk.AbstractC18175c;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p104Eg.C1097b;
import p195J3.C2505j;
import p296O2.C4315j;
import p449Vb.C7109N;
import p569bk.C10097i;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10098j;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: gk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u0017\u001a\u00020\u0016H$¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m26487d2 = {"Lgk/j;", "", "T", "Lbk/c;", "Lvi/d;", "baseClass", "<init>", "(Lvi/d;)V", "subClass", "", "throwSubtypeNotRegistered", "(Lvi/d;Lvi/d;)Ljava/lang/Void;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "Lvi/d;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "kotlinx-serialization-json"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18815j<T> implements InterfaceC10091c<T> {
    private final InterfaceC23815d<T> baseClass;
    private final InterfaceC18177e descriptor;

    public AbstractC18815j(InterfaceC23815d<T> baseClass) {
        C19981l.m26525g(baseClass, "baseClass");
        this.baseClass = baseClass;
        this.descriptor = C18180h.m24206c("JsonContentPolymorphicSerializer<" + baseClass.mo26515i() + '>', AbstractC18175c.b.f58462a, new InterfaceC18177e[0], new C7109N(4));
    }

    private final Void throwSubtypeNotRegistered(InterfaceC23815d<?> subClass, InterfaceC23815d<?> baseClass) {
        String strMo26515i = subClass.mo26515i();
        if (strMo26515i == null) {
            strMo26515i = String.valueOf(subClass);
        }
        throw new C10097i(C2505j.m3999e("Class '", strMo26515i, "' is not registered for polymorphic serialization ", "in the scope of '" + baseClass.mo26515i() + '\'', ".\nMark the base class as 'sealed' or register the serializer explicitly."));
    }

    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18816k interfaceC18816kM6547b = C4315j.m6547b(decoder);
        AbstractC18817l abstractC18817lMo25057A = interfaceC18816kM6547b.mo25057A();
        InterfaceC10090b<T> interfaceC10090bSelectDeserializer = selectDeserializer(abstractC18817lMo25057A);
        C19981l.m26523e(interfaceC10090bSelectDeserializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.json.JsonContentPolymorphicSerializer>");
        return (T) interfaceC18816kM6547b.mo25058g().m25050a((InterfaceC10091c) interfaceC10090bSelectDeserializer, abstractC18817lMo25057A);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return this.descriptor;
    }

    public abstract InterfaceC10090b<T> selectDeserializer(AbstractC18817l element);

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        InterfaceC10098j interfaceC10098jMo24113S0 = encoder.mo24450a().mo24113S0(this.baseClass, value);
        if (interfaceC10098jMo24113S0 == null) {
            Class<?> cls = value.getClass();
            C19966H c19966h = C19965G.f64588a;
            interfaceC10098jMo24113S0 = C1097b.m1807g(c19966h.mo26494b(cls));
            if (interfaceC10098jMo24113S0 == null) {
                throwSubtypeNotRegistered(c19966h.mo26494b(value.getClass()), this.baseClass);
                throw new C8531h();
            }
        }
        ((InterfaceC10091c) interfaceC10098jMo24113S0).serialize(encoder, value);
    }
}
