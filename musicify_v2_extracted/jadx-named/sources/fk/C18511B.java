package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18511B implements InterfaceC10091c<Float> {

    /* JADX INFO: renamed from: a */
    public static final C18511B f59810a = new C18511B();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59811b = new C18550g0("kotlin.Float", AbstractC18176d.e.f58467a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Float.valueOf(decoder.mo1936V());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59811b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3446k0(fFloatValue);
    }
}
