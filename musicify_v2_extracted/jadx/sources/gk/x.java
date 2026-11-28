package gk;

import Vb.N;
import hk.C5038u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements p044bk.c<w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f58941a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58942b = p088dk.h.c("kotlinx.serialization.json.JsonNull", dk.i.b.f56975a, new p088dk.e[0], new N(4));

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        O2.j.b(decoder);
        if (decoder.t0()) {
            throw new C5038u("Expected 'null' literal");
        }
        return w.INSTANCE;
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58942b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        w value = (w) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        encoder.b0();
    }
}
