package fk;

import ai.C8535l;
import ai.EnumC8536m;
import dk.InterfaceC18177e;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0287J;
import p118F9.C1357c;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18338a;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18536Z<T> implements InterfaceC10091c<T> {

    /* JADX INFO: renamed from: a */
    public final Unit f59844a;

    /* JADX INFO: renamed from: b */
    public final Object f59845b;

    public C18536Z(Unit objectInstance) {
        C19981l.m26525g(objectInstance, "objectInstance");
        this.f59844a = objectInstance;
        this.f59845b = C8535l.m11030a(EnumC8536m.PUBLICATION, new C0287J(this, 8));
    }

    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        InterfaceC18177e descriptor = getDescriptor();
        InterfaceC18338a interfaceC18338aMo24117e = decoder.mo24117e(descriptor);
        int iMo24451v0 = interfaceC18338aMo24117e.mo24451v0(getDescriptor());
        if (iMo24451v0 != -1) {
            throw new C10097i(C1357c.m2282a(iMo24451v0, "Unexpected index "));
        }
        Unit unit = Unit.f64582a;
        interfaceC18338aMo24117e.mo3436c(descriptor);
        return (T) this.f59844a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return (InterfaceC18177e) this.f59845b.getValue();
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T value) {
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        encoder.mo24118e(getDescriptor()).mo3436c(getDescriptor());
    }
}
