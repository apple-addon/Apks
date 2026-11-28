package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements p044bk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.X f58290a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.W f58291b = null;

    static {
            fk.X r0 = new fk.X
            r0.<init>()
            fk.X.f58290a = r0
            fk.W r0 = fk.W.f58287a
            fk.X.f58291b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            bk.i r0 = new bk.i
            java.lang.String r1 = "'kotlin.Nothing' does not have instances"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.W r0 = fk.X.f58291b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Void r2 = (java.lang.Void) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            bk.i r0 = new bk.i
            java.lang.String r1 = "'kotlin.Nothing' cannot be serialized"
            r0.<init>(r1)
            throw r0
    }
}
