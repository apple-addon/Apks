package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements p044bk.c<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f58280a = new S();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58281b = new g0("kotlin.Long", dk.d.g.f56958a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Long.valueOf(decoder.I());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58281b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.T(jLongValue);
    }
}
