package p173i1;

/* JADX INFO: renamed from: i1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5061s extends p173i1.AbstractC5051h {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final java.lang.String f59525T;

    public C5061s(p173i1.C5045b r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            java.lang.String r2 = "androidx.compose.ui.input.pointer.PointerHoverIcon"
            r1.f59525T = r2
            return
    }

    @Override // p173i1.AbstractC5051h
    public final void s2(p173i1.InterfaceC5062t r2) {
            r1 = this;
            z0.E1 r0 = p312p1.C5675o0.f67978u
            java.lang.Object r1 = p291o1.C5567i.a(r1, r0)
            i1.u r1 = (p173i1.u) r1
            if (r1 == 0) goto Ld
            r1.c(r2)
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
            r0 = 0
            return r0
        L9:
            r0 = 1
            return r0
    }

    @Override // p291o1.L0
    public final java.lang.Object x() {
            r0 = this;
            java.lang.String r0 = r0.f59525T
            return r0
    }
}
