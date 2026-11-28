package p511Ye;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.search.SearchBar;
import java.util.List;
import java.util.WeakHashMap;
import p035Bd.C0354c;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;

/* JADX INFO: renamed from: Ye.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC7987e extends C7988f<View> {

    /* JADX INFO: renamed from: c */
    public final Rect f27331c;

    /* JADX INFO: renamed from: d */
    public final Rect f27332d;

    /* JADX INFO: renamed from: e */
    public int f27333e;

    /* JADX INFO: renamed from: f */
    public int f27334f;

    public AbstractC7987e() {
        this.f27331c = new Rect();
        this.f27332d = new Rect();
        this.f27333e = 0;
    }

    /* JADX INFO: renamed from: A */
    public abstract AppBarLayout mo10436A(List list);

    /* JADX INFO: renamed from: B */
    public float mo10437B(View view) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: C */
    public int mo10438C(View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: n */
    public final boolean mo10439n(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12) {
        AppBarLayout appBarLayoutMo10436A;
        C24877V lastWindowInsets;
        int i13 = view.getLayoutParams().height;
        if ((i13 != -1 && i13 != -2) || (appBarLayoutMo10436A = mo10436A(coordinatorLayout.m11601e(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size > 0) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (appBarLayoutMo10436A.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                size += lastWindowInsets.m30979a() + lastWindowInsets.m30982d();
            }
        } else {
            size = coordinatorLayout.getHeight();
        }
        int iMo10438C = mo10438C(appBarLayoutMo10436A) + size;
        int measuredHeight = appBarLayoutMo10436A.getMeasuredHeight();
        if (this instanceof SearchBar.ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo10438C -= measuredHeight;
        }
        coordinatorLayout.m11606r(i10, i11, View.MeasureSpec.makeMeasureSpec(iMo10438C, i13 == -1 ? C16311C.BUFFER_FLAG_ENCRYPTED : Integer.MIN_VALUE), view);
        return true;
    }

    @Override // p511Ye.C7988f
    /* JADX INFO: renamed from: z */
    public final void mo10440z(CoordinatorLayout coordinatorLayout, View view, int i10) {
        AppBarLayout appBarLayoutMo10436A = mo10436A(coordinatorLayout.m11601e(view));
        int iM562f = 0;
        if (appBarLayoutMo10436A == null) {
            coordinatorLayout.m11605q(view, i10);
            this.f27333e = 0;
            return;
        }
        CoordinatorLayout.C8847f c8847f = (CoordinatorLayout.C8847f) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c8847f).leftMargin;
        int bottom = appBarLayoutMo10436A.getBottom() + ((ViewGroup.MarginLayoutParams) c8847f).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c8847f).rightMargin;
        int bottom2 = ((appBarLayoutMo10436A.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c8847f).bottomMargin;
        Rect rect = this.f27331c;
        rect.set(paddingLeft, bottom, width, bottom2);
        C24877V lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                rect.left = lastWindowInsets.m30980b() + rect.left;
                rect.right -= lastWindowInsets.m30981c();
            }
        }
        int i11 = c8847f.f30912c;
        if (i11 == 0) {
            i11 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f27332d;
        Gravity.apply(i11, measuredWidth, measuredHeight, rect, rect2, i10);
        if (this.f27334f != 0) {
            float fMo10437B = mo10437B(appBarLayoutMo10436A);
            int i12 = this.f27334f;
            iM562f = C0354c.m562f((int) (fMo10437B * i12), 0, i12);
        }
        view.layout(rect2.left, rect2.top - iM562f, rect2.right, rect2.bottom - iM562f);
        this.f27333e = rect2.top - appBarLayoutMo10436A.getBottom();
    }

    public AbstractC7987e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27331c = new Rect();
        this.f27332d = new Rect();
        this.f27333e = 0;
    }
}
