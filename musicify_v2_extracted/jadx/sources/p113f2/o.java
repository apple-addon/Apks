package p113f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import p134g2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class o extends b implements q.i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f57619j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f57620k;
    public float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View[] f57621x;

    public o(Context context) {
        super(context);
        this.f57619j = false;
        this.f57620k = false;
    }

    public float getProgress() {
        return this.l;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f58518n);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f57619j = typedArrayObtainStyledAttributes.getBoolean(index, this.f57619j);
                } else if (index == 0) {
                    this.f57620k = typedArrayObtainStyledAttributes.getBoolean(index, this.f57620k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.l = f10;
        int i10 = 0;
        if (this.f30283b <= 0) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int childCount = viewGroup.getChildCount();
            while (i10 < childCount) {
                boolean z10 = viewGroup.getChildAt(i10) instanceof o;
                i10++;
            }
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        View[] viewArr = this.f30288g;
        if (viewArr == null || viewArr.length != this.f30283b) {
            this.f30288g = new View[this.f30283b];
        }
        for (int i11 = 0; i11 < this.f30283b; i11++) {
            this.f30288g[i11] = constraintLayout.c(this.f30282a[i11]);
        }
        this.f57621x = this.f30288g;
        while (i10 < this.f30283b) {
            View view = this.f57621x[i10];
            i10++;
        }
    }

    public o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57619j = false;
        this.f57620k = false;
        h(attributeSet);
    }

    public o(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f57619j = false;
        this.f57620k = false;
        h(attributeSet);
    }
}
