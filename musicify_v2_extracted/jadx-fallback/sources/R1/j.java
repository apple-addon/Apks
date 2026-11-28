package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final android.view.View a(O0.i.c r1) {
            O0.i$c r1 = r1.f14367a
            o1.E r1 = p291o1.C5571k.g(r1)
            R1.s r1 = r1.f66469M
            if (r1 == 0) goto Lf
            android.view.View r1 = r1.getInteropView()
            goto L10
        Lf:
            r1 = 0
        L10:
            if (r1 == 0) goto L13
            return r1
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not fetch interop view"
            r1.<init>(r0)
            throw r1
    }
}
