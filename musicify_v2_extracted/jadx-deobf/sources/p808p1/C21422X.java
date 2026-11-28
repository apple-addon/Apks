package p808p1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.HashMap;
import kotlin.Metadata;
import p358R1.C4923b;
import p741l1.C20115a;
import p786o1.C20956E;

/* JADX INFO: renamed from: p1.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R3\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR3\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0007`\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, m26487d2 = {"Lp1/X;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Ljava/util/HashMap;", "LR1/b;", "Lo1/E;", "Lkotlin/collections/HashMap;", CarrierLinkQueryParameters.ADAM_ID, "Ljava/util/HashMap;", "getHolderToLayoutNode", "()Ljava/util/HashMap;", "holderToLayoutNode", "b", "getLayoutNodeToHolder", "layoutNodeToHolder", "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C21422X extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HashMap<C4923b, C20956E> holderToLayoutNode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HashMap<C20956E, C4923b> layoutNodeToHolder;

    public C21422X(Context context) {
        super(context);
        setClipChildren(false);
        this.holderToLayoutNode = new HashMap<>();
        this.layoutNodeToHolder = new HashMap<>();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<C4923b, C20956E> getHolderToLayoutNode() {
        return this.holderToLayoutNode;
    }

    public final HashMap<C20956E, C4923b> getLayoutNodeToHolder() {
        return this.layoutNodeToHolder;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (C4923b c4923b : this.holderToLayoutNode.keySet()) {
            c4923b.layout(c4923b.getLeft(), c4923b.getTop(), c4923b.getRight(), c4923b.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (!(View.MeasureSpec.getMode(i10) == 1073741824)) {
            C20115a.m26656a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i11) == 1073741824)) {
            C20115a.m26656a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        for (C4923b c4923b : this.holderToLayoutNode.keySet()) {
            int i13 = c4923b.f16519a0;
            if (i13 != Integer.MIN_VALUE && (i12 = c4923b.f16521b0) != Integer.MIN_VALUE) {
                c4923b.measure(i13, i12);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    @SuppressLint({"MissingSuperCall"})
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C20956E c20956e = this.holderToLayoutNode.get(childAt);
            if (childAt.isLayoutRequested() && c20956e != null) {
                C20956E.m27553g0(c20956e, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    @SuppressLint({"MissingSuperCall"})
    public final void onDescendantInvalidated(View view, View view2) {
    }
}
