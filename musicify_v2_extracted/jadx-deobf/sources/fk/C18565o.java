package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18565o implements InterfaceC10091c<Character> {

    /* JADX INFO: renamed from: a */
    public static final C18565o f59889a = new C18565o();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59890b = new C18550g0("kotlin.Char", AbstractC18176d.c.f58465a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Character.valueOf(decoder.mo1941e0());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59890b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        char cCharValue = ((Character) obj).charValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3448l0(cCharValue);
    }
}
