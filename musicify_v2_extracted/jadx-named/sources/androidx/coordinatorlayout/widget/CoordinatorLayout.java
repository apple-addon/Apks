package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.music.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p000A.C0001b;
import p108F.C1202b0;
import p132G2.AbstractC1485a;
import p664h2.C18869a;
import p684i2.C19084a;
import p684i2.C19085b;
import p922w2.C24289d;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.C24894p;
import p943x2.InterfaceC24892n;
import p943x2.InterfaceC24893o;
import p943x2.InterfaceC24895q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC24892n, InterfaceC24893o {

    /* JADX INFO: renamed from: V */
    public static final String f30884V;

    /* JADX INFO: renamed from: W */
    public static final Class<?>[] f30885W;

    /* JADX INFO: renamed from: a0 */
    public static final ThreadLocal<Map<String, Constructor<AbstractC8844c>>> f30886a0;

    /* JADX INFO: renamed from: b0 */
    public static final C8850i f30887b0;

    /* JADX INFO: renamed from: c0 */
    public static final C24289d f30888c0;

    /* JADX INFO: renamed from: H */
    public C24877V f30889H;

    /* JADX INFO: renamed from: L */
    public boolean f30890L;

    /* JADX INFO: renamed from: M */
    public Drawable f30891M;

    /* JADX INFO: renamed from: Q */
    public ViewGroup.OnHierarchyChangeListener f30892Q;

    /* JADX INFO: renamed from: T */
    public C8842a f30893T;

    /* JADX INFO: renamed from: U */
    public final C24894p f30894U;

    /* JADX INFO: renamed from: a */
    public final ArrayList f30895a;

    /* JADX INFO: renamed from: b */
    public final C19084a f30896b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f30897c;

    /* JADX INFO: renamed from: d */
    public Paint f30898d;

    /* JADX INFO: renamed from: e */
    public final int[] f30899e;

    /* JADX INFO: renamed from: f */
    public final int[] f30900f;

    /* JADX INFO: renamed from: g */
    public boolean f30901g;

    /* JADX INFO: renamed from: h */
    public boolean f30902h;

    /* JADX INFO: renamed from: j */
    public final int[] f30903j;

    /* JADX INFO: renamed from: k */
    public View f30904k;

    /* JADX INFO: renamed from: l */
    public View f30905l;

    /* JADX INFO: renamed from: x */
    public ViewTreeObserverOnPreDrawListenerC8848g f30906x;

    /* JADX INFO: renamed from: y */
    public boolean f30907y;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8842a implements InterfaceC24895q {
        public C8842a() {
        }

        @Override // p943x2.InterfaceC24895q
        /* JADX INFO: renamed from: f */
        public final C24877V mo223f(View view, C24877V c24877v) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!Objects.equals(coordinatorLayout.f30889H, c24877v)) {
                coordinatorLayout.f30889H = c24877v;
                boolean z10 = c24877v.m30982d() > 0;
                coordinatorLayout.f30890L = z10;
                coordinatorLayout.setWillNotDraw(!z10 && coordinatorLayout.getBackground() == null);
                C24877V.k kVar = c24877v.f84666a;
                if (!kVar.mo31014o()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = coordinatorLayout.getChildAt(i10);
                        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                        if (childAt.getFitsSystemWindows() && ((C8847f) childAt.getLayoutParams()).f30910a != null && kVar.mo31014o()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return c24877v;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8843b {
        AbstractC8844c getBehavior();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC8844c<V extends View> {
        public AbstractC8844c() {
        }

        /* JADX INFO: renamed from: e */
        public boolean mo11612e(Rect rect, View view) {
            return false;
        }

        /* JADX INFO: renamed from: f */
        public float mo11613f(View view) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: g */
        public boolean mo11614g(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        /* JADX INFO: renamed from: i */
        public boolean mo11616i(CoordinatorLayout coordinatorLayout, V v9, View view) {
            return false;
        }

        /* JADX INFO: renamed from: l */
        public boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: m */
        public boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: n */
        public boolean mo10439n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public boolean mo11619o(View view) {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public void mo11621q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
            iArr[0] = iArr[0] + i11;
            iArr[1] = iArr[1] + i12;
        }

        /* JADX INFO: renamed from: r */
        public boolean mo11622r(CoordinatorLayout coordinatorLayout, V v9, Rect rect, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: t */
        public Parcelable mo11624t(CoordinatorLayout coordinatorLayout, V v9) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        /* JADX INFO: renamed from: u */
        public boolean mo11625u(CoordinatorLayout coordinatorLayout, V v9, View view, View view2, int i10, int i11) {
            return false;
        }

        /* JADX INFO: renamed from: w */
        public boolean mo10435w(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
            return false;
        }

        public AbstractC8844c(Context context, AttributeSet attributeSet) {
        }

        /* JADX INFO: renamed from: k */
        public void mo11618k() {
        }

        /* JADX INFO: renamed from: h */
        public void mo11615h(C8847f c8847f) {
        }

        /* JADX INFO: renamed from: j */
        public void mo11617j(CoordinatorLayout coordinatorLayout, View view) {
        }

        /* JADX INFO: renamed from: s */
        public void mo11623s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: v */
        public void mo11626v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        }

        /* JADX INFO: renamed from: p */
        public void mo11620p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    /* JADX INFO: compiled from: MusicApp */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface InterfaceC8845d {
        Class<? extends AbstractC8844c> value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewGroupOnHierarchyChangeListenerC8846e implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC8846e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f30892Q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.m11604p(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f30892Q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC8848g implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC8848g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.m11604p(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8849h extends AbstractC1485a {
        public static final Parcelable.Creator<C8849h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public SparseArray<Parcelable> f30928c;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C8849h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C8849h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C8849h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C8849h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C8849h(parcel, null);
            }
        }

        public C8849h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f30928c = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f30928c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f30928c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f30928c.keyAt(i11);
                parcelableArr[i11] = this.f30928c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8850i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            float fM30938g = C24861E.d.m30938g(view);
            float fM30938g2 = C24861E.d.m30938g(view2);
            if (fM30938g > fM30938g2) {
                return -1;
            }
            return fM30938g < fM30938g2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f30884V = r10 != null ? r10.getName() : null;
        f30887b0 = new C8850i();
        f30885W = new Class[]{Context.class, AttributeSet.class};
        f30886a0 = new ThreadLocal<>();
        f30888c0 = new C24289d(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static Rect m11593a() {
        Rect rect = (Rect) f30888c0.mo30512a();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: g */
    public static void m11594g(int i10, Rect rect, Rect rect2, C8847f c8847f, int i11, int i12) {
        int iWidth;
        int iHeight;
        int i13 = c8847f.f30912c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = c8847f.f30913d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        if (i17 != 1) {
            iWidth = i17 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i18 != 16) {
            iHeight = i18 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i15 == 1) {
            iWidth -= i11 / 2;
        } else if (i15 != 5) {
            iWidth -= i11;
        }
        if (i16 == 16) {
            iHeight -= i12 / 2;
        } else if (i16 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static C8847f m11595h(View view) {
        C8847f c8847f = (C8847f) view.getLayoutParams();
        if (!c8847f.f30911b) {
            if (view instanceof InterfaceC8843b) {
                c8847f.m11628b(((InterfaceC8843b) view).getBehavior());
                c8847f.f30911b = true;
                return c8847f;
            }
            InterfaceC8845d interfaceC8845d = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC8845d = (InterfaceC8845d) superclass.getAnnotation(InterfaceC8845d.class);
                if (interfaceC8845d != null) {
                    break;
                }
            }
            if (interfaceC8845d != null) {
                try {
                    c8847f.m11628b(interfaceC8845d.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                    interfaceC8845d.value().getClass();
                }
            }
            c8847f.f30911b = true;
        }
        return c8847f;
    }

    /* JADX INFO: renamed from: w */
    public static void m11596w(View view, int i10) {
        C8847f c8847f = (C8847f) view.getLayoutParams();
        int i11 = c8847f.f30918i;
        if (i11 != i10) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view.offsetLeftAndRight(i10 - i11);
            c8847f.f30918i = i10;
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m11597x(View view, int i10) {
        C8847f c8847f = (C8847f) view.getLayoutParams();
        int i11 = c8847f.f30919j;
        if (i11 != i10) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view.offsetTopAndBottom(i10 - i11);
            c8847f.f30919j = i10;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11598b(C8847f c8847f, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) c8847f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8847f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    /* JADX INFO: renamed from: c */
    public final void m11599c(View view) {
        ArrayList arrayList = (ArrayList) ((C1202b0) this.f30896b.f61115b).get(view);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View view2 = (View) arrayList.get(i10);
            AbstractC8844c abstractC8844c = ((C8847f) view2.getLayoutParams()).f30910a;
            if (abstractC8844c != null) {
                abstractC8844c.mo11616i(this, view2, view);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C8847f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final void m11600d(View view, Rect rect, boolean z10) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            m11602f(rect, view);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        C8847f c8847f = (C8847f) view.getLayoutParams();
        AbstractC8844c abstractC8844c = c8847f.f30910a;
        if (abstractC8844c != null) {
            float fMo11613f = abstractC8844c.mo11613f(view);
            if (fMo11613f > 0.0f) {
                if (this.f30898d == null) {
                    this.f30898d = new Paint();
                }
                Paint paint = this.f30898d;
                c8847f.f30910a.getClass();
                paint.setColor(-16777216);
                Paint paint2 = this.f30898d;
                int iRound = Math.round(fMo11613f * 255.0f);
                if (iRound < 0) {
                    iRound = 0;
                } else if (iRound > 255) {
                    iRound = 255;
                }
                paint2.setAlpha(iRound);
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f30898d);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f30891M;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final List<View> m11601e(View view) {
        C1202b0 c1202b0 = (C1202b0) this.f30896b.f61115b;
        int i10 = c1202b0.f3600c;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList arrayList2 = (ArrayList) c1202b0.m2099l(i11);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c1202b0.m2095h(i11));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final void m11602f(Rect rect, View view) {
        ThreadLocal<Matrix> threadLocal = C19085b.f61118a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = C19085b.f61118a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        C19085b.m25302a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = C19085b.f61119b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8847f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8847f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m11609u();
        return Collections.unmodifiableList(this.f30895a);
    }

    public final C24877V getLastWindowInsets() {
        return this.f30889H;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C24894p c24894p = this.f30894U;
        return c24894p.f84727b | c24894p.f84726a;
    }

    public Drawable getStatusBarBackground() {
        return this.f30891M;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: i */
    public final void mo7161i(View view, View view2, int i10, int i11) {
        C24894p c24894p = this.f30894U;
        if (i11 == 1) {
            c24894p.f84727b = i10;
        } else {
            c24894p.f84726a = i10;
        }
        this.f30905l = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((C8847f) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public void mo7162j(View view, int i10) {
        C24894p c24894p = this.f30894U;
        if (i10 == 1) {
            c24894p.f84727b = 0;
        } else {
            c24894p.f84726a = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C8847f c8847f = (C8847f) childAt.getLayoutParams();
            if (c8847f.m11627a(i10)) {
                AbstractC8844c abstractC8844c = c8847f.f30910a;
                if (abstractC8844c != null) {
                    abstractC8844c.mo11626v(this, childAt, view, i10);
                }
                if (i10 == 0) {
                    c8847f.f30923n = false;
                } else if (i10 == 1) {
                    c8847f.f30924o = false;
                }
                c8847f.f30925p = false;
            }
        }
        this.f30905l = null;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public void mo7163k(View view, int i10, int i11, int[] iArr, int i12) {
        AbstractC8844c abstractC8844c;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C8847f c8847f = (C8847f) childAt.getLayoutParams();
                if (c8847f.m11627a(i12) && (abstractC8844c = c8847f.f30910a) != null) {
                    int[] iArr2 = this.f30899e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC8844c.mo11620p(this, childAt, view, i10, i11, iArr2, i12);
                    iMax = i10 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            m11604p(1);
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11603l(View view, int i10, int i11) {
        C24289d c24289d = f30888c0;
        Rect rectM11593a = m11593a();
        m11602f(rectM11593a, view);
        try {
            return rectM11593a.contains(i10, i11);
        } finally {
            rectM11593a.setEmpty();
            c24289d.mo30513b(rectM11593a);
        }
    }

    @Override // p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public void mo7164m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        AbstractC8844c abstractC8844c;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z10 = false;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C8847f c8847f = (C8847f) childAt.getLayoutParams();
                if (c8847f.m11627a(i14) && (abstractC8844c = c8847f.f30910a) != null) {
                    int[] iArr2 = this.f30899e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC8844c.mo11621q(this, childAt, i11, i12, i13, iArr2);
                    iMax = i12 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            m11604p(1);
        }
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public void mo7165n(View view, int i10, int i11, int i12, int i13, int i14) {
        mo7164m(view, i10, i11, i12, i13, 0, this.f30900f);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public boolean mo7166o(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C8847f c8847f = (C8847f) childAt.getLayoutParams();
                AbstractC8844c abstractC8844c = c8847f.f30910a;
                if (abstractC8844c != null) {
                    boolean zMo11625u = abstractC8844c.mo11625u(this, childAt, view, view2, i10, i11);
                    z10 |= zMo11625u;
                    if (i11 == 0) {
                        c8847f.f30923n = zMo11625u;
                    } else if (i11 == 1) {
                        c8847f.f30924o = zMo11625u;
                    }
                } else if (i11 == 0) {
                    c8847f.f30923n = false;
                } else if (i11 == 1) {
                    c8847f.f30924o = false;
                }
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m11610v();
        if (this.f30907y) {
            if (this.f30906x == null) {
                this.f30906x = new ViewTreeObserverOnPreDrawListenerC8848g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f30906x);
        }
        if (this.f30889H == null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (getFitsSystemWindows()) {
                C24861E.c.m30931b(this);
            }
        }
        this.f30902h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11610v();
        if (this.f30907y && this.f30906x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f30906x);
        }
        View view = this.f30905l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f30902h = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f30890L || this.f30891M == null) {
            return;
        }
        C24877V c24877v = this.f30889H;
        int iM30982d = c24877v != null ? c24877v.m30982d() : 0;
        if (iM30982d > 0) {
            this.f30891M.setBounds(0, 0, getWidth(), iM30982d);
            this.f30891M.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m11610v();
        }
        boolean zM11608t = m11608t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM11608t;
        }
        this.f30904k = null;
        m11610v();
        return zM11608t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AbstractC8844c abstractC8844c;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f30895a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((abstractC8844c = ((C8847f) view.getLayoutParams()).f30910a) == null || !abstractC8844c.mo10441m(this, view, layoutDirection))) {
                m11605q(view, layoutDirection);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0105  */
    /* JADX WARN: Code duplicated, block: B:70:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0176  */
    /* JADX WARN: Code duplicated, block: B:88:0x0199  */
    /* JADX WARN: Code duplicated, block: B:89:0x019c  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        ArrayList arrayList;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC8844c abstractC8844c;
        int i13;
        View view;
        int i14;
        int i15;
        int i16;
        boolean z11;
        int i17;
        int i18;
        int i19;
        boolean zMo10439n;
        int i20;
        int i21;
        int absoluteGravity;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m11609u();
        int childCount = coordinatorLayout.getChildCount();
        int i22 = 0;
        loop0: while (true) {
            if (i22 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i22);
            C1202b0 c1202b0 = (C1202b0) coordinatorLayout.f30896b.f61115b;
            int i23 = c1202b0.f3600c;
            for (int i24 = 0; i24 < i23; i24++) {
                ArrayList arrayList2 = (ArrayList) c1202b0.m2099l(i24);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
            i22++;
        }
        if (z10 != coordinatorLayout.f30907y) {
            if (z10) {
                if (coordinatorLayout.f30902h) {
                    if (coordinatorLayout.f30906x == null) {
                        coordinatorLayout.f30906x = coordinatorLayout.new ViewTreeObserverOnPreDrawListenerC8848g();
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.f30906x);
                }
                coordinatorLayout.f30907y = true;
            } else {
                if (coordinatorLayout.f30902h && coordinatorLayout.f30906x != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.f30906x);
                }
                coordinatorLayout.f30907y = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z12 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i25 = paddingLeft + paddingRight;
        int i26 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z13 = coordinatorLayout.f30889H != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f30895a;
        int size3 = arrayList3.size();
        int i27 = 0;
        int iCombineMeasuredStates = 0;
        while (i27 < size3) {
            View view2 = (View) arrayList3.get(i27);
            int i28 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i14 = size3;
                i17 = paddingLeft;
                i15 = paddingRight;
                suggestedMinimumWidth = i28;
                z11 = false;
                i19 = i27;
            } else {
                C8847f c8847f = (C8847f) view2.getLayoutParams();
                int i29 = c8847f.f30914e;
                if (i29 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                    arrayList = arrayList3;
                } else {
                    i12 = suggestedMinimumHeight;
                    int[] iArr = coordinatorLayout.f30903j;
                    if (iArr == null) {
                        coordinatorLayout.toString();
                        arrayList = arrayList3;
                    } else {
                        arrayList = arrayList3;
                        if (i29 < 0 || i29 >= iArr.length) {
                            coordinatorLayout.toString();
                        } else {
                            i20 = iArr[i29];
                        }
                        i21 = c8847f.f30912c;
                        if (i21 == 0) {
                            i21 = 8388661;
                        }
                        absoluteGravity = Gravity.getAbsoluteGravity(i21, layoutDirection) & 7;
                        if (!(absoluteGravity == 3 || z12) || (absoluteGravity == 5 && z12)) {
                            iMax = Math.max(0, (size - paddingRight) - i20);
                        } else if ((absoluteGravity != 5 && !z12) || (absoluteGravity == 3 && z12)) {
                            iMax = Math.max(0, i20 - paddingLeft);
                        }
                        if (z13 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iM30981c = coordinatorLayout.f30889H.m30981c() + coordinatorLayout.f30889H.m30980b();
                            int iM30979a = coordinatorLayout.f30889H.m30979a() + coordinatorLayout.f30889H.m30982d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM30981c, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM30979a, mode2);
                        }
                        abstractC8844c = c8847f.f30910a;
                        if (abstractC8844c != null) {
                            int i30 = iMax;
                            int i31 = iMakeMeasureSpec;
                            i14 = size3;
                            z11 = false;
                            i15 = paddingRight;
                            i16 = i12;
                            i17 = paddingLeft;
                            i18 = i28;
                            i19 = i27;
                            int i32 = iMakeMeasureSpec2;
                            zMo10439n = abstractC8844c.mo10439n(this, view2, i31, i30, i32);
                            view = view2;
                            iMakeMeasureSpec = i31;
                            iMax = i30;
                            i13 = i32;
                            if (zMo10439n) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                            int iMax3 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            int i33 = size3;
                            i13 = iMakeMeasureSpec2;
                            view = view2;
                            i14 = i33;
                            i15 = paddingRight;
                            i16 = i12;
                            z11 = false;
                            i17 = paddingLeft;
                            i18 = i28;
                            i19 = i27;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                        int iMax4 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                        int iMax5 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    }
                    i20 = 0;
                    i21 = c8847f.f30912c;
                    if (i21 == 0) {
                        i21 = 8388661;
                    }
                    absoluteGravity = Gravity.getAbsoluteGravity(i21, layoutDirection) & 7;
                    if (absoluteGravity == 3) {
                        if (absoluteGravity != 5) {
                        }
                    } else if (absoluteGravity != 5) {
                    }
                    if (z13) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    abstractC8844c = c8847f.f30910a;
                    if (abstractC8844c != null) {
                        int i34 = iMax;
                        int i35 = iMakeMeasureSpec;
                        i14 = size3;
                        z11 = false;
                        i15 = paddingRight;
                        i16 = i12;
                        i17 = paddingLeft;
                        i18 = i28;
                        i19 = i27;
                        int i36 = iMakeMeasureSpec2;
                        zMo10439n = abstractC8844c.mo10439n(this, view2, i35, i34, i36);
                        view = view2;
                        iMakeMeasureSpec = i35;
                        iMax = i34;
                        i13 = i36;
                        if (zMo10439n) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                        int iMax7 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        int i37 = size3;
                        i13 = iMakeMeasureSpec2;
                        view = view2;
                        i14 = i37;
                        i15 = paddingRight;
                        i16 = i12;
                        z11 = false;
                        i17 = paddingLeft;
                        i18 = i28;
                        i19 = i27;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                    int iMax8 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                    int iMax9 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                iMax = 0;
                if (z13) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                abstractC8844c = c8847f.f30910a;
                if (abstractC8844c != null) {
                    int i38 = iMax;
                    int i39 = iMakeMeasureSpec;
                    i14 = size3;
                    z11 = false;
                    i15 = paddingRight;
                    i16 = i12;
                    i17 = paddingLeft;
                    i18 = i28;
                    i19 = i27;
                    int i310 = iMakeMeasureSpec2;
                    zMo10439n = abstractC8844c.mo10439n(this, view2, i39, i38, i310);
                    view = view2;
                    iMakeMeasureSpec = i39;
                    iMax = i38;
                    i13 = i310;
                    if (zMo10439n) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                    int iMax11 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    int i311 = size3;
                    i13 = iMakeMeasureSpec2;
                    view = view2;
                    i14 = i311;
                    i15 = paddingRight;
                    i16 = i12;
                    z11 = false;
                    i17 = paddingLeft;
                    i18 = i28;
                    i19 = i27;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, iMax, i13, 0);
                int iMax12 = Math.max(i18, view.getMeasuredWidth() + i25 + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin + ((ViewGroup.MarginLayoutParams) c8847f).rightMargin);
                int iMax13 = Math.max(i16, view.getMeasuredHeight() + i26 + ((ViewGroup.MarginLayoutParams) c8847f).topMargin + ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i27 = i19 + 1;
            size3 = i14;
            paddingLeft = i17;
            arrayList3 = arrayList;
            paddingRight = i15;
        }
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & iCombineMeasuredStates), View.resolveSizeAndState(suggestedMinimumHeight, i11, iCombineMeasuredStates << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C8847f c8847f = (C8847f) childAt.getLayoutParams();
                if (c8847f.m11627a(0)) {
                    AbstractC8844c abstractC8844c = c8847f.f30910a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        AbstractC8844c abstractC8844c;
        int childCount = getChildCount();
        boolean zMo11619o = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C8847f c8847f = (C8847f) childAt.getLayoutParams();
                if (c8847f.m11627a(0) && (abstractC8844c = c8847f.f30910a) != null) {
                    zMo11619o |= abstractC8844c.mo11619o(view);
                }
            }
        }
        return zMo11619o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        mo7163k(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        mo7165n(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        mo7161i(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C8849h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8849h c8849h = (C8849h) parcelable;
        super.onRestoreInstanceState(c8849h.f4562a);
        SparseArray<Parcelable> sparseArray = c8849h.f30928c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC8844c abstractC8844c = m11595h(childAt).f30910a;
            if (id2 != -1 && abstractC8844c != null && (parcelable2 = sparseArray.get(id2)) != null) {
                abstractC8844c.mo11623s(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableMo11624t;
        C8849h c8849h = new C8849h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC8844c abstractC8844c = ((C8847f) childAt.getLayoutParams()).f30910a;
            if (id2 != -1 && abstractC8844c != null && (parcelableMo11624t = abstractC8844c.mo11624t(this, childAt)) != null) {
                sparseArray.append(id2, parcelableMo11624t);
            }
        }
        c8849h.f30928c = sparseArray;
        return c8849h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return mo7166o(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo7162j(view, 0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM11608t;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f30904k;
        boolean z10 = false;
        if (view != null) {
            AbstractC8844c abstractC8844c = ((C8847f) view.getLayoutParams()).f30910a;
            zM11608t = abstractC8844c != null ? abstractC8844c.mo10435w(this, this.f30904k, motionEvent) : false;
        } else {
            zM11608t = m11608t(motionEvent, 1);
            if (actionMasked != 0 && zM11608t) {
                z10 = true;
            }
        }
        if (this.f30904k == null || actionMasked == 3) {
            zM11608t |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zM11608t;
        }
        this.f30904k = null;
        m11610v();
        return zM11608t;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0271  */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX INFO: renamed from: p */
    public final void m11604p(int i10) {
        Rect rect;
        int i11;
        Rect rect2;
        int i12;
        ArrayList arrayList;
        int i13;
        boolean zMo11616i;
        boolean z10;
        boolean z11;
        int width;
        int i14;
        int i15;
        int i16;
        int height;
        int i17;
        int i18;
        int i19;
        Rect rect3;
        C24289d c24289d;
        AbstractC8844c abstractC8844c;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f30895a;
        int size = arrayList2.size();
        Rect rectM11593a = m11593a();
        Rect rectM11593a2 = m11593a();
        Rect rectM11593a3 = m11593a();
        int i20 = 0;
        while (true) {
            C24289d c24289d2 = f30888c0;
            if (i20 >= size) {
                Rect rect4 = rectM11593a2;
                Rect rect5 = rectM11593a3;
                rectM11593a.setEmpty();
                c24289d2.mo30513b(rectM11593a);
                rect4.setEmpty();
                c24289d2.mo30513b(rect4);
                rect5.setEmpty();
                c24289d2.mo30513b(rect5);
                return;
            }
            View view = (View) arrayList2.get(i20);
            C8847f c8847f = (C8847f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                int i21 = 0;
                while (i21 < i20) {
                    if (c8847f.f30921l == ((View) arrayList2.get(i21))) {
                        C8847f c8847f2 = (C8847f) view.getLayoutParams();
                        if (c8847f2.f30920k != null) {
                            Rect rectM11593a4 = m11593a();
                            Rect rectM11593a5 = m11593a();
                            Rect rect6 = rectM11593a3;
                            Rect rectM11593a6 = m11593a();
                            m11602f(rectM11593a4, c8847f2.f30920k);
                            m11600d(view, rectM11593a5, false);
                            int measuredWidth = view.getMeasuredWidth();
                            C24289d c24289d3 = c24289d2;
                            int measuredHeight = view.getMeasuredHeight();
                            c24289d = c24289d3;
                            m11594g(layoutDirection, rectM11593a4, rectM11593a6, c8847f2, measuredWidth, measuredHeight);
                            rect3 = rect6;
                            boolean z12 = (rectM11593a6.left == rectM11593a5.left && rectM11593a6.top == rectM11593a5.top) ? false : true;
                            m11598b(c8847f2, rectM11593a6, measuredWidth, measuredHeight);
                            int i22 = rectM11593a6.left - rectM11593a5.left;
                            int i23 = rectM11593a6.top - rectM11593a5.top;
                            if (i22 != 0) {
                                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
                                view.offsetLeftAndRight(i22);
                            }
                            if (i23 != 0) {
                                WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
                                view.offsetTopAndBottom(i23);
                            }
                            if (z12 && (abstractC8844c = c8847f2.f30910a) != null) {
                                abstractC8844c.mo11616i(this, view, c8847f2.f30920k);
                            }
                            rectM11593a4.setEmpty();
                            c24289d.mo30513b(rectM11593a4);
                            rectM11593a5.setEmpty();
                            c24289d.mo30513b(rectM11593a5);
                            rectM11593a6.setEmpty();
                            c24289d.mo30513b(rectM11593a6);
                        } else {
                            rect3 = rectM11593a3;
                            c24289d = c24289d2;
                        }
                    } else {
                        rect3 = rectM11593a3;
                        c24289d = c24289d2;
                    }
                    c24289d2 = c24289d;
                    i21++;
                    rectM11593a2 = rectM11593a2;
                    i20 = i20;
                    arrayList2 = arrayList2;
                    size = size;
                    rectM11593a3 = rect3;
                }
                ArrayList arrayList3 = arrayList2;
                rect = rectM11593a2;
                Rect rect7 = rectM11593a3;
                i11 = i20;
                C24289d c24289d4 = c24289d2;
                int i24 = size;
                m11600d(view, rect, true);
                if (c8847f.f30916g != 0 && !rect.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(c8847f.f30916g, layoutDirection);
                    int i25 = absoluteGravity & 112;
                    if (i25 == 48) {
                        rectM11593a.top = Math.max(rectM11593a.top, rect.bottom);
                    } else if (i25 == 80) {
                        rectM11593a.bottom = Math.max(rectM11593a.bottom, getHeight() - rect.top);
                    }
                    int i26 = absoluteGravity & 7;
                    if (i26 == 3) {
                        rectM11593a.left = Math.max(rectM11593a.left, rect.right);
                    } else if (i26 == 5) {
                        rectM11593a.right = Math.max(rectM11593a.right, getWidth() - rect.left);
                    }
                }
                if (c8847f.f30917h != 0 && view.getVisibility() == 0) {
                    WeakHashMap<View, C24873Q> weakHashMap4 = C24861E.f84630a;
                    if (view.isLaidOut() && view.getWidth() > 0 && view.getHeight() > 0) {
                        C8847f c8847f3 = (C8847f) view.getLayoutParams();
                        AbstractC8844c abstractC8844c2 = c8847f3.f30910a;
                        Rect rectM11593a7 = m11593a();
                        Rect rectM11593a8 = m11593a();
                        rectM11593a8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                        if (abstractC8844c2 == null || !abstractC8844c2.mo11612e(rectM11593a7, view)) {
                            rectM11593a7.set(rectM11593a8);
                        } else if (!rectM11593a8.contains(rectM11593a7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM11593a7.toShortString() + " | Bounds:" + rectM11593a8.toShortString());
                        }
                        rectM11593a8.setEmpty();
                        c24289d4.mo30513b(rectM11593a8);
                        if (rectM11593a7.isEmpty()) {
                            rectM11593a7.setEmpty();
                            c24289d4.mo30513b(rectM11593a7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(c8847f3.f30917h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i18 = (rectM11593a7.top - ((ViewGroup.MarginLayoutParams) c8847f3).topMargin) - c8847f3.f30919j) >= (i19 = rectM11593a.top)) {
                                z10 = false;
                            } else {
                                m11597x(view, i19 - i18);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectM11593a7.bottom) - ((ViewGroup.MarginLayoutParams) c8847f3).bottomMargin) + c8847f3.f30919j) < (i17 = rectM11593a.bottom)) {
                                m11597x(view, height - i17);
                                z10 = true;
                            }
                            if (!z10) {
                                m11597x(view, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i15 = (rectM11593a7.left - ((ViewGroup.MarginLayoutParams) c8847f3).leftMargin) - c8847f3.f30918i) >= (i16 = rectM11593a.left)) {
                                z11 = false;
                            } else {
                                m11596w(view, i16 - i15);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectM11593a7.right) - ((ViewGroup.MarginLayoutParams) c8847f3).rightMargin) + c8847f3.f30918i) < (i14 = rectM11593a.right)) {
                                m11596w(view, width - i14);
                                z11 = true;
                            }
                            if (!z11) {
                                m11596w(view, 0);
                            }
                            rectM11593a7.setEmpty();
                            c24289d4.mo30513b(rectM11593a7);
                        }
                    }
                }
                if (i10 != 2) {
                    rect2 = rect7;
                    rect2.set(((C8847f) view.getLayoutParams()).f30926q);
                    if (rect2.equals(rect)) {
                        arrayList = arrayList3;
                        i12 = i24;
                    } else {
                        ((C8847f) view.getLayoutParams()).f30926q.set(rect);
                    }
                } else {
                    rect2 = rect7;
                }
                int i27 = i11 + 1;
                i12 = i24;
                while (true) {
                    arrayList = arrayList3;
                    if (i27 >= i12) {
                        break;
                    }
                    View view2 = (View) arrayList.get(i27);
                    C8847f c8847f4 = (C8847f) view2.getLayoutParams();
                    AbstractC8844c abstractC8844c3 = c8847f4.f30910a;
                    if (abstractC8844c3 == null || !abstractC8844c3.mo11614g(this, view2, view)) {
                        i13 = 1;
                    } else if (i10 == 0 && c8847f4.f30925p) {
                        c8847f4.f30925p = false;
                        i13 = 1;
                    } else {
                        if (i10 != 2) {
                            zMo11616i = abstractC8844c3.mo11616i(this, view2, view);
                        } else {
                            abstractC8844c3.mo11617j(this, view);
                            zMo11616i = true;
                        }
                        i13 = 1;
                        if (i10 == 1) {
                            c8847f4.f30925p = zMo11616i;
                        }
                    }
                    i27 += i13;
                    arrayList3 = arrayList;
                }
            } else {
                int i28 = size;
                arrayList = arrayList2;
                i12 = i28;
                rect = rectM11593a2;
                rect2 = rectM11593a3;
                i11 = i20;
            }
            i20 = i11 + 1;
            ArrayList arrayList4 = arrayList;
            size = i12;
            arrayList2 = arrayList4;
            rectM11593a3 = rect2;
            rectM11593a2 = rect;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11605q(View view, int i10) {
        int i11;
        C8847f c8847f = (C8847f) view.getLayoutParams();
        View view2 = c8847f.f30920k;
        if (view2 == null && c8847f.f30915f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        C24289d c24289d = f30888c0;
        if (view2 != null) {
            Rect rectM11593a = m11593a();
            Rect rectM11593a2 = m11593a();
            try {
                m11602f(rectM11593a, view2);
                C8847f c8847f2 = (C8847f) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m11594g(i10, rectM11593a, rectM11593a2, c8847f2, measuredWidth, measuredHeight);
                m11598b(c8847f2, rectM11593a2, measuredWidth, measuredHeight);
                view.layout(rectM11593a2.left, rectM11593a2.top, rectM11593a2.right, rectM11593a2.bottom);
                return;
            } finally {
                rectM11593a.setEmpty();
                c24289d.mo30513b(rectM11593a);
                rectM11593a2.setEmpty();
                c24289d.mo30513b(rectM11593a2);
            }
        }
        int i12 = c8847f.f30914e;
        if (i12 < 0) {
            C8847f c8847f3 = (C8847f) view.getLayoutParams();
            Rect rectM11593a3 = m11593a();
            rectM11593a3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c8847f3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8847f3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c8847f3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c8847f3).bottomMargin);
            if (this.f30889H != null) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectM11593a3.left = this.f30889H.m30980b() + rectM11593a3.left;
                    rectM11593a3.top = this.f30889H.m30982d() + rectM11593a3.top;
                    rectM11593a3.right -= this.f30889H.m30981c();
                    rectM11593a3.bottom -= this.f30889H.m30979a();
                }
            }
            Rect rectM11593a4 = m11593a();
            int i13 = c8847f3.f30912c;
            if ((i13 & 7) == 0) {
                i13 |= 8388611;
            }
            if ((i13 & 112) == 0) {
                i13 |= 48;
            }
            Gravity.apply(i13, view.getMeasuredWidth(), view.getMeasuredHeight(), rectM11593a3, rectM11593a4, i10);
            view.layout(rectM11593a4.left, rectM11593a4.top, rectM11593a4.right, rectM11593a4.bottom);
            rectM11593a3.setEmpty();
            c24289d.mo30513b(rectM11593a3);
            rectM11593a4.setEmpty();
            c24289d.mo30513b(rectM11593a4);
            return;
        }
        C8847f c8847f4 = (C8847f) view.getLayoutParams();
        int i14 = c8847f4.f30912c;
        if (i14 == 0) {
            i14 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i10 == 1) {
            i12 = width - i12;
        }
        int[] iArr = this.f30903j;
        int i17 = 0;
        if (iArr != null && i12 >= 0 && i12 < iArr.length) {
            i11 = iArr[i12];
        } else {
            toString();
            i11 = 0;
        }
        int i18 = i11 - measuredWidth2;
        if (i15 == 1) {
            i18 += measuredWidth2 / 2;
        } else if (i15 == 5) {
            i18 += measuredWidth2;
        }
        if (i16 == 16) {
            i17 = measuredHeight2 / 2;
        } else if (i16 == 80) {
            i17 = measuredHeight2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c8847f4).leftMargin, Math.min(i18, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c8847f4).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c8847f4).topMargin, Math.min(i17, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c8847f4).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    /* JADX INFO: renamed from: r */
    public final void m11606r(int i10, int i11, int i12, View view) {
        measureChildWithMargins(view, i10, i11, i12, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        AbstractC8844c abstractC8844c = ((C8847f) view.getLayoutParams()).f30910a;
        if (abstractC8844c == null || !abstractC8844c.mo11622r(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f30901g) {
            return;
        }
        if (this.f30904k == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                AbstractC8844c abstractC8844c = ((C8847f) childAt.getLayoutParams()).f30910a;
                if (abstractC8844c != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    abstractC8844c.mo10434l(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        m11610v();
        this.f30901g = true;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m11607s(AbstractC8844c abstractC8844c, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return abstractC8844c.mo10434l(this, view, motionEvent);
        }
        if (i10 == 1) {
            return abstractC8844c.mo10435w(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        m11611y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f30892Q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f30891M;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f30891M = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f30891M.setState(getDrawableState());
                }
                Drawable drawable3 = this.f30891M;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f30891M.setVisible(getVisibility() == 0, false);
                this.f30891M.setCallback(this);
            }
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? getContext().getDrawable(i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f30891M;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f30891M.setVisible(z10, false);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11608t(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f30897c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i11 = childCount - 1; i11 >= 0; i11--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i11) : i11));
        }
        C8850i c8850i = f30887b0;
        if (c8850i != null) {
            Collections.sort(arrayList, c8850i);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        int i12 = 0;
        boolean zM11607s = false;
        boolean z12 = false;
        while (i12 < size) {
            View view = (View) arrayList.get(i12);
            C8847f c8847f = (C8847f) view.getLayoutParams();
            AbstractC8844c abstractC8844c = c8847f.f30910a;
            if (!(zM11607s || z12) || actionMasked == 0) {
                if (!z12 && !zM11607s && abstractC8844c != null) {
                    zM11607s = m11607s(abstractC8844c, view, motionEvent, i10);
                    if (zM11607s) {
                        this.f30904k = view;
                        if (actionMasked != 3 && actionMasked != 1) {
                            for (int i13 = 0; i13 < i12; i13++) {
                                View view2 = (View) arrayList.get(i13);
                                AbstractC8844c abstractC8844c2 = ((C8847f) view2.getLayoutParams()).f30910a;
                                if (abstractC8844c2 != null) {
                                    if (motionEventObtain == null) {
                                        motionEventObtain = MotionEvent.obtain(motionEvent);
                                        motionEventObtain.setAction(3);
                                    }
                                    m11607s(abstractC8844c2, view2, motionEventObtain, i10);
                                }
                            }
                        }
                    }
                }
                AbstractC8844c abstractC8844c3 = c8847f.f30910a;
                if (abstractC8844c3 == null) {
                    c8847f.f30922m = false;
                }
                boolean z13 = c8847f.f30922m;
                if (z13) {
                    z11 = true;
                } else {
                    z11 = (abstractC8844c3 != null && abstractC8844c3.mo11613f(view) > 0.0f) | z13;
                    c8847f.f30922m = z11;
                }
                z10 = z11 && !z13;
                if (z11 && !z10) {
                    break;
                }
            } else {
                if (abstractC8844c != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    m11607s(abstractC8844c, view, motionEventObtain, i10);
                }
                z10 = z12;
            }
            i12++;
            z12 = z10;
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zM11607s;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:40:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: u */
    public final void m11609u() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m11609u():void");
    }

    /* JADX INFO: renamed from: v */
    public final void m11610v() {
        View view = this.f30904k;
        if (view != null) {
            AbstractC8844c abstractC8844c = ((C8847f) view.getLayoutParams()).f30910a;
            if (abstractC8844c != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                abstractC8844c.mo10435w(this, this.f30904k, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f30904k = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((C8847f) getChildAt(i10).getLayoutParams()).f30922m = false;
        }
        this.f30901g = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f30891M;
    }

    /* JADX INFO: renamed from: y */
    public final void m11611y() {
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        if (!getFitsSystemWindows()) {
            C24861E.d.m30944m(this, null);
            return;
        }
        if (this.f30893T == null) {
            this.f30893T = new C8842a();
        }
        C24861E.d.m30944m(this, this.f30893T);
        setSystemUiVisibility(CFTypes.kCFStringEncodingWindowsLatin1);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C8847f) {
            return new C8847f((C8847f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C8847f((ViewGroup.MarginLayoutParams) layoutParams) : new C8847f(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i10);
        this.f30895a = new ArrayList();
        this.f30896b = new C19084a();
        this.f30897c = new ArrayList();
        this.f30899e = new int[2];
        this.f30900f = new int[2];
        this.f30894U = new C24894p();
        int[] iArr = C18869a.f60594a;
        if (i10 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i10 == 0) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            coordinatorLayout = this;
            context2 = context;
            C24861E.i.m30959b(coordinatorLayout, context2, iArr, attributeSet, typedArray, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            coordinatorLayout = this;
            context2 = context;
            WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
            C24861E.i.m30959b(coordinatorLayout, context2, iArr, attributeSet, typedArray, i10, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f30903j = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr2 = coordinatorLayout.f30903j;
                iArr2[i11] = (int) (iArr2[i11] * f10);
            }
        }
        coordinatorLayout.f30891M = typedArray.getDrawable(1);
        typedArray.recycle();
        coordinatorLayout.m11611y();
        super.setOnHierarchyChangeListener(coordinatorLayout.new ViewGroupOnHierarchyChangeListenerC8846e());
        WeakHashMap<View, C24873Q> weakHashMap3 = C24861E.f84630a;
        if (coordinatorLayout.getImportantForAccessibility() == 0) {
            coordinatorLayout.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8847f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC8844c f30910a;

        /* JADX INFO: renamed from: b */
        public boolean f30911b;

        /* JADX INFO: renamed from: c */
        public final int f30912c;

        /* JADX INFO: renamed from: d */
        public int f30913d;

        /* JADX INFO: renamed from: e */
        public final int f30914e;

        /* JADX INFO: renamed from: f */
        public final int f30915f;

        /* JADX INFO: renamed from: g */
        public int f30916g;

        /* JADX INFO: renamed from: h */
        public int f30917h;

        /* JADX INFO: renamed from: i */
        public int f30918i;

        /* JADX INFO: renamed from: j */
        public int f30919j;

        /* JADX INFO: renamed from: k */
        public View f30920k;

        /* JADX INFO: renamed from: l */
        public View f30921l;

        /* JADX INFO: renamed from: m */
        public boolean f30922m;

        /* JADX INFO: renamed from: n */
        public boolean f30923n;

        /* JADX INFO: renamed from: o */
        public boolean f30924o;

        /* JADX INFO: renamed from: p */
        public boolean f30925p;

        /* JADX INFO: renamed from: q */
        public final Rect f30926q;

        public C8847f() {
            super(-2, -2);
            this.f30911b = false;
            this.f30912c = 0;
            this.f30913d = 0;
            this.f30914e = -1;
            this.f30915f = -1;
            this.f30916g = 0;
            this.f30917h = 0;
            this.f30926q = new Rect();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m11627a(int i10) {
            if (i10 == 0) {
                return this.f30923n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f30924o;
        }

        /* JADX INFO: renamed from: b */
        public final void m11628b(AbstractC8844c abstractC8844c) {
            AbstractC8844c abstractC8844c2 = this.f30910a;
            if (abstractC8844c2 != abstractC8844c) {
                if (abstractC8844c2 != null) {
                    abstractC8844c2.mo11618k();
                }
                this.f30910a = abstractC8844c;
                this.f30911b = true;
                if (abstractC8844c != null) {
                    abstractC8844c.mo11615h(this);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C8847f(Context context, AttributeSet attributeSet) {
            AbstractC8844c abstractC8844cNewInstance;
            super(context, attributeSet);
            this.f30911b = false;
            this.f30912c = 0;
            this.f30913d = 0;
            this.f30914e = -1;
            this.f30915f = -1;
            this.f30916g = 0;
            this.f30917h = 0;
            this.f30926q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18869a.f60595b);
            this.f30912c = typedArrayObtainStyledAttributes.getInteger(0, 0);
            this.f30915f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            this.f30913d = typedArrayObtainStyledAttributes.getInteger(2, 0);
            this.f30914e = typedArrayObtainStyledAttributes.getInteger(6, -1);
            this.f30916g = typedArrayObtainStyledAttributes.getInt(5, 0);
            this.f30917h = typedArrayObtainStyledAttributes.getInt(4, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
            this.f30911b = zHasValue;
            if (zHasValue) {
                String string = typedArrayObtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.f30884V;
                if (TextUtils.isEmpty(string)) {
                    abstractC8844cNewInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.f30884V;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<AbstractC8844c>>> threadLocal = CoordinatorLayout.f30886a0;
                        Map<String, Constructor<AbstractC8844c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<AbstractC8844c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f30885W);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        abstractC8844cNewInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e10) {
                        throw new RuntimeException(C0001b.m5e("Could not inflate Behavior subclass ", string), e10);
                    }
                }
                this.f30910a = abstractC8844cNewInstance;
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC8844c abstractC8844c = this.f30910a;
            if (abstractC8844c != null) {
                abstractC8844c.mo11615h(this);
            }
        }

        public C8847f(C8847f c8847f) {
            super((ViewGroup.MarginLayoutParams) c8847f);
            this.f30911b = false;
            this.f30912c = 0;
            this.f30913d = 0;
            this.f30914e = -1;
            this.f30915f = -1;
            this.f30916g = 0;
            this.f30917h = 0;
            this.f30926q = new Rect();
        }

        public C8847f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f30911b = false;
            this.f30912c = 0;
            this.f30913d = 0;
            this.f30914e = -1;
            this.f30915f = -1;
            this.f30916g = 0;
            this.f30917h = 0;
            this.f30926q = new Rect();
        }

        public C8847f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f30911b = false;
            this.f30912c = 0;
            this.f30913d = 0;
            this.f30914e = -1;
            this.f30915f = -1;
            this.f30916g = 0;
            this.f30917h = 0;
            this.f30926q = new Rect();
        }
    }
}
