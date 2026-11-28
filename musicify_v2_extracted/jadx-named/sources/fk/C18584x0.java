package fk;

import ai.C8549z;
import com.google.android.gms.internal.measurement.C17183j2;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18584x0 implements InterfaceC10091c<C8549z> {

    /* JADX INFO: renamed from: a */
    public static final C18584x0 f59924a = new C18584x0();

    /* JADX INFO: renamed from: b */
    public static final C18517F f59925b = C17183j2.m21551b(C18529S.f59830a, "kotlin.ULong");

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return new C8549z(decoder.mo1958s0(f59925b).mo1929I());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59925b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        long j10 = ((C8549z) obj).f29544a;
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3428H(f59925b).mo3432T(j10);
    }
}
