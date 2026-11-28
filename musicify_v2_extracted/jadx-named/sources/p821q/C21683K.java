package p821q;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import p041Bj.C0433a;
import p701j.C19253a;
import p806p.InterfaceC21293f;

/* JADX INFO: renamed from: q.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21683K implements InterfaceC21293f {

    /* JADX INFO: renamed from: H */
    public d f70397H;

    /* JADX INFO: renamed from: L */
    public View f70398L;

    /* JADX INFO: renamed from: M */
    public AdapterView.OnItemClickListener f70399M;

    /* JADX INFO: renamed from: Q */
    public AdapterView.OnItemSelectedListener f70400Q;

    /* JADX INFO: renamed from: X */
    public final Handler f70405X;

    /* JADX INFO: renamed from: Z */
    public Rect f70407Z;

    /* JADX INFO: renamed from: a */
    public final Context f70408a;

    /* JADX INFO: renamed from: a0 */
    public boolean f70409a0;

    /* JADX INFO: renamed from: b */
    public ListAdapter f70410b;

    /* JADX INFO: renamed from: b0 */
    public final C21719q f70411b0;

    /* JADX INFO: renamed from: c */
    public C21679G f70412c;

    /* JADX INFO: renamed from: f */
    public int f70415f;

    /* JADX INFO: renamed from: g */
    public int f70416g;

    /* JADX INFO: renamed from: j */
    public boolean f70418j;

    /* JADX INFO: renamed from: k */
    public boolean f70419k;

    /* JADX INFO: renamed from: l */
    public boolean f70420l;

    /* JADX INFO: renamed from: d */
    public final int f70413d = -2;

    /* JADX INFO: renamed from: e */
    public int f70414e = -2;

    /* JADX INFO: renamed from: h */
    public final int f70417h = 1002;

    /* JADX INFO: renamed from: x */
    public int f70421x = 0;

    /* JADX INFO: renamed from: y */
    public final int f70422y = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: T */
    public final g f70401T = new g();

    /* JADX INFO: renamed from: U */
    public final f f70402U = new f();

    /* JADX INFO: renamed from: V */
    public final e f70403V = new e();

    /* JADX INFO: renamed from: W */
    public final c f70404W = new c();

    /* JADX INFO: renamed from: Y */
    public final Rect f70406Y = new Rect();

    /* JADX INFO: renamed from: q.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m28355a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: renamed from: q.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m28356a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* JADX INFO: renamed from: b */
        public static void m28357b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: renamed from: q.K$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21679G c21679g = C21683K.this.f70412c;
            if (c21679g != null) {
                c21679g.setListSelectionHidden(true);
                c21679g.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: q.K$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            C21683K c21683k = C21683K.this;
            if (c21683k.f70411b0.isShowing()) {
                c21683k.mo11207a();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            C21683K.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: q.K$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            C21719q c21719q;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            C21683K c21683k = C21683K.this;
            if (action == 0 && (c21719q = c21683k.f70411b0) != null && c21719q.isShowing() && x10 >= 0 && x10 < c21683k.f70411b0.getWidth() && y10 >= 0 && y10 < c21683k.f70411b0.getHeight()) {
                c21683k.f70405X.postDelayed(c21683k.f70401T, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            c21683k.f70405X.removeCallbacks(c21683k.f70401T);
            return false;
        }
    }

    /* JADX INFO: renamed from: q.K$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21683K c21683k = C21683K.this;
            C21679G c21679g = c21683k.f70412c;
            if (c21679g == null || !c21679g.isAttachedToWindow() || c21683k.f70412c.getCount() <= c21683k.f70412c.getChildCount() || c21683k.f70412c.getChildCount() > c21683k.f70422y) {
                return;
            }
            c21683k.f70411b0.setInputMethodMode(2);
            c21683k.mo11207a();
        }
    }

    public C21683K(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        this.f70408a = context;
        this.f70405X = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C19253a.f61527p, i10, 0);
        this.f70415f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f70416g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f70418j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C21719q c21719q = new C21719q(context, attributeSet, i10, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C19253a.f61531t, i10, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            c21719q.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c21719q.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : C0433a.m810f(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f70411b0 = c21719q;
        c21719q.setInputMethodMode(1);
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: a */
    public final void mo11207a() {
        int i10;
        int iMakeMeasureSpec;
        int paddingBottom;
        C21679G c21679g;
        C21679G c21679g2 = this.f70412c;
        C21719q c21719q = this.f70411b0;
        Context context = this.f70408a;
        if (c21679g2 == null) {
            C21679G c21679gMo28353q = mo28353q(context, !this.f70409a0);
            this.f70412c = c21679gMo28353q;
            c21679gMo28353q.setAdapter(this.f70410b);
            this.f70412c.setOnItemClickListener(this.f70399M);
            this.f70412c.setFocusable(true);
            this.f70412c.setFocusableInTouchMode(true);
            this.f70412c.setOnItemSelectedListener(new C21682J(this));
            this.f70412c.setOnScrollListener(this.f70403V);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f70400Q;
            if (onItemSelectedListener != null) {
                this.f70412c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c21719q.setContentView(this.f70412c);
        }
        Drawable background = c21719q.getBackground();
        Rect rect = this.f70406Y;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i10 = rect.bottom + i11;
            if (!this.f70418j) {
                this.f70416g = -i11;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        int iM28355a = a.m28355a(c21719q, this.f70398L, this.f70416g, c21719q.getInputMethodMode() == 2);
        int i12 = this.f70413d;
        if (i12 == -1) {
            paddingBottom = iM28355a + i10;
        } else {
            int i13 = this.f70414e;
            if (i13 != -2) {
                iMakeMeasureSpec = i13 != -1 ? View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), C16311C.BUFFER_FLAG_ENCRYPTED);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iM28340a = this.f70412c.m28340a(iMakeMeasureSpec, iM28355a);
            paddingBottom = iM28340a + (iM28340a > 0 ? this.f70412c.getPaddingBottom() + this.f70412c.getPaddingTop() + i10 : 0);
        }
        boolean z10 = this.f70411b0.getInputMethodMode() == 2;
        c21719q.setWindowLayoutType(this.f70417h);
        if (c21719q.isShowing()) {
            if (this.f70398L.isAttachedToWindow()) {
                int width = this.f70414e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f70398L.getWidth();
                }
                if (i12 == -1) {
                    i12 = z10 ? paddingBottom : -1;
                    if (z10) {
                        c21719q.setWidth(this.f70414e == -1 ? -1 : 0);
                        c21719q.setHeight(0);
                    } else {
                        c21719q.setWidth(this.f70414e == -1 ? -1 : 0);
                        c21719q.setHeight(-1);
                    }
                } else if (i12 == -2) {
                    i12 = paddingBottom;
                }
                c21719q.setOutsideTouchable(true);
                View view = this.f70398L;
                int i14 = this.f70415f;
                int i15 = this.f70416g;
                if (width < 0) {
                    width = -1;
                }
                c21719q.update(view, i14, i15, width, i12 < 0 ? -1 : i12);
                return;
            }
            return;
        }
        int width2 = this.f70414e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f70398L.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = paddingBottom;
        }
        c21719q.setWidth(width2);
        c21719q.setHeight(i12);
        b.m28357b(c21719q, true);
        c21719q.setOutsideTouchable(true);
        c21719q.setTouchInterceptor(this.f70402U);
        if (this.f70420l) {
            c21719q.setOverlapAnchor(this.f70419k);
        }
        b.m28356a(c21719q, this.f70407Z);
        c21719q.showAsDropDown(this.f70398L, this.f70415f, this.f70416g, this.f70421x);
        this.f70412c.setSelection(-1);
        if ((!this.f70409a0 || this.f70412c.isInTouchMode()) && (c21679g = this.f70412c) != null) {
            c21679g.setListSelectionHidden(true);
            c21679g.requestLayout();
        }
        if (this.f70409a0) {
            return;
        }
        this.f70405X.post(this.f70404W);
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: b */
    public final boolean mo11208b() {
        return this.f70411b0.isShowing();
    }

    /* JADX INFO: renamed from: c */
    public final int m28346c() {
        return this.f70415f;
    }

    @Override // p806p.InterfaceC21293f
    public final void dismiss() {
        C21719q c21719q = this.f70411b0;
        c21719q.dismiss();
        c21719q.setContentView(null);
        this.f70412c = null;
        this.f70405X.removeCallbacks(this.f70401T);
    }

    /* JADX INFO: renamed from: e */
    public final void m28347e(int i10) {
        this.f70415f = i10;
    }

    /* JADX INFO: renamed from: g */
    public final Drawable m28348g() {
        return this.f70411b0.getBackground();
    }

    /* JADX INFO: renamed from: i */
    public final void m28349i(int i10) {
        this.f70416g = i10;
        this.f70418j = true;
    }

    /* JADX INFO: renamed from: l */
    public final int m28350l() {
        if (this.f70418j) {
            return this.f70416g;
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public void mo28351n(ListAdapter listAdapter) {
        d dVar = this.f70397H;
        if (dVar == null) {
            this.f70397H = new d();
        } else {
            ListAdapter listAdapter2 = this.f70410b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dVar);
            }
        }
        this.f70410b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f70397H);
        }
        C21679G c21679g = this.f70412c;
        if (c21679g != null) {
            c21679g.setAdapter(this.f70410b);
        }
    }

    @Override // p806p.InterfaceC21293f
    /* JADX INFO: renamed from: o */
    public final C21679G mo11217o() {
        return this.f70412c;
    }

    /* JADX INFO: renamed from: p */
    public final void m28352p(Drawable drawable) {
        this.f70411b0.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: q */
    public C21679G mo28353q(Context context, boolean z10) {
        return new C21679G(context, z10);
    }

    /* JADX INFO: renamed from: r */
    public final void m28354r(int i10) {
        Drawable background = this.f70411b0.getBackground();
        if (background == null) {
            this.f70414e = i10;
            return;
        }
        Rect rect = this.f70406Y;
        background.getPadding(rect);
        this.f70414e = rect.left + rect.right + i10;
    }

    /* JADX INFO: renamed from: q.K$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements AbsListView.OnScrollListener {
        public e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1) {
                C21683K c21683k = C21683K.this;
                if (c21683k.f70411b0.getInputMethodMode() == 2 || c21683k.f70411b0.getContentView() == null) {
                    return;
                }
                Handler handler = c21683k.f70405X;
                g gVar = c21683k.f70401T;
                handler.removeCallbacks(gVar);
                gVar.run();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
