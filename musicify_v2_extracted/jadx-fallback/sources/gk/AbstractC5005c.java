package gk;

/* JADX INFO: renamed from: gk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5005c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final gk.AbstractC5005c.a f58899d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gk.i f58900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ik.c f58901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk.C5036s f58902c;

    /* JADX INFO: renamed from: gk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends gk.AbstractC5005c {
    }

    static {
            gk.c$a r0 = new gk.c$a
            gk.i r1 = new gk.i
            gk.a r11 = gk.EnumC5003a.POLYMORPHIC
            java.lang.String r9 = "type"
            r10 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 1
            java.lang.String r7 = "    "
            r8 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            ik.c r2 = ik.f.f59933a
            r0.<init>(r1, r2)
            gk.AbstractC5005c.f58899d = r0
            return
    }

    public AbstractC5005c(gk.i r1, ik.c r2) {
            r0 = this;
            r0.<init>()
            r0.f58900a = r1
            r0.f58901b = r2
            hk.s r1 = new hk.s
            r1.<init>()
            r0.f58902c = r1
            return
    }

    public final <T> T a(p044bk.b<? extends T> r4, gk.l r5) {
            r3 = this;
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r5 instanceof gk.y
            r1 = 0
            if (r0 == 0) goto L19
            hk.I r0 = new hk.I
            gk.y r5 = (gk.y) r5
            r2 = 12
            r0.<init>(r3, r5, r1, r2)
            goto L3f
        L19:
            boolean r0 = r5 instanceof gk.C5006d
            if (r0 == 0) goto L25
            hk.K r0 = new hk.K
            gk.d r5 = (gk.C5006d) r5
            r0.<init>(r3, r5)
            goto L3f
        L25:
            boolean r0 = r5 instanceof gk.t
            if (r0 != 0) goto L38
            gk.w r0 = gk.w.INSTANCE
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L32
            goto L38
        L32:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L38:
            hk.D r0 = new hk.D
            gk.B r5 = (gk.B) r5
            r0.<init>(r3, r5, r1)
        L3f:
            java.lang.Object r3 = r0.a0(r4)
            return r3
    }

    public final java.lang.Object b(p044bk.c r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r9, r0)
            hk.X r4 = new hk.X
            r4.<init>(r9)
            hk.U r1 = new hk.U
            hk.a0 r3 = hk.a0.OBJ
            dk.e r5 = r8.getDescriptor()
            r6 = 0
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r7 = r1.a0(r8)
            r4.p()
            return r7
    }

    public final gk.l c(p044bk.c r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.l r1 = hk.Z.a(r1, r3, r2)
            return r1
    }

    public final java.lang.String d(p044bk.c r5, java.lang.Object r6) {
            r4 = this;
            java.lang.String r0 = "array"
            java.lang.String r1 = "serializer"
            kotlin.jvm.internal.l.g(r5, r1)
            hk.H r1 = new hk.H
            r1.<init>()
            hk.j r2 = hk.C5028j.f59354c
            r3 = 128(0x80, float:1.8E-43)
            char[] r3 = r2.b(r3)
            r1.f59272a = r3
            hk.G.b(r4, r1, r5, r6)     // Catch: java.lang.Throwable -> L29
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L29
            char[] r5 = r1.f59272a
            r2.getClass()
            kotlin.jvm.internal.l.g(r5, r0)
            r2.a(r5)
            return r4
        L29:
            r4 = move-exception
            hk.j r5 = hk.C5028j.f59354c
            char[] r6 = r1.f59272a
            r5.getClass()
            kotlin.jvm.internal.l.g(r6, r0)
            r5.a(r6)
            throw r4
    }

    public final gk.l e(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.n r0 = gk.n.f58932a
            java.lang.Object r1 = r1.b(r0, r2)
            gk.l r1 = (gk.l) r1
            return r1
    }
}
