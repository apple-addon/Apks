package fk;

import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18535Y<T> implements InterfaceC10091c<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10091c<T> f59842a;

    /* JADX INFO: renamed from: b */
    public final C18556j0 f59843b;

    public C18535Y(InterfaceC10091c<T> serializer) {
        C19981l.m26525g(serializer, "serializer");
        this.f59842a = serializer;
        this.f59843b = new C18556j0(serializer.getDescriptor());
    }

    @Override // p569bk.InterfaceC10090b
    public final T deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        if (decoder.mo24120t0()) {
            return (T) decoder.mo24453a0(this.f59842a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C18535Y.class == obj.getClass() && C19981l.m26521c(this.f59842a, ((C18535Y) obj).f59842a);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return this.f59843b;
    }

    public final int hashCode() {
        return this.f59842a.hashCode();
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, T t9) {
        C19981l.m26525g(encoder, "encoder");
        if (t9 == null) {
            encoder.mo24116b0();
        } else {
            encoder.mo24455m0();
            encoder.mo24454P(this.f59842a, t9);
        }
    }
}
