package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 implements p044bk.c<Short> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f58336a = new n0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58337b = new g0("kotlin.Short", dk.d.h.f56959a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Short.valueOf(decoder.U());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58337b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.f0(sShortValue);
    }
}
