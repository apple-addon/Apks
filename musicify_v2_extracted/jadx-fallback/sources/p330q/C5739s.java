package p330q;

/* JADX INFO: renamed from: q.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5739s extends android.widget.RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.r f68871a;

    public C5739s(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5739s(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969759(0x7f04049f, float:1.7548209E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5739s(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.r r1 = new q.r
            r1.<init>(r0)
            r0.f68871a = r1
            r1.a(r2, r3)
            return
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int r2, int r3) {
            r1 = this;
            monitor-enter(r1)
            super.onMeasure(r2, r3)     // Catch: java.lang.Throwable -> L20
            q.r r3 = r1.f68871a     // Catch: java.lang.Throwable -> L20
            android.graphics.Bitmap r3 = r3.f68870b     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L22
            int r3 = r3.getWidth()     // Catch: java.lang.Throwable -> L20
            int r0 = r1.getNumStars()     // Catch: java.lang.Throwable -> L20
            int r3 = r3 * r0
            r0 = 0
            int r2 = android.view.View.resolveSizeAndState(r3, r2, r0)     // Catch: java.lang.Throwable -> L20
            int r3 = r1.getMeasuredHeight()     // Catch: java.lang.Throwable -> L20
            r1.setMeasuredDimension(r2, r3)     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r2 = move-exception
            goto L24
        L22:
            monitor-exit(r1)
            return
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r2
    }
}
