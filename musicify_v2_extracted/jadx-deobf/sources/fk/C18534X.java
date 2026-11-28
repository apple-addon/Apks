package fk;

import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p569bk.C10097i;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: fk.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18534X implements InterfaceC10091c {

    /* JADX INFO: renamed from: a */
    public static final C18534X f59840a = new C18534X();

    /* JADX INFO: renamed from: b */
    public static final C18533W f59841b = C18533W.f59837a;

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        throw new C10097i("'kotlin.Nothing' does not have instances");
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f59841b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        Void value = (Void) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        throw new C10097i("'kotlin.Nothing' cannot be serialized");
    }
}
