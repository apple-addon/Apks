package p650g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.AbstractC8838b;
import androidx.constraintlayout.widget.ConstraintLayout;
import p573c2.C10119m;

/* JADX INFO: renamed from: g2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18635g extends AbstractC8838b {

    /* JADX INFO: renamed from: j */
    public boolean f60096j;

    /* JADX INFO: renamed from: k */
    public boolean f60097k;

    public AbstractC18635g(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: e */
    public final void mo11556e(ConstraintLayout constraintLayout) {
        m11555d(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: h */
    public void mo11530h(AttributeSet attributeSet) {
        super.mo11530h(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60060b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 6) {
                    this.f60096j = true;
                } else if (index == 22) {
                    this.f60097k = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f60096j || this.f60097k) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f30728b; i10++) {
                    View viewM11536c = constraintLayout.m11536c(this.f30727a[i10]);
                    if (viewM11536c != null) {
                        if (this.f60096j) {
                            viewM11536c.setVisibility(visibility);
                        }
                        if (this.f60097k && elevation > 0.0f) {
                            viewM11536c.setTranslationZ(viewM11536c.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m11555d((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m11555d((ConstraintLayout) parent);
    }

    public AbstractC18635g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AbstractC18635g(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: l */
    public void mo11533l(C10119m c10119m, int i10, int i11) {
    }
}
