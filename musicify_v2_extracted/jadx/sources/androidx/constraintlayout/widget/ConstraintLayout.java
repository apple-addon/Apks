package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import p048c2.f;
import p048c2.h;
import p048c2.j;
import p048c2.k;
import p048c2.m;
import p134g2.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static p134g2.e f30178T;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final SparseArray<p048c2.e> f30179H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final c f30180L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f30181M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f30182Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<View> f30183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<androidx.constraintlayout.widget.b> f30184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f30185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30190h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.constraintlayout.widget.c f30192k;
    public p134g2.a l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f30193x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap<String, Integer> f30194y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30195a;

        static {
            int[] iArr = new int[c2.e.b.values().length];
            f30195a = iArr;
            try {
                iArr[c2.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30195a[c2.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30195a[c2.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30195a[c2.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements p070d2.b.InterfaceC0658b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f30264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30267d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30268e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30269f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30270g;

        public c(ConstraintLayout constraintLayout) {
            this.f30264a = constraintLayout;
        }

        public static boolean c(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }

        @Override // p070d2.b.InterfaceC0658b
        public final void a() {
            ConstraintLayout constraintLayout = this.f30264a;
            int childCount = constraintLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                if (childAt instanceof e) {
                    e eVar = (e) childAt;
                    if (eVar.f30432b != null) {
                        b bVar = (b) eVar.getLayoutParams();
                        b bVar2 = (b) eVar.f30432b.getLayoutParams();
                        p048c2.e eVar2 = bVar2.f30254q0;
                        eVar2.f36446j0 = 0;
                        p048c2.e eVar3 = bVar.f30254q0;
                        c2.e.b bVar3 = eVar3.f36422V[0];
                        c2.e.b bVar4 = c2.e.b.FIXED;
                        if (bVar3 != bVar4) {
                            eVar3.W(eVar2.v());
                        }
                        p048c2.e eVar4 = bVar.f30254q0;
                        if (eVar4.f36422V[1] != bVar4) {
                            eVar4.R(bVar2.f30254q0.p());
                        }
                        bVar2.f30254q0.f36446j0 = 8;
                    }
                }
            }
            int size = constraintLayout.f30184b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    constraintLayout.f30184b.get(i11).getClass();
                }
            }
        }

        @Override // p070d2.b.InterfaceC0658b
        @SuppressLint({"WrongCall"})
        public final void b(p048c2.e eVar, d2.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            boolean z10;
            int i11;
            int childMeasureSpec;
            if (eVar == null) {
                return;
            }
            if (eVar.f36446j0 == 8 && !eVar.f36407G) {
                aVar.f56519e = 0;
                aVar.f56520f = 0;
                aVar.f56521g = 0;
                return;
            }
            if (eVar.f36423W == null) {
                return;
            }
            c2.e.b bVar = aVar.f56515a;
            c2.e.b bVar2 = aVar.f56516b;
            int i12 = aVar.f56517c;
            int i13 = aVar.f56518d;
            int i14 = this.f30265b + this.f30266c;
            int i15 = this.f30267d;
            View view = (View) eVar.f36444i0;
            int[] iArr = a.f30195a;
            int i16 = iArr[bVar.ordinal()];
            p048c2.d dVar = eVar.f36413M;
            p048c2.d dVar2 = eVar.f36411K;
            if (i16 != 1) {
                if (i16 == 2) {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f30269f, i15, -2);
                } else if (i16 == 3) {
                    int i17 = this.f30269f;
                    int i18 = dVar2 != null ? dVar2.f36398g : 0;
                    if (dVar != null) {
                        i18 += dVar.f36398g;
                    }
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i17, i15 + i18, -1);
                } else if (i16 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f30269f, i15, -2);
                    boolean z11 = eVar.f36462s == 1;
                    int i19 = aVar.f56524j;
                    if (i19 == 1 || i19 == 2) {
                        boolean z12 = view.getMeasuredHeight() == eVar.p();
                        if (aVar.f56524j == 2 || !z11 || ((z11 && z12) || (view instanceof e) || eVar.F())) {
                            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.v(), C.BUFFER_FLAG_ENCRYPTED);
                        }
                    }
                }
                iMakeMeasureSpec = childMeasureSpec;
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, C.BUFFER_FLAG_ENCRYPTED);
            }
            int i20 = iArr[bVar2.ordinal()];
            if (i20 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, C.BUFFER_FLAG_ENCRYPTED);
            } else if (i20 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f30270g, i14, -2);
            } else if (i20 == 3) {
                int i21 = this.f30270g;
                int i22 = dVar2 != null ? eVar.f36412L.f36398g : 0;
                if (dVar != null) {
                    i22 += eVar.f36414N.f36398g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i21, i14 + i22, -1);
            } else if (i20 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f30270g, i14, -2);
                boolean z13 = eVar.f36464t == 1;
                int i23 = aVar.f56524j;
                if (i23 == 1 || i23 == 2) {
                    boolean z14 = view.getMeasuredWidth() == eVar.v();
                    if (aVar.f56524j == 2 || !z13 || ((z13 && z14) || (view instanceof e) || eVar.G())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.p(), C.BUFFER_FLAG_ENCRYPTED);
                    }
                }
            }
            f fVar = (f) eVar.f36423W;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (fVar != null && k.b(constraintLayout.f30191j, 256) && view.getMeasuredWidth() == eVar.v() && view.getMeasuredWidth() < fVar.v() && view.getMeasuredHeight() == eVar.p() && view.getMeasuredHeight() < fVar.p() && view.getBaseline() == eVar.f36434d0 && !eVar.E() && c(eVar.f36409I, iMakeMeasureSpec, eVar.v()) && c(eVar.f36410J, iMakeMeasureSpec2, eVar.p())) {
                aVar.f56519e = eVar.v();
                aVar.f56520f = eVar.p();
                aVar.f56521g = eVar.f36434d0;
                return;
            }
            c2.e.b bVar3 = c2.e.b.MATCH_CONSTRAINT;
            boolean z15 = bVar == bVar3;
            boolean z16 = bVar2 == bVar3;
            c2.e.b bVar4 = c2.e.b.MATCH_PARENT;
            boolean z17 = bVar2 == bVar4 || bVar2 == c2.e.b.FIXED;
            boolean z18 = bVar == bVar4 || bVar == c2.e.b.FIXED;
            boolean z19 = z15 && eVar.f36426Z > 0.0f;
            boolean z20 = z16 && eVar.f36426Z > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i24 = aVar.f56524j;
            if (i24 != 1 && i24 != 2 && z15 && eVar.f36462s == 0 && z16 && eVar.f36464t == 0) {
                i11 = -1;
                z10 = false;
                baseline = 0;
                iMax = 0;
                iMax2 = 0;
            } else {
                if ((view instanceof g) && (eVar instanceof m)) {
                    ((g) view).l((m) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.f36409I = iMakeMeasureSpec;
                eVar.f36410J = iMakeMeasureSpec2;
                eVar.f36439g = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i25 = eVar.f36468v;
                iMax = i25 > 0 ? Math.max(i25, measuredWidth) : measuredWidth;
                int i26 = eVar.w;
                if (i26 > 0) {
                    iMax = Math.min(i26, iMax);
                }
                int i27 = eVar.f36470y;
                iMax2 = i27 > 0 ? Math.max(i27, measuredHeight) : measuredHeight;
                boolean z21 = z20;
                int i28 = eVar.f36471z;
                if (i28 > 0) {
                    iMax2 = Math.min(i28, iMax2);
                }
                if (!k.b(constraintLayout.f30191j, 1)) {
                    if (z19 && z17) {
                        iMax = (int) ((iMax2 * eVar.f36426Z) + 0.5f);
                    } else if (z21 && z18) {
                        iMax2 = (int) ((iMax / eVar.f36426Z) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight == iMax2) {
                    i11 = -1;
                    z10 = false;
                } else {
                    if (measuredWidth != iMax) {
                        i10 = C.BUFFER_FLAG_ENCRYPTED;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, C.BUFFER_FLAG_ENCRYPTED);
                    } else {
                        i10 = C.BUFFER_FLAG_ENCRYPTED;
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i10);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    eVar.f36409I = iMakeMeasureSpec;
                    eVar.f36410J = iMakeMeasureSpec2;
                    z10 = false;
                    eVar.f36439g = false;
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i11 = -1;
                }
            }
            boolean z22 = baseline != i11 ? true : z10;
            aVar.f56523i = (iMax == aVar.f56517c && iMax2 == aVar.f56518d) ? z10 : true;
            if (bVar5.f30227c0) {
                z22 = true;
            }
            if (z22 && baseline != -1 && eVar.f36434d0 != baseline) {
                aVar.f56523i = true;
            }
            aVar.f56519e = iMax;
            aVar.f56520f = iMax2;
            aVar.f56522h = z22;
            aVar.f56521g = baseline;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f30183a = new SparseArray<>();
        this.f30184b = new ArrayList<>(4);
        this.f30185c = new f();
        this.f30186d = 0;
        this.f30187e = 0;
        this.f30188f = Log.LOG_LEVEL_OFF;
        this.f30189g = Log.LOG_LEVEL_OFF;
        this.f30190h = true;
        this.f30191j = BR.isSwipingActionSupported;
        this.f30192k = null;
        this.l = null;
        this.f30193x = -1;
        this.f30194y = new HashMap<>();
        this.f30179H = new SparseArray<>();
        this.f30180L = new c(this);
        this.f30181M = 0;
        this.f30182Q = 0;
        e(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static p134g2.e getSharedValues() {
        if (f30178T == null) {
            p134g2.e eVar = new p134g2.e();
            new SparseIntArray();
            eVar.f58530a = new HashMap<>();
            f30178T = eVar;
        }
        return f30178T;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    public final void b(boolean z10, View view, p048c2.e eVar, b bVar, SparseArray<p048c2.e> sparseArray) {
        p048c2.e eVar2;
        p048c2.e eVar3;
        p048c2.e eVar4;
        p048c2.e eVar5;
        b bVar2;
        p048c2.e eVar6;
        float f10;
        int i10;
        p048c2.e eVar7 = eVar;
        bVar.a();
        eVar7.f36446j0 = view.getVisibility();
        if (bVar.f30233f0) {
            eVar7.f36407G = true;
            eVar7.f36446j0 = 8;
        }
        eVar7.f36444i0 = view;
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).j(eVar7, this.f30185c.f36473A0);
        }
        if (bVar.f30229d0) {
            h hVar = (h) eVar7;
            int i11 = bVar.f30248n0;
            int i12 = bVar.f30250o0;
            float f11 = bVar.f30252p0;
            if (f11 != -1.0f) {
                if (f11 > -1.0f) {
                    hVar.f36537v0 = f11;
                    hVar.f36538w0 = -1;
                    hVar.f36539x0 = -1;
                    return;
                }
                return;
            }
            if (i11 != -1) {
                if (i11 > -1) {
                    hVar.f36537v0 = -1.0f;
                    hVar.f36538w0 = i11;
                    hVar.f36539x0 = -1;
                    return;
                }
                return;
            }
            if (i12 == -1 || i12 <= -1) {
                return;
            }
            hVar.f36537v0 = -1.0f;
            hVar.f36538w0 = -1;
            hVar.f36539x0 = i12;
            return;
        }
        int i13 = bVar.f30235g0;
        int i14 = bVar.f30237h0;
        int i15 = bVar.f30239i0;
        int i16 = bVar.f30241j0;
        int i17 = bVar.f30243k0;
        int i18 = bVar.f30244l0;
        float f12 = bVar.f30246m0;
        int i19 = bVar.f30251p;
        if (i19 != -1) {
            p048c2.e eVar8 = sparseArray.get(i19);
            if (eVar8 != null) {
                float f13 = bVar.f30255r;
                int i20 = bVar.f30253q;
                c2.d.a aVar = c2.d.a.CENTER;
                eVar.A(aVar, eVar8, aVar, i20, 0);
                eVar7 = eVar;
                eVar7.f36405E = f13;
            }
            eVar6 = eVar7;
            bVar2 = bVar;
        } else {
            if (i13 != -1) {
                p048c2.e eVar9 = sparseArray.get(i13);
                if (eVar9 != null) {
                    c2.d.a aVar2 = c2.d.a.LEFT;
                    eVar.A(aVar2, eVar9, aVar2, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            } else if (i14 != -1 && (eVar2 = sparseArray.get(i14)) != null) {
                eVar.A(c2.d.a.LEFT, eVar2, c2.d.a.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
            }
            if (i15 != -1) {
                p048c2.e eVar10 = sparseArray.get(i15);
                if (eVar10 != null) {
                    eVar.A(c2.d.a.RIGHT, eVar10, c2.d.a.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
                }
            } else if (i16 != -1 && (eVar3 = sparseArray.get(i16)) != null) {
                c2.d.a aVar3 = c2.d.a.RIGHT;
                eVar.A(aVar3, eVar3, aVar3, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i18);
            }
            int i21 = bVar.f30238i;
            if (i21 != -1) {
                p048c2.e eVar11 = sparseArray.get(i21);
                if (eVar11 != null) {
                    c2.d.a aVar4 = c2.d.a.TOP;
                    eVar.A(aVar4, eVar11, aVar4, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f30260x);
                }
            } else {
                int i22 = bVar.f30240j;
                if (i22 != -1 && (eVar4 = sparseArray.get(i22)) != null) {
                    eVar.A(c2.d.a.TOP, eVar4, c2.d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.f30260x);
                }
            }
            int i23 = bVar.f30242k;
            if (i23 != -1) {
                p048c2.e eVar12 = sparseArray.get(i23);
                if (eVar12 != null) {
                    eVar.A(c2.d.a.BOTTOM, eVar12, c2.d.a.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f30262z);
                }
            } else {
                int i24 = bVar.l;
                if (i24 != -1 && (eVar5 = sparseArray.get(i24)) != null) {
                    c2.d.a aVar5 = c2.d.a.BOTTOM;
                    eVar.A(aVar5, eVar5, aVar5, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.f30262z);
                }
            }
            int i25 = bVar.f30245m;
            if (i25 != -1) {
                bVar2 = bVar;
                p(eVar, bVar2, sparseArray, i25, c2.d.a.BASELINE);
            } else {
                bVar2 = bVar;
                int i26 = bVar2.f30247n;
                if (i26 != -1) {
                    p(eVar, bVar2, sparseArray, i26, c2.d.a.TOP);
                } else {
                    int i27 = bVar2.f30249o;
                    if (i27 != -1) {
                        p(eVar, bVar2, sparseArray, i27, c2.d.a.BOTTOM);
                        eVar6 = eVar;
                    }
                    if (f12 >= 0.0f) {
                        eVar6.f36440g0 = f12;
                    }
                    f10 = bVar2.f30201F;
                    if (f10 >= 0.0f) {
                        eVar6.f36442h0 = f10;
                    }
                }
            }
            eVar6 = eVar;
            if (f12 >= 0.0f) {
                eVar6.f36440g0 = f12;
            }
            f10 = bVar2.f30201F;
            if (f10 >= 0.0f) {
                eVar6.f36442h0 = f10;
            }
        }
        if (z10 && ((i10 = bVar2.f30215T) != -1 || bVar2.f30216U != -1)) {
            int i28 = bVar2.f30216U;
            eVar6.f36430b0 = i10;
            eVar6.f36432c0 = i28;
        }
        if (bVar2.f30223a0) {
            eVar6.S(c2.e.b.FIXED);
            eVar6.W(((ViewGroup.MarginLayoutParams) bVar2).width);
            if (((ViewGroup.MarginLayoutParams) bVar2).width == -2) {
                eVar6.S(c2.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).width == -1) {
            if (bVar2.f30218W) {
                eVar6.S(c2.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.S(c2.e.b.MATCH_PARENT);
            }
            eVar6.n(c2.d.a.LEFT).f36398g = ((ViewGroup.MarginLayoutParams) bVar2).leftMargin;
            eVar6.n(c2.d.a.RIGHT).f36398g = ((ViewGroup.MarginLayoutParams) bVar2).rightMargin;
        } else {
            eVar6.S(c2.e.b.MATCH_CONSTRAINT);
            eVar6.W(0);
        }
        if (bVar2.f30225b0) {
            eVar6.U(c2.e.b.FIXED);
            eVar6.R(((ViewGroup.MarginLayoutParams) bVar2).height);
            if (((ViewGroup.MarginLayoutParams) bVar2).height == -2) {
                eVar6.U(c2.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar2).height == -1) {
            if (bVar2.f30219X) {
                eVar6.U(c2.e.b.MATCH_CONSTRAINT);
            } else {
                eVar6.U(c2.e.b.MATCH_PARENT);
            }
            eVar6.n(c2.d.a.TOP).f36398g = ((ViewGroup.MarginLayoutParams) bVar2).topMargin;
            eVar6.n(c2.d.a.BOTTOM).f36398g = ((ViewGroup.MarginLayoutParams) bVar2).bottomMargin;
        } else {
            eVar6.U(c2.e.b.MATCH_CONSTRAINT);
            eVar6.R(0);
        }
        eVar6.O(bVar2.f30202G);
        float f14 = bVar2.f30203H;
        float[] fArr = eVar6.f36455o0;
        fArr[0] = f14;
        fArr[1] = bVar2.f30204I;
        eVar6.f36451m0 = bVar2.f30205J;
        eVar6.f36453n0 = bVar2.f30206K;
        int i29 = bVar2.f30221Z;
        if (i29 >= 0 && i29 <= 3) {
            eVar6.f36460r = i29;
        }
        eVar6.T(bVar2.f30207L, bVar2.f30209N, bVar2.f30211P, bVar2.f30213R);
        eVar6.V(bVar2.f30208M, bVar2.f30210O, bVar2.f30212Q, bVar2.f30214S);
    }

    public final View c(int i10) {
        return this.f30183a.get(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    public final p048c2.e d(View view) {
        if (view == this) {
            return this.f30185c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f30254q0;
        }
        view.setLayoutParams(new b(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof b) {
            return ((b) view.getLayoutParams()).f30254q0;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f30184b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    public final void e(AttributeSet attributeSet, int i10) {
        f fVar = this.f30185c;
        fVar.f36444i0 = this;
        c cVar = this.f30180L;
        fVar.f36493z0 = cVar;
        fVar.f36491x0.f56531f = cVar;
        this.f30183a.put(getId(), this);
        this.f30192k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p134g2.d.f58507b, i10, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == 16) {
                    this.f30186d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30186d);
                } else if (index == 17) {
                    this.f30187e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30187e);
                } else if (index == 14) {
                    this.f30188f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30188f);
                } else if (index == 15) {
                    this.f30189g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30189g);
                } else if (index == 113) {
                    this.f30191j = typedArrayObtainStyledAttributes.getInt(index, this.f30191j);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            g(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.l = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        this.f30192k = cVar2;
                        cVar2.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f30192k = null;
                    }
                    this.f30193x = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        fVar.f36481I0 = this.f30191j;
        V1.d.f23333q = fVar.f0(512);
    }

    public final boolean f() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f30190h = true;
        super.forceLayout();
    }

    public void g(int i10) {
        this.l = new p134g2.a(getContext(), this, i10);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(-2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f30189g;
    }

    public int getMaxWidth() {
        return this.f30188f;
    }

    public int getMinHeight() {
        return this.f30187e;
    }

    public int getMinWidth() {
        return this.f30186d;
    }

    public int getOptimizationLevel() {
        return this.f30185c.f36481I0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        f fVar = this.f30185c;
        if (fVar.f36447k == null) {
            int id3 = getId();
            if (id3 != -1) {
                fVar.f36447k = getContext().getResources().getResourceEntryName(id3);
            } else {
                fVar.f36447k = "parent";
            }
        }
        if (fVar.f36449l0 == null) {
            fVar.f36449l0 = fVar.f36447k;
        }
        for (p048c2.e eVar : fVar.f36557v0) {
            View view = (View) eVar.f36444i0;
            if (view != null) {
                if (eVar.f36447k == null && (id2 = view.getId()) != -1) {
                    eVar.f36447k = getContext().getResources().getResourceEntryName(id2);
                }
                if (eVar.f36449l0 == null) {
                    eVar.f36449l0 = eVar.f36447k;
                }
            }
        }
        fVar.s(sb2);
        return sb2.toString();
    }

    public final void h(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        c cVar = this.f30180L;
        int i14 = cVar.f30268e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + cVar.f30267d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f30188f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f30189g, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab A[PHI: r11
      0x00ab: PHI (r11v5 c2.e$b) = (r11v4 c2.e$b), (r11v1 c2.e$b) binds: [B:33:0x00b7, B:29:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    public final void l(f fVar, int i10, int i11, int i12) {
        c2.e.b bVar;
        c2.e.b bVar2;
        int iMin;
        int iMax;
        int iMax2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i13 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        c cVar = this.f30180L;
        cVar.f30265b = iMax3;
        cVar.f30266c = iMax4;
        cVar.f30267d = paddingWidth;
        cVar.f30268e = i13;
        cVar.f30269f = i11;
        cVar.f30270g = i12;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if (f()) {
            iMax5 = iMax6;
        }
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        int i16 = cVar.f30268e;
        int i17 = cVar.f30267d;
        c2.e.b bVar3 = c2.e.b.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            bVar = c2.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f30186d);
                c2.e.b bVar4 = bVar;
                iMin = iMax;
                bVar2 = bVar4;
            } else {
                bVar2 = bVar;
                iMin = i14;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.f30188f - i17, i14);
            bVar2 = bVar3;
        } else {
            bVar = c2.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f30186d);
                c2.e.b bVar5 = bVar;
                iMin = iMax;
                bVar2 = bVar5;
            } else {
                bVar2 = bVar;
                iMin = 0;
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            bVar3 = c2.e.b.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f30187e) : i15;
        } else if (mode2 == 0) {
            bVar3 = c2.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f30187e);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.f30189g - i16, i15);
        }
        if (iMin != fVar.v() || iMax2 != fVar.p()) {
            fVar.f36491x0.f56528c = true;
        }
        fVar.f36430b0 = 0;
        fVar.f36432c0 = 0;
        int i18 = this.f30188f - i17;
        int[] iArr = fVar.f36404D;
        iArr[0] = i18;
        iArr[1] = this.f30189g - i16;
        fVar.f36436e0 = 0;
        fVar.f36438f0 = 0;
        fVar.S(bVar2);
        fVar.W(iMin);
        fVar.U(bVar3);
        fVar.R(iMax2);
        int i19 = this.f30186d - i17;
        if (i19 < 0) {
            fVar.f36436e0 = 0;
        } else {
            fVar.f36436e0 = i19;
        }
        int i20 = this.f30187e - i16;
        if (i20 < 0) {
            fVar.f36438f0 = 0;
        } else {
            fVar.f36438f0 = i20;
        }
        fVar.d0(i10, mode, i14, mode2, i15, iMax5, iMax3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            b bVar = (b) childAt.getLayoutParams();
            p048c2.e eVar = bVar.f30254q0;
            if ((childAt.getVisibility() != 8 || bVar.f30229d0 || bVar.f30231e0 || zIsInEditMode) && !bVar.f30233f0) {
                int iW = eVar.w();
                int iX = eVar.x();
                int iV = eVar.v() + iW;
                int iP = eVar.p() + iX;
                childAt.layout(iW, iX, iV, iP);
                if ((childAt instanceof e) && (content = ((e) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iW, iX, iV, iP);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f30184b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                arrayList.get(i15).getClass();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        p048c2.e eVar;
        if (this.f30181M == i10) {
            int i12 = this.f30182Q;
        }
        int i13 = 0;
        if (!this.f30190h) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (getChildAt(i14).isLayoutRequested()) {
                    this.f30190h = true;
                    break;
                }
            }
        }
        this.f30181M = i10;
        this.f30182Q = i11;
        boolean zF = f();
        f fVar = this.f30185c;
        fVar.f36473A0 = zF;
        if (this.f30190h) {
            this.f30190h = false;
            int childCount2 = getChildCount();
            int i15 = 0;
            while (true) {
                if (i15 >= childCount2) {
                    z10 = false;
                    break;
                } else {
                    if (getChildAt(i15).isLayoutRequested()) {
                        z10 = true;
                        break;
                    }
                    i15++;
                }
            }
            if (z10) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i16 = 0; i16 < childCount3; i16++) {
                    p048c2.e eVarD = d(getChildAt(i16));
                    if (eVarD != null) {
                        eVarD.H();
                    }
                }
                if (zIsInEditMode) {
                    for (int i17 = 0; i17 < childCount3; i17++) {
                        View childAt = getChildAt(i17);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (this.f30194y == null) {
                                    this.f30194y = new HashMap<>();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                this.f30194y.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = this.f30183a.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id2)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                eVar = viewFindViewById == this ? fVar : viewFindViewById == null ? null : ((b) viewFindViewById.getLayoutParams()).f30254q0;
                            }
                            eVar.f36449l0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f30193x != -1) {
                    for (int i18 = 0; i18 < childCount3; i18++) {
                        View childAt2 = getChildAt(i18);
                        if (childAt2.getId() == this.f30193x && (childAt2 instanceof d)) {
                            this.f30192k = ((d) childAt2).getConstraintSet();
                        }
                    }
                }
                androidx.constraintlayout.widget.c cVar = this.f30192k;
                if (cVar != null) {
                    cVar.c(this);
                }
                fVar.f36557v0.clear();
                ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f30184b;
                int size = arrayList.size();
                if (size > 0) {
                    int i19 = 0;
                    while (i19 < size) {
                        androidx.constraintlayout.widget.b bVar = arrayList.get(i19);
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f30286e);
                        }
                        j jVar = bVar.f30285d;
                        if (jVar != null) {
                            jVar.b();
                            for (int i20 = i13; i20 < bVar.f30283b; i20++) {
                                int i21 = bVar.f30282a[i20];
                                View viewC = c(i21);
                                if (viewC == null) {
                                    Integer numValueOf2 = Integer.valueOf(i21);
                                    HashMap<Integer, String> map = bVar.f30289h;
                                    String str = map.get(numValueOf2);
                                    int iF = bVar.f(this, str);
                                    if (iF != 0) {
                                        bVar.f30282a[i20] = iF;
                                        map.put(Integer.valueOf(iF), str);
                                        viewC = c(iF);
                                    }
                                }
                                View view = viewC;
                                if (view != null) {
                                    bVar.f30285d.a(d(view));
                                }
                            }
                            bVar.f30285d.c();
                        }
                        i19++;
                        i13 = 0;
                    }
                }
                for (int i22 = 0; i22 < childCount3; i22++) {
                    View childAt3 = getChildAt(i22);
                    if (childAt3 instanceof e) {
                        e eVar2 = (e) childAt3;
                        if (eVar2.f30431a == -1 && !eVar2.isInEditMode()) {
                            eVar2.setVisibility(eVar2.f30433c);
                        }
                        View viewFindViewById2 = findViewById(eVar2.f30431a);
                        eVar2.f30432b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((b) viewFindViewById2.getLayoutParams()).f30233f0 = true;
                            eVar2.f30432b.setVisibility(0);
                            eVar2.setVisibility(0);
                        }
                    }
                }
                SparseArray<p048c2.e> sparseArray = this.f30179H;
                sparseArray.clear();
                sparseArray.put(0, fVar);
                sparseArray.put(getId(), fVar);
                for (int i23 = 0; i23 < childCount3; i23++) {
                    View childAt4 = getChildAt(i23);
                    sparseArray.put(childAt4.getId(), d(childAt4));
                }
                for (int i24 = 0; i24 < childCount3; i24++) {
                    View childAt5 = getChildAt(i24);
                    p048c2.e eVarD2 = d(childAt5);
                    if (eVarD2 != null) {
                        b bVar2 = (b) childAt5.getLayoutParams();
                        fVar.a(eVarD2);
                        b(zIsInEditMode, childAt5, eVarD2, bVar2, sparseArray);
                    }
                }
            }
            if (z10) {
                fVar.f36490w0.c(fVar);
            }
        }
        l(fVar, this.f30191j, i10, i11);
        h(i10, i11, fVar.v(), fVar.p(), fVar.f36482J0, fVar.f36483K0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        p048c2.e eVarD = d(view);
        if ((view instanceof Guideline) && !(eVarD instanceof h)) {
            b bVar = (b) view.getLayoutParams();
            h hVar = new h();
            bVar.f30254q0 = hVar;
            bVar.f30229d0 = true;
            hVar.a0(bVar.f30217V);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.k();
            ((b) view.getLayoutParams()).f30231e0 = true;
            ArrayList<androidx.constraintlayout.widget.b> arrayList = this.f30184b;
            if (!arrayList.contains(bVar2)) {
                arrayList.add(bVar2);
            }
        }
        this.f30183a.put(view.getId(), view);
        this.f30190h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f30183a.remove(view.getId());
        p048c2.e eVarD = d(view);
        this.f30185c.f36557v0.remove(eVarD);
        eVarD.H();
        this.f30184b.remove(view);
        this.f30190h = true;
    }

    public final void p(p048c2.e eVar, b bVar, SparseArray<p048c2.e> sparseArray, int i10, c2.d.a aVar) {
        View view = this.f30183a.get(i10);
        p048c2.e eVar2 = sparseArray.get(i10);
        if (eVar2 == null || view == null || !(view.getLayoutParams() instanceof b)) {
            return;
        }
        bVar.f30227c0 = true;
        c2.d.a aVar2 = c2.d.a.BASELINE;
        if (aVar == aVar2) {
            b bVar2 = (b) view.getLayoutParams();
            bVar2.f30227c0 = true;
            bVar2.f30254q0.f36406F = true;
        }
        eVar.n(aVar2).b(eVar2.n(aVar), bVar.f30199D, bVar.f30198C, true);
        eVar.f36406F = true;
        eVar.n(c2.d.a.TOP).j();
        eVar.n(c2.d.a.BOTTOM).j();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f30190h = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.c cVar) {
        this.f30192k = cVar;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray<View> sparseArray = this.f30183a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f30189g) {
            return;
        }
        this.f30189g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f30188f) {
            return;
        }
        this.f30188f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f30187e) {
            return;
        }
        this.f30187e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f30186d) {
            return;
        }
        this.f30186d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(p134g2.b bVar) {
        p134g2.a aVar = this.l;
        if (aVar != null) {
            aVar.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f30191j = i10;
        f fVar = this.f30185c;
        fVar.f36481I0 = i10;
        V1.d.f23333q = fVar.f0(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30183a = new SparseArray<>();
        this.f30184b = new ArrayList<>(4);
        this.f30185c = new f();
        this.f30186d = 0;
        this.f30187e = 0;
        this.f30188f = Log.LOG_LEVEL_OFF;
        this.f30189g = Log.LOG_LEVEL_OFF;
        this.f30190h = true;
        this.f30191j = BR.isSwipingActionSupported;
        this.f30192k = null;
        this.l = null;
        this.f30193x = -1;
        this.f30194y = new HashMap<>();
        this.f30179H = new SparseArray<>();
        this.f30180L = new c(this);
        this.f30181M = 0;
        this.f30182Q = 0;
        e(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30183a = new SparseArray<>();
        this.f30184b = new ArrayList<>(4);
        this.f30185c = new f();
        this.f30186d = 0;
        this.f30187e = 0;
        this.f30188f = Log.LOG_LEVEL_OFF;
        this.f30189g = Log.LOG_LEVEL_OFF;
        this.f30190h = true;
        this.f30191j = BR.isSwipingActionSupported;
        this.f30192k = null;
        this.l = null;
        this.f30193x = -1;
        this.f30194y = new HashMap<>();
        this.f30179H = new SparseArray<>();
        this.f30180L = new c(this);
        this.f30181M = 0;
        this.f30182Q = 0;
        e(attributeSet, i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f30196A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f30197B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public final int f30198C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public final int f30199D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f30200E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f30201F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public String f30202G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f30203H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f30204I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f30205J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f30206K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f30207L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f30208M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f30209N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public int f30210O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f30211P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f30212Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public float f30213R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public float f30214S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f30215T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f30216U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f30217V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f30218W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public boolean f30219X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public String f30220Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f30221Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30222a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f30223a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f30224b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public boolean f30225b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f30226c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public boolean f30227c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f30228d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public boolean f30229d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30230e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public boolean f30231e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f30232f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f30233f0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f30234g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f30235g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f30236h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public int f30237h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f30238i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f30239i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f30240j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f30241j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f30242k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public int f30243k0;
        public int l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public int f30244l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f30245m;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public float f30246m0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f30247n;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public int f30248n0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f30249o;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public int f30250o0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f30251p;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public float f30252p0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f30253q;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public p048c2.e f30254q0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f30255r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f30256s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f30257t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f30258u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f30259v;
        public final int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f30260x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final int f30261y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f30262z;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f30263a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f30263a = sparseIntArray;
                sparseIntArray.append(98, 64);
                sparseIntArray.append(75, 65);
                sparseIntArray.append(84, 8);
                sparseIntArray.append(85, 9);
                sparseIntArray.append(87, 10);
                sparseIntArray.append(88, 11);
                sparseIntArray.append(94, 12);
                sparseIntArray.append(93, 13);
                sparseIntArray.append(65, 14);
                sparseIntArray.append(64, 15);
                sparseIntArray.append(60, 16);
                sparseIntArray.append(62, 52);
                sparseIntArray.append(61, 53);
                sparseIntArray.append(66, 2);
                sparseIntArray.append(68, 3);
                sparseIntArray.append(67, 4);
                sparseIntArray.append(103, 49);
                sparseIntArray.append(104, 50);
                sparseIntArray.append(72, 5);
                sparseIntArray.append(73, 6);
                sparseIntArray.append(74, 7);
                sparseIntArray.append(55, 67);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(89, 17);
                sparseIntArray.append(90, 18);
                sparseIntArray.append(71, 19);
                sparseIntArray.append(70, 20);
                sparseIntArray.append(108, 21);
                sparseIntArray.append(111, 22);
                sparseIntArray.append(109, 23);
                sparseIntArray.append(106, 24);
                sparseIntArray.append(110, 25);
                sparseIntArray.append(107, 26);
                sparseIntArray.append(105, 55);
                sparseIntArray.append(112, 54);
                sparseIntArray.append(80, 29);
                sparseIntArray.append(95, 30);
                sparseIntArray.append(69, 44);
                sparseIntArray.append(82, 45);
                sparseIntArray.append(97, 46);
                sparseIntArray.append(81, 47);
                sparseIntArray.append(96, 48);
                sparseIntArray.append(58, 27);
                sparseIntArray.append(57, 28);
                sparseIntArray.append(99, 31);
                sparseIntArray.append(76, 32);
                sparseIntArray.append(101, 33);
                sparseIntArray.append(100, 34);
                sparseIntArray.append(102, 35);
                sparseIntArray.append(78, 36);
                sparseIntArray.append(77, 37);
                sparseIntArray.append(79, 38);
                sparseIntArray.append(83, 39);
                sparseIntArray.append(92, 40);
                sparseIntArray.append(86, 41);
                sparseIntArray.append(63, 42);
                sparseIntArray.append(59, 43);
                sparseIntArray.append(91, 51);
                sparseIntArray.append(114, 66);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f30222a = -1;
            this.f30224b = -1;
            this.f30226c = -1.0f;
            this.f30228d = true;
            this.f30230e = -1;
            this.f30232f = -1;
            this.f30234g = -1;
            this.f30236h = -1;
            this.f30238i = -1;
            this.f30240j = -1;
            this.f30242k = -1;
            this.l = -1;
            this.f30245m = -1;
            this.f30247n = -1;
            this.f30249o = -1;
            this.f30251p = -1;
            this.f30253q = 0;
            this.f30255r = 0.0f;
            this.f30256s = -1;
            this.f30257t = -1;
            this.f30258u = -1;
            this.f30259v = -1;
            this.w = Integer.MIN_VALUE;
            this.f30260x = Integer.MIN_VALUE;
            this.f30261y = Integer.MIN_VALUE;
            this.f30262z = Integer.MIN_VALUE;
            this.f30196A = Integer.MIN_VALUE;
            this.f30197B = Integer.MIN_VALUE;
            this.f30198C = Integer.MIN_VALUE;
            this.f30199D = 0;
            this.f30200E = 0.5f;
            this.f30201F = 0.5f;
            this.f30202G = null;
            this.f30203H = -1.0f;
            this.f30204I = -1.0f;
            this.f30205J = 0;
            this.f30206K = 0;
            this.f30207L = 0;
            this.f30208M = 0;
            this.f30209N = 0;
            this.f30210O = 0;
            this.f30211P = 0;
            this.f30212Q = 0;
            this.f30213R = 1.0f;
            this.f30214S = 1.0f;
            this.f30215T = -1;
            this.f30216U = -1;
            this.f30217V = -1;
            this.f30218W = false;
            this.f30219X = false;
            this.f30220Y = null;
            this.f30221Z = 0;
            this.f30223a0 = true;
            this.f30225b0 = true;
            this.f30227c0 = false;
            this.f30229d0 = false;
            this.f30231e0 = false;
            this.f30233f0 = false;
            this.f30235g0 = -1;
            this.f30237h0 = -1;
            this.f30239i0 = -1;
            this.f30241j0 = -1;
            this.f30243k0 = Integer.MIN_VALUE;
            this.f30244l0 = Integer.MIN_VALUE;
            this.f30246m0 = 0.5f;
            this.f30254q0 = new p048c2.e();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p134g2.d.f58507b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f30263a.get(index);
                switch (i11) {
                    case 1:
                        this.f30217V = typedArrayObtainStyledAttributes.getInt(index, this.f30217V);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f30251p);
                        this.f30251p = resourceId;
                        if (resourceId == -1) {
                            this.f30251p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f30253q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30253q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f30255r) % 360.0f;
                        this.f30255r = f10;
                        if (f10 < 0.0f) {
                            this.f30255r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f30222a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30222a);
                        break;
                    case 6:
                        this.f30224b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30224b);
                        break;
                    case 7:
                        this.f30226c = typedArrayObtainStyledAttributes.getFloat(index, this.f30226c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30230e);
                        this.f30230e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f30230e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30232f);
                        this.f30232f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f30232f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30234g);
                        this.f30234g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f30234g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30236h);
                        this.f30236h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f30236h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30238i);
                        this.f30238i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f30238i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30240j);
                        this.f30240j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f30240j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30242k);
                        this.f30242k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f30242k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId9;
                        if (resourceId9 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30245m);
                        this.f30245m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f30245m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30256s);
                        this.f30256s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f30256s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30257t);
                        this.f30257t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f30257t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30258u);
                        this.f30258u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f30258u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30259v);
                        this.f30259v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f30259v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        break;
                    case 22:
                        this.f30260x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30260x);
                        break;
                    case 23:
                        this.f30261y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30261y);
                        break;
                    case 24:
                        this.f30262z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30262z);
                        break;
                    case 25:
                        this.f30196A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30196A);
                        break;
                    case 26:
                        this.f30197B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30197B);
                        break;
                    case 27:
                        this.f30218W = typedArrayObtainStyledAttributes.getBoolean(index, this.f30218W);
                        break;
                    case 28:
                        this.f30219X = typedArrayObtainStyledAttributes.getBoolean(index, this.f30219X);
                        break;
                    case 29:
                        this.f30200E = typedArrayObtainStyledAttributes.getFloat(index, this.f30200E);
                        break;
                    case 30:
                        this.f30201F = typedArrayObtainStyledAttributes.getFloat(index, this.f30201F);
                        break;
                    case 31:
                        this.f30207L = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.f30208M = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.f30209N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30209N);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30209N) == -2) {
                                this.f30209N = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f30211P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30211P);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30211P) == -2) {
                                this.f30211P = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f30213R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f30213R));
                        this.f30207L = 2;
                        break;
                    case 36:
                        try {
                            this.f30210O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30210O);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30210O) == -2) {
                                this.f30210O = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f30212Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30212Q);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30212Q) == -2) {
                                this.f30212Q = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f30214S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f30214S));
                        this.f30208M = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                androidx.constraintlayout.widget.c.o(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f30203H = typedArrayObtainStyledAttributes.getFloat(index, this.f30203H);
                                break;
                            case 46:
                                this.f30204I = typedArrayObtainStyledAttributes.getFloat(index, this.f30204I);
                                break;
                            case 47:
                                this.f30205J = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f30206K = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f30215T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30215T);
                                break;
                            case 50:
                                this.f30216U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30216U);
                                break;
                            case 51:
                                this.f30220Y = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30247n);
                                this.f30247n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f30247n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30249o);
                                this.f30249o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f30249o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f30199D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30199D);
                                break;
                            case 55:
                                this.f30198C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30198C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        androidx.constraintlayout.widget.c.n(this, typedArrayObtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        androidx.constraintlayout.widget.c.n(this, typedArrayObtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.f30221Z = typedArrayObtainStyledAttributes.getInt(index, this.f30221Z);
                                        break;
                                    case 67:
                                        this.f30228d = typedArrayObtainStyledAttributes.getBoolean(index, this.f30228d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public final void a() {
            this.f30229d0 = false;
            this.f30223a0 = true;
            this.f30225b0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f30218W) {
                this.f30223a0 = false;
                if (this.f30207L == 0) {
                    this.f30207L = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f30219X) {
                this.f30225b0 = false;
                if (this.f30208M == 0) {
                    this.f30208M = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f30223a0 = false;
                if (i10 == 0 && this.f30207L == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f30218W = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f30225b0 = false;
                if (i11 == 0 && this.f30208M == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f30219X = true;
                }
            }
            if (this.f30226c == -1.0f && this.f30222a == -1 && this.f30224b == -1) {
                return;
            }
            this.f30229d0 = true;
            this.f30223a0 = true;
            this.f30225b0 = true;
            if (!(this.f30254q0 instanceof h)) {
                this.f30254q0 = new h();
            }
            ((h) this.f30254q0).a0(this.f30217V);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public final void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f30239i0 = -1;
            this.f30241j0 = -1;
            this.f30235g0 = -1;
            this.f30237h0 = -1;
            this.f30243k0 = this.w;
            this.f30244l0 = this.f30261y;
            float f10 = this.f30200E;
            this.f30246m0 = f10;
            int i17 = this.f30222a;
            this.f30248n0 = i17;
            int i18 = this.f30224b;
            this.f30250o0 = i18;
            float f11 = this.f30226c;
            this.f30252p0 = f11;
            if (z11) {
                int i19 = this.f30256s;
                if (i19 != -1) {
                    this.f30239i0 = i19;
                } else {
                    int i20 = this.f30257t;
                    if (i20 != -1) {
                        this.f30241j0 = i20;
                    } else {
                        i11 = this.f30258u;
                        if (i11 != -1) {
                            this.f30237h0 = i11;
                            z10 = true;
                        }
                        i12 = this.f30259v;
                        if (i12 != -1) {
                            this.f30235g0 = i12;
                            z10 = true;
                        }
                        i13 = this.f30196A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f30244l0 = i13;
                        }
                        i14 = this.f30197B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f30243k0 = i14;
                        }
                        if (z10) {
                            this.f30246m0 = 1.0f - f10;
                        }
                        if (this.f30229d0 && this.f30217V == 1 && this.f30228d) {
                            if (f11 != -1.0f) {
                                this.f30252p0 = 1.0f - f11;
                                this.f30248n0 = -1;
                                this.f30250o0 = -1;
                            } else if (i17 != -1) {
                                this.f30250o0 = i17;
                                this.f30248n0 = -1;
                                this.f30252p0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f30248n0 = i18;
                                this.f30250o0 = -1;
                                this.f30252p0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f30258u;
                if (i11 != -1) {
                    this.f30237h0 = i11;
                    z10 = true;
                }
                i12 = this.f30259v;
                if (i12 != -1) {
                    this.f30235g0 = i12;
                    z10 = true;
                }
                i13 = this.f30196A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f30244l0 = i13;
                }
                i14 = this.f30197B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f30243k0 = i14;
                }
                if (z10) {
                    this.f30246m0 = 1.0f - f10;
                }
                if (this.f30229d0) {
                    if (f11 != -1.0f) {
                        this.f30252p0 = 1.0f - f11;
                        this.f30248n0 = -1;
                        this.f30250o0 = -1;
                    } else if (i17 != -1) {
                        this.f30250o0 = i17;
                        this.f30248n0 = -1;
                        this.f30252p0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f30248n0 = i18;
                        this.f30250o0 = -1;
                        this.f30252p0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f30256s;
                if (i21 != -1) {
                    this.f30237h0 = i21;
                }
                int i22 = this.f30257t;
                if (i22 != -1) {
                    this.f30235g0 = i22;
                }
                int i23 = this.f30258u;
                if (i23 != -1) {
                    this.f30239i0 = i23;
                }
                int i24 = this.f30259v;
                if (i24 != -1) {
                    this.f30241j0 = i24;
                }
                int i25 = this.f30196A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f30243k0 = i25;
                }
                int i26 = this.f30197B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f30244l0 = i26;
                }
            }
            if (this.f30258u == -1 && this.f30259v == -1 && this.f30257t == -1 && this.f30256s == -1) {
                int i27 = this.f30234g;
                if (i27 != -1) {
                    this.f30239i0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f30236h;
                    if (i28 != -1) {
                        this.f30241j0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f30230e;
                if (i29 != -1) {
                    this.f30235g0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f30232f;
                if (i30 != -1) {
                    this.f30237h0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public b(int i10) {
            super(i10, -2);
            this.f30222a = -1;
            this.f30224b = -1;
            this.f30226c = -1.0f;
            this.f30228d = true;
            this.f30230e = -1;
            this.f30232f = -1;
            this.f30234g = -1;
            this.f30236h = -1;
            this.f30238i = -1;
            this.f30240j = -1;
            this.f30242k = -1;
            this.l = -1;
            this.f30245m = -1;
            this.f30247n = -1;
            this.f30249o = -1;
            this.f30251p = -1;
            this.f30253q = 0;
            this.f30255r = 0.0f;
            this.f30256s = -1;
            this.f30257t = -1;
            this.f30258u = -1;
            this.f30259v = -1;
            this.w = Integer.MIN_VALUE;
            this.f30260x = Integer.MIN_VALUE;
            this.f30261y = Integer.MIN_VALUE;
            this.f30262z = Integer.MIN_VALUE;
            this.f30196A = Integer.MIN_VALUE;
            this.f30197B = Integer.MIN_VALUE;
            this.f30198C = Integer.MIN_VALUE;
            this.f30199D = 0;
            this.f30200E = 0.5f;
            this.f30201F = 0.5f;
            this.f30202G = null;
            this.f30203H = -1.0f;
            this.f30204I = -1.0f;
            this.f30205J = 0;
            this.f30206K = 0;
            this.f30207L = 0;
            this.f30208M = 0;
            this.f30209N = 0;
            this.f30210O = 0;
            this.f30211P = 0;
            this.f30212Q = 0;
            this.f30213R = 1.0f;
            this.f30214S = 1.0f;
            this.f30215T = -1;
            this.f30216U = -1;
            this.f30217V = -1;
            this.f30218W = false;
            this.f30219X = false;
            this.f30220Y = null;
            this.f30221Z = 0;
            this.f30223a0 = true;
            this.f30225b0 = true;
            this.f30227c0 = false;
            this.f30229d0 = false;
            this.f30231e0 = false;
            this.f30233f0 = false;
            this.f30235g0 = -1;
            this.f30237h0 = -1;
            this.f30239i0 = -1;
            this.f30241j0 = -1;
            this.f30243k0 = Integer.MIN_VALUE;
            this.f30244l0 = Integer.MIN_VALUE;
            this.f30246m0 = 0.5f;
            this.f30254q0 = new p048c2.e();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30222a = -1;
            this.f30224b = -1;
            this.f30226c = -1.0f;
            this.f30228d = true;
            this.f30230e = -1;
            this.f30232f = -1;
            this.f30234g = -1;
            this.f30236h = -1;
            this.f30238i = -1;
            this.f30240j = -1;
            this.f30242k = -1;
            this.l = -1;
            this.f30245m = -1;
            this.f30247n = -1;
            this.f30249o = -1;
            this.f30251p = -1;
            this.f30253q = 0;
            this.f30255r = 0.0f;
            this.f30256s = -1;
            this.f30257t = -1;
            this.f30258u = -1;
            this.f30259v = -1;
            this.w = Integer.MIN_VALUE;
            this.f30260x = Integer.MIN_VALUE;
            this.f30261y = Integer.MIN_VALUE;
            this.f30262z = Integer.MIN_VALUE;
            this.f30196A = Integer.MIN_VALUE;
            this.f30197B = Integer.MIN_VALUE;
            this.f30198C = Integer.MIN_VALUE;
            this.f30199D = 0;
            this.f30200E = 0.5f;
            this.f30201F = 0.5f;
            this.f30202G = null;
            this.f30203H = -1.0f;
            this.f30204I = -1.0f;
            this.f30205J = 0;
            this.f30206K = 0;
            this.f30207L = 0;
            this.f30208M = 0;
            this.f30209N = 0;
            this.f30210O = 0;
            this.f30211P = 0;
            this.f30212Q = 0;
            this.f30213R = 1.0f;
            this.f30214S = 1.0f;
            this.f30215T = -1;
            this.f30216U = -1;
            this.f30217V = -1;
            this.f30218W = false;
            this.f30219X = false;
            this.f30220Y = null;
            this.f30221Z = 0;
            this.f30223a0 = true;
            this.f30225b0 = true;
            this.f30227c0 = false;
            this.f30229d0 = false;
            this.f30231e0 = false;
            this.f30233f0 = false;
            this.f30235g0 = -1;
            this.f30237h0 = -1;
            this.f30239i0 = -1;
            this.f30241j0 = -1;
            this.f30243k0 = Integer.MIN_VALUE;
            this.f30244l0 = Integer.MIN_VALUE;
            this.f30246m0 = 0.5f;
            this.f30254q0 = new p048c2.e();
        }
    }
}
