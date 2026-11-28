package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements p044bk.c<gk.B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.C f58897a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58898b = null;

    static {
            gk.C r0 = new gk.C
            r0.<init>()
            gk.C.f58897a = r0
            dk.d$i r0 = dk.d.i.f56960a
            r1 = 0
            dk.e[] r1 = new p088dk.e[r1]
            Vb.N r2 = new Vb.N
            r3 = 4
            r2.<init>(r3)
            java.lang.String r3 = "kotlinx.serialization.json.JsonPrimitive"
            dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
            gk.C.f58898b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            gk.k r2 = O2.j.b(r3)
            gk.l r2 = r2.A()
            boolean r3 = r2 instanceof gk.B
            if (r3 == 0) goto L14
            gk.B r2 = (gk.B) r2
            return r2
        L14:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected JSON element, expected JsonPrimitive, had "
            r3.<init>(r0)
            java.lang.Class r0 = r2.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.String r3 = J3.C1330c.c(r1, r0, r3)
            java.lang.String r2 = r2.toString()
            r0 = -1
            hk.u r2 = O1.q.e(r3, r2, r0)
            throw r2
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.f r0 = gk.C.f58898b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            gk.B r2 = (gk.B) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            O2.j.c(r1)
            boolean r0 = r2 instanceof gk.w
            if (r0 == 0) goto L1b
            gk.x r0 = gk.x.f58941a
            gk.w r2 = gk.w.INSTANCE
            r1.P(r0, r2)
            return
        L1b:
            gk.u r0 = gk.u.f58938a
            gk.t r2 = (gk.t) r2
            r1.P(r0, r2)
            return
    }
}
