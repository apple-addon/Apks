package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o0 implements p044bk.c<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk.o0 f58340a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58341b = null;

    static {
            fk.o0 r0 = new fk.o0
            r0.<init>()
            fk.o0.f58340a = r0
            fk.g0 r0 = new fk.g0
            java.lang.String r1 = "kotlin.String"
            dk.d$i r2 = dk.d.i.f56960a
            r0.<init>(r1, r2)
            fk.o0.f58341b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = r1.p0()
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = fk.o0.f58341b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.D0(r2)
            return
    }
}
