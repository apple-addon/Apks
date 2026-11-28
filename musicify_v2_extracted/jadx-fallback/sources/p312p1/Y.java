package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static final p312p1.C5679q0 a(android.view.View r7) {
            android.content.Context r7 = r7.getContext()
            r0 = r7
        L5:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            r2 = 0
            if (r1 == 0) goto L21
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto Lf
            goto L28
        Lf:
            boolean r1 = r0 instanceof android.inputmethodservice.InputMethodService
            if (r1 == 0) goto L14
            goto L28
        L14:
            boolean r1 = r0 instanceof android.app.Application
            if (r1 == 0) goto L19
            goto L28
        L19:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r1 = r0.getBaseContext()
            if (r1 != 0) goto L23
        L21:
            r0 = r2
            goto L28
        L23:
            android.content.Context r0 = r0.getBaseContext()
            goto L5
        L28:
            if (r0 == 0) goto L6a
            G5.p$a r7 = G5.p.f5055a
            r7.getClass()
            G5.p$a r7 = G5.p.a.f5056a
            G5.q r7 = G5.p.a.f5057b
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r7, r1)
            G5.o r7 = r7.a(r0)
            android.graphics.Rect r1 = r7.a()
            int r1 = r1.width()
            android.graphics.Rect r7 = r7.a()
            int r7 = r7.height()
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            long r3 = (long) r7
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r1 = r1 | r3
            O1.e r7 = Nj.C1727u0.b(r0)
            long r3 = O1.m.c(r1)
            long r3 = r7.C(r3)
            p1.q0 r7 = new p1.q0
            r7.<init>(r1, r3)
            return r7
        L6a:
            android.content.res.Resources r0 = r7.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            O1.e r7 = Nj.C1727u0.b(r7)
            int r1 = r0.screenWidthDp
            float r1 = (float) r1
            int r0 = r0.screenHeightDp
            float r0 = (float) r0
            long r0 = Ei.k0.b(r1, r0)
            long r2 = r7.U1(r0)
            long r2 = O1.m.b(r2)
            p1.q0 r7 = new p1.q0
            r7.<init>(r2, r0)
            return r7
    }
}
