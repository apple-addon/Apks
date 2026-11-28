package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t1 implements p312p1.u1 {
    @Override // p312p1.u1
    public final p506z0.U0 a(android.view.View r12) {
            r11 = this;
            java.util.LinkedHashMap r11 = p312p1.C1.f67783a
            ei.f r11 = p108ei.f.f57341a
            ai.t r0 = p312p1.T.f67837x
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L19
            ai.t r0 = p312p1.T.f67837x
            java.lang.Object r0 = r0.getValue()
            ei.e r0 = (p108ei.e) r0
            goto L23
        L19:
            p1.T$b r0 = p312p1.T.f67838y
            java.lang.Object r0 = r0.get()
            ei.e r0 = (p108ei.e) r0
            if (r0 == 0) goto Lb6
        L23:
            ei.e r0 = r0.plus(r11)
            z0.k0$a r1 = p506z0.InterfaceC6983k0.a.f86048a
            ei.e$a r1 = r0.get(r1)
            z0.k0 r1 = (p506z0.InterfaceC6983k0) r1
            r2 = 0
            if (r1 == 0) goto L48
            z0.E0 r3 = new z0.E0
            r3.<init>(r1)
            z0.g0 r1 = r3.f85865b
            java.lang.Object r4 = r1.f86028a
            monitor-enter(r4)
            r5 = 0
            r1.f86031d = r5     // Catch: java.lang.Throwable -> L44
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L44
            monitor-exit(r4)
            r7 = r3
            goto L49
        L44:
            r0 = move-exception
            r11 = r0
            monitor-exit(r4)
            throw r11
        L48:
            r7 = r2
        L49:
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            O0.k$a r1 = O0.k.a.f14379a
            ei.e$a r1 = r0.get(r1)
            O0.k r1 = (O0.k) r1
            if (r1 != 0) goto L5f
            p1.K0 r1 = new p1.K0
            r1.<init>()
            r9.f62969a = r1
        L5f:
            if (r7 == 0) goto L62
            r11 = r7
        L62:
            ei.e r11 = r0.plus(r11)
            ei.e r11 = r11.plus(r1)
            z0.U0 r8 = new z0.U0
            r8.<init>(r11)
            java.lang.Object r1 = r8.f85932d
            monitor-enter(r1)
            r0 = 1
            r8.f85948u = r0     // Catch: java.lang.Throwable -> Lb2
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r1)
            Uj.d r6 = Nj.H.a(r11)
            androidx.lifecycle.C r11 = Jc.a.b(r12)
            if (r11 == 0) goto L86
            androidx.lifecycle.u r2 = r11.getLifecycle()
        L86:
            if (r2 == 0) goto L9a
            p1.y1 r11 = new p1.y1
            r11.<init>(r12, r8)
            r12.addOnAttachStateChangeListener(r11)
            p1.z1 r5 = new p1.z1
            r10 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r2.a(r5)
            return r8
        L9a:
            r10 = r12
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "ViewTreeLifecycleOwner not found from "
            r11.<init>(r12)
            r11.append(r10)
            java.lang.String r11 = r11.toString()
            p234l1.a.c(r11)
            ai.h r11 = new ai.h
            r11.<init>()
            throw r11
        Lb2:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)
            throw r11
        Lb6:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "no AndroidUiDispatcher for this thread"
            r11.<init>(r12)
            throw r11
    }
}
