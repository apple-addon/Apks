package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements p044bk.c<gk.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.n f58932a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p088dk.f f58933b = null;

    static {
            gk.n r0 = new gk.n
            r0.<init>()
            gk.n.f58932a = r0
            dk.c$b r0 = dk.c.b.f56951a
            r1 = 0
            dk.e[] r1 = new p088dk.e[r1]
            I.e1 r2 = new I.e1
            r3 = 6
            r2.<init>(r3)
            java.lang.String r3 = "kotlinx.serialization.json.JsonElement"
            dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
            gk.n.f58933b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r1, r0)
            gk.k r0 = O2.j.b(r1)
            gk.l r0 = r0.A()
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.f r0 = gk.n.f58933b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            gk.l r2 = (gk.l) r2
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            O2.j.c(r1)
            boolean r0 = r2 instanceof gk.B
            if (r0 == 0) goto L19
            gk.C r0 = gk.C.f58897a
            r1.P(r0, r2)
            return
        L19:
            boolean r0 = r2 instanceof gk.y
            if (r0 == 0) goto L23
            gk.A r0 = gk.A.f58892a
            r1.P(r0, r2)
            return
        L23:
            boolean r0 = r2 instanceof gk.C5006d
            if (r0 == 0) goto L2d
            gk.f r0 = gk.f.f58905a
            r1.P(r0, r2)
            return
        L2d:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
