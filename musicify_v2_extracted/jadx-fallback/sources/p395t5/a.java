package p395t5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.widget.ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.animation.Animation.AnimationListener f76064a;

    @Override // android.view.View
    public final void onAnimationEnd() {
            r1 = this;
            super.onAnimationEnd()
            android.view.animation.Animation$AnimationListener r0 = r1.f76064a
            if (r0 == 0) goto Le
            android.view.animation.Animation r1 = r1.getAnimation()
            r0.onAnimationEnd(r1)
        Le:
            return
    }

    @Override // android.view.View
    public final void onAnimationStart() {
            r1 = this;
            super.onAnimationStart()
            android.view.animation.Animation$AnimationListener r0 = r1.f76064a
            if (r0 == 0) goto Le
            android.view.animation.Animation r1 = r1.getAnimation()
            r0.onAnimationStart(r1)
        Le:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            super.onMeasure(r1, r2)
            return
    }

    @Override // android.view.View
    public final void setBackgroundColor(int r2) {
            r1 = this;
            android.graphics.drawable.Drawable r0 = r1.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.ShapeDrawable
            if (r0 == 0) goto L15
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            android.graphics.drawable.ShapeDrawable r1 = (android.graphics.drawable.ShapeDrawable) r1
            android.graphics.Paint r1 = r1.getPaint()
            r1.setColor(r2)
        L15:
            return
    }
}
