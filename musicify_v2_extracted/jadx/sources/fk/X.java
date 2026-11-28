package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements p044bk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final X f58290a = new X();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final W f58291b = W.f58287a;

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        throw new p044bk.i("'kotlin.Nothing' does not have instances");
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58291b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        Void value = (Void) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        throw new p044bk.i("'kotlin.Nothing' cannot be serialized");
    }
}
