package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import p573c2.C10107a;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10116j;
import p650g2.C18632d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Barrier extends AbstractC8838b {

    /* JADX INFO: renamed from: j */
    public int f30617j;

    /* JADX INFO: renamed from: k */
    public int f30618k;

    /* JADX INFO: renamed from: l */
    public C10107a f30619l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f30619l.f36938y0;
    }

    public int getMargin() {
        return this.f30619l.f36939z0;
    }

    public int getType() {
        return this.f30617j;
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: h */
    public final void mo11530h(AttributeSet attributeSet) {
        super.mo11530h(attributeSet);
        this.f30619l = new C10107a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60060b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.f30619l.f36938y0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.f30619l.f36939z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f30730d = this.f30619l;
        m11559k();
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: i */
    public final void mo11531i(C8839c.a aVar, C10116j c10116j, C8840d.a aVar2, SparseArray sparseArray) {
        super.mo11531i(aVar, c10116j, aVar2, sparseArray);
        if (c10116j instanceof C10107a) {
            C10107a c10107a = (C10107a) c10116j;
            boolean z10 = ((C10112f) c10116j.f36988W).f37040A0;
            C8839c.b bVar = aVar.f30748e;
            m11534l(c10107a, bVar.f30804g0, z10);
            c10107a.f36938y0 = bVar.f30820o0;
            c10107a.f36939z0 = bVar.f30806h0;
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC8838b
    /* JADX INFO: renamed from: j */
    public final void mo11532j(C10111e c10111e, boolean z10) {
        m11534l(c10111e, this.f30617j, z10);
    }

    /* JADX INFO: renamed from: l */
    public final void m11534l(C10111e c10111e, int i10, boolean z10) {
        this.f30618k = i10;
        if (z10) {
            int i11 = this.f30617j;
            if (i11 == 5) {
                this.f30618k = 1;
            } else if (i11 == 6) {
                this.f30618k = 0;
            }
        } else {
            int i12 = this.f30617j;
            if (i12 == 5) {
                this.f30618k = 0;
            } else if (i12 == 6) {
                this.f30618k = 1;
            }
        }
        if (c10111e instanceof C10107a) {
            ((C10107a) c10111e).f36937x0 = this.f30618k;
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f30619l.f36938y0 = z10;
    }

    public void setDpMargin(int i10) {
        this.f30619l.f36939z0 = (int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i10) {
        this.f30619l.f36939z0 = i10;
    }

    public void setType(int i10) {
        this.f30617j = i10;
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
