package p569bk;

import de.AbstractC18125f;
import dk.AbstractC18181i;
import dk.C18174b;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18538a0;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p116F7.C1322e;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: bk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10089a<T> implements InterfaceC10091c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23815d<T> f36907a;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC10091c<?>> f36908b;

    /* JADX INFO: renamed from: c */
    public final C18174b f36909c;

    public C10089a(InterfaceC23815d serializableClass, InterfaceC10091c[] interfaceC10091cArr) {
        C19981l.m26525g(serializableClass, "serializableClass");
        this.f36907a = serializableClass;
        this.f36908b = C20236f0.m26722d(interfaceC10091cArr);
        this.f36909c = new C18174b(C18180h.m24206c("kotlinx.serialization.ContextualSerializer", AbstractC18181i.a.f58486a, new InterfaceC18177e[0], new C1322e(this, 2)), serializableClass);
    }

    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        AbstractC18125f abstractC18125fMo24450a = decoder.mo24450a();
        List<InterfaceC10091c<?>> list = this.f36908b;
        InterfaceC23815d<T> interfaceC23815d = this.f36907a;
        InterfaceC10091c interfaceC10091cMo24111Q0 = abstractC18125fMo24450a.mo24111Q0(interfaceC23815d, list);
        if (interfaceC10091cMo24111Q0 != null) {
            return (T) decoder.mo24453a0(interfaceC10091cMo24111Q0);
        }
        C18538a0.m24720c(interfaceC23815d);
        throw null;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f36909c;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        AbstractC18125f abstractC18125fMo24450a = encoder.mo24450a();
        List<InterfaceC10091c<?>> list = this.f36908b;
        InterfaceC23815d<T> interfaceC23815d = this.f36907a;
        InterfaceC10091c interfaceC10091cMo24111Q0 = abstractC18125fMo24450a.mo24111Q0(interfaceC23815d, list);
        if (interfaceC10091cMo24111Q0 != null) {
            encoder.mo24454P(interfaceC10091cMo24111Q0, value);
        } else {
            C18538a0.m24720c(interfaceC23815d);
            throw null;
        }
    }
}
