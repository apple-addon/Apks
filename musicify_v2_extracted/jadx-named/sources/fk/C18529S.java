package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18529S implements InterfaceC10091c<Long> {

    /* JADX INFO: renamed from: a */
    public static final C18529S f59830a = new C18529S();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59831b = new C18550g0("kotlin.Long", AbstractC18176d.g.f58469a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Long.valueOf(decoder.mo1929I());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59831b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3432T(jLongValue);
    }
}
