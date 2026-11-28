package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static final void a(android.view.Surface r11, Y0.e r12, O1.c r13, X0.a r14) {
            android.graphics.Canvas r0 = r11.lockHardwareCanvas()
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L58
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.CLEAR     // Catch: java.lang.Throwable -> L58
            r2 = 0
            r0.drawColor(r2, r1)     // Catch: java.lang.Throwable -> L58
            X0.a$a r1 = r14.f25366a     // Catch: java.lang.Throwable -> L58
            O1.n r2 = r1.f25371b     // Catch: java.lang.Throwable -> L58
            V0.b r3 = V0.C2537c.a(r0)     // Catch: java.lang.Throwable -> L58
            int r4 = r0.getWidth()     // Catch: java.lang.Throwable -> L58
            float r4 = (float) r4     // Catch: java.lang.Throwable -> L58
            int r5 = r0.getHeight()     // Catch: java.lang.Throwable -> L58
            float r5 = (float) r5     // Catch: java.lang.Throwable -> L58
            int r4 = java.lang.Float.floatToRawIntBits(r4)     // Catch: java.lang.Throwable -> L58
            long r6 = (long) r4     // Catch: java.lang.Throwable -> L58
            int r4 = java.lang.Float.floatToRawIntBits(r5)     // Catch: java.lang.Throwable -> L58
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L58
            r8 = 32
            long r6 = r6 << r8
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r8
            long r4 = r4 | r6
            O1.c r6 = r1.f25370a     // Catch: java.lang.Throwable -> L58
            O1.n r7 = r1.f25371b     // Catch: java.lang.Throwable -> L58
            V0.x r8 = r1.f25372c     // Catch: java.lang.Throwable -> L58
            long r9 = r1.f25373d     // Catch: java.lang.Throwable -> L58
            r1.f25370a = r13     // Catch: java.lang.Throwable -> L58
            r1.f25371b = r2     // Catch: java.lang.Throwable -> L58
            r1.f25372c = r3     // Catch: java.lang.Throwable -> L58
            r1.f25373d = r4     // Catch: java.lang.Throwable -> L58
            r3.save()     // Catch: java.lang.Throwable -> L58
            Y0.g.a(r14, r12)     // Catch: java.lang.Throwable -> L58
            r3.g()     // Catch: java.lang.Throwable -> L58
            r1.f25370a = r6     // Catch: java.lang.Throwable -> L58
            r1.f25371b = r7     // Catch: java.lang.Throwable -> L58
            r1.f25372c = r8     // Catch: java.lang.Throwable -> L58
            r1.f25373d = r9     // Catch: java.lang.Throwable -> L58
            r11.unlockCanvasAndPost(r0)
            return
        L58:
            r12 = move-exception
            r11.unlockCanvasAndPost(r0)
            throw r12
    }
}
