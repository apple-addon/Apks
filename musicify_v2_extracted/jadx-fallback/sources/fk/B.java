package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p044bk.c<java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.B f58260a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58261b = null;

    static {
            fk.B r0 = new fk.B
            r0.<init>()
            fk.B.f58260a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Float"
            dk.d$e r2 = dk.d.e.f56956a
            r0.<init>(r1, r2)
            fk.B.f58261b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            float r0 = r1.V()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.B.f58261b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            float r0 = r2.floatValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.k0(r0)
            return
    }
}
