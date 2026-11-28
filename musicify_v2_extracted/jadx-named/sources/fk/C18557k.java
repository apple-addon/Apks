package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18557k implements InterfaceC10091c<Byte> {

    /* JADX INFO: renamed from: a */
    public static final C18557k f59879a = new C18557k();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59880b = new C18550g0("kotlin.Byte", AbstractC18176d.b.f58464a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Byte.valueOf(decoder.mo1924A0());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59880b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3459w(bByteValue);
    }
}
