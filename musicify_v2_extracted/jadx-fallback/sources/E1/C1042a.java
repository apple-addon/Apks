package E1;

/* JADX INFO: renamed from: E1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1042a implements E1.InterfaceC1051j {
    public C1042a() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // E1.InterfaceC1051j
    public final void a(E1.C1054m r3) {
            r2 = this;
            boolean r2 = r3.e()
            if (r2 == 0) goto Le
            int r2 = r3.f3140d
            int r0 = r3.f3141e
            r3.a(r2, r0)
            return
        Le:
            int r2 = r3.d()
            r0 = -1
            if (r2 != r0) goto L20
            int r2 = r3.f3138b
            int r0 = r3.f3139c
            r3.h(r2, r2)
            r3.a(r2, r0)
            return
        L20:
            int r2 = r3.d()
            if (r2 != 0) goto L27
            return
        L27:
            E1.C r2 = r3.f3137a
            java.lang.String r2 = r2.toString()
            int r0 = r3.d()
            java.text.BreakIterator r1 = java.text.BreakIterator.getCharacterInstance()
            r1.setText(r2)
            int r2 = r1.preceding(r0)
            int r0 = r3.d()
            r3.a(r2, r0)
            return
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof E1.C1042a
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<E1.a> r0 = E1.C1042a.class
            vi.d r1 = r1.b(r0)
            int r1 = r1.hashCode()
            return r1
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "BackspaceCommand()"
            return r0
    }
}
