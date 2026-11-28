package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18566o0 implements InterfaceC10091c<String> {

    /* JADX INFO: renamed from: a */
    public static final C18566o0 f59891a = new C18566o0();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59892b = new C18550g0("kotlin.String", AbstractC18176d.i.f58471a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return decoder.mo1954p0();
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59892b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        String value = (String) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        encoder.mo3426D0(value);
    }
}
