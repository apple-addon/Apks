package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {
    public static final void a(S1.L r1, S1.C r2) {
            if (r2 == 0) goto Le
            android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
            if (r1 == 0) goto Le
            r0 = 1000000(0xf4240, float:1.401298E-39)
            r1.registerOnBackInvokedCallback(r0, r2)
        Le:
            return
    }

    public static final void b(S1.L r0, S1.C r1) {
            if (r1 == 0) goto Lb
            android.window.OnBackInvokedDispatcher r0 = r0.findOnBackInvokedDispatcher()
            if (r0 == 0) goto Lb
            r0.unregisterOnBackInvokedCallback(r1)
        Lb:
            return
    }
}
