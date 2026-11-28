package com.apple.android.music.common;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class SnappyGridLayoutManager extends RecyclerView.AbstractC9413n {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ int f41840Y = 0;

    /* JADX INFO: renamed from: M */
    public int f41841M;

    /* JADX INFO: renamed from: Q */
    public int f41842Q;

    /* JADX INFO: renamed from: T */
    public int f41843T;

    /* JADX INFO: renamed from: U */
    public boolean f41844U;

    /* JADX INFO: renamed from: V */
    public boolean f41845V;

    /* JADX INFO: renamed from: W */
    public Integer f41846W;

    /* JADX INFO: renamed from: X */
    public C12176x0 f41847X;

    static {
        Math.log(0.78d);
        Math.log(0.9d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: F */
    public final RecyclerView.C9414o mo13331F() {
        return new RecyclerView.C9414o(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: G0 */
    public final int mo13334G0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        if (m13579J() != 0) {
            int i11 = this.f41843T;
            int i12 = i11 == 0 ? 1 : 0;
            boolean z10 = (0 / 0) + i11 >= m13588T();
            if (i12 == 0 || !z10) {
                int i13 = i12 ^ 1;
                View viewM13578I = m13578I(z10 ? m13579J() - 1 : m13579J() - 2);
                View viewM13578I2 = m13578I(i13);
                int iMin = -i10;
                if (i10 > 0) {
                    if (z10 && viewM13578I != null) {
                        iMin = Math.max(iMin, ((this.f33753H - getPaddingRight()) - getPaddingLeft()) - RecyclerView.AbstractC9413n.m13564R(viewM13578I));
                    }
                } else if (i12 != 0 && viewM13578I2 != null) {
                    iMin = Math.min(iMin, -RecyclerView.AbstractC9413n.m13561O(viewM13578I2));
                }
                if (iMin != 0) {
                    mo13592d0(iMin);
                    if (i10 >= 0) {
                        if (!z10 && viewM13578I2 != null && RecyclerView.AbstractC9413n.m13561O(viewM13578I2) < (-((int) (this.f41841M * 0.01f)))) {
                            m15855U0(-2, c9420u, c9425z);
                        }
                    } else if (i12 == 0 && viewM13578I2 != null && RecyclerView.AbstractC9413n.m13561O(viewM13578I2) > ((int) (this.f41841M * 0.01f))) {
                        m15855U0(-1, c9420u, c9425z);
                    }
                    return -iMin;
                }
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: R0 */
    public final void mo13386R0(RecyclerView recyclerView, int i10) {
        if (i10 < 0) {
            return;
        }
        View viewMo13383E = mo13383E(i10);
        viewMo13383E.getClass();
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) viewMo13383E.getLayoutParams();
        RecyclerView.AbstractC9413n.m13561O(viewMo13383E);
        int i11 = ((ViewGroup.MarginLayoutParams) c9414o).leftMargin;
        RecyclerView.AbstractC9413n.m13564R(viewMo13383E);
        getPaddingLeft();
        getPaddingRight();
        if (i10 != 0) {
            m13588T();
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX INFO: renamed from: U0 */
    public final void m15855U0(int i10, RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        int left;
        boolean z10 = true;
        if (i10 == -3) {
            if (this.f41843T == 0) {
                left = 0;
            } else {
                View viewM13578I = m13578I(0);
                Integer num = this.f41846W;
                if (num != null) {
                    left = num.intValue();
                } else if (viewM13578I == null) {
                    left = 0;
                } else {
                    left = viewM13578I.getLeft();
                }
            }
            if (this.f41843T != 0) {
                View viewM13578I2 = m13578I(0);
                if (this.f41846W == null && viewM13578I2 != null) {
                    viewM13578I2.getRight();
                }
            }
        } else if (i10 == -2) {
            int i11 = this.f41843T;
            if (i11 > 0) {
                this.f41842Q++;
            }
            this.f41843T = i11 + 1;
            z10 = this.f41842Q != 0;
            left = m13578I(1).getLeft();
        } else if (i10 != -1) {
            left = 0;
        } else {
            int i12 = this.f41843T - 1;
            this.f41843T = i12;
            if (i12 > 0) {
                this.f41842Q--;
            }
            z10 = (0 / 0) + i12 < m13588T();
            left = m13578I(0).getLeft() - (this.f41843T == 0 ? 0 : this.f41841M);
        }
        this.f41846W = null;
        if (z10) {
            if (this.f41845V) {
                c9420u.m13613b();
                this.f41845V = false;
            }
            m13574D(c9420u);
            ArrayList<View> arrayList = new ArrayList(2);
            int i13 = this.f41842Q;
            if (i13 < c9425z.m13638b() && i13 >= 0) {
                View viewM13616e = c9420u.m13616e(i13);
                m13597m(viewM13616e);
                viewM13616e.measure(View.MeasureSpec.makeMeasureSpec(this.f41841M, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f41841M, 0));
                throw null;
            }
            for (View view : arrayList) {
                View viewFindViewById = view.findViewById(R.id.list_profile_icon_layout);
                int measuredHeight = viewFindViewById != null ? 0 - viewFindViewById.getMeasuredHeight() : 0;
                int i14 = this.f41841M + left;
                int measuredHeight2 = view.getMeasuredHeight() + measuredHeight;
                Rect rect = ((RecyclerView.C9414o) view.getLayoutParams()).f33775b;
                view.layout(rect.left + left, measuredHeight + rect.top, i14 - rect.right, measuredHeight2 - rect.bottom);
                left += this.f41841M;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: q0 */
    public final void mo13354q0(int i10, int i11) {
        if (this.f41843T <= m13588T() - 1) {
            int i12 = this.f41842Q;
            if (i12 > 0) {
                this.f41842Q = i12 - 1;
            }
            int i13 = this.f41843T;
            if (i13 > 0) {
                this.f41843T = i13 - 1;
            }
        }
        this.f41845V = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: r */
    public final boolean mo13412r() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: t0 */
    public final void mo13357t0(RecyclerView.C9420u c9420u, RecyclerView.C9425z c9425z) {
        C12176x0 c12176x0 = this.f41847X;
        if (c12176x0 != null) {
            this.f41846W = Integer.valueOf(c12176x0.f43900a);
        }
        if (m13588T() == 0) {
            m13574D(c9420u);
            return;
        }
        if (m13579J() == 0 && c9425z.f33814g) {
            return;
        }
        if (this.f41841M != 0) {
            m15855U0(-3, c9420u, c9425z);
            return;
        }
        View viewM13616e = c9420u.m13616e(0);
        float f10 = 0;
        int i10 = (int) ((f10 / f10) - f10);
        this.f41841M = i10;
        viewM13616e.measure(View.MeasureSpec.makeMeasureSpec(i10, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(this.f41841M, 0));
        RecyclerView.AbstractC9413n.m13562P(viewM13616e);
        m13574D(c9420u);
        c9420u.m13613b();
        this.f41842Q = 0;
        this.f41843T = 0;
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: u0 */
    public final void mo13358u0(RecyclerView.C9425z c9425z) {
        this.f41847X = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: v0 */
    public final void mo13419v0(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f41843T = bundle.getInt("FIRST_COMPLETELY_VISIBLE_POS");
            this.f41842Q = bundle.getInt("FIRST_VISIBLE_POS");
            this.f41844U = bundle.getBoolean("START_TOWARDS_END");
            this.f41845V = bundle.getBoolean("INVALIDATE_CACHE_VIEWS");
            this.f41847X = (C12176x0) bundle.getSerializable("PENDING_STATE");
            m13577F0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: w0 */
    public final Parcelable mo13422w0() {
        Bundle bundle = new Bundle();
        bundle.putInt("FIRST_COMPLETELY_VISIBLE_POS", this.f41843T);
        bundle.putInt("FIRST_VISIBLE_POS", this.f41842Q);
        bundle.putBoolean("START_TOWARDS_END", this.f41844U);
        bundle.putBoolean("INVALIDATE_CACHE_VIEWS", this.f41845V);
        C12176x0 c12176x0 = new C12176x0();
        int left = 0;
        if (this.f41843T != 0) {
            View viewM13578I = m13578I(0);
            Integer num = this.f41846W;
            if (num != null) {
                left = num.intValue();
            } else if (viewM13578I != null) {
                left = viewM13578I.getLeft();
            }
        }
        c12176x0.f43900a = left;
        bundle.putSerializable("PENDING_STATE", c12176x0);
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9413n
    /* JADX INFO: renamed from: g0 */
    public final void mo13595g0(RecyclerView recyclerView) {
    }
}
