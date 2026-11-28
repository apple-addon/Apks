package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f75713b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f75712a = r2
            r0.f75713b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f75712a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            java.lang.Object r3 = r3.f75713b
            yi.a0$b r3 = (yi.a0.b) r3
            yi.a0 r0 = r3.w()
            Ei.U r0 = r0.x()
            Hi.U r0 = r0.getGetter()
            if (r0 != 0) goto L25
            yi.a0 r3 = r3.w()
            Ei.U r3 = r3.x()
            Fi.g$a$a r0 = Fi.g.a.f4448a
            Hi.U r0 = p151gj.g.c(r3, r0)
        L25:
            return r0
        L26:
            java.lang.Object r3 = r3.f75713b
            sj.j r3 = (p388sj.j) r3
            Yi.b r0 = r3.f75733e
            int r1 = r0.f27052c
            r2 = 4
            r1 = r1 & r2
            if (r1 != r2) goto L4d
            qj.n r1 = r3.f75739x
            aj.c r1 = r1.f74462b
            int r0 = r0.f27058f
            dj.f r0 = p348qj.F.b(r1, r0)
            sj.j$a r3 = r3.U()
            Mi.c r1 = Mi.c.FROM_DESERIALIZATION
            Ei.h r3 = r3.g(r0, r1)
            boolean r0 = r3 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L4d
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            goto L4e
        L4d:
            r3 = 0
        L4e:
            return r3
    }
}
