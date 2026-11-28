package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class t extends RecyclerView.y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    public PointF f33593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DisplayMetrics f33594k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f33595m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearInterpolator f33591h = new LinearInterpolator();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DecelerateInterpolator f33592i = new DecelerateInterpolator();
    public boolean l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f33596n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f33597o = 0;

    @SuppressLint({"UnknownNullness"})
    public t(Context context) {
        this.f33594k = context.getResources().getDisplayMetrics();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    @SuppressLint({"UnknownNullness"})
    public final void c(int i10, int i11, RecyclerView.y.a aVar) {
        if (this.f33291b.f33139H.J() == 0) {
            f();
            return;
        }
        int i12 = this.f33596n;
        int i13 = i12 - i10;
        if (i12 * i13 <= 0) {
            i13 = 0;
        }
        this.f33596n = i13;
        int i14 = this.f33597o;
        int i15 = i14 - i11;
        int i16 = i14 * i15 > 0 ? i15 : 0;
        this.f33597o = i16;
        if (i13 == 0 && i16 == 0) {
            PointF pointFA = a(this.f33290a);
            if (pointFA != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    float f11 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                    float f12 = pointFA.x / fSqrt;
                    pointFA.x = f12;
                    float f13 = pointFA.y / fSqrt;
                    pointFA.y = f13;
                    this.f33593j = pointFA;
                    this.f33596n = (int) (f12 * 10000.0f);
                    this.f33597o = (int) (f13 * 10000.0f);
                    aVar.b((int) (this.f33596n * 1.2f), (int) (this.f33597o * 1.2f), (int) (l(10000) * 1.2f), this.f33591h);
                    return;
                }
            }
            aVar.f33300d = this.f33290a;
            f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    public final void d() {
        this.f33597o = 0;
        this.f33596n = 0;
        this.f33593j = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // androidx.recyclerview.widget.RecyclerView.y
    @SuppressLint({"UnknownNullness"})
    public void e(View view, RecyclerView.z zVar, RecyclerView.y.a aVar) {
        int i10;
        PointF pointF = this.f33593j;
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
        int iH = h(view, i10);
        PointF pointF2 = this.f33593j;
        if (pointF2 != null) {
            float f11 = pointF2.y;
            if (f11 != 0.0f) {
                i11 = f11 > 0.0f ? 1 : -1;
            }
        }
        int i12 = i(view, i11);
        int iK = k((int) Math.sqrt((i12 * i12) + (iH * iH)));
        if (iK > 0) {
            aVar.b(-iH, -i12, iK, this.f33592i);
        }
    }

    public int g(int i10, int i11, int i12, int i13, int i14) {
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
    public int h(View view, int i10) {
        RecyclerView.n nVar = this.f33292c;
        if (nVar == null || !nVar.r()) {
            return 0;
        }
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        return g(RecyclerView.n.O(view) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin, RecyclerView.n.R(view) + ((ViewGroup.MarginLayoutParams) oVar).rightMargin, nVar.getPaddingLeft(), nVar.f33249H - nVar.getPaddingRight(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    public int i(View view, int i10) {
        RecyclerView.n nVar = this.f33292c;
        if (nVar == null || !nVar.s()) {
            return 0;
        }
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        return g(RecyclerView.n.S(view) - ((ViewGroup.MarginLayoutParams) oVar).topMargin, RecyclerView.n.M(view) + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin, nVar.getPaddingTop(), nVar.f33250L - nVar.getPaddingBottom(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    public float j(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public final int k(int i10) {
        return (int) Math.ceil(((double) l(i10)) / 0.3356d);
    }

    public int l(int i10) {
        float fAbs = Math.abs(i10);
        if (!this.l) {
            this.f33595m = j(this.f33594k);
            this.l = true;
        }
        return (int) Math.ceil(fAbs * this.f33595m);
    }
}
