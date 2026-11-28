package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import p024B2.C0222b;
import p138G8.C1592m;
import p943x2.C24861E;
import p943x2.C24862F;
import p943x2.C24879a;
import p943x2.C24882d;
import p943x2.C24891m;
import p943x2.C24894p;
import p943x2.C24899u;
import p943x2.C24903y;
import p943x2.C24904z;
import p943x2.InterfaceC24890l;
import p943x2.InterfaceC24893o;
import p965y2.C25281j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC24893o, InterfaceC24890l {

    /* JADX INFO: renamed from: h0 */
    public static final float f30954h0 = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: i0 */
    public static final C8854a f30955i0 = new C8854a();

    /* JADX INFO: renamed from: j0 */
    public static final int[] f30956j0 = {R.attr.fillViewport};

    /* JADX INFO: renamed from: H */
    public boolean f30957H;

    /* JADX INFO: renamed from: L */
    public boolean f30958L;

    /* JADX INFO: renamed from: M */
    public final int f30959M;

    /* JADX INFO: renamed from: Q */
    public final int f30960Q;

    /* JADX INFO: renamed from: T */
    public final int f30961T;

    /* JADX INFO: renamed from: U */
    public int f30962U;

    /* JADX INFO: renamed from: V */
    public final int[] f30963V;

    /* JADX INFO: renamed from: W */
    public final int[] f30964W;

    /* JADX INFO: renamed from: a */
    public final float f30965a;

    /* JADX INFO: renamed from: a0 */
    public int f30966a0;

    /* JADX INFO: renamed from: b */
    public long f30967b;

    /* JADX INFO: renamed from: b0 */
    public int f30968b0;

    /* JADX INFO: renamed from: c */
    public final Rect f30969c;

    /* JADX INFO: renamed from: c0 */
    public C8858e f30970c0;

    /* JADX INFO: renamed from: d */
    public final OverScroller f30971d;

    /* JADX INFO: renamed from: d0 */
    public final C24894p f30972d0;

    /* JADX INFO: renamed from: e */
    public final EdgeEffect f30973e;

    /* JADX INFO: renamed from: e0 */
    public final C24891m f30974e0;

    /* JADX INFO: renamed from: f */
    public final EdgeEffect f30975f;

    /* JADX INFO: renamed from: f0 */
    public float f30976f0;

    /* JADX INFO: renamed from: g */
    public C24899u f30977g;

    /* JADX INFO: renamed from: g0 */
    public final C24882d f30978g0;

    /* JADX INFO: renamed from: h */
    public int f30979h;

    /* JADX INFO: renamed from: j */
    public boolean f30980j;

    /* JADX INFO: renamed from: k */
    public boolean f30981k;

    /* JADX INFO: renamed from: l */
    public View f30982l;

    /* JADX INFO: renamed from: x */
    public boolean f30983x;

    /* JADX INFO: renamed from: y */
    public VelocityTracker f30984y;

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8854a extends C24879a {
        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: c */
        public final void mo11664c(View view, AccessibilityEvent accessibilityEvent) {
            super.mo11664c(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
        }

        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            int scrollRange;
            this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            c25281j.m31342h(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            c25281j.m31345k(true);
            if (nestedScrollView.getScrollY() > 0) {
                c25281j.m31337b(C25281j.a.f86692k);
                c25281j.m31337b(C25281j.a.f86696o);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                c25281j.m31337b(C25281j.a.f86691j);
                c25281j.m31337b(C25281j.a.f86698q);
            }
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006a  */
        /* JADX WARN: Code duplicated, block: B:28:0x0087  */
        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: g */
        public final boolean mo1514g(View view, int i10, Bundle bundle) {
            int iMin;
            if (super.mo1514g(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (nestedScrollView.isEnabled()) {
                int height = nestedScrollView.getHeight();
                Rect rect = new Rect();
                if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                    height = rect.height();
                }
                if (i10 == 4096) {
                    iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                    if (iMin != nestedScrollView.getScrollY()) {
                        nestedScrollView.m11661u(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                        return true;
                    }
                } else if (i10 == 8192 || i10 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax != nestedScrollView.getScrollY()) {
                        nestedScrollView.m11661u(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                        return true;
                    }
                } else if (i10 == 16908346) {
                    iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                    if (iMin != nestedScrollView.getScrollY()) {
                        nestedScrollView.m11661u(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8855b {
        /* JADX INFO: renamed from: a */
        public static void m11665a(NestedScrollView nestedScrollView, float f10) {
            try {
                nestedScrollView.setFrameContentVelocity(f10);
            } catch (LinkageError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C8856c {
        public C8856c() {
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8857d {
    }

    /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8858e extends View.BaseSavedState {
        public static final Parcelable.Creator<C8858e> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f30986a;

        /* JADX INFO: renamed from: androidx.core.widget.NestedScrollView$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C8858e> {
            @Override // android.os.Parcelable.Creator
            public final C8858e createFromParcel(Parcel parcel) {
                C8858e c8858e = new C8858e(parcel);
                c8858e.f30986a = parcel.readInt();
                return c8858e;
            }

            @Override // android.os.Parcelable.Creator
            public final C8858e[] newArray(int i10) {
                return new C8858e[i10];
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return C1592m.m2677b(this.f30986a, "}", sb2);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f30986a);
        }
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m11647f(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m11647f((View) parent, nestedScrollView);
    }

    private C24899u getScrollFeedbackProvider() {
        if (this.f30977g == null) {
            this.f30977g = new C24899u(this);
        }
        return this.f30977g;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11648a(int i10) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m11653g(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m11659s(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.f30969c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            m11659s(m11649b(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i10);
        }
        if (view != null && view.isFocused() && !m11653g(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    /* JADX INFO: renamed from: b */
    public final int m11649b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i10 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i11 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i10 - verticalFadingEdgeLength : i10;
        int i12 = rect.bottom;
        if (i12 > i11 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i11, (childAt.getBottom() + layoutParams.bottomMargin) - i10);
        }
        if (rect.top >= scrollY || i12 >= i11) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i11 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX INFO: renamed from: c */
    public final boolean m11650c(KeyEvent keyEvent) {
        View viewFindFocus;
        View viewFindNextFocus;
        this.f30969c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? m11652e(33) : m11648a(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? m11652e(130) : m11648a(130);
                    }
                    if (keyCode == 62) {
                        m11657q(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return m11652e(33);
                    }
                    if (keyCode == 93) {
                        return m11652e(130);
                    }
                    if (keyCode == 122) {
                        m11657q(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        m11657q(130);
                        return false;
                    }
                }
            } else if (isFocused() && keyEvent.getKeyCode() != 4) {
                viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
                if (viewFindNextFocus == null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                    return true;
                }
            }
        } else if (isFocused()) {
            viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus == null) {
            }
        }
        return false;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0087  */
    /* JADX WARN: Code duplicated, block: B:24:0x0096  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i10;
        int scrollRange;
        int overScrollMode;
        if (this.f30971d.isFinished()) {
            return;
        }
        this.f30971d.computeScrollOffset();
        int currY = this.f30971d.getCurrY();
        int i11 = currY - this.f30968b0;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f30975f;
        EdgeEffect edgeEffect2 = this.f30973e;
        if (i11 <= 0 || C0222b.m446a(edgeEffect2) == 0.0f) {
            if (i11 < 0 && C0222b.m446a(edgeEffect) != 0.0f) {
                float f10 = height;
                iRound = Math.round(C0222b.m447b(edgeEffect, (i11 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
                if (iRound != i11) {
                    edgeEffect.finish();
                }
            }
            int i12 = i11;
            this.f30968b0 = currY;
            iArr = this.f30964W;
            iArr[1] = 0;
            this.f30974e0.m31040c(0, i12, 1, iArr, null);
            i10 = i12 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                C8855b.m11665a(this, Math.abs(this.f30971d.getCurrVelocity()));
            }
            if (i10 != 0) {
                int scrollY = getScrollY();
                m11656p(i10, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i13 = i10 - scrollY2;
                iArr[1] = 0;
                this.f30974e0.m31041d(0, scrollY2, 0, i13, this.f30963V, 1, iArr);
                i10 = i13 - iArr[1];
            }
            if (i10 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i10 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f30971d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f30971d.getCurrVelocity());
                    }
                }
                this.f30971d.abortAnimation();
                m11663w(1);
            }
            if (this.f30971d.isFinished()) {
                m11663w(1);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(C0222b.m447b(edgeEffect2, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i11) {
            edgeEffect2.finish();
        }
        i11 -= iRound;
        int i14 = i11;
        this.f30968b0 = currY;
        iArr = this.f30964W;
        iArr[1] = 0;
        this.f30974e0.m31040c(0, i14, 1, iArr, null);
        i10 = i14 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            C8855b.m11665a(this, Math.abs(this.f30971d.getCurrVelocity()));
        }
        if (i10 != 0) {
            int scrollY3 = getScrollY();
            m11656p(i10, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i15 = i10 - scrollY4;
            iArr[1] = 0;
            this.f30974e0.m31041d(0, scrollY4, 0, i15, this.f30963V, 1, iArr);
            i10 = i15 - iArr[1];
        }
        if (i10 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i10 < 0) {
                    if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f30971d.getCurrVelocity());
                    }
                } else if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f30971d.getCurrVelocity());
                }
            } else if (i10 < 0) {
                if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f30971d.getCurrVelocity());
                }
            } else if (edgeEffect.isFinished()) {
                edgeEffect.onAbsorb((int) this.f30971d.getCurrVelocity());
            }
            this.f30971d.abortAnimation();
            m11663w(1);
        }
        if (this.f30971d.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            m11663w(1);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    /* JADX INFO: renamed from: d */
    public final void m11651d(int i10) {
        if (getChildCount() > 0) {
            this.f30971d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, Log.LOG_LEVEL_OFF, 0, 0);
            this.f30974e0.m31045h(2, 1);
            this.f30968b0 = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                C8855b.m11665a(this, Math.abs(this.f30971d.getCurrVelocity()));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m11650c(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f30974e0.m31038a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f30974e0.m31039b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f30974e0.m31040c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f30974e0.m31041d(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f30973e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f30975f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m11652e(int i10) {
        int childCount;
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f30969c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m11658r(i10, rect.top, rect.bottom);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11653g(View view, int i10, int i11) {
        Rect rect = this.f30969c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i10 >= getScrollY() && rect.top - i10 <= getScrollY() + i11;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C24894p c24894p = this.f30972d0;
        return c24894p.f84727b | c24894p.f84726a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f30976f0 == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f30976f0 = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f30976f0;
    }

    /* JADX INFO: renamed from: h */
    public final void m11654h(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f30974e0.m31041d(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f30974e0.m31043f(0);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: i */
    public final void mo7161i(View view, View view2, int i10, int i11) {
        C24894p c24894p = this.f30972d0;
        if (i11 == 1) {
            c24894p.f84727b = i10;
        } else {
            c24894p.f84726a = i10;
        }
        this.f30974e0.m31045h(2, i11);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f30974e0.f84724d;
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: j */
    public final void mo7162j(View view, int i10) {
        C24894p c24894p = this.f30972d0;
        if (i10 == 1) {
            c24894p.f84727b = 0;
        } else {
            c24894p.f84726a = 0;
        }
        m11663w(i10);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: k */
    public final void mo7163k(View view, int i10, int i11, int[] iArr, int i12) {
        this.f30974e0.m31040c(i10, i11, i12, iArr, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m11655l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f30962U) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f30979h = (int) motionEvent.getY(i10);
            this.f30962U = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f30984y;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // p943x2.InterfaceC24893o
    /* JADX INFO: renamed from: m */
    public final void mo7164m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        m11654h(i13, i14, iArr);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: n */
    public final void mo7165n(View view, int i10, int i11, int i12, int i13, int i14) {
        m11654h(i13, i14, null);
    }

    @Override // p943x2.InterfaceC24892n
    /* JADX INFO: renamed from: o */
    public final boolean mo7166o(View view, View view2, int i10, int i11) {
        return (i10 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f30981k = false;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        int i10;
        int width;
        boolean z10;
        int i11;
        int i12;
        int scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity;
        boolean z11;
        float yVelocity;
        float f11;
        long j10;
        float f12;
        float fSqrt;
        int i13;
        ?? r10;
        if (motionEvent.getAction() != 8 || this.f30983x) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            float axisValue = motionEvent.getAxisValue(9);
            width = (int) motionEvent.getX();
            i10 = 9;
            f10 = axisValue;
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            float axisValue2 = motionEvent.getAxisValue(26);
            width = getWidth() / 2;
            f10 = axisValue2;
            i10 = 26;
        } else {
            f10 = 0.0f;
            i10 = 0;
            width = 0;
        }
        if (f10 == 0.0f) {
            return false;
        }
        m11659s(-((int) (getVerticalScrollFactorCompat() * f10)), i10, motionEvent, width, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i10 != 0) {
            C24882d c24882d = this.f30978g0;
            c24882d.getClass();
            int source = motionEvent.getSource();
            int deviceId = motionEvent.getDeviceId();
            int i14 = c24882d.f84709f;
            int[] iArr = c24882d.f84711h;
            if (i14 == source && c24882d.f84710g == deviceId && c24882d.f84708e == i10) {
                z11 = false;
                z10 = true;
                i11 = 20;
                i12 = 0;
            } else {
                Context context = c24882d.f84704a;
                z10 = true;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int deviceId2 = motionEvent.getDeviceId();
                i11 = 20;
                int source2 = motionEvent.getSource();
                int i15 = Build.VERSION.SDK_INT;
                i12 = 0;
                if (i15 >= 34) {
                    scaledMinimumFlingVelocity = C24862F.m30967b(viewConfiguration, deviceId2, i10, source2);
                } else {
                    InputDevice device = InputDevice.getDevice(deviceId2);
                    if (device == null || device.getMotionRange(i10, source2) == null) {
                        scaledMinimumFlingVelocity = Log.LOG_LEVEL_OFF;
                    } else {
                        Resources resources = context.getResources();
                        int identifier = (source2 == 4194304 && i10 == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier == -1) {
                            scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                        } else if (identifier == 0 || (scaledMinimumFlingVelocity = resources.getDimensionPixelSize(identifier)) < 0) {
                            scaledMinimumFlingVelocity = Log.LOG_LEVEL_OFF;
                        }
                    }
                }
                iArr[0] = scaledMinimumFlingVelocity;
                int deviceId3 = motionEvent.getDeviceId();
                int source3 = motionEvent.getSource();
                if (i15 >= 34) {
                    scaledMaximumFlingVelocity = C24862F.m30966a(viewConfiguration, deviceId3, i10, source3);
                } else {
                    InputDevice device2 = InputDevice.getDevice(deviceId3);
                    if ((device2 == null || device2.getMotionRange(i10, source3) == null) ? false : true) {
                        Resources resources2 = context.getResources();
                        int identifier2 = (source3 == 4194304 && i10 == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
                        Objects.requireNonNull(viewConfiguration);
                        if (identifier2 == -1) {
                            scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                        } else if (identifier2 == 0 || (scaledMaximumFlingVelocity = resources2.getDimensionPixelSize(identifier2)) < 0) {
                            scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                        }
                    } else {
                        scaledMaximumFlingVelocity = Integer.MIN_VALUE;
                    }
                }
                iArr[1] = scaledMaximumFlingVelocity;
                c24882d.f84709f = source;
                c24882d.f84710g = deviceId;
                c24882d.f84708e = i10;
                z11 = true;
            }
            if (iArr[i12] == Integer.MAX_VALUE) {
                VelocityTracker velocityTracker = c24882d.f84706c;
                if (velocityTracker == null) {
                    return z10;
                }
                velocityTracker.recycle();
                c24882d.f84706c = null;
                return z10;
            }
            if (c24882d.f84706c == null) {
                c24882d.f84706c = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = c24882d.f84706c;
            Map<VelocityTracker, C24904z> map = C24903y.f84741a;
            velocityTracker2.addMovement(motionEvent);
            if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
                Map<VelocityTracker, C24904z> map2 = C24903y.f84741a;
                if (!map2.containsKey(velocityTracker2)) {
                    map2.put(velocityTracker2, new C24904z());
                }
                C24904z c24904z = map2.get(velocityTracker2);
                c24904z.getClass();
                long eventTime = motionEvent.getEventTime();
                int i16 = c24904z.f84745d;
                long[] jArr = c24904z.f84743b;
                if (i16 != 0 && eventTime - jArr[c24904z.f84746e] > 40) {
                    c24904z.f84745d = i12;
                    c24904z.f84744c = 0.0f;
                }
                int i17 = (c24904z.f84746e + 1) % 20;
                c24904z.f84746e = i17;
                int i18 = c24904z.f84745d;
                if (i18 != i11) {
                    c24904z.f84745d = i18 + 1;
                }
                c24904z.f84742a[i17] = motionEvent.getAxisValue(26);
                jArr[c24904z.f84746e] = eventTime;
            }
            float f13 = Float.MAX_VALUE;
            velocityTracker2.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, Float.MAX_VALUE);
            C24904z c24904z2 = C24903y.f84741a.get(velocityTracker2);
            if (c24904z2 != null) {
                int i19 = c24904z2.f84745d;
                if (i19 < 2) {
                    f12 = Float.MAX_VALUE;
                    i13 = 1000;
                    fSqrt = 0.0f;
                } else {
                    int i20 = c24904z2.f84746e;
                    int i21 = ((i20 + 20) - (i19 - 1)) % 20;
                    long[] jArr2 = c24904z2.f84743b;
                    long j11 = jArr2[i20];
                    while (true) {
                        j10 = jArr2[i21];
                        if (j11 - j10 <= 100) {
                            break;
                        }
                        c24904z2.f84745d--;
                        i21 = (i21 + 1) % 20;
                    }
                    int i22 = c24904z2.f84745d;
                    if (i22 < 2) {
                        f12 = Float.MAX_VALUE;
                        i13 = 1000;
                        fSqrt = 0.0f;
                    } else {
                        float[] fArr = c24904z2.f84742a;
                        if (i22 == 2) {
                            int i23 = (i21 + 1) % 20;
                            long j12 = jArr2[i23];
                            if (j10 == j12) {
                                f12 = Float.MAX_VALUE;
                                i13 = 1000;
                                fSqrt = 0.0f;
                            } else {
                                f12 = Float.MAX_VALUE;
                                i13 = 1000;
                                fSqrt = fArr[i23] / (j12 - j10);
                            }
                        } else {
                            float f14 = 0.0f;
                            int i24 = 0;
                            int i25 = 0;
                            ?? r16 = z10;
                            while (true) {
                                if (i24 >= c24904z2.f84745d - 1) {
                                    break;
                                }
                                int i26 = i24 + i21;
                                long j13 = jArr2[i26 % 20];
                                int i27 = (i26 + 1) % 20;
                                if (jArr2[i27] == j13) {
                                    r10 = r16;
                                } else {
                                    i25++;
                                    float fSqrt2 = (f14 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f14) * 2.0f));
                                    float f15 = fArr[i27] / (jArr2[i27] - j13);
                                    float fAbs = (Math.abs(f15) * (f15 - fSqrt2)) + f14;
                                    r10 = r16;
                                    if (i25 == r10) {
                                        fAbs *= 0.5f;
                                    }
                                    f14 = fAbs;
                                }
                                i24 += r10;
                                r16 = r10;
                                f13 = f13;
                            }
                            f12 = f13;
                            fSqrt = ((float) Math.sqrt(Math.abs(f14) * 2.0f)) * (f14 < 0.0f ? -1.0f : 1.0f);
                            i13 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                        }
                    }
                }
                float f16 = fSqrt * i13;
                c24904z2.f84744c = f16;
                if (f16 < (-Math.abs(f12))) {
                    c24904z2.f84744c = -Math.abs(f12);
                } else if (c24904z2.f84744c > Math.abs(f12)) {
                    c24904z2.f84744c = Math.abs(f12);
                }
            }
            if (Build.VERSION.SDK_INT >= 34) {
                yVelocity = C24903y.a.m31052a(velocityTracker2, i10);
            } else if (i10 == 0) {
                yVelocity = velocityTracker2.getXVelocity();
            } else if (i10 == 1) {
                yVelocity = velocityTracker2.getYVelocity();
            } else {
                C24904z c24904z3 = C24903y.f84741a.get(velocityTracker2);
                yVelocity = (c24904z3 == null || i10 != 26) ? 0.0f : c24904z3.f84744c;
            }
            NestedScrollView nestedScrollView = NestedScrollView.this;
            float f17 = yVelocity * (-nestedScrollView.getVerticalScrollFactorCompat());
            float fSignum = Math.signum(f17);
            if (z11 || (fSignum != Math.signum(c24882d.f84707d) && fSignum != 0.0f)) {
                nestedScrollView.f30971d.abortAnimation();
            }
            if (Math.abs(f17) >= iArr[0]) {
                int i28 = iArr[1];
                float fMax = Math.max(-i28, Math.min(f17, i28));
                if (fMax == 0.0f) {
                    f11 = 0.0f;
                } else {
                    nestedScrollView.f30971d.abortAnimation();
                    nestedScrollView.m11651d((int) fMax);
                    f11 = fMax;
                }
                c24882d.f84707d = f11;
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0117  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f30983x) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            int y10 = (int) motionEvent.getY();
            int x10 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y10 < childAt.getTop() - scrollY || y10 >= childAt.getBottom() - scrollY || x10 < childAt.getLeft() || x10 >= childAt.getRight()) {
                    if (!m11662v(motionEvent) && this.f30971d.isFinished()) {
                        z10 = false;
                    }
                    this.f30983x = z10;
                    velocityTracker = this.f30984y;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f30984y = null;
                    }
                } else {
                    this.f30979h = y10;
                    this.f30962U = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f30984y;
                    if (velocityTracker3 == null) {
                        this.f30984y = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f30984y.addMovement(motionEvent);
                    this.f30971d.computeScrollOffset();
                    if (!m11662v(motionEvent) && this.f30971d.isFinished()) {
                        z10 = false;
                    }
                    this.f30983x = z10;
                    this.f30974e0.m31045h(2, 0);
                }
            } else {
                if (!m11662v(motionEvent)) {
                    z10 = false;
                }
                this.f30983x = z10;
                velocityTracker = this.f30984y;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f30984y = null;
                }
            }
        } else if (i10 == 1) {
            this.f30983x = false;
            this.f30962U = -1;
            velocityTracker2 = this.f30984y;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f30984y = null;
            }
            if (this.f30971d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m11663w(0);
        } else if (i10 == 2) {
            int i11 = this.f30962U;
            if (i11 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i11)) != -1) {
                int y11 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y11 - this.f30979h) > this.f30959M && (2 & getNestedScrollAxes()) == 0) {
                    this.f30983x = true;
                    this.f30979h = y11;
                    if (this.f30984y == null) {
                        this.f30984y = VelocityTracker.obtain();
                    }
                    this.f30984y.addMovement(motionEvent);
                    this.f30966a0 = 0;
                    ViewParent parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
        } else if (i10 == 3) {
            this.f30983x = false;
            this.f30962U = -1;
            velocityTracker2 = this.f30984y;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f30984y = null;
            }
            if (this.f30971d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m11663w(0);
        } else if (i10 == 6) {
            m11655l(motionEvent);
        }
        return this.f30983x;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredHeight;
        super.onLayout(z10, i10, i11, i12, i13);
        int i14 = 0;
        this.f30980j = false;
        View view = this.f30982l;
        if (view != null && m11647f(view, this)) {
            View view2 = this.f30982l;
            Rect rect = this.f30969c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM11649b = m11649b(rect);
            if (iM11649b != 0) {
                scrollBy(0, iM11649b);
            }
        }
        this.f30982l = null;
        if (!this.f30981k) {
            if (this.f30970c0 != null) {
                scrollTo(getScrollX(), this.f30970c0.f30986a);
                this.f30970c0 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i14 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i14 != scrollY) {
                scrollTo(getScrollX(), i14);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f30981k = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f30957H && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, C16311C.BUFFER_FLAG_ENCRYPTED));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(0.0f, f11, true);
        m11651d((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.f30974e0.m31039b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        this.f30974e0.m31040c(i10, i11, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        m11654h(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        mo7161i(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i10) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        if (viewFindNextFocus != null && m11653g(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i10, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8858e)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8858e c8858e = (C8858e) parcelable;
        super.onRestoreInstanceState(c8858e.getSuperState());
        this.f30970c0 = c8858e;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8858e c8858e = new C8858e(super.onSaveInstanceState());
        c8858e.f30986a = getScrollY();
        return c8858e;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m11653g(viewFindFocus, 0, i13)) {
            return;
        }
        Rect rect = this.f30969c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iM11649b = m11649b(rect);
        if (iM11649b != 0) {
            if (this.f30958L) {
                m11661u(0, iM11649b, false);
            } else {
                scrollBy(0, iM11649b);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return mo7166o(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo7162j(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0132  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fM447b;
        int iRound;
        int i10;
        ViewParent parent2;
        if (this.f30984y == null) {
            this.f30984y = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f30966a0 = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f10 = 0.0f;
        motionEventObtain.offsetLocation(0.0f, this.f30966a0);
        C24891m c24891m = this.f30974e0;
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f30975f;
            EdgeEffect edgeEffect2 = this.f30973e;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f30984y;
                velocityTracker.computeCurrentVelocity(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, this.f30961T);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f30962U);
                if (Math.abs(yVelocity) >= this.f30960Q) {
                    if (C0222b.m446a(edgeEffect2) != 0.0f) {
                        if (m11660t(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            m11651d(-yVelocity);
                        }
                    } else if (C0222b.m446a(edgeEffect) != 0.0f) {
                        int i11 = -yVelocity;
                        if (m11660t(edgeEffect, i11)) {
                            edgeEffect.onAbsorb(i11);
                        } else {
                            m11651d(i11);
                        }
                    } else {
                        int i12 = -yVelocity;
                        float f11 = i12;
                        if (!c24891m.m31039b(0.0f, f11)) {
                            dispatchNestedFling(0.0f, f11, true);
                            m11651d(i12);
                        }
                    }
                } else if (this.f30971d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f30962U = -1;
                this.f30983x = false;
                VelocityTracker velocityTracker2 = this.f30984y;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f30984y = null;
                }
                m11663w(0);
                this.f30973e.onRelease();
                this.f30975f.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f30962U);
                if (iFindPointerIndex != -1) {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    int i13 = this.f30979h - y10;
                    float x10 = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i13 / getHeight();
                    if (C0222b.m446a(edgeEffect2) != 0.0f) {
                        fM447b = -C0222b.m447b(edgeEffect2, -height, x10);
                        if (C0222b.m446a(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                    } else if (C0222b.m446a(edgeEffect) != 0.0f) {
                        fM447b = C0222b.m447b(edgeEffect, height, 1.0f - x10);
                        if (C0222b.m446a(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                    } else {
                        iRound = Math.round(f10 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i10 = i13 - iRound;
                        if (!this.f30983x && Math.abs(i10) > this.f30959M) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f30983x = true;
                            if (i10 > 0) {
                                i10 -= this.f30959M;
                            } else {
                                i10 += this.f30959M;
                            }
                        }
                        if (this.f30983x) {
                            int iM11659s = m11659s(i10, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f30979h = y10 - iM11659s;
                            this.f30966a0 += iM11659s;
                        }
                    }
                    f10 = fM447b;
                    iRound = Math.round(f10 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i10 = i13 - iRound;
                    if (!this.f30983x) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f30983x = true;
                        if (i10 > 0) {
                            i10 -= this.f30959M;
                        } else {
                            i10 += this.f30959M;
                        }
                    }
                    if (this.f30983x) {
                        int iM11659s2 = m11659s(i10, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f30979h = y10 - iM11659s2;
                        this.f30966a0 += iM11659s2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f30983x && getChildCount() > 0 && this.f30971d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f30962U = -1;
                this.f30983x = false;
                VelocityTracker velocityTracker3 = this.f30984y;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f30984y = null;
                }
                m11663w(0);
                this.f30973e.onRelease();
                this.f30975f.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f30979h = (int) motionEvent.getY(actionIndex);
                this.f30962U = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m11655l(motionEvent);
                this.f30979h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f30962U));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f30983x && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f30971d.isFinished()) {
                this.f30971d.abortAnimation();
                m11663w(1);
            }
            int y11 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f30979h = y11;
            this.f30962U = pointerId;
            c24891m.m31045h(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f30984y;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m11656p(int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i16 = i12 + i10;
        if (i11 <= 0 && i11 >= 0) {
            i14 = i11;
            z10 = false;
        } else {
            i14 = 0;
            z10 = true;
        }
        if (i16 <= i13) {
            if (i16 < 0) {
                i15 = 0;
            } else {
                i15 = i16;
                z11 = false;
            }
            if (z11 && !this.f30974e0.m31043f(1)) {
                this.f30971d.springBack(i14, i15, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i14, i15);
            return !z10 || z11;
        }
        i15 = i13;
        z11 = true;
        if (z11) {
            this.f30971d.springBack(i14, i15, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i14, i15);
        if (z10) {
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11657q(int i10) {
        boolean z10 = i10 == 130;
        int height = getHeight();
        Rect rect = this.f30969c;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i11 = rect.top;
        int i12 = height + i11;
        rect.bottom = i12;
        m11658r(i10, i11, i12);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX INFO: renamed from: r */
    public final boolean m11658r(int i10, int i11, int i12) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = height + scrollY;
        boolean z11 = i10 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i14 = 0; i14 < size; i14++) {
            View view2 = focusables.get(i14);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                boolean z13 = i11 < top && bottom < i12;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i11 < scrollY || i12 > i13) {
            m11659s(z11 ? i11 - scrollY : i12 - i13, -1, null, 0, 1, true);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i10);
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f30980j) {
            this.f30982l = view2;
        } else {
            Rect rect = this.f30969c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iM11649b = m11649b(rect);
            if (iM11649b != 0) {
                scrollBy(0, iM11649b);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iM11649b = m11649b(rect);
        boolean z11 = iM11649b != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iM11649b);
                return z11;
            }
            m11661u(0, iM11649b, false);
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f30984y) != null) {
            velocityTracker.recycle();
            this.f30984y = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f30980j = true;
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX INFO: renamed from: s */
    public final int m11659s(int i10, int i11, MotionEvent motionEvent, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        boolean z11;
        boolean z12;
        VelocityTracker velocityTracker;
        C24891m c24891m = this.f30974e0;
        if (i13 == 1) {
            c24891m.m31045h(2, i13);
        }
        boolean zM31040c = this.f30974e0.m31040c(0, i10, i13, this.f30964W, this.f30963V);
        int[] iArr = this.f30964W;
        int[] iArr2 = this.f30963V;
        if (zM31040c) {
            i14 = i10 - iArr[1];
            i15 = iArr2[1];
        } else {
            i14 = i10;
            i15 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z13 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z10;
        boolean z14 = m11656p(i14, 0, scrollY, scrollRange) && !c24891m.m31043f(i13);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f84731a.mo31049b(motionEvent.getDeviceId(), motionEvent.getSource(), i11, scrollY2);
        }
        iArr[1] = 0;
        this.f30974e0.m31041d(0, scrollY2, 0, i14 - scrollY2, this.f30963V, i13, iArr);
        int i16 = i15 + iArr2[1];
        int i17 = i14 - iArr[1];
        int i18 = scrollY + i17;
        EdgeEffect edgeEffect = this.f30975f;
        EdgeEffect edgeEffect2 = this.f30973e;
        if (i18 >= 0) {
            if (i18 > scrollRange && z13) {
                C0222b.m447b(edgeEffect, i17 / getHeight(), 1.0f - (i12 / getWidth()));
                if (motionEvent != null) {
                    z11 = false;
                    getScrollFeedbackProvider().f84731a.mo31048a(motionEvent.getDeviceId(), motionEvent.getSource(), i11, false);
                } else {
                    z11 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z12 = z11;
            } else {
                z12 = z14;
            }
            if (z12 && i13 == 0 && (velocityTracker = this.f30984y) != null) {
                velocityTracker.clear();
            }
            if (i13 == 1) {
                m11663w(i13);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i16;
        }
        if (z13) {
            C0222b.m447b(edgeEffect2, (-i17) / getHeight(), i12 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f84731a.mo31048a(motionEvent.getDeviceId(), motionEvent.getSource(), i11, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z11 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z12 = z11;
        } else {
            postInvalidateOnAnimation();
            z12 = z11;
        }
        if (z12) {
            velocityTracker.clear();
        }
        if (i13 == 1) {
            m11663w(i13);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i16;
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i10 < 0) {
                i10 = 0;
            } else if (width + i10 > width2) {
                i10 = width2 - width;
            }
            if (height >= height2 || i11 < 0) {
                i11 = 0;
            } else if (height + i11 > height2) {
                i11 = height2 - height;
            }
            if (i10 == getScrollX() && i11 == getScrollY()) {
                return;
            }
            super.scrollTo(i10, i11);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f30957H) {
            this.f30957H = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f30974e0.m31044g(z10);
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f30958L = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f30974e0.m31045h(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        m11663w(0);
    }

    /* JADX INFO: renamed from: t */
    public final boolean m11660t(EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        float fM446a = C0222b.m446a(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i10) * 0.35f;
        float f10 = this.f30965a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f30954h0;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fM446a;
    }

    /* JADX INFO: renamed from: u */
    public final void m11661u(int i10, int i11, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f30967b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f30971d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, C13449BR.isSeeAllInvisible);
            if (z10) {
                this.f30974e0.m31045h(2, 1);
            } else {
                m11663w(1);
            }
            this.f30968b0 = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f30971d.isFinished()) {
                this.f30971d.abortAnimation();
                m11663w(1);
            }
            scrollBy(i10, i11);
        }
        this.f30967b = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11662v(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f30973e;
        if (C0222b.m446a(edgeEffect) != 0.0f) {
            C0222b.m447b(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f30975f;
        if (C0222b.m446a(edgeEffect2) == 0.0f) {
            return z10;
        }
        C0222b.m447b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final void m11663w(int i10) {
        this.f30974e0.m31046i(i10);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i10) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        super(context, attributeSet, i10);
        this.f30969c = new Rect();
        this.f30980j = true;
        this.f30981k = false;
        this.f30982l = null;
        this.f30983x = false;
        this.f30958L = true;
        this.f30962U = -1;
        this.f30963V = new int[2];
        this.f30964W = new int[2];
        this.f30978g0 = new C24882d(getContext(), new C8856c());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            edgeEffect = C0222b.b.m449a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f30973e = edgeEffect;
        if (i11 >= 31) {
            edgeEffect2 = C0222b.b.m449a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f30975f = edgeEffect2;
        this.f30965a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f30971d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f30959M = viewConfiguration.getScaledTouchSlop();
        this.f30960Q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f30961T = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f30956j0, i10, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f30972d0 = new C24894p();
        this.f30974e0 = new C24891m(this);
        setNestedScrollingEnabled(true);
        C24861E.m30926k(this, f30955i0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(InterfaceC8857d interfaceC8857d) {
    }
}
