package p312p1;

/* JADX INFO: renamed from: p1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5685u extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p312p1.W0 f68039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.b f68040b;

    public C5685u(p312p1.W0 r1, androidx.compose.ui.platform.b r2) {
            r0 = this;
            r0.f68039a = r1
            r0.f68040b = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r7 = this;
            p1.W0 r0 = r7.f68039a
            w1.n r1 = r0.f67866e
            w1.n r2 = r0.f67867f
            java.lang.Float r3 = r0.f67864c
            java.lang.Float r4 = r0.f67865d
            r5 = 0
            if (r1 == 0) goto L21
            if (r3 == 0) goto L21
            oi.a<java.lang.Float> r6 = r1.f80147a
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r3 = r3.floatValue()
            float r6 = r6 - r3
            goto L22
        L21:
            r6 = r5
        L22:
            if (r2 == 0) goto L38
            if (r4 == 0) goto L38
            oi.a<java.lang.Float> r3 = r2.f80147a
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r4 = r4.floatValue()
            float r3 = r3 - r4
            goto L39
        L38:
            r3 = r5
        L39:
            int r4 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r4 != 0) goto L43
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L43
            goto Lb5
        L43:
            int r3 = r0.f67862a
            androidx.compose.ui.platform.b r7 = r7.f68040b
            int r3 = r7.A(r3)
            F.k r4 = r7.s()
            int r5 = r7.f30141x
            java.lang.Object r4 = r4.b(r5)
            w1.A r4 = (p447w1.A) r4
            if (r4 == 0) goto L6b
            y2.j r5 = r7.f30107H     // Catch: java.lang.IllegalStateException -> L69
            if (r5 == 0) goto L6b
            android.graphics.Rect r4 = r7.k(r4)     // Catch: java.lang.IllegalStateException -> L69
            android.view.accessibility.AccessibilityNodeInfo r5 = r5.f84798a     // Catch: java.lang.IllegalStateException -> L69
            r5.setBoundsInScreen(r4)     // Catch: java.lang.IllegalStateException -> L69
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.IllegalStateException -> L69
            goto L6b
        L69:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L6b:
            F.k r4 = r7.s()
            int r5 = r7.f30142y
            java.lang.Object r4 = r4.b(r5)
            w1.A r4 = (p447w1.A) r4
            if (r4 == 0) goto L8b
            y2.j r5 = r7.f30108L     // Catch: java.lang.IllegalStateException -> L89
            if (r5 == 0) goto L8b
            android.graphics.Rect r4 = r7.k(r4)     // Catch: java.lang.IllegalStateException -> L89
            android.view.accessibility.AccessibilityNodeInfo r5 = r5.f84798a     // Catch: java.lang.IllegalStateException -> L89
            r5.setBoundsInScreen(r4)     // Catch: java.lang.IllegalStateException -> L89
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.IllegalStateException -> L89
            goto L8b
        L89:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        L8b:
            androidx.compose.ui.platform.a r4 = r7.f30121d
            r4.invalidate()
            F.k r4 = r7.s()
            java.lang.Object r4 = r4.b(r3)
            w1.A r4 = (p447w1.A) r4
            if (r4 == 0) goto Lb5
            w1.y r4 = r4.f80043a
            if (r4 == 0) goto Lb5
            o1.E r4 = r4.f80188c
            if (r4 == 0) goto Lb5
            if (r1 == 0) goto Lab
            F.B<w1.n> r5 = r7.f30110Q
            r5.i(r3, r1)
        Lab:
            if (r2 == 0) goto Lb2
            F.B<w1.n> r5 = r7.f30111T
            r5.i(r3, r2)
        Lb2:
            r7.w(r4)
        Lb5:
            if (r1 == 0) goto Lc1
            oi.a<java.lang.Float> r7 = r1.f80147a
            java.lang.Object r7 = r7.invoke()
            java.lang.Float r7 = (java.lang.Float) r7
            r0.f67864c = r7
        Lc1:
            if (r2 == 0) goto Lcd
            oi.a<java.lang.Float> r7 = r2.f80147a
            java.lang.Object r7 = r7.invoke()
            java.lang.Float r7 = (java.lang.Float) r7
            r0.f67865d = r7
        Lcd:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
