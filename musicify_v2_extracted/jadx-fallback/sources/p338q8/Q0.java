package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q0 {
    public static final void a(android.view.View r3, int r4) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof com.google.android.material.progressindicator.LinearProgressIndicator
            if (r0 == 0) goto L22
            if (r4 <= 0) goto L1c
            com.google.android.material.progressindicator.LinearProgressIndicator r3 = (com.google.android.material.progressindicator.LinearProgressIndicator) r3
            int r0 = r3.getProgress()
            r1 = 0
            r2 = 1
            if (r2 > r0) goto L18
            if (r0 > r4) goto L18
            r1 = r2
        L18:
            r3.a(r4, r1)
            return
        L1c:
            com.google.android.material.progressindicator.LinearProgressIndicator r3 = (com.google.android.material.progressindicator.LinearProgressIndicator) r3
            r3.setProgress(r4)
            return
        L22:
            r3.toString()
            return
    }

    public static final void b(android.view.View r2, float r3, float r4, boolean r5, boolean r6) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof Bf.n
            if (r0 == 0) goto Ld
            r0 = r2
            Bf.n r0 = (Bf.n) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L2c
            Bf.j r2 = r0.getShapeAppearanceModel()
            Bf.j$a r2 = r2.g()
            V7.a r1 = new V7.a
            r1.<init>(r3, r4, r6)
            if (r5 == 0) goto L22
            r2.f1367i = r1
            goto L24
        L22:
            r2.f1369k = r1
        L24:
            Bf.j r2 = r2.a()
            r0.setShapeAppearanceModel(r2)
            return
        L2c:
            r2.toString()
            return
    }
}
