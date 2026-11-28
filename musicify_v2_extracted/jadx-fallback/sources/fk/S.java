package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S implements p044bk.c<java.lang.Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.S f58280a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58281b = null;

    static {
            fk.S r0 = new fk.S
            r0.<init>()
            fk.S.f58280a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Long"
            dk.d$g r2 = dk.d.g.f56958a
            r0.<init>(r1, r2)
            fk.S.f58281b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            long r0 = r1.I()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.S.f58281b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r3, java.lang.Object r4) {
            r2 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            long r0 = r4.longValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.T(r0)
            return
    }
}
