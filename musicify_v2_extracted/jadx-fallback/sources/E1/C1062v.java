package E1;

/* JADX INFO: renamed from: E1.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1062v implements E1.InterfaceC1051j {
    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r2) {
            r1 = this;
            int r1 = r2.d()
            r0 = -1
            if (r1 != r0) goto Lc
            int r1 = r2.f3138b
            r2.h(r1, r1)
        Lc:
            int r1 = r2.f3138b
            E1.C r0 = r2.f3137a
            r0.toString()
            r2.h(r1, r1)
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof E1.C1062v
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            E1.v r2 = (E1.C1062v) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "MoveCursorCommand(amount=0)"
            return r0
    }
}
