package fk;

import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18518G implements InterfaceC18513C<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC10091c<Object> f59818a;

    public C18518G(InterfaceC10091c<Object> interfaceC10091c) {
        this.f59818a = interfaceC10091c;
    }

    @Override // fk.InterfaceC18513C
    public final InterfaceC10091c<?>[] childSerializers() {
        return new InterfaceC10091c[]{this.f59818a};
    }

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        C19981l.m26525g(encoder, "encoder");
        throw new IllegalStateException("unsupported");
    }
}
