package fk;

import dk.InterfaceC18177e;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18512B0 implements InterfaceC10091c<Unit> {

    /* JADX INFO: renamed from: b */
    public static final C18512B0 f59812b = new C18512B0();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18536Z<Unit> f59813a = new C18536Z<>(Unit.f64582a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        this.f59813a.deserialize(decoder);
        return Unit.f64582a;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59813a.getDescriptor();
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        Unit value = (Unit) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        this.f59813a.serialize(encoder, value);
    }
}
