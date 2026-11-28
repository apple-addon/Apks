package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends p173i1.AbstractC5051h {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final java.lang.String f59439T;

    public K(p173i1.C5045b r1, p291o1.C5582q r2) {
            r0 = this;
            r0.<init>(r1, r2)
            java.lang.String r1 = "androidx.compose.ui.input.pointer.StylusHoverIcon"
            r0.f59439T = r1
            return
    }

    @Override // p173i1.AbstractC5051h
    public final void s2(p173i1.InterfaceC5062t r2) {
            r1 = this;
            z0.E1 r0 = p312p1.C5675o0.f67978u
            java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
            i1.u r1 = (p173i1.u) r1
            if (r1 == 0) goto Ld
            r1.b(r2)
        Ld:
            return
    }

    @Override // p173i1.AbstractC5051h
    public final boolean u2(int r1) {
            r0 = this;
            r0 = 3
            if (r1 != r0) goto L4
            goto L7
        L4:
            r0 = 4
            if (r1 != r0) goto L9
        L7:
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            java.lang.String r0 = r0.f59439T
            return r0
    }
}
