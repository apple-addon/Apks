package fk;

/* JADX INFO: renamed from: fk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4968k implements p044bk.c<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4968k f58328a = new C4968k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58329b = new g0("kotlin.Byte", dk.d.b.f56953a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Byte.valueOf(decoder.A0());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58329b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        byte bByteValue = ((Number) obj).byteValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.w(bByteValue);
    }
}
