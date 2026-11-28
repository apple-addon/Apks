package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p044bk.c<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f58260a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58261b = new g0("kotlin.Float", dk.d.e.f56956a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Float.valueOf(decoder.V());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58261b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.k0(fFloatValue);
    }
}
