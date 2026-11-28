package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements android.animation.TypeEvaluator<android.graphics.Rect> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.Rect f77328a;

    @Override // android.animation.TypeEvaluator
    public final android.graphics.Rect evaluate(float r5, android.graphics.Rect r6, android.graphics.Rect r7) {
            r4 = this;
            android.graphics.Rect r6 = (android.graphics.Rect) r6
            android.graphics.Rect r7 = (android.graphics.Rect) r7
            int r0 = r6.left
            int r1 = r7.left
            int r1 = r1 - r0
            float r1 = (float) r1
            float r1 = r1 * r5
            int r1 = (int) r1
            int r0 = r0 + r1
            int r1 = r6.top
            int r2 = r7.top
            int r2 = r2 - r1
            float r2 = (float) r2
            float r2 = r2 * r5
            int r2 = (int) r2
            int r1 = r1 + r2
            int r2 = r6.right
            int r3 = r7.right
            int r3 = r3 - r2
            float r3 = (float) r3
            float r3 = r3 * r5
            int r3 = (int) r3
            int r2 = r2 + r3
            int r6 = r6.bottom
            int r7 = r7.bottom
            int r7 = r7 - r6
            float r7 = (float) r7
            float r7 = r7 * r5
            int r5 = (int) r7
            int r6 = r6 + r5
            android.graphics.Rect r4 = r4.f77328a
            if (r4 != 0) goto L32
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>(r0, r1, r2, r6)
            return r4
        L32:
            r4.set(r0, r1, r2, r6)
            return r4
    }
}
