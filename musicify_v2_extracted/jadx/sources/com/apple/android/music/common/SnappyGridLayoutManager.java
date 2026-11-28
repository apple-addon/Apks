package com.apple.android.music.common;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class SnappyGridLayoutManager extends RecyclerView.n {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f40653Y = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f40654M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f40655Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f40656T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f40657U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f40658V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Integer f40659W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public x0 f40660X;

    static {
        Math.log(0.78d);
        Math.log(0.9d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o F() {
        return new RecyclerView.o(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        if (J() != 0) {
            int i11 = this.f40656T;
            int i12 = i11 == 0 ? 1 : 0;
            boolean z10 = (0 / 0) + i11 >= T();
            if (i12 == 0 || !z10) {
                int i13 = i12 ^ 1;
                View viewI = I(z10 ? J() - 1 : J() - 2);
                View viewI2 = I(i13);
                int iMin = -i10;
                if (i10 > 0) {
                    if (z10 && viewI != null) {
                        iMin = Math.max(iMin, ((this.f33249H - getPaddingRight()) - getPaddingLeft()) - RecyclerView.n.R(viewI));
                    }
                } else if (i12 != 0 && viewI2 != null) {
                    iMin = Math.min(iMin, -RecyclerView.n.O(viewI2));
                }
                if (iMin != 0) {
                    d0(iMin);
                    if (i10 >= 0) {
                        if (!z10 && viewI2 != null && RecyclerView.n.O(viewI2) < (-((int) (this.f40654M * 0.01f)))) {
                            U0(-2, uVar, zVar);
                        }
                    } else if (i12 == 0 && viewI2 != null && RecyclerView.n.O(viewI2) > ((int) (this.f40654M * 0.01f))) {
                        U0(-1, uVar, zVar);
                    }
                    return -iMin;
                }
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void R0(RecyclerView recyclerView, int i10) {
        if (i10 < 0) {
            return;
        }
        View viewE = E(i10);
        viewE.getClass();
        RecyclerView.o oVar = (RecyclerView.o) viewE.getLayoutParams();
        RecyclerView.n.O(viewE);
        int i11 = ((ViewGroup.MarginLayoutParams) oVar).leftMargin;
        RecyclerView.n.R(viewE);
        getPaddingLeft();
        getPaddingRight();
        if (i10 != 0) {
            T();
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    public final void U0(int i10, RecyclerView.u uVar, RecyclerView.z zVar) {
        int left;
        boolean z10 = true;
        if (i10 == -3) {
            if (this.f40656T == 0) {
                left = 0;
            } else {
                View viewI = I(0);
                Integer num = this.f40659W;
                if (num != null) {
                    left = num.intValue();
                } else if (viewI == null) {
                    left = 0;
                } else {
                    left = viewI.getLeft();
                }
            }
            if (this.f40656T != 0) {
                View viewI2 = I(0);
                if (this.f40659W == null && viewI2 != null) {
                    viewI2.getRight();
                }
            }
        } else if (i10 == -2) {
            int i11 = this.f40656T;
            if (i11 > 0) {
                this.f40655Q++;
            }
            this.f40656T = i11 + 1;
            z10 = this.f40655Q != 0;
            left = I(1).getLeft();
        } else if (i10 != -1) {
            left = 0;
        } else {
            int i12 = this.f40656T - 1;
            this.f40656T = i12;
            if (i12 > 0) {
                this.f40655Q--;
            }
            z10 = (0 / 0) + i12 < T();
            left = I(0).getLeft() - (this.f40656T == 0 ? 0 : this.f40654M);
        }
        this.f40659W = null;
        if (z10) {
            if (this.f40658V) {
                uVar.b();
                this.f40658V = false;
            }
            D(uVar);
            ArrayList<View> arrayList = new ArrayList(2);
            int i13 = this.f40655Q;
            if (i13 < zVar.b() && i13 >= 0) {
                View viewE = uVar.e(i13);
                m(viewE);
                viewE.measure(View.MeasureSpec.makeMeasureSpec(this.f40654M, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f40654M, 0));
                throw null;
            }
            for (View view : arrayList) {
                View viewFindViewById = view.findViewById(R.id.list_profile_icon_layout);
                int measuredHeight = viewFindViewById != null ? 0 - viewFindViewById.getMeasuredHeight() : 0;
                int i14 = this.f40654M + left;
                int measuredHeight2 = view.getMeasuredHeight() + measuredHeight;
                Rect rect = ((RecyclerView.o) view.getLayoutParams()).f33270b;
                view.layout(rect.left + left, measuredHeight + rect.top, i14 - rect.right, measuredHeight2 - rect.bottom);
                left += this.f40654M;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int i10, int i11) {
        if (this.f40656T <= T() - 1) {
            int i12 = this.f40655Q;
            if (i12 > 0) {
                this.f40655Q = i12 - 1;
            }
            int i13 = this.f40656T;
            if (i13 > 0) {
                this.f40656T = i13 - 1;
            }
        }
        this.f40658V = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void t0(RecyclerView.u uVar, RecyclerView.z zVar) {
        x0 x0Var = this.f40660X;
        if (x0Var != null) {
            this.f40659W = Integer.valueOf(x0Var.f42694a);
        }
        if (T() == 0) {
            D(uVar);
            return;
        }
        if (J() == 0 && zVar.f33309g) {
            return;
        }
        if (this.f40654M != 0) {
            U0(-3, uVar, zVar);
            return;
        }
        View viewE = uVar.e(0);
        float f10 = 0;
        int i10 = (int) ((f10 / f10) - f10);
        this.f40654M = i10;
        viewE.measure(View.MeasureSpec.makeMeasureSpec(i10, com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f40654M, 0));
        RecyclerView.n.P(viewE);
        D(uVar);
        uVar.b();
        this.f40655Q = 0;
        this.f40656T = 0;
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void u0(RecyclerView.z zVar) {
        this.f40660X = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void v0(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f40656T = bundle.getInt("FIRST_COMPLETELY_VISIBLE_POS");
            this.f40655Q = bundle.getInt("FIRST_VISIBLE_POS");
            this.f40657U = bundle.getBoolean("START_TOWARDS_END");
            this.f40658V = bundle.getBoolean("INVALIDATE_CACHE_VIEWS");
            this.f40660X = (x0) bundle.getSerializable("PENDING_STATE");
            F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable w0() {
        Bundle bundle = new Bundle();
        bundle.putInt("FIRST_COMPLETELY_VISIBLE_POS", this.f40656T);
        bundle.putInt("FIRST_VISIBLE_POS", this.f40655Q);
        bundle.putBoolean("START_TOWARDS_END", this.f40657U);
        bundle.putBoolean("INVALIDATE_CACHE_VIEWS", this.f40658V);
        x0 x0Var = new x0();
        int left = 0;
        if (this.f40656T != 0) {
            View viewI = I(0);
            Integer num = this.f40659W;
            if (num != null) {
                left = num.intValue();
            } else if (viewI != null) {
                left = viewI.getLeft();
            }
        }
        x0Var.f42694a = left;
        bundle.putSerializable("PENDING_STATE", x0Var);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(RecyclerView recyclerView) {
    }
}
