package fk;

/* JADX INFO: renamed from: fk.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4976t implements p044bk.c<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4976t f58353a = new C4976t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58354b = new g0("kotlin.Double", p088dk.d.C0663d.f56955a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Double.valueOf(decoder.X());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58354b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        double dDoubleValue = ((Number) obj).doubleValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.r(dDoubleValue);
    }
}
