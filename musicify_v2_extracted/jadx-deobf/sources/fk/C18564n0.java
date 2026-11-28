package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18564n0 implements InterfaceC10091c<Short> {

    /* JADX INFO: renamed from: a */
    public static final C18564n0 f59887a = new C18564n0();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59888b = new C18550g0("kotlin.Short", AbstractC18176d.h.f58470a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Short.valueOf(decoder.mo1935U());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59888b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3439f0(sShortValue);
    }
}
