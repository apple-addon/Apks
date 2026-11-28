package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p151gj.i {
    public o() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p151gj.i
    public final gj.i.a a() {
            r0 = this;
            gj.i$a r0 = gj.i.a.BOTH
            return r0
    }

    @Override // p151gj.i
    public final gj.i.b b(Ei.InterfaceC1068a r1, Ei.InterfaceC1068a r2, Ei.InterfaceC1072e r3) {
            r0 = this;
            java.lang.String r0 = "superDescriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "subDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof Ei.U
            if (r0 == 0) goto L4a
            boolean r0 = r1 instanceof Ei.U
            if (r0 != 0) goto L13
            goto L4a
        L13:
            Ei.U r2 = (Ei.U) r2
            dj.f r0 = r2.getName()
            Ei.U r1 = (Ei.U) r1
            dj.f r3 = r1.getName()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L28
            gj.i$b r0 = gj.i.b.UNKNOWN
            return r0
        L28:
            boolean r0 = N5.b0.g(r2)
            if (r0 == 0) goto L37
            boolean r0 = N5.b0.g(r1)
            if (r0 == 0) goto L37
            gj.i$b r0 = gj.i.b.OVERRIDABLE
            return r0
        L37:
            boolean r0 = N5.b0.g(r2)
            if (r0 != 0) goto L47
            boolean r0 = N5.b0.g(r1)
            if (r0 == 0) goto L44
            goto L47
        L44:
            gj.i$b r0 = gj.i.b.UNKNOWN
            return r0
        L47:
            gj.i$b r0 = gj.i.b.INCOMPATIBLE
            return r0
        L4a:
            gj.i$b r0 = gj.i.b.UNKNOWN
            return r0
    }
}
