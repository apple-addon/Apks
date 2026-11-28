package p627ek;

import de.AbstractC18125f;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10098j;

/* JADX INFO: renamed from: ek.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18341d {
    /* JADX INFO: renamed from: D0 */
    void mo3426D0(String str);

    /* JADX INFO: renamed from: G */
    void mo3427G(InterfaceC18177e interfaceC18177e, int i10);

    /* JADX INFO: renamed from: H */
    InterfaceC18341d mo3428H(InterfaceC18177e interfaceC18177e);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    default <T> void mo24454P(InterfaceC10098j<? super T> serializer, T t9) {
        C19981l.m26525g(serializer, "serializer");
        serializer.serialize(this, t9);
    }

    /* JADX INFO: renamed from: T */
    void mo3432T(long j10);

    /* JADX INFO: renamed from: a */
    AbstractC18125f mo24450a();

    /* JADX INFO: renamed from: b0 */
    void mo24116b0();

    /* JADX INFO: renamed from: e */
    InterfaceC18339b mo24118e(InterfaceC18177e interfaceC18177e);

    /* JADX INFO: renamed from: f0 */
    void mo3439f0(short s10);

    /* JADX INFO: renamed from: h0 */
    void mo3441h0(boolean z10);

    /* JADX INFO: renamed from: k0 */
    void mo3446k0(float f10);

    /* JADX INFO: renamed from: l0 */
    void mo3448l0(char c10);

    /* JADX INFO: renamed from: r */
    void mo3455r(double d10);

    /* JADX INFO: renamed from: t */
    default InterfaceC18339b m24456t(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        return mo24118e(descriptor);
    }

    /* JADX INFO: renamed from: w */
    void mo3459w(byte b10);

    /* JADX INFO: renamed from: x */
    default <T> void m24457x(InterfaceC10098j<? super T> serializer, T t9) {
        C19981l.m26525g(serializer, "serializer");
        if (serializer.getDescriptor().mo24195b()) {
            mo24454P(serializer, t9);
        } else if (t9 == null) {
            mo24116b0();
        } else {
            mo24455m0();
            mo24454P(serializer, t9);
        }
    }

    /* JADX INFO: renamed from: x0 */
    void mo3461x0(int i10);

    /* JADX INFO: renamed from: m0 */
    default void mo24455m0() {
    }
}
