package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: a */
    public boolean f30717a;

    public Guideline(Context context) {
        super(context);
        this.f30717a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z10) {
        this.f30717a = z10;
    }

    public void setGuidelineBegin(int i10) {
        ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) getLayoutParams();
        if (this.f30717a && c8835b.f30665a == i10) {
            return;
        }
        c8835b.f30665a = i10;
        setLayoutParams(c8835b);
    }

    public void setGuidelineEnd(int i10) {
        ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) getLayoutParams();
        if (this.f30717a && c8835b.f30667b == i10) {
            return;
        }
        c8835b.f30667b = i10;
        setLayoutParams(c8835b);
    }

    public void setGuidelinePercent(float f10) {
        ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) getLayoutParams();
        if (this.f30717a && c8835b.f30669c == f10) {
            return;
        }
        c8835b.f30669c = f10;
        setLayoutParams(c8835b);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30717a = true;
        super.setVisibility(8);
    }

    public Guideline(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30717a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }
}
