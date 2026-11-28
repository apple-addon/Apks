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
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import p439V1.C7022d;
import p573c2.C10110d;
import p573c2.C10111e;
import p573c2.C10112f;
import p573c2.C10114h;
import p573c2.C10116j;
import p573c2.C10117k;
import p573c2.C10119m;
import p593d2.C18033b;
import p650g2.AbstractC18630b;
import p650g2.AbstractC18635g;
import p650g2.C18629a;
import p650g2.C18632d;
import p650g2.C18633e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: T */
    public static C18633e f30620T;

    /* JADX INFO: renamed from: H */
    public final SparseArray<C10111e> f30621H;

    /* JADX INFO: renamed from: L */
    public final C8836c f30622L;

    /* JADX INFO: renamed from: M */
    public int f30623M;

    /* JADX INFO: renamed from: Q */
    public int f30624Q;

    /* JADX INFO: renamed from: a */
    public final SparseArray<View> f30625a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<AbstractC8838b> f30626b;

    /* JADX INFO: renamed from: c */
    public final C10112f f30627c;

    /* JADX INFO: renamed from: d */
    public int f30628d;

    /* JADX INFO: renamed from: e */
    public int f30629e;

    /* JADX INFO: renamed from: f */
    public int f30630f;

    /* JADX INFO: renamed from: g */
    public int f30631g;

    /* JADX INFO: renamed from: h */
    public boolean f30632h;

    /* JADX INFO: renamed from: j */
    public int f30633j;

    /* JADX INFO: renamed from: k */
    public C8839c f30634k;

    /* JADX INFO: renamed from: l */
    public C18629a f30635l;

    /* JADX INFO: renamed from: x */
    public int f30636x;

    /* JADX INFO: renamed from: y */
    public HashMap<String, Integer> f30637y;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C8834a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30638a;

        static {
            int[] iArr = new int[C10111e.b.values().length];
            f30638a = iArr;
            try {
                iArr[C10111e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30638a[C10111e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30638a[C10111e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30638a[C10111e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C8836c implements C18033b.b {

        /* JADX INFO: renamed from: a */
        public final ConstraintLayout f30709a;

        /* JADX INFO: renamed from: b */
        public int f30710b;

        /* JADX INFO: renamed from: c */
        public int f30711c;

        /* JADX INFO: renamed from: d */
        public int f30712d;

        /* JADX INFO: renamed from: e */
        public int f30713e;

        /* JADX INFO: renamed from: f */
        public int f30714f;

        /* JADX INFO: renamed from: g */
        public int f30715g;

        public C8836c(ConstraintLayout constraintLayout) {
            this.f30709a = constraintLayout;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m11545c(int i10, int i11, int i12) {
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

        @Override // p593d2.C18033b.b
        /* JADX INFO: renamed from: a */
        public final void mo8842a() {
            ConstraintLayout constraintLayout = this.f30709a;
            int childCount = constraintLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = constraintLayout.getChildAt(i10);
                if (childAt instanceof C8841e) {
                    C8841e c8841e = (C8841e) childAt;
                    if (c8841e.f30882b != null) {
                        C8835b c8835b = (C8835b) c8841e.getLayoutParams();
                        C8835b c8835b2 = (C8835b) c8841e.f30882b.getLayoutParams();
                        C10111e c10111e = c8835b2.f30698q0;
                        c10111e.f37011j0 = 0;
                        C10111e c10111e2 = c8835b.f30698q0;
                        C10111e.b bVar = c10111e2.f36987V[0];
                        C10111e.b bVar2 = C10111e.b.FIXED;
                        if (bVar != bVar2) {
                            c10111e2.m14535W(c10111e.m14551v());
                        }
                        C10111e c10111e3 = c8835b.f30698q0;
                        if (c10111e3.f36987V[1] != bVar2) {
                            c10111e3.m14530R(c8835b2.f30698q0.m14547p());
                        }
                        c8835b2.f30698q0.f37011j0 = 8;
                    }
                }
            }
            int size = constraintLayout.f30626b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    constraintLayout.f30626b.get(i11).getClass();
                }
            }
        }

        @Override // p593d2.C18033b.b
        @SuppressLint({"WrongCall"})
        /* JADX INFO: renamed from: b */
        public final void mo8843b(C10111e c10111e, C18033b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            boolean z10;
            int i11;
            int childMeasureSpec;
            if (c10111e == null) {
                return;
            }
            if (c10111e.f37011j0 == 8 && !c10111e.f36972G) {
                aVar.f58016e = 0;
                aVar.f58017f = 0;
                aVar.f58018g = 0;
                return;
            }
            if (c10111e.f36988W == null) {
                return;
            }
            C10111e.b bVar = aVar.f58012a;
            C10111e.b bVar2 = aVar.f58013b;
            int i12 = aVar.f58014c;
            int i13 = aVar.f58015d;
            int i14 = this.f30710b + this.f30711c;
            int i15 = this.f30712d;
            View view = (View) c10111e.f37009i0;
            int[] iArr = C8834a.f30638a;
            int i16 = iArr[bVar.ordinal()];
            C10110d c10110d = c10111e.f36978M;
            C10110d c10110d2 = c10111e.f36976K;
            if (i16 != 1) {
                if (i16 == 2) {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f30714f, i15, -2);
                } else if (i16 == 3) {
                    int i17 = this.f30714f;
                    int i18 = c10110d2 != null ? c10110d2.f36963g : 0;
                    if (c10110d != null) {
                        i18 += c10110d.f36963g;
                    }
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i17, i15 + i18, -1);
                } else if (i16 != 4) {
                    iMakeMeasureSpec = 0;
                } else {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f30714f, i15, -2);
                    boolean z11 = c10111e.f37028s == 1;
                    int i19 = aVar.f58021j;
                    if (i19 == 1 || i19 == 2) {
                        boolean z12 = view.getMeasuredHeight() == c10111e.m14547p();
                        if (aVar.f58021j == 2 || !z11 || ((z11 && z12) || (view instanceof C8841e) || c10111e.mo14494F())) {
                            childMeasureSpec = View.MeasureSpec.makeMeasureSpec(c10111e.m14551v(), C16311C.BUFFER_FLAG_ENCRYPTED);
                        }
                    }
                }
                iMakeMeasureSpec = childMeasureSpec;
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED);
            }
            int i20 = iArr[bVar2.ordinal()];
            if (i20 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED);
            } else if (i20 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f30715g, i14, -2);
            } else if (i20 == 3) {
                int i21 = this.f30715g;
                int i22 = c10110d2 != null ? c10111e.f36977L.f36963g : 0;
                if (c10110d != null) {
                    i22 += c10111e.f36979N.f36963g;
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i21, i14 + i22, -1);
            } else if (i20 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f30715g, i14, -2);
                boolean z13 = c10111e.f37030t == 1;
                int i23 = aVar.f58021j;
                if (i23 == 1 || i23 == 2) {
                    boolean z14 = view.getMeasuredWidth() == c10111e.m14551v();
                    if (aVar.f58021j == 2 || !z13 || ((z13 && z14) || (view instanceof C8841e) || c10111e.mo14495G())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c10111e.m14547p(), C16311C.BUFFER_FLAG_ENCRYPTED);
                    }
                }
            }
            C10112f c10112f = (C10112f) c10111e.f36988W;
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            if (c10112f != null && C10117k.m14578b(constraintLayout.f30633j, 256) && view.getMeasuredWidth() == c10111e.m14551v() && view.getMeasuredWidth() < c10112f.m14551v() && view.getMeasuredHeight() == c10111e.m14547p() && view.getMeasuredHeight() < c10112f.m14547p() && view.getBaseline() == c10111e.f36999d0 && !c10111e.m14521E() && m11545c(c10111e.f36974I, iMakeMeasureSpec, c10111e.m14551v()) && m11545c(c10111e.f36975J, iMakeMeasureSpec2, c10111e.m14547p())) {
                aVar.f58016e = c10111e.m14551v();
                aVar.f58017f = c10111e.m14547p();
                aVar.f58018g = c10111e.f36999d0;
                return;
            }
            C10111e.b bVar3 = C10111e.b.MATCH_CONSTRAINT;
            boolean z15 = bVar == bVar3;
            boolean z16 = bVar2 == bVar3;
            C10111e.b bVar4 = C10111e.b.MATCH_PARENT;
            boolean z17 = bVar2 == bVar4 || bVar2 == C10111e.b.FIXED;
            boolean z18 = bVar == bVar4 || bVar == C10111e.b.FIXED;
            boolean z19 = z15 && c10111e.f36991Z > 0.0f;
            boolean z20 = z16 && c10111e.f36991Z > 0.0f;
            if (view == null) {
                return;
            }
            C8835b c8835b = (C8835b) view.getLayoutParams();
            int i24 = aVar.f58021j;
            if (i24 != 1 && i24 != 2 && z15 && c10111e.f37028s == 0 && z16 && c10111e.f37030t == 0) {
                i11 = -1;
                z10 = false;
                baseline = 0;
                iMax = 0;
                iMax2 = 0;
            } else {
                if ((view instanceof AbstractC18635g) && (c10111e instanceof C10119m)) {
                    ((AbstractC18635g) view).mo11533l((C10119m) c10111e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c10111e.f36974I = iMakeMeasureSpec;
                c10111e.f36975J = iMakeMeasureSpec2;
                c10111e.f37004g = false;
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i25 = c10111e.f37034v;
                iMax = i25 > 0 ? Math.max(i25, measuredWidth) : measuredWidth;
                int i26 = c10111e.f37035w;
                if (i26 > 0) {
                    iMax = Math.min(i26, iMax);
                }
                int i27 = c10111e.f37037y;
                iMax2 = i27 > 0 ? Math.max(i27, measuredHeight) : measuredHeight;
                boolean z21 = z20;
                int i28 = c10111e.f37038z;
                if (i28 > 0) {
                    iMax2 = Math.min(i28, iMax2);
                }
                if (!C10117k.m14578b(constraintLayout.f30633j, 1)) {
                    if (z19 && z17) {
                        iMax = (int) ((iMax2 * c10111e.f36991Z) + 0.5f);
                    } else if (z21 && z18) {
                        iMax2 = (int) ((iMax / c10111e.f36991Z) + 0.5f);
                    }
                }
                if (measuredWidth == iMax && measuredHeight == iMax2) {
                    i11 = -1;
                    z10 = false;
                } else {
                    if (measuredWidth != iMax) {
                        i10 = C16311C.BUFFER_FLAG_ENCRYPTED;
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, C16311C.BUFFER_FLAG_ENCRYPTED);
                    } else {
                        i10 = C16311C.BUFFER_FLAG_ENCRYPTED;
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i10);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c10111e.f36974I = iMakeMeasureSpec;
                    c10111e.f36975J = iMakeMeasureSpec2;
                    z10 = false;
                    c10111e.f37004g = false;
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                    i11 = -1;
                }
            }
            boolean z22 = baseline != i11 ? true : z10;
            aVar.f58020i = (iMax == aVar.f58014c && iMax2 == aVar.f58015d) ? z10 : true;
            if (c8835b.f30670c0) {
                z22 = true;
            }
            if (z22 && baseline != -1 && c10111e.f36999d0 != baseline) {
                aVar.f58020i = true;
            }
            aVar.f58016e = iMax;
            aVar.f58017f = iMax2;
            aVar.f58019h = z22;
            aVar.f58018g = baseline;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f30625a = new SparseArray<>();
        this.f30626b = new ArrayList<>(4);
        this.f30627c = new C10112f();
        this.f30628d = 0;
        this.f30629e = 0;
        this.f30630f = Log.LOG_LEVEL_OFF;
        this.f30631g = Log.LOG_LEVEL_OFF;
        this.f30632h = true;
        this.f30633j = C13449BR.isSwipingActionSupported;
        this.f30634k = null;
        this.f30635l = null;
        this.f30636x = -1;
        this.f30637y = new HashMap<>();
        this.f30621H = new SparseArray<>();
        this.f30622L = new C8836c(this);
        this.f30623M = 0;
        this.f30624Q = 0;
        m11538e(null, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C18633e getSharedValues() {
        if (f30620T == null) {
            C18633e c18633e = new C18633e();
            new SparseIntArray();
            c18633e.f60085a = new HashMap<>();
            f30620T = c18633e;
        }
        return f30620T;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0184  */
    /* JADX WARN: Code duplicated, block: B:81:0x018c  */
    /* JADX INFO: renamed from: b */
    public final void m11535b(boolean z10, View view, C10111e c10111e, C8835b c8835b, SparseArray<C10111e> sparseArray) {
        C10111e c10111e2;
        C10111e c10111e3;
        C10111e c10111e4;
        C10111e c10111e5;
        C8835b c8835b2;
        C10111e c10111e6;
        float f10;
        int i10;
        C10111e c10111e7 = c10111e;
        c8835b.m11544a();
        c10111e7.f37011j0 = view.getVisibility();
        if (c8835b.f30676f0) {
            c10111e7.f36972G = true;
            c10111e7.f37011j0 = 8;
        }
        c10111e7.f37009i0 = view;
        if (view instanceof AbstractC8838b) {
            ((AbstractC8838b) view).mo11532j(c10111e7, this.f30627c.f37040A0);
        }
        if (c8835b.f30672d0) {
            C10114h c10114h = (C10114h) c10111e7;
            int i11 = c8835b.f30692n0;
            int i12 = c8835b.f30694o0;
            float f11 = c8835b.f30696p0;
            if (f11 != -1.0f) {
                if (f11 > -1.0f) {
                    c10114h.f37105v0 = f11;
                    c10114h.f37106w0 = -1;
                    c10114h.f37107x0 = -1;
                    return;
                }
                return;
            }
            if (i11 != -1) {
                if (i11 > -1) {
                    c10114h.f37105v0 = -1.0f;
                    c10114h.f37106w0 = i11;
                    c10114h.f37107x0 = -1;
                    return;
                }
                return;
            }
            if (i12 == -1 || i12 <= -1) {
                return;
            }
            c10114h.f37105v0 = -1.0f;
            c10114h.f37106w0 = -1;
            c10114h.f37107x0 = i12;
            return;
        }
        int i13 = c8835b.f30678g0;
        int i14 = c8835b.f30680h0;
        int i15 = c8835b.f30682i0;
        int i16 = c8835b.f30684j0;
        int i17 = c8835b.f30686k0;
        int i18 = c8835b.f30688l0;
        float f12 = c8835b.f30690m0;
        int i19 = c8835b.f30695p;
        if (i19 != -1) {
            C10111e c10111e8 = sparseArray.get(i19);
            if (c10111e8 != null) {
                float f13 = c8835b.f30699r;
                int i20 = c8835b.f30697q;
                C10110d.a aVar = C10110d.a.CENTER;
                c10111e.m14517A(aVar, c10111e8, aVar, i20, 0);
                c10111e7 = c10111e;
                c10111e7.f36970E = f13;
            }
            c10111e6 = c10111e7;
            c8835b2 = c8835b;
        } else {
            if (i13 != -1) {
                C10111e c10111e9 = sparseArray.get(i13);
                if (c10111e9 != null) {
                    C10110d.a aVar2 = C10110d.a.LEFT;
                    c10111e.m14517A(aVar2, c10111e9, aVar2, ((ViewGroup.MarginLayoutParams) c8835b).leftMargin, i17);
                }
            } else if (i14 != -1 && (c10111e2 = sparseArray.get(i14)) != null) {
                c10111e.m14517A(C10110d.a.LEFT, c10111e2, C10110d.a.RIGHT, ((ViewGroup.MarginLayoutParams) c8835b).leftMargin, i17);
            }
            if (i15 != -1) {
                C10111e c10111e10 = sparseArray.get(i15);
                if (c10111e10 != null) {
                    c10111e.m14517A(C10110d.a.RIGHT, c10111e10, C10110d.a.LEFT, ((ViewGroup.MarginLayoutParams) c8835b).rightMargin, i18);
                }
            } else if (i16 != -1 && (c10111e3 = sparseArray.get(i16)) != null) {
                C10110d.a aVar3 = C10110d.a.RIGHT;
                c10111e.m14517A(aVar3, c10111e3, aVar3, ((ViewGroup.MarginLayoutParams) c8835b).rightMargin, i18);
            }
            int i21 = c8835b.f30681i;
            if (i21 != -1) {
                C10111e c10111e11 = sparseArray.get(i21);
                if (c10111e11 != null) {
                    C10110d.a aVar4 = C10110d.a.TOP;
                    c10111e.m14517A(aVar4, c10111e11, aVar4, ((ViewGroup.MarginLayoutParams) c8835b).topMargin, c8835b.f30705x);
                }
            } else {
                int i22 = c8835b.f30683j;
                if (i22 != -1 && (c10111e4 = sparseArray.get(i22)) != null) {
                    c10111e.m14517A(C10110d.a.TOP, c10111e4, C10110d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) c8835b).topMargin, c8835b.f30705x);
                }
            }
            int i23 = c8835b.f30685k;
            if (i23 != -1) {
                C10111e c10111e12 = sparseArray.get(i23);
                if (c10111e12 != null) {
                    c10111e.m14517A(C10110d.a.BOTTOM, c10111e12, C10110d.a.TOP, ((ViewGroup.MarginLayoutParams) c8835b).bottomMargin, c8835b.f30707z);
                }
            } else {
                int i24 = c8835b.f30687l;
                if (i24 != -1 && (c10111e5 = sparseArray.get(i24)) != null) {
                    C10110d.a aVar5 = C10110d.a.BOTTOM;
                    c10111e.m14517A(aVar5, c10111e5, aVar5, ((ViewGroup.MarginLayoutParams) c8835b).bottomMargin, c8835b.f30707z);
                }
            }
            int i25 = c8835b.f30689m;
            if (i25 != -1) {
                c8835b2 = c8835b;
                m11543p(c10111e, c8835b2, sparseArray, i25, C10110d.a.BASELINE);
            } else {
                c8835b2 = c8835b;
                int i26 = c8835b2.f30691n;
                if (i26 != -1) {
                    m11543p(c10111e, c8835b2, sparseArray, i26, C10110d.a.TOP);
                } else {
                    int i27 = c8835b2.f30693o;
                    if (i27 != -1) {
                        m11543p(c10111e, c8835b2, sparseArray, i27, C10110d.a.BOTTOM);
                        c10111e6 = c10111e;
                    }
                    if (f12 >= 0.0f) {
                        c10111e6.f37005g0 = f12;
                    }
                    f10 = c8835b2.f30644F;
                    if (f10 >= 0.0f) {
                        c10111e6.f37007h0 = f10;
                    }
                }
            }
            c10111e6 = c10111e;
            if (f12 >= 0.0f) {
                c10111e6.f37005g0 = f12;
            }
            f10 = c8835b2.f30644F;
            if (f10 >= 0.0f) {
                c10111e6.f37007h0 = f10;
            }
        }
        if (z10 && ((i10 = c8835b2.f30658T) != -1 || c8835b2.f30659U != -1)) {
            int i28 = c8835b2.f30659U;
            c10111e6.f36995b0 = i10;
            c10111e6.f36997c0 = i28;
        }
        if (c8835b2.f30666a0) {
            c10111e6.m14531S(C10111e.b.FIXED);
            c10111e6.m14535W(((ViewGroup.MarginLayoutParams) c8835b2).width);
            if (((ViewGroup.MarginLayoutParams) c8835b2).width == -2) {
                c10111e6.m14531S(C10111e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c8835b2).width == -1) {
            if (c8835b2.f30661W) {
                c10111e6.m14531S(C10111e.b.MATCH_CONSTRAINT);
            } else {
                c10111e6.m14531S(C10111e.b.MATCH_PARENT);
            }
            c10111e6.mo14545n(C10110d.a.LEFT).f36963g = ((ViewGroup.MarginLayoutParams) c8835b2).leftMargin;
            c10111e6.mo14545n(C10110d.a.RIGHT).f36963g = ((ViewGroup.MarginLayoutParams) c8835b2).rightMargin;
        } else {
            c10111e6.m14531S(C10111e.b.MATCH_CONSTRAINT);
            c10111e6.m14535W(0);
        }
        if (c8835b2.f30668b0) {
            c10111e6.m14533U(C10111e.b.FIXED);
            c10111e6.m14530R(((ViewGroup.MarginLayoutParams) c8835b2).height);
            if (((ViewGroup.MarginLayoutParams) c8835b2).height == -2) {
                c10111e6.m14533U(C10111e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c8835b2).height == -1) {
            if (c8835b2.f30662X) {
                c10111e6.m14533U(C10111e.b.MATCH_CONSTRAINT);
            } else {
                c10111e6.m14533U(C10111e.b.MATCH_PARENT);
            }
            c10111e6.mo14545n(C10110d.a.TOP).f36963g = ((ViewGroup.MarginLayoutParams) c8835b2).topMargin;
            c10111e6.mo14545n(C10110d.a.BOTTOM).f36963g = ((ViewGroup.MarginLayoutParams) c8835b2).bottomMargin;
        } else {
            c10111e6.m14533U(C10111e.b.MATCH_CONSTRAINT);
            c10111e6.m14530R(0);
        }
        c10111e6.m14527O(c8835b2.f30645G);
        float f14 = c8835b2.f30646H;
        float[] fArr = c10111e6.f37021o0;
        fArr[0] = f14;
        fArr[1] = c8835b2.f30647I;
        c10111e6.f37017m0 = c8835b2.f30648J;
        c10111e6.f37019n0 = c8835b2.f30649K;
        int i29 = c8835b2.f30664Z;
        if (i29 >= 0 && i29 <= 3) {
            c10111e6.f37026r = i29;
        }
        c10111e6.m14532T(c8835b2.f30650L, c8835b2.f30652N, c8835b2.f30654P, c8835b2.f30656R);
        c10111e6.m14534V(c8835b2.f30651M, c8835b2.f30653O, c8835b2.f30655Q, c8835b2.f30657S);
    }

    /* JADX INFO: renamed from: c */
    public final View m11536c(int i10) {
        return this.f30625a.get(i10);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8835b;
    }

    /* JADX INFO: renamed from: d */
    public final C10111e m11537d(View view) {
        if (view == this) {
            return this.f30627c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C8835b) {
            return ((C8835b) view.getLayoutParams()).f30698q0;
        }
        view.setLayoutParams(new C8835b(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C8835b) {
            return ((C8835b) view.getLayoutParams()).f30698q0;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<AbstractC8838b> arrayList = this.f30626b;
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

    /* JADX INFO: renamed from: e */
    public final void m11538e(AttributeSet attributeSet, int i10) {
        C10112f c10112f = this.f30627c;
        c10112f.f37009i0 = this;
        C8836c c8836c = this.f30622L;
        c10112f.f37060z0 = c8836c;
        c10112f.f37058x0.f58029f = c8836c;
        this.f30625a.put(getId(), this);
        this.f30634k = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60060b, i10, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == 16) {
                    this.f30628d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30628d);
                } else if (index == 17) {
                    this.f30629e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30629e);
                } else if (index == 14) {
                    this.f30630f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30630f);
                } else if (index == 15) {
                    this.f30631g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30631g);
                } else if (index == 113) {
                    this.f30633j = typedArrayObtainStyledAttributes.getInt(index, this.f30633j);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo11540g(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f30635l = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C8839c c8839c = new C8839c();
                        this.f30634k = c8839c;
                        c8839c.m11574k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f30634k = null;
                    }
                    this.f30636x = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c10112f.f37048I0 = this.f30633j;
        C7022d.f23634q = c10112f.m14562f0(512);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11539f() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f30632h = true;
        super.forceLayout();
    }

    /* JADX INFO: renamed from: g */
    public void mo11540g(int i10) {
        this.f30635l = new C18629a(getContext(), this, i10);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8835b(-2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8835b(getContext(), attributeSet);
    }

    public int getMaxHeight() {
        return this.f30631g;
    }

    public int getMaxWidth() {
        return this.f30630f;
    }

    public int getMinHeight() {
        return this.f30629e;
    }

    public int getMinWidth() {
        return this.f30628d;
    }

    public int getOptimizationLevel() {
        return this.f30627c.f37048I0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        C10112f c10112f = this.f30627c;
        if (c10112f.f37012k == null) {
            int id3 = getId();
            if (id3 != -1) {
                c10112f.f37012k = getContext().getResources().getResourceEntryName(id3);
            } else {
                c10112f.f37012k = "parent";
            }
        }
        if (c10112f.f37015l0 == null) {
            c10112f.f37015l0 = c10112f.f37012k;
        }
        for (C10111e c10111e : c10112f.f37125v0) {
            View view = (View) c10111e.f37009i0;
            if (view != null) {
                if (c10111e.f37012k == null && (id2 = view.getId()) != -1) {
                    c10111e.f37012k = getContext().getResources().getResourceEntryName(id2);
                }
                if (c10111e.f37015l0 == null) {
                    c10111e.f37015l0 = c10111e.f37012k;
                }
            }
        }
        c10112f.mo14550s(sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m11541h(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        C8836c c8836c = this.f30622L;
        int i14 = c8836c.f30713e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + c8836c.f30712d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f30630f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f30631g, iResolveSizeAndState2);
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
    /* JADX INFO: renamed from: l */
    public final void m11542l(C10112f c10112f, int i10, int i11, int i12) {
        C10111e.b bVar;
        C10111e.b bVar2;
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
        C8836c c8836c = this.f30622L;
        c8836c.f30710b = iMax3;
        c8836c.f30711c = iMax4;
        c8836c.f30712d = paddingWidth;
        c8836c.f30713e = i13;
        c8836c.f30714f = i11;
        c8836c.f30715g = i12;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if (m11539f()) {
            iMax5 = iMax6;
        }
        int i14 = size - paddingWidth;
        int i15 = size2 - i13;
        int i16 = c8836c.f30713e;
        int i17 = c8836c.f30712d;
        C10111e.b bVar3 = C10111e.b.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            bVar = C10111e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f30628d);
                C10111e.b bVar4 = bVar;
                iMin = iMax;
                bVar2 = bVar4;
            } else {
                bVar2 = bVar;
                iMin = i14;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.f30630f - i17, i14);
            bVar2 = bVar3;
        } else {
            bVar = C10111e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f30628d);
                C10111e.b bVar5 = bVar;
                iMin = iMax;
                bVar2 = bVar5;
            } else {
                bVar2 = bVar;
                iMin = 0;
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            bVar3 = C10111e.b.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f30629e) : i15;
        } else if (mode2 == 0) {
            bVar3 = C10111e.b.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f30629e);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.f30631g - i16, i15);
        }
        if (iMin != c10112f.m14551v() || iMax2 != c10112f.m14547p()) {
            c10112f.f37058x0.f58026c = true;
        }
        c10112f.f36995b0 = 0;
        c10112f.f36997c0 = 0;
        int i18 = this.f30630f - i17;
        int[] iArr = c10112f.f36969D;
        iArr[0] = i18;
        iArr[1] = this.f30631g - i16;
        c10112f.f37001e0 = 0;
        c10112f.f37003f0 = 0;
        c10112f.m14531S(bVar2);
        c10112f.m14535W(iMin);
        c10112f.m14533U(bVar3);
        c10112f.m14530R(iMax2);
        int i19 = this.f30628d - i17;
        if (i19 < 0) {
            c10112f.f37001e0 = 0;
        } else {
            c10112f.f37001e0 = i19;
        }
        int i20 = this.f30629e - i16;
        if (i20 < 0) {
            c10112f.f37003f0 = 0;
        } else {
            c10112f.f37003f0 = i20;
        }
        c10112f.m14561d0(i10, mode, i14, mode2, i15, iMax5, iMax3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C8835b c8835b = (C8835b) childAt.getLayoutParams();
            C10111e c10111e = c8835b.f30698q0;
            if ((childAt.getVisibility() != 8 || c8835b.f30672d0 || c8835b.f30674e0 || zIsInEditMode) && !c8835b.f30676f0) {
                int iM14552w = c10111e.m14552w();
                int iM14553x = c10111e.m14553x();
                int iM14551v = c10111e.m14551v() + iM14552w;
                int iM14547p = c10111e.m14547p() + iM14553x;
                childAt.layout(iM14552w, iM14553x, iM14551v, iM14547p);
                if ((childAt instanceof C8841e) && (content = ((C8841e) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM14552w, iM14553x, iM14551v, iM14547p);
                }
            }
        }
        ArrayList<AbstractC8838b> arrayList = this.f30626b;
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
        C10111e c10111e;
        if (this.f30623M == i10) {
            int i12 = this.f30624Q;
        }
        int i13 = 0;
        if (!this.f30632h) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                if (getChildAt(i14).isLayoutRequested()) {
                    this.f30632h = true;
                    break;
                }
            }
        }
        this.f30623M = i10;
        this.f30624Q = i11;
        boolean zM11539f = m11539f();
        C10112f c10112f = this.f30627c;
        c10112f.f37040A0 = zM11539f;
        if (this.f30632h) {
            this.f30632h = false;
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
                    C10111e c10111eM11537d = m11537d(getChildAt(i16));
                    if (c10111eM11537d != null) {
                        c10111eM11537d.mo14522H();
                    }
                }
                if (zIsInEditMode) {
                    for (int i17 = 0; i17 < childCount3; i17++) {
                        View childAt = getChildAt(i17);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (this.f30637y == null) {
                                    this.f30637y = new HashMap<>();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                this.f30637y.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = this.f30625a.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id2)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                c10111e = viewFindViewById == this ? c10112f : viewFindViewById == null ? null : ((C8835b) viewFindViewById.getLayoutParams()).f30698q0;
                            }
                            c10111e.f37015l0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.f30636x != -1) {
                    for (int i18 = 0; i18 < childCount3; i18++) {
                        View childAt2 = getChildAt(i18);
                        if (childAt2.getId() == this.f30636x && (childAt2 instanceof C8840d)) {
                            this.f30634k = ((C8840d) childAt2).getConstraintSet();
                        }
                    }
                }
                C8839c c8839c = this.f30634k;
                if (c8839c != null) {
                    c8839c.m11569c(this);
                }
                c10112f.f37125v0.clear();
                ArrayList<AbstractC8838b> arrayList = this.f30626b;
                int size = arrayList.size();
                if (size > 0) {
                    int i19 = 0;
                    while (i19 < size) {
                        AbstractC8838b abstractC8838b = arrayList.get(i19);
                        if (abstractC8838b.isInEditMode()) {
                            abstractC8838b.setIds(abstractC8838b.f30731e);
                        }
                        C10116j c10116j = abstractC8838b.f30730d;
                        if (c10116j != null) {
                            c10116j.mo14574b();
                            for (int i20 = i13; i20 < abstractC8838b.f30728b; i20++) {
                                int i21 = abstractC8838b.f30727a[i20];
                                View viewM11536c = m11536c(i21);
                                if (viewM11536c == null) {
                                    Integer numValueOf2 = Integer.valueOf(i21);
                                    HashMap<Integer, String> map = abstractC8838b.f30734h;
                                    String str = map.get(numValueOf2);
                                    int iM11557f = abstractC8838b.m11557f(this, str);
                                    if (iM11557f != 0) {
                                        abstractC8838b.f30727a[i20] = iM11557f;
                                        map.put(Integer.valueOf(iM11557f), str);
                                        viewM11536c = m11536c(iM11557f);
                                    }
                                }
                                View view = viewM11536c;
                                if (view != null) {
                                    abstractC8838b.f30730d.mo14573a(m11537d(view));
                                }
                            }
                            abstractC8838b.f30730d.mo14575c();
                        }
                        i19++;
                        i13 = 0;
                    }
                }
                for (int i22 = 0; i22 < childCount3; i22++) {
                    View childAt3 = getChildAt(i22);
                    if (childAt3 instanceof C8841e) {
                        C8841e c8841e = (C8841e) childAt3;
                        if (c8841e.f30881a == -1 && !c8841e.isInEditMode()) {
                            c8841e.setVisibility(c8841e.f30883c);
                        }
                        View viewFindViewById2 = findViewById(c8841e.f30881a);
                        c8841e.f30882b = viewFindViewById2;
                        if (viewFindViewById2 != null) {
                            ((C8835b) viewFindViewById2.getLayoutParams()).f30676f0 = true;
                            c8841e.f30882b.setVisibility(0);
                            c8841e.setVisibility(0);
                        }
                    }
                }
                SparseArray<C10111e> sparseArray = this.f30621H;
                sparseArray.clear();
                sparseArray.put(0, c10112f);
                sparseArray.put(getId(), c10112f);
                for (int i23 = 0; i23 < childCount3; i23++) {
                    View childAt4 = getChildAt(i23);
                    sparseArray.put(childAt4.getId(), m11537d(childAt4));
                }
                for (int i24 = 0; i24 < childCount3; i24++) {
                    View childAt5 = getChildAt(i24);
                    C10111e c10111eM11537d2 = m11537d(childAt5);
                    if (c10111eM11537d2 != null) {
                        C8835b c8835b = (C8835b) childAt5.getLayoutParams();
                        c10112f.m14580a(c10111eM11537d2);
                        m11535b(zIsInEditMode, childAt5, c10111eM11537d2, c8835b, sparseArray);
                    }
                }
            }
            if (z10) {
                c10112f.f37057w0.m24021c(c10112f);
            }
        }
        m11542l(c10112f, this.f30633j, i10, i11);
        m11541h(i10, i11, c10112f.m14551v(), c10112f.m14547p(), c10112f.f37049J0, c10112f.f37050K0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C10111e c10111eM11537d = m11537d(view);
        if ((view instanceof Guideline) && !(c10111eM11537d instanceof C10114h)) {
            C8835b c8835b = (C8835b) view.getLayoutParams();
            C10114h c10114h = new C10114h();
            c8835b.f30698q0 = c10114h;
            c8835b.f30672d0 = true;
            c10114h.m14572a0(c8835b.f30660V);
        }
        if (view instanceof AbstractC8838b) {
            AbstractC8838b abstractC8838b = (AbstractC8838b) view;
            abstractC8838b.m11559k();
            ((C8835b) view.getLayoutParams()).f30674e0 = true;
            ArrayList<AbstractC8838b> arrayList = this.f30626b;
            if (!arrayList.contains(abstractC8838b)) {
                arrayList.add(abstractC8838b);
            }
        }
        this.f30625a.put(view.getId(), view);
        this.f30632h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f30625a.remove(view.getId());
        C10111e c10111eM11537d = m11537d(view);
        this.f30627c.f37125v0.remove(c10111eM11537d);
        c10111eM11537d.mo14522H();
        this.f30626b.remove(view);
        this.f30632h = true;
    }

    /* JADX INFO: renamed from: p */
    public final void m11543p(C10111e c10111e, C8835b c8835b, SparseArray<C10111e> sparseArray, int i10, C10110d.a aVar) {
        View view = this.f30625a.get(i10);
        C10111e c10111e2 = sparseArray.get(i10);
        if (c10111e2 == null || view == null || !(view.getLayoutParams() instanceof C8835b)) {
            return;
        }
        c8835b.f30670c0 = true;
        C10110d.a aVar2 = C10110d.a.BASELINE;
        if (aVar == aVar2) {
            C8835b c8835b2 = (C8835b) view.getLayoutParams();
            c8835b2.f30670c0 = true;
            c8835b2.f30698q0.f36971F = true;
        }
        c10111e.mo14545n(aVar2).m14502b(c10111e2.mo14545n(aVar), c8835b.f30642D, c8835b.f30641C, true);
        c10111e.f36971F = true;
        c10111e.mo14545n(C10110d.a.TOP).m14510j();
        c10111e.mo14545n(C10110d.a.BOTTOM).m14510j();
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f30632h = true;
        super.requestLayout();
    }

    public void setConstraintSet(C8839c c8839c) {
        this.f30634k = c8839c;
    }

    @Override // android.view.View
    public void setId(int i10) {
        int id2 = getId();
        SparseArray<View> sparseArray = this.f30625a;
        sparseArray.remove(id2);
        super.setId(i10);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f30631g) {
            return;
        }
        this.f30631g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f30630f) {
            return;
        }
        this.f30630f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f30629e) {
            return;
        }
        this.f30629e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f30628d) {
            return;
        }
        this.f30628d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC18630b abstractC18630b) {
        C18629a c18629a = this.f30635l;
        if (c18629a != null) {
            c18629a.getClass();
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f30633j = i10;
        C10112f c10112f = this.f30627c;
        c10112f.f37048I0 = i10;
        C7022d.f23634q = c10112f.m14562f0(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C8835b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30625a = new SparseArray<>();
        this.f30626b = new ArrayList<>(4);
        this.f30627c = new C10112f();
        this.f30628d = 0;
        this.f30629e = 0;
        this.f30630f = Log.LOG_LEVEL_OFF;
        this.f30631g = Log.LOG_LEVEL_OFF;
        this.f30632h = true;
        this.f30633j = C13449BR.isSwipingActionSupported;
        this.f30634k = null;
        this.f30635l = null;
        this.f30636x = -1;
        this.f30637y = new HashMap<>();
        this.f30621H = new SparseArray<>();
        this.f30622L = new C8836c(this);
        this.f30623M = 0;
        this.f30624Q = 0;
        m11538e(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30625a = new SparseArray<>();
        this.f30626b = new ArrayList<>(4);
        this.f30627c = new C10112f();
        this.f30628d = 0;
        this.f30629e = 0;
        this.f30630f = Log.LOG_LEVEL_OFF;
        this.f30631g = Log.LOG_LEVEL_OFF;
        this.f30632h = true;
        this.f30633j = C13449BR.isSwipingActionSupported;
        this.f30634k = null;
        this.f30635l = null;
        this.f30636x = -1;
        this.f30637y = new HashMap<>();
        this.f30621H = new SparseArray<>();
        this.f30622L = new C8836c(this);
        this.f30623M = 0;
        this.f30624Q = 0;
        m11538e(attributeSet, i10);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8835b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f30639A;

        /* JADX INFO: renamed from: B */
        public int f30640B;

        /* JADX INFO: renamed from: C */
        public final int f30641C;

        /* JADX INFO: renamed from: D */
        public final int f30642D;

        /* JADX INFO: renamed from: E */
        public float f30643E;

        /* JADX INFO: renamed from: F */
        public float f30644F;

        /* JADX INFO: renamed from: G */
        public String f30645G;

        /* JADX INFO: renamed from: H */
        public float f30646H;

        /* JADX INFO: renamed from: I */
        public float f30647I;

        /* JADX INFO: renamed from: J */
        public int f30648J;

        /* JADX INFO: renamed from: K */
        public int f30649K;

        /* JADX INFO: renamed from: L */
        public int f30650L;

        /* JADX INFO: renamed from: M */
        public int f30651M;

        /* JADX INFO: renamed from: N */
        public int f30652N;

        /* JADX INFO: renamed from: O */
        public int f30653O;

        /* JADX INFO: renamed from: P */
        public int f30654P;

        /* JADX INFO: renamed from: Q */
        public int f30655Q;

        /* JADX INFO: renamed from: R */
        public float f30656R;

        /* JADX INFO: renamed from: S */
        public float f30657S;

        /* JADX INFO: renamed from: T */
        public int f30658T;

        /* JADX INFO: renamed from: U */
        public int f30659U;

        /* JADX INFO: renamed from: V */
        public int f30660V;

        /* JADX INFO: renamed from: W */
        public boolean f30661W;

        /* JADX INFO: renamed from: X */
        public boolean f30662X;

        /* JADX INFO: renamed from: Y */
        public String f30663Y;

        /* JADX INFO: renamed from: Z */
        public int f30664Z;

        /* JADX INFO: renamed from: a */
        public int f30665a;

        /* JADX INFO: renamed from: a0 */
        public boolean f30666a0;

        /* JADX INFO: renamed from: b */
        public int f30667b;

        /* JADX INFO: renamed from: b0 */
        public boolean f30668b0;

        /* JADX INFO: renamed from: c */
        public float f30669c;

        /* JADX INFO: renamed from: c0 */
        public boolean f30670c0;

        /* JADX INFO: renamed from: d */
        public final boolean f30671d;

        /* JADX INFO: renamed from: d0 */
        public boolean f30672d0;

        /* JADX INFO: renamed from: e */
        public int f30673e;

        /* JADX INFO: renamed from: e0 */
        public boolean f30674e0;

        /* JADX INFO: renamed from: f */
        public int f30675f;

        /* JADX INFO: renamed from: f0 */
        public boolean f30676f0;

        /* JADX INFO: renamed from: g */
        public int f30677g;

        /* JADX INFO: renamed from: g0 */
        public int f30678g0;

        /* JADX INFO: renamed from: h */
        public int f30679h;

        /* JADX INFO: renamed from: h0 */
        public int f30680h0;

        /* JADX INFO: renamed from: i */
        public int f30681i;

        /* JADX INFO: renamed from: i0 */
        public int f30682i0;

        /* JADX INFO: renamed from: j */
        public int f30683j;

        /* JADX INFO: renamed from: j0 */
        public int f30684j0;

        /* JADX INFO: renamed from: k */
        public int f30685k;

        /* JADX INFO: renamed from: k0 */
        public int f30686k0;

        /* JADX INFO: renamed from: l */
        public int f30687l;

        /* JADX INFO: renamed from: l0 */
        public int f30688l0;

        /* JADX INFO: renamed from: m */
        public int f30689m;

        /* JADX INFO: renamed from: m0 */
        public float f30690m0;

        /* JADX INFO: renamed from: n */
        public int f30691n;

        /* JADX INFO: renamed from: n0 */
        public int f30692n0;

        /* JADX INFO: renamed from: o */
        public int f30693o;

        /* JADX INFO: renamed from: o0 */
        public int f30694o0;

        /* JADX INFO: renamed from: p */
        public int f30695p;

        /* JADX INFO: renamed from: p0 */
        public float f30696p0;

        /* JADX INFO: renamed from: q */
        public int f30697q;

        /* JADX INFO: renamed from: q0 */
        public C10111e f30698q0;

        /* JADX INFO: renamed from: r */
        public float f30699r;

        /* JADX INFO: renamed from: s */
        public int f30700s;

        /* JADX INFO: renamed from: t */
        public int f30701t;

        /* JADX INFO: renamed from: u */
        public int f30702u;

        /* JADX INFO: renamed from: v */
        public int f30703v;

        /* JADX INFO: renamed from: w */
        public final int f30704w;

        /* JADX INFO: renamed from: x */
        public int f30705x;

        /* JADX INFO: renamed from: y */
        public final int f30706y;

        /* JADX INFO: renamed from: z */
        public int f30707z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f30708a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f30708a = sparseIntArray;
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

        public C8835b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f30665a = -1;
            this.f30667b = -1;
            this.f30669c = -1.0f;
            this.f30671d = true;
            this.f30673e = -1;
            this.f30675f = -1;
            this.f30677g = -1;
            this.f30679h = -1;
            this.f30681i = -1;
            this.f30683j = -1;
            this.f30685k = -1;
            this.f30687l = -1;
            this.f30689m = -1;
            this.f30691n = -1;
            this.f30693o = -1;
            this.f30695p = -1;
            this.f30697q = 0;
            this.f30699r = 0.0f;
            this.f30700s = -1;
            this.f30701t = -1;
            this.f30702u = -1;
            this.f30703v = -1;
            this.f30704w = Integer.MIN_VALUE;
            this.f30705x = Integer.MIN_VALUE;
            this.f30706y = Integer.MIN_VALUE;
            this.f30707z = Integer.MIN_VALUE;
            this.f30639A = Integer.MIN_VALUE;
            this.f30640B = Integer.MIN_VALUE;
            this.f30641C = Integer.MIN_VALUE;
            this.f30642D = 0;
            this.f30643E = 0.5f;
            this.f30644F = 0.5f;
            this.f30645G = null;
            this.f30646H = -1.0f;
            this.f30647I = -1.0f;
            this.f30648J = 0;
            this.f30649K = 0;
            this.f30650L = 0;
            this.f30651M = 0;
            this.f30652N = 0;
            this.f30653O = 0;
            this.f30654P = 0;
            this.f30655Q = 0;
            this.f30656R = 1.0f;
            this.f30657S = 1.0f;
            this.f30658T = -1;
            this.f30659U = -1;
            this.f30660V = -1;
            this.f30661W = false;
            this.f30662X = false;
            this.f30663Y = null;
            this.f30664Z = 0;
            this.f30666a0 = true;
            this.f30668b0 = true;
            this.f30670c0 = false;
            this.f30672d0 = false;
            this.f30674e0 = false;
            this.f30676f0 = false;
            this.f30678g0 = -1;
            this.f30680h0 = -1;
            this.f30682i0 = -1;
            this.f30684j0 = -1;
            this.f30686k0 = Integer.MIN_VALUE;
            this.f30688l0 = Integer.MIN_VALUE;
            this.f30690m0 = 0.5f;
            this.f30698q0 = new C10111e();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18632d.f60060b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f30708a.get(index);
                switch (i11) {
                    case 1:
                        this.f30660V = typedArrayObtainStyledAttributes.getInt(index, this.f30660V);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f30695p);
                        this.f30695p = resourceId;
                        if (resourceId == -1) {
                            this.f30695p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f30697q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30697q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f30699r) % 360.0f;
                        this.f30699r = f10;
                        if (f10 < 0.0f) {
                            this.f30699r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f30665a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30665a);
                        break;
                    case 6:
                        this.f30667b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30667b);
                        break;
                    case 7:
                        this.f30669c = typedArrayObtainStyledAttributes.getFloat(index, this.f30669c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30673e);
                        this.f30673e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f30673e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30675f);
                        this.f30675f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f30675f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30677g);
                        this.f30677g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f30677g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30679h);
                        this.f30679h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f30679h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30681i);
                        this.f30681i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f30681i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30683j);
                        this.f30683j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f30683j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30685k);
                        this.f30685k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f30685k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30687l);
                        this.f30687l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f30687l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30689m);
                        this.f30689m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f30689m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30700s);
                        this.f30700s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f30700s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30701t);
                        this.f30701t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f30701t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30702u);
                        this.f30702u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f30702u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30703v);
                        this.f30703v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f30703v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f30704w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30704w);
                        break;
                    case 22:
                        this.f30705x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30705x);
                        break;
                    case 23:
                        this.f30706y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30706y);
                        break;
                    case 24:
                        this.f30707z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30707z);
                        break;
                    case 25:
                        this.f30639A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30639A);
                        break;
                    case 26:
                        this.f30640B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30640B);
                        break;
                    case 27:
                        this.f30661W = typedArrayObtainStyledAttributes.getBoolean(index, this.f30661W);
                        break;
                    case 28:
                        this.f30662X = typedArrayObtainStyledAttributes.getBoolean(index, this.f30662X);
                        break;
                    case 29:
                        this.f30643E = typedArrayObtainStyledAttributes.getFloat(index, this.f30643E);
                        break;
                    case 30:
                        this.f30644F = typedArrayObtainStyledAttributes.getFloat(index, this.f30644F);
                        break;
                    case 31:
                        this.f30650L = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.f30651M = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.f30652N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30652N);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30652N) == -2) {
                                this.f30652N = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f30654P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30654P);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30654P) == -2) {
                                this.f30654P = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f30656R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f30656R));
                        this.f30650L = 2;
                        break;
                    case 36:
                        try {
                            this.f30653O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30653O);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30653O) == -2) {
                                this.f30653O = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f30655Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30655Q);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f30655Q) == -2) {
                                this.f30655Q = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f30657S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f30657S));
                        this.f30651M = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                C8839c.m11565o(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f30646H = typedArrayObtainStyledAttributes.getFloat(index, this.f30646H);
                                break;
                            case 46:
                                this.f30647I = typedArrayObtainStyledAttributes.getFloat(index, this.f30647I);
                                break;
                            case 47:
                                this.f30648J = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f30649K = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f30658T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30658T);
                                break;
                            case 50:
                                this.f30659U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f30659U);
                                break;
                            case 51:
                                this.f30663Y = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30691n);
                                this.f30691n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f30691n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f30693o);
                                this.f30693o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f30693o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f30642D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30642D);
                                break;
                            case 55:
                                this.f30641C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f30641C);
                                break;
                            default:
                                switch (i11) {
                                    case 64:
                                        C8839c.m11564n(this, typedArrayObtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        C8839c.m11564n(this, typedArrayObtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.f30664Z = typedArrayObtainStyledAttributes.getInt(index, this.f30664Z);
                                        break;
                                    case 67:
                                        this.f30671d = typedArrayObtainStyledAttributes.getBoolean(index, this.f30671d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m11544a();
        }

        /* JADX INFO: renamed from: a */
        public final void m11544a() {
            this.f30672d0 = false;
            this.f30666a0 = true;
            this.f30668b0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f30661W) {
                this.f30666a0 = false;
                if (this.f30650L == 0) {
                    this.f30650L = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f30662X) {
                this.f30668b0 = false;
                if (this.f30651M == 0) {
                    this.f30651M = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f30666a0 = false;
                if (i10 == 0 && this.f30650L == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f30661W = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f30668b0 = false;
                if (i11 == 0 && this.f30651M == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f30662X = true;
                }
            }
            if (this.f30669c == -1.0f && this.f30665a == -1 && this.f30667b == -1) {
                return;
            }
            this.f30672d0 = true;
            this.f30666a0 = true;
            this.f30668b0 = true;
            if (!(this.f30698q0 instanceof C10114h)) {
                this.f30698q0 = new C10114h();
            }
            ((C10114h) this.f30698q0).m14572a0(this.f30660V);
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
            this.f30682i0 = -1;
            this.f30684j0 = -1;
            this.f30678g0 = -1;
            this.f30680h0 = -1;
            this.f30686k0 = this.f30704w;
            this.f30688l0 = this.f30706y;
            float f10 = this.f30643E;
            this.f30690m0 = f10;
            int i17 = this.f30665a;
            this.f30692n0 = i17;
            int i18 = this.f30667b;
            this.f30694o0 = i18;
            float f11 = this.f30669c;
            this.f30696p0 = f11;
            if (z11) {
                int i19 = this.f30700s;
                if (i19 != -1) {
                    this.f30682i0 = i19;
                } else {
                    int i20 = this.f30701t;
                    if (i20 != -1) {
                        this.f30684j0 = i20;
                    } else {
                        i11 = this.f30702u;
                        if (i11 != -1) {
                            this.f30680h0 = i11;
                            z10 = true;
                        }
                        i12 = this.f30703v;
                        if (i12 != -1) {
                            this.f30678g0 = i12;
                            z10 = true;
                        }
                        i13 = this.f30639A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f30688l0 = i13;
                        }
                        i14 = this.f30640B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f30686k0 = i14;
                        }
                        if (z10) {
                            this.f30690m0 = 1.0f - f10;
                        }
                        if (this.f30672d0 && this.f30660V == 1 && this.f30671d) {
                            if (f11 != -1.0f) {
                                this.f30696p0 = 1.0f - f11;
                                this.f30692n0 = -1;
                                this.f30694o0 = -1;
                            } else if (i17 != -1) {
                                this.f30694o0 = i17;
                                this.f30692n0 = -1;
                                this.f30696p0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f30692n0 = i18;
                                this.f30694o0 = -1;
                                this.f30696p0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f30702u;
                if (i11 != -1) {
                    this.f30680h0 = i11;
                    z10 = true;
                }
                i12 = this.f30703v;
                if (i12 != -1) {
                    this.f30678g0 = i12;
                    z10 = true;
                }
                i13 = this.f30639A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f30688l0 = i13;
                }
                i14 = this.f30640B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f30686k0 = i14;
                }
                if (z10) {
                    this.f30690m0 = 1.0f - f10;
                }
                if (this.f30672d0) {
                    if (f11 != -1.0f) {
                        this.f30696p0 = 1.0f - f11;
                        this.f30692n0 = -1;
                        this.f30694o0 = -1;
                    } else if (i17 != -1) {
                        this.f30694o0 = i17;
                        this.f30692n0 = -1;
                        this.f30696p0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f30692n0 = i18;
                        this.f30694o0 = -1;
                        this.f30696p0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f30700s;
                if (i21 != -1) {
                    this.f30680h0 = i21;
                }
                int i22 = this.f30701t;
                if (i22 != -1) {
                    this.f30678g0 = i22;
                }
                int i23 = this.f30702u;
                if (i23 != -1) {
                    this.f30682i0 = i23;
                }
                int i24 = this.f30703v;
                if (i24 != -1) {
                    this.f30684j0 = i24;
                }
                int i25 = this.f30639A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f30686k0 = i25;
                }
                int i26 = this.f30640B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f30688l0 = i26;
                }
            }
            if (this.f30702u == -1 && this.f30703v == -1 && this.f30701t == -1 && this.f30700s == -1) {
                int i27 = this.f30677g;
                if (i27 != -1) {
                    this.f30682i0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f30679h;
                    if (i28 != -1) {
                        this.f30684j0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f30673e;
                if (i29 != -1) {
                    this.f30678g0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f30675f;
                if (i30 != -1) {
                    this.f30680h0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public C8835b(int i10) {
            super(i10, -2);
            this.f30665a = -1;
            this.f30667b = -1;
            this.f30669c = -1.0f;
            this.f30671d = true;
            this.f30673e = -1;
            this.f30675f = -1;
            this.f30677g = -1;
            this.f30679h = -1;
            this.f30681i = -1;
            this.f30683j = -1;
            this.f30685k = -1;
            this.f30687l = -1;
            this.f30689m = -1;
            this.f30691n = -1;
            this.f30693o = -1;
            this.f30695p = -1;
            this.f30697q = 0;
            this.f30699r = 0.0f;
            this.f30700s = -1;
            this.f30701t = -1;
            this.f30702u = -1;
            this.f30703v = -1;
            this.f30704w = Integer.MIN_VALUE;
            this.f30705x = Integer.MIN_VALUE;
            this.f30706y = Integer.MIN_VALUE;
            this.f30707z = Integer.MIN_VALUE;
            this.f30639A = Integer.MIN_VALUE;
            this.f30640B = Integer.MIN_VALUE;
            this.f30641C = Integer.MIN_VALUE;
            this.f30642D = 0;
            this.f30643E = 0.5f;
            this.f30644F = 0.5f;
            this.f30645G = null;
            this.f30646H = -1.0f;
            this.f30647I = -1.0f;
            this.f30648J = 0;
            this.f30649K = 0;
            this.f30650L = 0;
            this.f30651M = 0;
            this.f30652N = 0;
            this.f30653O = 0;
            this.f30654P = 0;
            this.f30655Q = 0;
            this.f30656R = 1.0f;
            this.f30657S = 1.0f;
            this.f30658T = -1;
            this.f30659U = -1;
            this.f30660V = -1;
            this.f30661W = false;
            this.f30662X = false;
            this.f30663Y = null;
            this.f30664Z = 0;
            this.f30666a0 = true;
            this.f30668b0 = true;
            this.f30670c0 = false;
            this.f30672d0 = false;
            this.f30674e0 = false;
            this.f30676f0 = false;
            this.f30678g0 = -1;
            this.f30680h0 = -1;
            this.f30682i0 = -1;
            this.f30684j0 = -1;
            this.f30686k0 = Integer.MIN_VALUE;
            this.f30688l0 = Integer.MIN_VALUE;
            this.f30690m0 = 0.5f;
            this.f30698q0 = new C10111e();
        }

        public C8835b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30665a = -1;
            this.f30667b = -1;
            this.f30669c = -1.0f;
            this.f30671d = true;
            this.f30673e = -1;
            this.f30675f = -1;
            this.f30677g = -1;
            this.f30679h = -1;
            this.f30681i = -1;
            this.f30683j = -1;
            this.f30685k = -1;
            this.f30687l = -1;
            this.f30689m = -1;
            this.f30691n = -1;
            this.f30693o = -1;
            this.f30695p = -1;
            this.f30697q = 0;
            this.f30699r = 0.0f;
            this.f30700s = -1;
            this.f30701t = -1;
            this.f30702u = -1;
            this.f30703v = -1;
            this.f30704w = Integer.MIN_VALUE;
            this.f30705x = Integer.MIN_VALUE;
            this.f30706y = Integer.MIN_VALUE;
            this.f30707z = Integer.MIN_VALUE;
            this.f30639A = Integer.MIN_VALUE;
            this.f30640B = Integer.MIN_VALUE;
            this.f30641C = Integer.MIN_VALUE;
            this.f30642D = 0;
            this.f30643E = 0.5f;
            this.f30644F = 0.5f;
            this.f30645G = null;
            this.f30646H = -1.0f;
            this.f30647I = -1.0f;
            this.f30648J = 0;
            this.f30649K = 0;
            this.f30650L = 0;
            this.f30651M = 0;
            this.f30652N = 0;
            this.f30653O = 0;
            this.f30654P = 0;
            this.f30655Q = 0;
            this.f30656R = 1.0f;
            this.f30657S = 1.0f;
            this.f30658T = -1;
            this.f30659U = -1;
            this.f30660V = -1;
            this.f30661W = false;
            this.f30662X = false;
            this.f30663Y = null;
            this.f30664Z = 0;
            this.f30666a0 = true;
            this.f30668b0 = true;
            this.f30670c0 = false;
            this.f30672d0 = false;
            this.f30674e0 = false;
            this.f30676f0 = false;
            this.f30678g0 = -1;
            this.f30680h0 = -1;
            this.f30682i0 = -1;
            this.f30684j0 = -1;
            this.f30686k0 = Integer.MIN_VALUE;
            this.f30688l0 = Integer.MIN_VALUE;
            this.f30690m0 = 0.5f;
            this.f30698q0 = new C10111e();
        }
    }
}
