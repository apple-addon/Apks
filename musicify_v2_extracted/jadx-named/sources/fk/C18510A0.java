package fk;

import ai.C8520C;
import com.google.android.gms.internal.measurement.C17183j2;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18510A0 implements InterfaceC10091c<C8520C> {

    /* JADX INFO: renamed from: a */
    public static final C18510A0 f59808a = new C18510A0();

    /* JADX INFO: renamed from: b */
    public static final C18517F f59809b = C17183j2.m21551b(C18564n0.f59887a, "kotlin.UShort");

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return new C8520C(decoder.mo1958s0(f59809b).mo1935U());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59809b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        short s10 = ((C8520C) obj).f29507a;
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3428H(f59809b).mo3439f0(s10);
    }
}
