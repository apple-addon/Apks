package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.viewpager2.widget.a f33995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewPager2 f33996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2.k f33997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinearLayoutManager f33998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f34001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f34005k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f34007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34008c;
    }

    public d(ViewPager2 viewPager2) {
        this.f33996b = viewPager2;
        ViewPager2.k kVar = viewPager2.f33971k;
        this.f33997c = kVar;
        this.f33998d = (LinearLayoutManager) kVar.getLayoutManager();
        this.f34001g = new a();
        f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        androidx.viewpager2.widget.a aVar;
        androidx.viewpager2.widget.a aVar2;
        int i11 = this.f33999e;
        boolean z10 = true;
        if (!(i11 == 1 && this.f34000f == 1) && i10 == 1) {
            this.f33999e = 1;
            int i12 = this.f34003i;
            if (i12 != -1) {
                this.f34002h = i12;
                this.f34003i = -1;
            } else if (this.f34002h == -1) {
                this.f34002h = this.f33998d.e1();
            }
            e(1);
            return;
        }
        if ((i11 == 1 || i11 == 4) && i10 == 2) {
            if (this.f34005k) {
                e(2);
                this.f34004j = true;
                return;
            }
            return;
        }
        if (i11 != 1 && i11 != 4) {
            z10 = false;
        }
        a aVar3 = this.f34001g;
        if (z10 && i10 == 0) {
            g();
            if (!this.f34005k) {
                int i13 = aVar3.f34006a;
                if (i13 != -1 && (aVar2 = this.f33995a) != null) {
                    aVar2.b(0.0f, i13, 0);
                }
            } else if (aVar3.f34008c == 0) {
                int i14 = this.f34002h;
                int i15 = aVar3.f34006a;
                if (i14 != i15 && (aVar = this.f33995a) != null) {
                    aVar.c(i15);
                }
            }
            e(0);
            f();
        }
        if (this.f33999e == 2 && i10 == 0 && this.l) {
            g();
            if (aVar3.f34008c == 0) {
                int i16 = this.f34003i;
                int i17 = aVar3.f34006a;
                if (i16 != i17) {
                    if (i17 == -1) {
                        i17 = 0;
                    }
                    androidx.viewpager2.widget.a aVar4 = this.f33995a;
                    if (aVar4 != null) {
                        aVar4.c(i17);
                    }
                }
                e(0);
                f();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        int i12;
        androidx.viewpager2.widget.a aVar;
        this.f34005k = true;
        g();
        boolean z10 = this.f34004j;
        a aVar2 = this.f34001g;
        if (z10) {
            this.f34004j = false;
            if (i11 <= 0) {
                if (i11 == 0) {
                    if ((i10 < 0) == (this.f33996b.f33968g.U() == 1)) {
                        if (aVar2.f34008c != 0) {
                            i12 = aVar2.f34006a + 1;
                        }
                    }
                }
                i12 = aVar2.f34006a;
            } else if (aVar2.f34008c != 0) {
                i12 = aVar2.f34006a + 1;
            } else {
                i12 = aVar2.f34006a;
            }
            this.f34003i = i12;
            if (this.f34002h != i12 && (aVar = this.f33995a) != null) {
                aVar.c(i12);
            }
        } else if (this.f33999e == 0) {
            int i13 = aVar2.f34006a;
            if (i13 == -1) {
                i13 = 0;
            }
            androidx.viewpager2.widget.a aVar3 = this.f33995a;
            if (aVar3 != null) {
                aVar3.c(i13);
            }
        }
        int i14 = aVar2.f34006a;
        if (i14 == -1) {
            i14 = 0;
        }
        float f10 = aVar2.f34007b;
        int i15 = aVar2.f34008c;
        androidx.viewpager2.widget.a aVar4 = this.f33995a;
        if (aVar4 != null) {
            aVar4.b(f10, i14, i15);
        }
        int i16 = aVar2.f34006a;
        int i17 = this.f34003i;
        if ((i16 == i17 || i17 == -1) && aVar2.f34008c == 0 && this.f34000f != 1) {
            e(0);
            f();
        }
    }

    public final void e(int i10) {
        if ((this.f33999e == 3 && this.f34000f == 0) || this.f34000f == i10) {
            return;
        }
        this.f34000f = i10;
        androidx.viewpager2.widget.a aVar = this.f33995a;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public final void f() {
        this.f33999e = 0;
        this.f34000f = 0;
        a aVar = this.f34001g;
        aVar.f34006a = -1;
        aVar.f34007b = 0.0f;
        aVar.f34008c = 0;
        this.f34002h = -1;
        this.f34003i = -1;
        this.f34004j = false;
        this.f34005k = false;
        this.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[LOOP:2: B:64:0x013c->B:67:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b A[SYNTHETIC] */
    public final void g() {
        int top;
        int iJ;
        int top2;
        int i10;
        int bottom;
        int i11;
        LinearLayoutManager linearLayoutManager = this.f33998d;
        int iE1 = linearLayoutManager.e1();
        a aVar = this.f34001g;
        aVar.f34006a = iE1;
        if (iE1 == -1) {
            aVar.f34006a = -1;
            aVar.f34007b = 0.0f;
            aVar.f34008c = 0;
            return;
        }
        View viewE = linearLayoutManager.E(iE1);
        if (viewE == null) {
            aVar.f34006a = -1;
            aVar.f34007b = 0.0f;
            aVar.f34008c = 0;
            return;
        }
        int i12 = ((RecyclerView.o) viewE.getLayoutParams()).f33270b.left;
        int i13 = ((RecyclerView.o) viewE.getLayoutParams()).f33270b.right;
        int i14 = ((RecyclerView.o) viewE.getLayoutParams()).f33270b.top;
        int i15 = ((RecyclerView.o) viewE.getLayoutParams()).f33270b.bottom;
        ViewGroup.LayoutParams layoutParams = viewE.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i12 += marginLayoutParams.leftMargin;
            i13 += marginLayoutParams.rightMargin;
            i14 += marginLayoutParams.topMargin;
            i15 += marginLayoutParams.bottomMargin;
        }
        int height = viewE.getHeight() + i14 + i15;
        int width = viewE.getWidth() + i12 + i13;
        int i16 = linearLayoutManager.f33085M;
        ViewPager2.k kVar = this.f33997c;
        if (i16 == 0) {
            top = (viewE.getLeft() - i12) - kVar.getPaddingLeft();
            if (this.f33996b.f33968g.U() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewE.getTop() - i14) - kVar.getPaddingTop();
        }
        int i17 = -top;
        aVar.f34008c = i17;
        if (i17 >= 0) {
            aVar.f34007b = height != 0 ? i17 / height : 0.0f;
            return;
        }
        int iJ2 = linearLayoutManager.J();
        if (iJ2 != 0) {
            boolean z10 = linearLayoutManager.f33085M == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iJ2, 2);
            for (int i18 = 0; i18 < iJ2; i18++) {
                View viewI = linearLayoutManager.I(i18);
                if (viewI == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewI.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : B5.b.f896a;
                int[] iArr2 = iArr[i18];
                if (z10) {
                    top2 = viewI.getLeft();
                    i10 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewI.getTop();
                    i10 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i10;
                int[] iArr3 = iArr[i18];
                if (z10) {
                    bottom = viewI.getRight();
                    i11 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewI.getBottom();
                    i11 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i11;
            }
            Arrays.sort(iArr, new B5.a());
            int i19 = 1;
            while (true) {
                if (i19 >= iJ2) {
                    int[] iArr4 = iArr[0];
                    int i20 = iArr4[1];
                    int i21 = iArr4[0];
                    int i22 = i20 - i21;
                    if (i21 <= 0 && iArr[iJ2 - 1][1] >= i22) {
                        if (linearLayoutManager.J() <= 1) {
                        }
                    }
                } else if (iArr[i19 - 1][1] == iArr[i19][0]) {
                    i19++;
                }
                iJ = linearLayoutManager.J();
                for (int i23 = 0; i23 < iJ; i23++) {
                    if (!B5.b.a(linearLayoutManager.I(i23))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.J() <= 1) {
            iJ = linearLayoutManager.J();
            while (i23 < iJ) {
                if (!B5.b.a(linearLayoutManager.I(i23))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(F9.c.a(aVar.f34008c, "Page can only be offset by a positive amount, not by "));
    }
}
