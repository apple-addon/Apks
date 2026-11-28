package gk;

import I.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p044bk.c<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f58932a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58933b = p088dk.h.c("kotlinx.serialization.json.JsonElement", dk.c.b.f56951a, new p088dk.e[0], new e1(6));

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return O2.j.b(decoder).A();
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58933b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        l value = (l) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        if (value instanceof B) {
            encoder.P(C.f58897a, value);
        } else if (value instanceof y) {
            encoder.P(A.f58892a, value);
        } else {
            if (!(value instanceof C5006d)) {
                throw new p020ai.n();
            }
            encoder.P(f.f58905a, value);
        }
    }
}
