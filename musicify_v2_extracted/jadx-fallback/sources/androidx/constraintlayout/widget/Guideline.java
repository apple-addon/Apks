package androidx.constraintlayout.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends android.view.View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30272a;

    public Guideline(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1
            r0.f30272a = r1
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public Guideline(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 1
            r0.f30272a = r1
            r1 = 8
            super.setVisibility(r1)
            return
    }

    public Guideline(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 1
            r0.f30272a = r1
            r1 = 8
            super.setVisibility(r1)
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void draw(android.graphics.Canvas r1) {
            r0 = this;
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    public void setFilterRedundantCalls(boolean r1) {
            r0 = this;
            r0.f30272a = r1
            return
    }

    public void setGuidelineBegin(int r3) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            boolean r1 = r2.f30272a
            if (r1 == 0) goto Lf
            int r1 = r0.f30222a
            if (r1 != r3) goto Lf
            return
        Lf:
            r0.f30222a = r3
            r2.setLayoutParams(r0)
            return
    }

    public void setGuidelineEnd(int r3) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            boolean r1 = r2.f30272a
            if (r1 == 0) goto Lf
            int r1 = r0.f30224b
            if (r1 != r3) goto Lf
            return
        Lf:
            r0.f30224b = r3
            r2.setLayoutParams(r0)
            return
    }

    public void setGuidelinePercent(float r3) {
            r2 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            boolean r1 = r2.f30272a
            if (r1 == 0) goto L11
            float r1 = r0.f30226c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L11
            return
        L11:
            r0.f30226c = r3
            r2.setLayoutParams(r0)
            return
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
            r0 = this;
            return
    }
}
