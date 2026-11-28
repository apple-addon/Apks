package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements p044bk.c<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f58340a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58341b = new g0("kotlin.String", dk.d.i.f56960a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return decoder.p0();
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58341b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        encoder.D0(value);
    }
}
