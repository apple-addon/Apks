package fk;

/* JADX INFO: renamed from: fk.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4972o implements p044bk.c<Character> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4972o f58338a = new C4972o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f58339b = new g0("kotlin.Char", dk.d.c.f56954a);

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        return Character.valueOf(decoder.e0());
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58339b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        char cCharValue = ((Character) obj).charValue();
        kotlin.jvm.internal.l.g(encoder, "encoder");
        encoder.l0(cCharValue);
    }
}
