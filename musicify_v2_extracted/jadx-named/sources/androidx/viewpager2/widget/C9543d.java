package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;
import p027B5.C0240a;
import p027B5.C0241b;
import p118F9.C1357c;

/* JADX INFO: renamed from: androidx.viewpager2.widget.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9543d extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public C9540a f34514a;

    /* JADX INFO: renamed from: b */
    public final ViewPager2 f34515b;

    /* JADX INFO: renamed from: c */
    public final ViewPager2.C9537k f34516c;

    /* JADX INFO: renamed from: d */
    public final LinearLayoutManager f34517d;

    /* JADX INFO: renamed from: e */
    public int f34518e;

    /* JADX INFO: renamed from: f */
    public int f34519f;

    /* JADX INFO: renamed from: g */
    public final a f34520g;

    /* JADX INFO: renamed from: h */
    public int f34521h;

    /* JADX INFO: renamed from: i */
    public int f34522i;

    /* JADX INFO: renamed from: j */
    public boolean f34523j;

    /* JADX INFO: renamed from: k */
    public boolean f34524k;

    /* JADX INFO: renamed from: l */
    public boolean f34525l;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f34526a;

        /* JADX INFO: renamed from: b */
        public float f34527b;

        /* JADX INFO: renamed from: c */
        public int f34528c;
    }

    public C9543d(ViewPager2 viewPager2) {
        this.f34515b = viewPager2;
        ViewPager2.C9537k c9537k = viewPager2.f34489k;
        this.f34516c = c9537k;
        this.f34517d = (LinearLayoutManager) c9537k.getLayoutManager();
        this.f34520g = new a();
        m13913f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        C9540a c9540a;
        C9540a c9540a2;
        int i11 = this.f34518e;
        boolean z10 = true;
        if (!(i11 == 1 && this.f34519f == 1) && i10 == 1) {
            this.f34518e = 1;
            int i12 = this.f34522i;
            if (i12 != -1) {
                this.f34521h = i12;
                this.f34522i = -1;
            } else if (this.f34521h == -1) {
                this.f34521h = this.f34517d.m13398e1();
            }
            m13912e(1);
            return;
        }
        if ((i11 == 1 || i11 == 4) && i10 == 2) {
            if (this.f34524k) {
                m13912e(2);
                this.f34523j = true;
                return;
            }
            return;
        }
        if (i11 != 1 && i11 != 4) {
            z10 = false;
        }
        a aVar = this.f34520g;
        if (z10 && i10 == 0) {
            m13914g();
            if (!this.f34524k) {
                int i13 = aVar.f34526a;
                if (i13 != -1 && (c9540a2 = this.f34514a) != null) {
                    c9540a2.mo13909b(0.0f, i13, 0);
                }
            } else if (aVar.f34528c == 0) {
                int i14 = this.f34521h;
                int i15 = aVar.f34526a;
                if (i14 != i15 && (c9540a = this.f34514a) != null) {
                    c9540a.mo216c(i15);
                }
            }
            m13912e(0);
            m13913f();
        }
        if (this.f34518e == 2 && i10 == 0 && this.f34525l) {
            m13914g();
            if (aVar.f34528c == 0) {
                int i16 = this.f34522i;
                int i17 = aVar.f34526a;
                if (i16 != i17) {
                    if (i17 == -1) {
                        i17 = 0;
                    }
                    C9540a c9540a3 = this.f34514a;
                    if (c9540a3 != null) {
                        c9540a3.mo216c(i17);
                    }
                }
                m13912e(0);
                m13913f();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        int i12;
        C9540a c9540a;
        this.f34524k = true;
        m13914g();
        boolean z10 = this.f34523j;
        a aVar = this.f34520g;
        if (z10) {
            this.f34523j = false;
            if (i11 <= 0) {
                if (i11 == 0) {
                    if ((i10 < 0) == (this.f34515b.f34486g.m13589U() == 1)) {
                        if (aVar.f34528c != 0) {
                            i12 = aVar.f34526a + 1;
                        }
                    }
                }
                i12 = aVar.f34526a;
            } else if (aVar.f34528c != 0) {
                i12 = aVar.f34526a + 1;
            } else {
                i12 = aVar.f34526a;
            }
            this.f34522i = i12;
            if (this.f34521h != i12 && (c9540a = this.f34514a) != null) {
                c9540a.mo216c(i12);
            }
        } else if (this.f34518e == 0) {
            int i13 = aVar.f34526a;
            if (i13 == -1) {
                i13 = 0;
            }
            C9540a c9540a2 = this.f34514a;
            if (c9540a2 != null) {
                c9540a2.mo216c(i13);
            }
        }
        int i14 = aVar.f34526a;
        if (i14 == -1) {
            i14 = 0;
        }
        float f10 = aVar.f34527b;
        int i15 = aVar.f34528c;
        C9540a c9540a3 = this.f34514a;
        if (c9540a3 != null) {
            c9540a3.mo13909b(f10, i14, i15);
        }
        int i16 = aVar.f34526a;
        int i17 = this.f34522i;
        if ((i16 == i17 || i17 == -1) && aVar.f34528c == 0 && this.f34519f != 1) {
            m13912e(0);
            m13913f();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13912e(int i10) {
        if ((this.f34518e == 3 && this.f34519f == 0) || this.f34519f == i10) {
            return;
        }
        this.f34519f = i10;
        C9540a c9540a = this.f34514a;
        if (c9540a != null) {
            c9540a.mo215a(i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13913f() {
        this.f34518e = 0;
        this.f34519f = 0;
        a aVar = this.f34520g;
        aVar.f34526a = -1;
        aVar.f34527b = 0.0f;
        aVar.f34528c = 0;
        this.f34521h = -1;
        this.f34522i = -1;
        this.f34523j = false;
        this.f34524k = false;
        this.f34525l = false;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0132  */
    /* JADX WARN: Code duplicated, block: B:65:0x013e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148 A[LOOP:2: B:64:0x013c->B:67:0x0148, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x014b A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final void m13914g() {
        int top;
        int iM13579J;
        int top2;
        int i10;
        int bottom;
        int i11;
        LinearLayoutManager linearLayoutManager = this.f34517d;
        int iM13398e1 = linearLayoutManager.m13398e1();
        a aVar = this.f34520g;
        aVar.f34526a = iM13398e1;
        if (iM13398e1 == -1) {
            aVar.f34526a = -1;
            aVar.f34527b = 0.0f;
            aVar.f34528c = 0;
            return;
        }
        View viewMo13383E = linearLayoutManager.mo13383E(iM13398e1);
        if (viewMo13383E == null) {
            aVar.f34526a = -1;
            aVar.f34527b = 0.0f;
            aVar.f34528c = 0;
            return;
        }
        int i12 = ((RecyclerView.C9414o) viewMo13383E.getLayoutParams()).f33775b.left;
        int i13 = ((RecyclerView.C9414o) viewMo13383E.getLayoutParams()).f33775b.right;
        int i14 = ((RecyclerView.C9414o) viewMo13383E.getLayoutParams()).f33775b.top;
        int i15 = ((RecyclerView.C9414o) viewMo13383E.getLayoutParams()).f33775b.bottom;
        ViewGroup.LayoutParams layoutParams = viewMo13383E.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i12 += marginLayoutParams.leftMargin;
            i13 += marginLayoutParams.rightMargin;
            i14 += marginLayoutParams.topMargin;
            i15 += marginLayoutParams.bottomMargin;
        }
        int height = viewMo13383E.getHeight() + i14 + i15;
        int width = viewMo13383E.getWidth() + i12 + i13;
        int i16 = linearLayoutManager.f33586M;
        ViewPager2.C9537k c9537k = this.f34516c;
        if (i16 == 0) {
            top = (viewMo13383E.getLeft() - i12) - c9537k.getPaddingLeft();
            if (this.f34515b.f34486g.m13589U() == 1) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewMo13383E.getTop() - i14) - c9537k.getPaddingTop();
        }
        int i17 = -top;
        aVar.f34528c = i17;
        if (i17 >= 0) {
            aVar.f34527b = height != 0 ? i17 / height : 0.0f;
            return;
        }
        int iM13579J2 = linearLayoutManager.m13579J();
        if (iM13579J2 != 0) {
            boolean z10 = linearLayoutManager.f33586M == 0;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iM13579J2, 2);
            for (int i18 = 0; i18 < iM13579J2; i18++) {
                View viewM13578I = linearLayoutManager.m13578I(i18);
                if (viewM13578I == null) {
                    throw new IllegalStateException("null view contained in the view hierarchy");
                }
                ViewGroup.LayoutParams layoutParams2 = viewM13578I.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : C0241b.f877a;
                int[] iArr2 = iArr[i18];
                if (z10) {
                    top2 = viewM13578I.getLeft();
                    i10 = marginLayoutParams2.leftMargin;
                } else {
                    top2 = viewM13578I.getTop();
                    i10 = marginLayoutParams2.topMargin;
                }
                iArr2[0] = top2 - i10;
                int[] iArr3 = iArr[i18];
                if (z10) {
                    bottom = viewM13578I.getRight();
                    i11 = marginLayoutParams2.rightMargin;
                } else {
                    bottom = viewM13578I.getBottom();
                    i11 = marginLayoutParams2.bottomMargin;
                }
                iArr3[1] = bottom + i11;
            }
            Arrays.sort(iArr, new C0240a());
            int i19 = 1;
            while (true) {
                if (i19 >= iM13579J2) {
                    int[] iArr4 = iArr[0];
                    int i20 = iArr4[1];
                    int i21 = iArr4[0];
                    int i22 = i20 - i21;
                    if (i21 <= 0 && iArr[iM13579J2 - 1][1] >= i22) {
                        if (linearLayoutManager.m13579J() <= 1) {
                        }
                    }
                } else if (iArr[i19 - 1][1] == iArr[i19][0]) {
                    i19++;
                }
                iM13579J = linearLayoutManager.m13579J();
                for (int i23 = 0; i23 < iM13579J; i23++) {
                    if (!C0241b.m504a(linearLayoutManager.m13578I(i23))) {
                        throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                    }
                }
            }
        } else if (linearLayoutManager.m13579J() <= 1) {
            iM13579J = linearLayoutManager.m13579J();
            while (i23 < iM13579J) {
                if (!C0241b.m504a(linearLayoutManager.m13578I(i23))) {
                    throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                }
            }
        }
        Locale locale = Locale.US;
        throw new IllegalStateException(C1357c.m2282a(aVar.f34528c, "Page can only be offset by a positive amount, not by "));
    }
}
