package I5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static G5.c a(G5.o r6, androidx.window.extensions.layout.FoldingFeature r7) {
            java.lang.String r0 = "windowMetrics"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "oemFeature"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.getType()
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L19
            if (r0 == r1) goto L16
            goto L86
        L16:
            G5.c$a r0 = G5.c.a.f5027c
            goto L1b
        L19:
            G5.c$a r0 = G5.c.a.f5026b
        L1b:
            int r3 = r7.getState()
            if (r3 == r2) goto L27
            if (r3 == r1) goto L24
            goto L86
        L24:
            G5.b$b r1 = G5.b.C0055b.f5021c
            goto L29
        L27:
            G5.b$b r1 = G5.b.C0055b.f5020b
        L29:
            F5.b r2 = new F5.b
            android.graphics.Rect r3 = r7.getBounds()
            java.lang.String r4 = "getBounds(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r2.<init>(r3)
            android.graphics.Rect r6 = r6.a()
            int r3 = r2.a()
            if (r3 != 0) goto L48
            int r3 = r2.b()
            if (r3 != 0) goto L48
            goto L86
        L48:
            int r3 = r2.b()
            int r5 = r6.width()
            if (r3 == r5) goto L5d
            int r3 = r2.a()
            int r5 = r6.height()
            if (r3 == r5) goto L5d
            goto L86
        L5d:
            int r3 = r2.b()
            int r5 = r6.width()
            if (r3 >= r5) goto L72
            int r3 = r2.a()
            int r5 = r6.height()
            if (r3 >= r5) goto L72
            goto L86
        L72:
            int r3 = r2.b()
            int r5 = r6.width()
            if (r3 != r5) goto L88
            int r2 = r2.a()
            int r6 = r6.height()
            if (r2 != r6) goto L88
        L86:
            r6 = 0
            return r6
        L88:
            G5.c r6 = new G5.c
            F5.b r2 = new F5.b
            android.graphics.Rect r7 = r7.getBounds()
            kotlin.jvm.internal.l.f(r7, r4)
            r2.<init>(r7)
            r6.<init>(r2, r0, r1)
            return r6
    }

    public static G5.n b(G5.o r3, androidx.window.extensions.layout.WindowLayoutInfo r4) {
            java.lang.String r0 = "windowMetrics"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "info"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.List r4 = r4.getDisplayFeatures()
            java.lang.String r0 = "getDisplayFeatures(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L1e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r4.next()
            androidx.window.extensions.layout.DisplayFeature r1 = (androidx.window.extensions.layout.DisplayFeature) r1
            boolean r2 = r1 instanceof androidx.window.extensions.layout.FoldingFeature
            if (r2 == 0) goto L35
            androidx.window.extensions.layout.FoldingFeature r1 = (androidx.window.extensions.layout.FoldingFeature) r1
            G5.c r1 = a(r3, r1)
            goto L36
        L35:
            r1 = 0
        L36:
            if (r1 == 0) goto L1e
            r0.add(r1)
            goto L1e
        L3c:
            G5.n r3 = new G5.n
            r3.<init>(r0)
            return r3
    }
}
