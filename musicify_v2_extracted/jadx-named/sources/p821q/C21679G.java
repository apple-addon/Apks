package p821q;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p024B2.C0223c;
import p755m.C20418a;

/* JADX INFO: renamed from: q.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21679G extends ListView {

    /* JADX INFO: renamed from: a */
    public final Rect f70366a;

    /* JADX INFO: renamed from: b */
    public int f70367b;

    /* JADX INFO: renamed from: c */
    public int f70368c;

    /* JADX INFO: renamed from: d */
    public int f70369d;

    /* JADX INFO: renamed from: e */
    public int f70370e;

    /* JADX INFO: renamed from: f */
    public int f70371f;

    /* JADX INFO: renamed from: g */
    public d f70372g;

    /* JADX INFO: renamed from: h */
    public boolean f70373h;

    /* JADX INFO: renamed from: j */
    public final boolean f70374j;

    /* JADX INFO: renamed from: k */
    public boolean f70375k;

    /* JADX INFO: renamed from: l */
    public C0223c f70376l;

    /* JADX INFO: renamed from: x */
    public f f70377x;

    /* JADX INFO: renamed from: q.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m28342a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: renamed from: q.G$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final Method f70378a;

        /* JADX INFO: renamed from: b */
        public static final Method f70379b;

        /* JADX INFO: renamed from: c */
        public static final Method f70380c;

        /* JADX INFO: renamed from: d */
        public static final boolean f70381d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f70378a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f70379b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f70380c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f70381d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: q.G$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static boolean m28343a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* JADX INFO: renamed from: b */
        public static void m28344b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: q.G$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends C20418a {

        /* JADX INFO: renamed from: b */
        public boolean f70382b;

        @Override // p755m.C20418a, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            if (this.f70382b) {
                super.draw(canvas);
            }
        }

        @Override // p755m.C20418a, android.graphics.drawable.Drawable
        public final void setHotspot(float f10, float f11) {
            if (this.f70382b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p755m.C20418a, android.graphics.drawable.Drawable
        public final void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f70382b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final boolean setState(int[] iArr) {
            if (this.f70382b) {
                return this.f66253a.setState(iArr);
            }
            return false;
        }

        @Override // p755m.C20418a, android.graphics.drawable.Drawable
        public final boolean setVisible(boolean z10, boolean z11) {
            if (this.f70382b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: q.G$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final Field f70383a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f70383a = declaredField;
        }
    }

    /* JADX INFO: renamed from: q.G$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C21679G c21679g = C21679G.this;
            c21679g.f70377x = null;
            c21679g.drawableStateChanged();
        }
    }

    public C21679G(Context context, boolean z10) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f70366a = new Rect();
        this.f70367b = 0;
        this.f70368c = 0;
        this.f70369d = 0;
        this.f70370e = 0;
        this.f70374j = z10;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f70372g;
        if (dVar != null) {
            dVar.f70382b = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m28340a(int i10, int i11) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = adapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            view = adapter.getView(i13, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i14 = layoutParams.height;
            view.measure(i10, i14 > 0 ? View.MeasureSpec.makeMeasureSpec(i14, C16311C.BUFFER_FLAG_ENCRYPTED) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i13 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i11) {
                return i11;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:81:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x0168  */
    /* JADX WARN: Code duplicated, block: B:87:0x017a  */
    /* JADX WARN: Code duplicated, block: B:89:0x017e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0182  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    /* JADX INFO: renamed from: b */
    public final boolean m28341b(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean zM28343a;
        View childAt;
        View childAt2;
        C0223c c0223c;
        int actionMasked = motionEvent.getActionMasked();
        boolean z11 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z10 = true;
            } else if (actionMasked != 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || z11) {
                this.f70375k = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f70371f - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z10) {
                if (this.f70376l == null) {
                    this.f70376l = new C0223c(this);
                }
                C0223c c0223c2 = this.f70376l;
                boolean z12 = c0223c2.f764M;
                c0223c2.f764M = true;
                c0223c2.onTouch(this, motionEvent);
            } else {
                c0223c = this.f70376l;
                if (c0223c != null) {
                    if (c0223c.f764M) {
                        c0223c.m443d();
                    }
                    c0223c.f764M = false;
                }
            }
            return z10;
        }
        z10 = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f10 = x10;
                float f11 = y10;
                this.f70375k = true;
                int i11 = Build.VERSION.SDK_INT;
                a.m28342a(this, f10, f11);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i12 = this.f70371f;
                if (i12 != -1 && (childAt = getChildAt(i12 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f70371f = iPointToPosition;
                a.m28342a(childAt3, f10 - childAt3.getLeft(), f11 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z13 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z13) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f70366a;
                rect.set(left, top, right, bottom);
                rect.left -= this.f70367b;
                rect.top -= this.f70368c;
                rect.right += this.f70369d;
                rect.bottom += this.f70370e;
                if (i11 >= 33) {
                    zM28343a = c.m28343a(this);
                } else {
                    Field field = e.f70383a;
                    if (field != null) {
                        try {
                            zM28343a = field.getBoolean(this);
                        } catch (IllegalAccessException e10) {
                            e10.printStackTrace();
                            zM28343a = false;
                        }
                    } else {
                        zM28343a = false;
                    }
                }
                if (childAt3.isEnabled() != zM28343a) {
                    boolean z14 = !zM28343a;
                    if (Build.VERSION.SDK_INT >= 33) {
                        c.m28344b(this, z14);
                    } else {
                        Field field2 = e.f70383a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z14));
                            } catch (IllegalAccessException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z13) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f10, f11);
                }
                setSelectorEnabled(false);
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            this.f70375k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f70371f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f70375k = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f70371f - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z10) {
            if (this.f70376l == null) {
                this.f70376l = new C0223c(this);
            }
            C0223c c0223c3 = this.f70376l;
            boolean z15 = c0223c3.f764M;
            c0223c3.f764M = true;
            c0223c3.onTouch(this, motionEvent);
        } else {
            c0223c = this.f70376l;
            if (c0223c != null) {
                if (c0223c.f764M) {
                    c0223c.m443d();
                }
                c0223c.f764M = false;
            }
        }
        return z10;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f70366a;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f70377x != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        Drawable selector = getSelector();
        if (selector != null && this.f70375k && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f70374j || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f70374j || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f70374j || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f70374j && this.f70373h) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f70377x = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f70377x == null) {
            f fVar = new f();
            this.f70377x = fVar;
            post(fVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (b.f70381d) {
                    try {
                        b.f70378a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        b.f70379b.invoke(this, Integer.valueOf(iPointToPosition));
                        b.f70380c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e10) {
                        e10.printStackTrace();
                    } catch (InvocationTargetException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f70375k && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f70371f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f70377x;
        if (fVar != null) {
            C21679G c21679g = C21679G.this;
            c21679g.f70377x = null;
            c21679g.removeCallbacks(fVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f70373h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = null;
        if (drawable != null) {
            d dVar2 = new d();
            Drawable drawable2 = dVar2.f66253a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            dVar2.f66253a = drawable;
            drawable.setCallback(dVar2);
            dVar2.f70382b = true;
            dVar = dVar2;
        }
        this.f70372g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f70367b = rect.left;
        this.f70368c = rect.top;
        this.f70369d = rect.right;
        this.f70370e = rect.bottom;
    }
}
