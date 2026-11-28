package p330q;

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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class K implements p310p.f {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public d f68704H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View f68705L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public AdapterView.OnItemClickListener f68706M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f68707Q;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final Handler f68712X;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Rect f68714Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f68715a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f68716a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f68717b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C5738q f68718b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G f68719c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68723g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68726k;
    public boolean l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68720d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68721e = -2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f68724h = 1002;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f68727x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f68728y = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final g f68708T = new g();

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final f f68709U = new f();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final e f68710V = new e();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final c f68711W = new c();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Rect f68713Y = new Rect();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        public static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            G g10 = K.this.f68719c;
            if (g10 != null) {
                g10.setListSelectionHidden(true);
                g10.requestLayout();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends DataSetObserver {
        public d() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            K k10 = K.this;
            if (k10.f68718b0.isShowing()) {
                k10.a();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            K.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements View.OnTouchListener {
        public f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            C5738q c5738q;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            K k10 = K.this;
            if (action == 0 && (c5738q = k10.f68718b0) != null && c5738q.isShowing() && x10 >= 0 && x10 < k10.f68718b0.getWidth() && y10 >= 0 && y10 < k10.f68718b0.getHeight()) {
                k10.f68712X.postDelayed(k10.f68708T, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            k10.f68712X.removeCallbacks(k10.f68708T);
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            K k10 = K.this;
            G g10 = k10.f68719c;
            if (g10 == null || !g10.isAttachedToWindow() || k10.f68719c.getCount() <= k10.f68719c.getChildCount() || k10.f68719c.getChildCount() > k10.f68728y) {
                return;
            }
            k10.f68718b0.setInputMethodMode(2);
            k10.a();
        }
    }

    public K(Context context, AttributeSet attributeSet, int i10) {
        int resourceId;
        this.f68715a = context;
        this.f68712X = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p191j.a.f59958p, i10, 0);
        this.f68722f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f68723g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f68725j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C5738q c5738q = new C5738q(context, attributeSet, i10, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, p191j.a.f59962t, i10, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            c5738q.setOverlapAnchor(typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c5738q.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : Bj.a.f(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f68718b0 = c5738q;
        c5738q.setInputMethodMode(1);
    }

    @Override // p310p.f
    public final void a() {
        int i10;
        int iMakeMeasureSpec;
        int paddingBottom;
        G g10;
        G g11 = this.f68719c;
        C5738q c5738q = this.f68718b0;
        Context context = this.f68715a;
        if (g11 == null) {
            G gQ = q(context, !this.f68716a0);
            this.f68719c = gQ;
            gQ.setAdapter(this.f68717b);
            this.f68719c.setOnItemClickListener(this.f68706M);
            this.f68719c.setFocusable(true);
            this.f68719c.setFocusableInTouchMode(true);
            this.f68719c.setOnItemSelectedListener(new J(this));
            this.f68719c.setOnScrollListener(this.f68710V);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f68707Q;
            if (onItemSelectedListener != null) {
                this.f68719c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c5738q.setContentView(this.f68719c);
        }
        Drawable background = c5738q.getBackground();
        Rect rect = this.f68713Y;
        if (background != null) {
            background.getPadding(rect);
            int i11 = rect.top;
            i10 = rect.bottom + i11;
            if (!this.f68725j) {
                this.f68723g = -i11;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        int iA = a.a(c5738q, this.f68705L, this.f68723g, c5738q.getInputMethodMode() == 2);
        int i12 = this.f68720d;
        if (i12 == -1) {
            paddingBottom = iA + i10;
        } else {
            int i13 = this.f68721e;
            if (i13 != -2) {
                iMakeMeasureSpec = i13 != -1 ? View.MeasureSpec.makeMeasureSpec(i13, C.BUFFER_FLAG_ENCRYPTED) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), C.BUFFER_FLAG_ENCRYPTED);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f68719c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f68719c.getPaddingBottom() + this.f68719c.getPaddingTop() + i10 : 0);
        }
        boolean z10 = this.f68718b0.getInputMethodMode() == 2;
        c5738q.setWindowLayoutType(this.f68724h);
        if (c5738q.isShowing()) {
            if (this.f68705L.isAttachedToWindow()) {
                int width = this.f68721e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f68705L.getWidth();
                }
                if (i12 == -1) {
                    i12 = z10 ? paddingBottom : -1;
                    if (z10) {
                        c5738q.setWidth(this.f68721e == -1 ? -1 : 0);
                        c5738q.setHeight(0);
                    } else {
                        c5738q.setWidth(this.f68721e == -1 ? -1 : 0);
                        c5738q.setHeight(-1);
                    }
                } else if (i12 == -2) {
                    i12 = paddingBottom;
                }
                c5738q.setOutsideTouchable(true);
                View view = this.f68705L;
                int i14 = this.f68722f;
                int i15 = this.f68723g;
                if (width < 0) {
                    width = -1;
                }
                c5738q.update(view, i14, i15, width, i12 < 0 ? -1 : i12);
                return;
            }
            return;
        }
        int width2 = this.f68721e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f68705L.getWidth();
        }
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = paddingBottom;
        }
        c5738q.setWidth(width2);
        c5738q.setHeight(i12);
        b.b(c5738q, true);
        c5738q.setOutsideTouchable(true);
        c5738q.setTouchInterceptor(this.f68709U);
        if (this.l) {
            c5738q.setOverlapAnchor(this.f68726k);
        }
        b.a(c5738q, this.f68714Z);
        c5738q.showAsDropDown(this.f68705L, this.f68722f, this.f68723g, this.f68727x);
        this.f68719c.setSelection(-1);
        if ((!this.f68716a0 || this.f68719c.isInTouchMode()) && (g10 = this.f68719c) != null) {
            g10.setListSelectionHidden(true);
            g10.requestLayout();
        }
        if (this.f68716a0) {
            return;
        }
        this.f68712X.post(this.f68711W);
    }

    @Override // p310p.f
    public final boolean b() {
        return this.f68718b0.isShowing();
    }

    public final int c() {
        return this.f68722f;
    }

    @Override // p310p.f
    public final void dismiss() {
        C5738q c5738q = this.f68718b0;
        c5738q.dismiss();
        c5738q.setContentView(null);
        this.f68719c = null;
        this.f68712X.removeCallbacks(this.f68708T);
    }

    public final void e(int i10) {
        this.f68722f = i10;
    }

    public final Drawable g() {
        return this.f68718b0.getBackground();
    }

    public final void i(int i10) {
        this.f68723g = i10;
        this.f68725j = true;
    }

    public final int l() {
        if (this.f68725j) {
            return this.f68723g;
        }
        return 0;
    }

    public void n(ListAdapter listAdapter) {
        d dVar = this.f68704H;
        if (dVar == null) {
            this.f68704H = new d();
        } else {
            ListAdapter listAdapter2 = this.f68717b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dVar);
            }
        }
        this.f68717b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f68704H);
        }
        G g10 = this.f68719c;
        if (g10 != null) {
            g10.setAdapter(this.f68717b);
        }
    }

    @Override // p310p.f
    public final G o() {
        return this.f68719c;
    }

    public final void p(Drawable drawable) {
        this.f68718b0.setBackgroundDrawable(drawable);
    }

    public G q(Context context, boolean z10) {
        return new G(context, z10);
    }

    public final void r(int i10) {
        Drawable background = this.f68718b0.getBackground();
        if (background == null) {
            this.f68721e = i10;
            return;
        }
        Rect rect = this.f68713Y;
        background.getPadding(rect);
        this.f68721e = rect.left + rect.right + i10;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements AbsListView.OnScrollListener {
        public e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1) {
                K k10 = K.this;
                if (k10.f68718b0.getInputMethodMode() == 2 || k10.f68718b0.getContentView() == null) {
                    return;
                }
                Handler handler = k10.f68712X;
                g gVar = k10.f68708T;
                handler.removeCallbacks(gVar);
                gVar.run();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }
    }
}
