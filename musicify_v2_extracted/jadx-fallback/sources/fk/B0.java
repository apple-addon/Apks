package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 implements p044bk.c<kotlin.Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.B0 f58262b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fk.Z<kotlin.Unit> f58263a;

    static {
            fk.B0 r0 = new fk.B0
            r0.<init>()
            fk.B0.f58262b = r0
            return
    }

    public B0() {
            r2 = this;
            r2.<init>()
            fk.Z r0 = new fk.Z
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r0.<init>(r1)
            r2.f58263a = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r2) {
            r1 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r2, r0)
            fk.Z<kotlin.Unit> r1 = r1.f58263a
            r1.deserialize(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.Z<kotlin.Unit> r0 = r0.f58263a
            dk.e r0 = r0.getDescriptor()
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r2, java.lang.Object r3) {
            r1 = this;
            kotlin.Unit r3 = (kotlin.Unit) r3
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            fk.Z<kotlin.Unit> r1 = r1.f58263a
            r1.serialize(r2, r3)
            return
    }
}
