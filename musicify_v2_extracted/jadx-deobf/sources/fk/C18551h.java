package fk;

import dk.AbstractC18176d;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18551h implements InterfaceC10091c<Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C18551h f59868a = new C18551h();

    /* JADX INFO: renamed from: b */
    public static final C18550g0 f59869b = new C18550g0("kotlin.Boolean", AbstractC18176d.a.f58463a);

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return Boolean.valueOf(decoder.mo1940d0());
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59869b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C19981l.m26525g(encoder, "encoder");
        encoder.mo3441h0(zBooleanValue);
    }
}
