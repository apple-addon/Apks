package p660gk;

import dk.AbstractC18176d;
import dk.C18178f;
import dk.C18180h;
import dk.InterfaceC18177e;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p195J3.C2491c;
import p295O1.C4303q;
import p296O2.C4315j;
import p449Vb.C7109N;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: renamed from: gk.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18804C implements InterfaceC10091c<AbstractC18803B> {

    /* JADX INFO: renamed from: a */
    public static final C18804C f60457a = new C18804C();

    /* JADX INFO: renamed from: b */
    public static final C18178f f60458b = C18180h.m24206c("kotlinx.serialization.json.JsonPrimitive", AbstractC18176d.i.f58471a, new InterfaceC18177e[0], new C7109N(4));

    @Override // p569bk.InterfaceC10090b
    public final Object deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        AbstractC18817l abstractC18817lMo25057A = C4315j.m6547b(decoder).mo25057A();
        if (abstractC18817lMo25057A instanceof AbstractC18803B) {
            return (AbstractC18803B) abstractC18817lMo25057A;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw C4303q.m6506e(C2491c.m3974c(C19965G.f64588a, abstractC18817lMo25057A.getClass(), sb2), abstractC18817lMo25057A.toString(), -1);
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public final InterfaceC18177e getDescriptor() {
        return f60458b;
    }

    @Override // p569bk.InterfaceC10098j
    public final void serialize(InterfaceC18341d encoder, Object obj) {
        AbstractC18803B value = (AbstractC18803B) obj;
        C19981l.m26525g(encoder, "encoder");
        C19981l.m26525g(value, "value");
        C4315j.m6548c(encoder);
        if (value instanceof C18828w) {
            encoder.mo24454P(C18829x.f60501a, C18828w.INSTANCE);
        } else {
            encoder.mo24454P(C18826u.f60498a, (C18825t) value);
        }
    }
}
