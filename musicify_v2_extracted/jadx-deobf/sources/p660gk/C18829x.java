package p660gk;

import dk.AbstractC18181i;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import hk.C19015u;
import kotlin.jvm.internal.C19981l;
import p296O2.C4315j;
import p449Vb.C7109N;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18829x implements InterfaceC10091c<C18828w> {

    /* JADX INFO: renamed from: a */
    public static final C18829x f60501a = new C18829x();

    /* JADX INFO: renamed from: b */
    public static final C18178f f60502b = C18180h.m24206c("kotlinx.serialization.json.JsonNull", AbstractC18181i.b.f58487a, new InterfaceC18177e[0], new C7109N(4));

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        C4315j.m6547b(decoder);
        if (decoder.mo24120t0()) {
            throw new C19015u("Expected 'null' literal");
        }
        return C18828w.INSTANCE;
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60502b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        C18828w value = (C18828w) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        encoder.mo24116b0();
    }
}
