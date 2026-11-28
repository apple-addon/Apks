package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import p048c2.f;
import p048c2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30177k;
    public p048c2.a l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.l.f36374y0;
    }

    public int getMargin() {
        return this.l.f36375z0;
    }

    public int getType() {
        return this.f30176j;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void h(AttributeSet attributeSet) {
        super.h(attributeSet);
        this.l = new p048c2.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p134g2.d.f58507b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.l.f36374y0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.l.f36375z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f30285d = this.l;
        k();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(c.a aVar, j jVar, d.a aVar2, SparseArray sparseArray) {
        super.i(aVar, jVar, aVar2, sparseArray);
        if (jVar instanceof p048c2.a) {
            p048c2.a aVar3 = (p048c2.a) jVar;
            boolean z10 = ((f) jVar.f36423W).f36473A0;
            c.b bVar = aVar.f30303e;
            l(aVar3, bVar.f30358g0, z10);
            aVar3.f36374y0 = bVar.f30373o0;
            aVar3.f36375z0 = bVar.f30360h0;
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(p048c2.e eVar, boolean z10) {
        l(eVar, this.f30176j, z10);
    }

    public final void l(p048c2.e eVar, int i10, boolean z10) {
        this.f30177k = i10;
        if (z10) {
            int i11 = this.f30176j;
            if (i11 == 5) {
                this.f30177k = 1;
            } else if (i11 == 6) {
                this.f30177k = 0;
            }
        } else {
            int i12 = this.f30176j;
            if (i12 == 5) {
                this.f30177k = 0;
            } else if (i12 == 6) {
                this.f30177k = 1;
            }
        }
        if (eVar instanceof p048c2.a) {
            ((p048c2.a) eVar).f36373x0 = this.f30177k;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.l.f36374y0 = z10;
    }

    public void setDpMargin(int i10) {
        this.l.f36375z0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.l.f36375z0 = i10;
    }

    public void setType(int i10) {
        this.f30176j = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}
