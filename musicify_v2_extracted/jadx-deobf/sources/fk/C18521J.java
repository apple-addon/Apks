package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18521J implements InterfaceC10091c<Integer> {

    /* JADX INFO: renamed from: a */
    public static final C18521J f59822a = new C18521J();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59823b = new C18550g0("kotlin.Int", AbstractC18176d.f.f58468a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Integer.valueOf(decoder.mo1925B());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59823b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3461x0(iIntValue);
    }
}
