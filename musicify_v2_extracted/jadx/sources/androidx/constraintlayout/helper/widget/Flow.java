package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.c;
import p048c2.e;
import p048c2.j;
import p048c2.m;
import p134g2.d;
import p134g2.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends g {
    public p048c2.g l;

    public Flow(Context context) {
        super(context);
    }

    @Override // p134g2.g, androidx.constraintlayout.widget.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.l = new p048c2.g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.f58507b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.l.f36512a1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    p048c2.g gVar = this.l;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar.f36554x0 = dimensionPixelSize;
                    gVar.f36555y0 = dimensionPixelSize;
                    gVar.f36556z0 = dimensionPixelSize;
                    gVar.f36546A0 = dimensionPixelSize;
                } else if (index == 18) {
                    p048c2.g gVar2 = this.l;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    gVar2.f36556z0 = dimensionPixelSize2;
                    gVar2.f36547B0 = dimensionPixelSize2;
                    gVar2.f36548C0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.l.f36546A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.l.f36547B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.l.f36554x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.l.f36548C0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.l.f36555y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.l.f36510Y0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.l.f36494I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.l.f36495J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.l.f36496K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.l.f36498M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.l.f36497L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.l.f36499N0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.l.f36500O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.l.f36502Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.l.f36504S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.l.f36503R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.l.f36505T0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.l.f36501P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.l.f36508W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.l.f36509X0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.l.f36506U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.l.f36507V0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.l.f36511Z0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f30285d = this.l;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(c.a aVar, j jVar, androidx.constraintlayout.widget.d.a aVar2, SparseArray sparseArray) {
        super.i(aVar, jVar, aVar2, sparseArray);
        if (jVar instanceof p048c2.g) {
            p048c2.g gVar = (p048c2.g) jVar;
            int i10 = aVar2.f30217V;
            if (i10 != -1) {
                gVar.f36512a1 = i10;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(e eVar, boolean z10) {
        p048c2.g gVar = this.l;
        int i10 = gVar.f36556z0;
        if (i10 > 0 || gVar.f36546A0 > 0) {
            if (z10) {
                gVar.f36547B0 = gVar.f36546A0;
                gVar.f36548C0 = i10;
            } else {
                gVar.f36547B0 = i10;
                gVar.f36548C0 = gVar.f36546A0;
            }
        }
    }

    @Override // p134g2.g
    public final void l(m mVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            mVar.a0(mode, size, mode2, size2);
            setMeasuredDimension(mVar.f36550E0, mVar.f36551F0);
        }
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    @SuppressLint({"WrongCall"})
    public final void onMeasure(int i10, int i11) {
        l(this.l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.l.f36502Q0 = f10;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.l.f36496K0 = i10;
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.l.f36503R0 = f10;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.l.f36497L0 = i10;
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.l.f36508W0 = i10;
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.l.f36500O0 = f10;
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.l.f36506U0 = i10;
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.l.f36494I0 = i10;
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.l.f36504S0 = f10;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.l.f36498M0 = i10;
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.l.f36505T0 = f10;
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.l.f36499N0 = i10;
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.l.f36511Z0 = i10;
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.l.f36512a1 = i10;
        requestLayout();
    }

    public void setPadding(int i10) {
        p048c2.g gVar = this.l;
        gVar.f36554x0 = i10;
        gVar.f36555y0 = i10;
        gVar.f36556z0 = i10;
        gVar.f36546A0 = i10;
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.l.f36555y0 = i10;
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.l.f36547B0 = i10;
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.l.f36548C0 = i10;
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.l.f36554x0 = i10;
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.l.f36509X0 = i10;
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.l.f36501P0 = f10;
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.l.f36507V0 = i10;
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.l.f36495J0 = i10;
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.l.f36510Y0 = i10;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
