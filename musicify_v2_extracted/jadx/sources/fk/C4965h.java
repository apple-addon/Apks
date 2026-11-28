package fk;

/* JADX INFO: renamed from: fk.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4965h implements p044bk.c<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4965h f58317a = new C4965h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58318b = new g0("kotlin.Boolean", dk.d.a.f56952a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Boolean.valueOf(decoder.d0());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58318b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.h0(zBooleanValue);
    }
}
