package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements fk.C<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p044bk.c<java.lang.Object> f58268a;

    public G(p044bk.c<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f58268a = r1
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r2 = this;
            bk.c<java.lang.Object> r2 = r2.f58268a
            r0 = 1
            bk.c[] r0 = new p044bk.c[r0]
            r1 = 0
            r0[r1] = r2
            return r0
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unsupported"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "unsupported"
            r1.<init>(r0)
            throw r1
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unsupported"
            r0.<init>(r1)
            throw r0
    }
}
