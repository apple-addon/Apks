package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9451t extends RecyclerView.AbstractC9424y {

    /* JADX INFO: renamed from: j */
    @SuppressLint({"UnknownNullness"})
    public PointF f34105j;

    /* JADX INFO: renamed from: k */
    public final DisplayMetrics f34106k;

    /* JADX INFO: renamed from: m */
    public float f34108m;

    /* JADX INFO: renamed from: h */
    public final LinearInterpolator f34103h = new LinearInterpolator();

    /* JADX INFO: renamed from: i */
    public final DecelerateInterpolator f34104i = new DecelerateInterpolator();

    /* JADX INFO: renamed from: l */
    public boolean f34107l = false;

    /* JADX INFO: renamed from: n */
    public int f34109n = 0;

    /* JADX INFO: renamed from: o */
    public int f34110o = 0;

    @SuppressLint({"UnknownNullness"})
    public C9451t(Context context) {
        this.f34106k = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: c */
    public final void mo13632c(int i10, int i11, RecyclerView.AbstractC9424y.a aVar) {
        if (this.f33796b.f33641H.m13579J() == 0) {
            m13634f();
            return;
        }
        int i12 = this.f34109n;
        int i13 = i12 - i10;
        if (i12 * i13 <= 0) {
            i13 = 0;
        }
        this.f34109n = i13;
        int i14 = this.f34110o;
        int i15 = i14 - i11;
        int i16 = i14 * i15 > 0 ? i15 : 0;
        this.f34110o = i16;
        if (i13 == 0 && i16 == 0) {
            PointF pointFMo13630a = mo13630a(this.f33795a);
            if (pointFMo13630a != null) {
                float f10 = pointFMo13630a.x;
                if (f10 != 0.0f || pointFMo13630a.y != 0.0f) {
                    float f11 = pointFMo13630a.y;
                    float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                    float f12 = pointFMo13630a.x / fSqrt;
                    pointFMo13630a.x = f12;
                    float f13 = pointFMo13630a.y / fSqrt;
                    pointFMo13630a.y = f13;
                    this.f34105j = pointFMo13630a;
                    this.f34109n = (int) (f12 * 10000.0f);
                    this.f34110o = (int) (f13 * 10000.0f);
                    aVar.m13636b((int) (this.f34109n * 1.2f), (int) (this.f34110o * 1.2f), (int) (mo13296l(10000) * 1.2f), this.f34103h);
                    return;
                }
            }
            aVar.f33805d = this.f33795a;
            m13634f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y
    /* JADX INFO: renamed from: d */
    public final void mo13633d() {
        this.f34110o = 0;
        this.f34109n = 0;
        this.f34105j = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9424y
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: e */
    public void mo13294e(View view, RecyclerView.C9425z c9425z, RecyclerView.AbstractC9424y.a aVar) {
        int i10;
        PointF pointF = this.f34105j;
        int i11 = 0;
        if (pointF != null) {
            float f10 = pointF.x;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = f10 > 0.0f ? 1 : -1;
            }
        } else {
            i10 = 0;
        }
        int iMo13779h = mo13779h(view, i10);
        PointF pointF2 = this.f34105j;
        if (pointF2 != null) {
            float f11 = pointF2.y;
            if (f11 != 0.0f) {
                i11 = f11 > 0.0f ? 1 : -1;
            }
        }
        int iMo13780i = mo13780i(view, i11);
        int iM13781k = m13781k((int) Math.sqrt((iMo13780i * iMo13780i) + (iMo13779h * iMo13779h)));
        if (iM13781k > 0) {
            aVar.m13636b(-iMo13779h, -iMo13780i, iM13781k, this.f34104i);
        }
    }

    /* JADX INFO: renamed from: g */
    public int m13778g(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: h */
    public int mo13779h(View view, int i10) {
        RecyclerView.AbstractC9413n abstractC9413n = this.f33797c;
        if (abstractC9413n == null || !abstractC9413n.mo13412r()) {
            return 0;
        }
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        return m13778g(RecyclerView.AbstractC9413n.m13561O(view) - ((ViewGroup.MarginLayoutParams) c9414o).leftMargin, RecyclerView.AbstractC9413n.m13564R(view) + ((ViewGroup.MarginLayoutParams) c9414o).rightMargin, abstractC9413n.getPaddingLeft(), abstractC9413n.f33753H - abstractC9413n.getPaddingRight(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: i */
    public int mo13780i(View view, int i10) {
        RecyclerView.AbstractC9413n abstractC9413n = this.f33797c;
        if (abstractC9413n == null || !abstractC9413n.mo13414s()) {
            return 0;
        }
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        return m13778g(RecyclerView.AbstractC9413n.m13565S(view) - ((ViewGroup.MarginLayoutParams) c9414o).topMargin, RecyclerView.AbstractC9413n.m13560M(view) + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin, abstractC9413n.getPaddingTop(), abstractC9413n.f33754L - abstractC9413n.getPaddingBottom(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: j */
    public float mo13295j(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: k */
    public final int m13781k(int i10) {
        return (int) Math.ceil(((double) mo13296l(i10)) / 0.3356d);
    }

    /* JADX INFO: renamed from: l */
    public int mo13296l(int i10) {
        float fAbs = Math.abs(i10);
        if (!this.f34107l) {
            this.f34108m = mo13295j(this.f34106k);
            this.f34107l = true;
        }
        return (int) Math.ceil(fAbs * this.f34108m);
    }
}
