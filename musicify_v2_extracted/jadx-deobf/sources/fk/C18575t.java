package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18575t implements InterfaceC10091c<Double> {

    /* JADX INFO: renamed from: a */
    public static final C18575t f59904a = new C18575t();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59905b = new C18550g0("kotlin.Double", AbstractC18176d.d.f58466a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Double.valueOf(decoder.mo1937X());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59905b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3455r(dDoubleValue);
    }
}
