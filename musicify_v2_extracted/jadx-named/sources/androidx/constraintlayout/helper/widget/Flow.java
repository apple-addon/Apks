package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.C8840d;
import p573c2.C10111e;
import p573c2.C10113g;
import p573c2.C10116j;
import p573c2.C10119m;
import p650g2.AbstractC18635g;
import p650g2.C18632d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC18635g {

    /* JADX INFO: renamed from: l */
    public C10113g f30616l;

    public Flow(Context context) {
        super(context);
    }

    @Override // p650g2.AbstractC18635g, androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: h */
    public final void mo11530h(AttributeSet attributeSet) {
        super.mo11530h(attributeSet);
        this.f30616l = new C10113g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60060b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f30616l.f37079a1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    C10113g c10113g = this.f30616l;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c10113g.f37122x0 = dimensionPixelSize;
                    c10113g.f37123y0 = dimensionPixelSize;
                    c10113g.f37124z0 = dimensionPixelSize;
                    c10113g.f37114A0 = dimensionPixelSize;
                } else if (index == 18) {
                    C10113g c10113g2 = this.f30616l;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c10113g2.f37124z0 = dimensionPixelSize2;
                    c10113g2.f37115B0 = dimensionPixelSize2;
                    c10113g2.f37116C0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f30616l.f37114A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f30616l.f37115B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f30616l.f37122x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f30616l.f37116C0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f30616l.f37123y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f30616l.f37077Y0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f30616l.f37061I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f30616l.f37062J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f30616l.f37063K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f30616l.f37065M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f30616l.f37064L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f30616l.f37066N0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f30616l.f37067O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f30616l.f37069Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f30616l.f37071S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f30616l.f37070R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f30616l.f37072T0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f30616l.f37068P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f30616l.f37075W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f30616l.f37076X0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f30616l.f37073U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f30616l.f37074V0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f30616l.f37078Z0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f30730d = this.f30616l;
        m11559k();
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: i */
    public final void mo11531i(C8839c.a aVar, C10116j c10116j, C8840d.a aVar2, SparseArray sparseArray) {
        super.mo11531i(aVar, c10116j, aVar2, sparseArray);
        if (c10116j instanceof C10113g) {
            C10113g c10113g = (C10113g) c10116j;
            int i10 = aVar2.f30660V;
            if (i10 != -1) {
                c10113g.f37079a1 = i10;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: j */
    public final void mo11532j(C10111e c10111e, boolean z10) {
        C10113g c10113g = this.f30616l;
        int i10 = c10113g.f37124z0;
        if (i10 > 0 || c10113g.f37114A0 > 0) {
            if (z10) {
                c10113g.f37115B0 = c10113g.f37114A0;
                c10113g.f37116C0 = i10;
            } else {
                c10113g.f37115B0 = i10;
                c10113g.f37116C0 = c10113g.f37114A0;
            }
        }
    }

    @Override // p650g2.AbstractC18635g
    /* JADX INFO: renamed from: l */
    public final void mo11533l(C10119m c10119m, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (c10119m == null) {
            setMeasuredDimension(0, 0);
        } else {
            c10119m.mo14069a0(mode, size, mode2, size2);
            setMeasuredDimension(c10119m.f37118E0, c10119m.f37119F0);
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b, android.view.View
    @SuppressLint({"WrongCall"})
    public final void onMeasure(int i10, int i11) {
        mo11533l(this.f30616l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f30616l.f37069Q0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f30616l.f37063K0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f30616l.f37070R0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f30616l.f37064L0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f30616l.f37075W0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f30616l.f37067O0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f30616l.f37073U0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f30616l.f37061I0 = i10;
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f30616l.f37071S0 = f10;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f30616l.f37065M0 = i10;
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f30616l.f37072T0 = f10;
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f30616l.f37066N0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f30616l.f37078Z0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f30616l.f37079a1 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        C10113g c10113g = this.f30616l;
        c10113g.f37122x0 = i10;
        c10113g.f37123y0 = i10;
        c10113g.f37124z0 = i10;
        c10113g.f37114A0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f30616l.f37123y0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f30616l.f37115B0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f30616l.f37116C0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f30616l.f37122x0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f30616l.f37076X0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f30616l.f37068P0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f30616l.f37074V0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f30616l.f37062J0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f30616l.f37077Y0 = i10;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
