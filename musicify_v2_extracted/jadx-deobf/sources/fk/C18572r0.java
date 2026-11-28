package fk;

import ai.C8545v;
import com.google.android.gms.internal.measurement.C17183j2;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18572r0 implements InterfaceC10091c<C8545v> {

    /* JADX INFO: renamed from: a */
    public static final C18572r0 f59899a = new C18572r0();

    /* JADX INFO: renamed from: b */
    public static final C18517F f59900b = C17183j2.m21551b(C18557k.f59879a, "kotlin.UByte");

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return new C8545v(decoder.mo1958s0(f59900b).mo1924A0());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59900b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        byte b10 = ((C8545v) obj).f29536a;
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3428H(f59900b).mo3459w(b10);
    }
}
