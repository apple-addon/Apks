package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements p044bk.c<gk.w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.x f58941a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58942b = null;

    static {
            gk.x r0 = new gk.x
            r0.<init>()
            gk.x.f58941a = r0
            dk.i$b r0 = dk.i.b.f56975a
            r1 = 0
            dk.e[] r1 = new p088dk.e[r1]
            Vb.N r2 = new Vb.N
            r3 = 4
            r2.<init>(r3)
            java.lang.String r3 = "kotlinx.serialization.json.JsonNull"
            dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
            gk.x.f58942b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            O2.j.b(r1)
            boolean r0 = r1.t0()
            if (r0 != 0) goto L11
            gk.w r0 = gk.w.INSTANCE
            return r0
        L11:
            hk.u r0 = new hk.u
            java.lang.String r1 = "Expected 'null' literal"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.f r0 = gk.x.f58942b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            gk.w r2 = (gk.w) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            O2.j.c(r1)
            r1.b0()
            return
    }
}
