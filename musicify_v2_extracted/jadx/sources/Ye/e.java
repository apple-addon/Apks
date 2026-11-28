package Ye;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.exoplayer2.C;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.List;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends f<View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f26964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f26965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26967f;

    public e() {
        this.f26964c = new Rect();
        this.f26965d = new Rect();
        this.f26966e = 0;
    }

    public abstract AppBarLayout A(List list);

    public float B(View view) {
        return 1.0f;
    }

    public int C(View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        AppBarLayout appBarLayoutA;
        V lastWindowInsets;
        int i13 = view.getLayoutParams().height;
        if ((i13 != -1 && i13 != -2) || (appBarLayoutA = A(coordinatorLayout.e(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size > 0) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (appBarLayoutA.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.a() + lastWindowInsets.d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int iC = C(appBarLayoutA) + size;
        int measuredHeight = appBarLayoutA.getMeasuredHeight();
        if (this instanceof SearchBar.ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iC -= measuredHeight;
        }
        coordinatorLayout.r(i10, i11, View.MeasureSpec.makeMeasureSpec(iC, i13 == -1 ? C.BUFFER_FLAG_ENCRYPTED : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // Ye.f
    public final void z(CoordinatorLayout coordinatorLayout, View view, int i10) {
        AppBarLayout appBarLayoutA = A(coordinatorLayout.e(view));
        int iF = 0;
        if (appBarLayoutA == null) {
            coordinatorLayout.q(view, i10);
            this.f26966e = 0;
            return;
        }
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
        int bottom = appBarLayoutA.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
        int bottom2 = ((appBarLayoutA.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
        Rect rect = this.f26964c;
        rect.set(paddingLeft, bottom, width, bottom2);
        V lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.b() + rect.left;
                rect.right -= lastWindowInsets.c();
            }
        }
        int i11 = fVar.f30461c;
        if (i11 == 0) {
            i11 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f26965d;
        Gravity.apply(i11, measuredWidth, measuredHeight, rect, rect2, i10);
        if (this.f26967f != 0) {
            float fB = B(appBarLayoutA);
            int i12 = this.f26967f;
            iF = Bd.c.f((int) (fB * i12), 0, i12);
        }
        view.layout(rect2.left, rect2.top - iF, rect2.right, rect2.bottom - iF);
        this.f26966e = rect2.top - appBarLayoutA.getBottom();
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26964c = new Rect();
        this.f26965d = new Rect();
        this.f26966e = 0;
    }
}
