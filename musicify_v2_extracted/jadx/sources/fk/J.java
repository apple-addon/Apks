package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p044bk.c<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J f58272a = new J();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58273b = new g0("kotlin.Int", dk.d.f.f56957a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Integer.valueOf(decoder.B());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58273b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.x0(iIntValue);
    }
}
