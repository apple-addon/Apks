package gk;

import J3.C1330c;
import Vb.N;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p044bk.c<B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f58897a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58898b = p088dk.h.c("kotlinx.serialization.json.JsonPrimitive", dk.d.i.f56960a, new p088dk.e[0], new N(4));

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        l lVarA = O2.j.b(decoder).A();
        if (lVarA instanceof B) {
            return (B) lVarA;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had ");
        throw O1.q.e(C1330c.c(G.f62970a, lVarA.getClass(), sb2), lVarA.toString(), -1);
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58898b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        B value = (B) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        if (value instanceof w) {
            encoder.P(x.f58941a, w.INSTANCE);
        } else {
            encoder.P(u.f58938a, (t) value);
        }
    }
}
