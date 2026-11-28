package p631f2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.AbstractC8838b;
import androidx.constraintlayout.widget.ConstraintLayout;
import p650g2.C18632d;

/* JADX INFO: renamed from: f2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C18372o extends AbstractC8838b implements C18374q.i {

    /* JADX INFO: renamed from: j */
    public boolean f59150j;

    /* JADX INFO: renamed from: k */
    public boolean f59151k;

    /* JADX INFO: renamed from: l */
    public float f59152l;

    /* JADX INFO: renamed from: x */
    public View[] f59153x;

    public C18372o(Context context) {
        super(context);
        this.f59150j = false;
        this.f59151k = false;
    }

    public float getProgress() {
        return this.f59152l;
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: h */
    public final void mo11530h(AttributeSet attributeSet) {
        super.mo11530h(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60072n);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f59150j = typedArrayObtainStyledAttributes.getBoolean(index, this.f59150j);
                } else if (index == 0) {
                    this.f59151k = typedArrayObtainStyledAttributes.getBoolean(index, this.f59151k);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f59152l = f10;
        int i10 = 0;
        if (this.f30728b <= 0) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            int childCount = viewGroup.getChildCount();
            while (i10 < childCount) {
                boolean z10 = viewGroup.getChildAt(i10) instanceof C18372o;
                i10++;
            }
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) getParent();
        View[] viewArr = this.f30733g;
        if (viewArr == null || viewArr.length != this.f30728b) {
            this.f30733g = new View[this.f30728b];
        }
        for (int i11 = 0; i11 < this.f30728b; i11++) {
            this.f30733g[i11] = constraintLayout.m11536c(this.f30727a[i11]);
        }
        this.f59153x = this.f30733g;
        while (i10 < this.f30728b) {
            View view = this.f59153x[i10];
            i10++;
        }
    }

    public C18372o(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f59150j = false;
        this.f59151k = false;
        mo11530h(attributeSet);
    }

    public C18372o(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f59150j = false;
        this.f59151k = false;
        mo11530h(attributeSet);
    }
}
