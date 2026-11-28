package fk;

import ai.C8547x;
import com.google.android.gms.internal.measurement.C17183j2;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18578u0 implements InterfaceC10091c<C8547x> {

    /* JADX INFO: renamed from: a */
    public static final C18578u0 f59909a = new C18578u0();

    /* JADX INFO: renamed from: b */
    public static final C18517F f59910b = C17183j2.m21551b(C18521J.f59822a, "kotlin.UInt");

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return new C8547x(decoder.mo1958s0(f59910b).mo1925B());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59910b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        int i10 = ((C8547x) obj).f29540a;
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3428H(f59910b).mo3461x0(i10);
    }
}
