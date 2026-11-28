package p660gk;

import ai.C8537n;
import dk.AbstractC18175c;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19981l;
import p170I.C2106e1;
import p296O2.C4315j;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18819n implements InterfaceC10091c<AbstractC18817l> {

    /* JADX INFO: renamed from: a */
    public static final C18819n f60492a = new C18819n();

    /* JADX INFO: renamed from: b */
    public static final C18178f f60493b = C18180h.m24206c("kotlinx.serialization.json.JsonElement", AbstractC18175c.b.f58462a, new InterfaceC18177e[0], new C2106e1(6));

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        return C4315j.m6547b(decoder).mo25057A();
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60493b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        AbstractC18817l value = (AbstractC18817l) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        if (value instanceof AbstractC18803B) {
            encoder.mo24454P(C18804C.f60457a, value);
        } else if (value instanceof C18830y) {
            encoder.mo24454P(C18802A.f60452a, value);
        } else {
            if (!(value instanceof C18809d)) {
                throw new C8537n();
            }
            encoder.mo24454P(C18811f.f60465a, value);
        }
    }
}
