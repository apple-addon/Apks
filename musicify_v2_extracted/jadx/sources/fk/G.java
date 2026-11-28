package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements C<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p044bk.c<Object> f58268a;

    public G(p044bk.c<Object> cVar) {
        this.f58268a = cVar;
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
        return new p044bk.c[]{this.f58268a};
    }

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        kotlin.jvm.internal.l.g(encoder, "encoder");
        throw new IllegalStateException("unsupported");
    }
}
