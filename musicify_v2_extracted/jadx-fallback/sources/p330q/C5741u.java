package p330q;

/* JADX INFO: renamed from: q.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5741u extends android.widget.SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5742v f68872a;

    public C5741u(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5741u(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969809(0x7f0404d1, float:1.754831E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5741u(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.content.Context r1 = r0.getContext()
            p330q.S.a(r0, r1)
            q.v r1 = new q.v
            r1.<init>(r0)
            r0.f68872a = r1
            r1.a(r2, r3)
            return
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
            r2 = this;
            super.drawableStateChanged()
            q.v r2 = r2.f68872a
            android.graphics.drawable.Drawable r0 = r2.f68874e
            if (r0 == 0) goto L1e
            boolean r1 = r0.isStateful()
            if (r1 == 0) goto L1e
            q.u r2 = r2.f68873d
            int[] r1 = r2.getDrawableState()
            boolean r1 = r0.setState(r1)
            if (r1 == 0) goto L1e
            r2.invalidateDrawable(r0)
        L1e:
            return
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
            r0 = this;
            super.jumpDrawablesToCurrentState()
            q.v r0 = r0.f68872a
            android.graphics.drawable.Drawable r0 = r0.f68874e
            if (r0 == 0) goto Lc
            r0.jumpToCurrentState()
        Lc:
            return
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(android.graphics.Canvas r2) {
            r1 = this;
            monitor-enter(r1)
            super.onDraw(r2)     // Catch: java.lang.Throwable -> Lb
            q.v r0 = r1.f68872a     // Catch: java.lang.Throwable -> Lb
            r0.d(r2)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return
        Lb:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r2
    }
}
