package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends O0.i.c implements T0.z {
    public q() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // T0.z
    public final void x1(T0.v r3) {
            r2 = this;
            android.view.View r0 = R1.j.a(r2)
            O0.i$c r1 = r2.f14367a
            boolean r1 = r1.f14366H
            if (r1 == 0) goto L16
            android.view.View r2 = R1.j.a(r2)
            boolean r2 = r2.hasFocusable()
            if (r2 == 0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            r3.b(r2)
            android.view.View r2 = r0.findFocus()
            if (r2 == 0) goto L27
            U0.d r2 = T0.C2343k.a(r2, r0)
            r3.e(r2)
        L27:
            return
    }
}
