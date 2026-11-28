package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p044bk.c<java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.J f58272a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58273b = null;

    static {
            fk.J r0 = new fk.J
            r0.<init>()
            fk.J.f58272a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.Int"
            dk.d$f r2 = dk.d.f.f56957a
            r0.<init>(r1, r2)
            fk.J.f58273b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.B()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.J.f58273b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r2 = (java.lang.Number) r2
            int r0 = r2.intValue()
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r1, r2)
            r1.x0(r0)
            return
    }
}
