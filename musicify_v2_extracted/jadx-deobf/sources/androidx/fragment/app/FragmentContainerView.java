package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p440V2.C7026a;
import p943x2.C24861E;
import p943x2.C24877V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00028\u0000\"\n\b\u0000\u0010\u0019*\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m26487d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/animation/LayoutTransition;", "transition", "", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", "listener", "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "Landroidx/fragment/app/o;", "F", "getFragment", "()Landroidx/fragment/app/o;", "fragment_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final ArrayList f31319a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f31320b;

    /* JADX INFO: renamed from: c */
    public View.OnApplyWindowInsetsListener f31321c;

    /* JADX INFO: renamed from: d */
    public boolean f31322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f31319a = new ArrayList();
        this.f31320b = new ArrayList();
        this.f31322d = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m12149a(View view) {
        if (this.f31320b.contains(view)) {
            this.f31319a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i10, ViewGroup.LayoutParams layoutParams) {
        C19981l.m26525g(child, "child");
        Object tag = child.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof ComponentCallbacksC9028o ? (ComponentCallbacksC9028o) tag : null) != null) {
            super.addView(child, i10, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + child + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets insets) {
        C24877V c24877vM30922g;
        C19981l.m26525g(insets, "insets");
        C24877V c24877vM30978h = C24877V.m30978h(null, insets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f31321c;
        if (onApplyWindowInsetsListener != null) {
            C19981l.m26522d(onApplyWindowInsetsListener);
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, insets);
            C19981l.m26524f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            c24877vM30922g = C24877V.m30978h(null, windowInsetsOnApplyWindowInsets);
        } else {
            c24877vM30922g = C24861E.m30922g(this, c24877vM30978h);
        }
        C19981l.m26524f(c24877vM30922g, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if (!c24877vM30922g.f84666a.mo31014o()) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                C24861E.m30918c(getChildAt(i10), c24877vM30922g);
            }
        }
        return insets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C19981l.m26525g(canvas, "canvas");
        if (this.f31322d) {
            Iterator it = this.f31319a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j10) {
        C19981l.m26525g(canvas, "canvas");
        C19981l.m26525g(child, "child");
        if (this.f31322d) {
            ArrayList arrayList = this.f31319a;
            if (!arrayList.isEmpty() && arrayList.contains(child)) {
                return false;
            }
        }
        return super.drawChild(canvas, child, j10);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        C19981l.m26525g(view, "view");
        this.f31320b.remove(view);
        if (this.f31319a.remove(view)) {
            this.f31322d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends ComponentCallbacksC9028o> F getFragment() {
        ActivityC9033t activityC9033t;
        AbstractC8989G abstractC8989GM12337M;
        ComponentCallbacksC9028o componentCallbacksC9028oM12150F = AbstractC8989G.m12150F(this);
        if (componentCallbacksC9028oM12150F == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activityC9033t = null;
                    break;
                }
                if (context instanceof ActivityC9033t) {
                    activityC9033t = (ActivityC9033t) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activityC9033t == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            abstractC8989GM12337M = activityC9033t.m12337M();
        } else {
            if (!componentCallbacksC9028oM12150F.isAdded()) {
                throw new IllegalStateException("The Fragment " + componentCallbacksC9028oM12150F + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            abstractC8989GM12337M = componentCallbacksC9028oM12150F.getChildFragmentManager();
        }
        return (F) abstractC8989GM12337M.m12157D(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets insets) {
        C19981l.m26525g(insets, "insets");
        return insets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View view = getChildAt(childCount);
                C19981l.m26524f(view, "view");
                m12149a(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        C19981l.m26525g(view, "view");
        m12149a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i10) {
        View view = getChildAt(i10);
        C19981l.m26524f(view, "view");
        m12149a(view);
        super.removeViewAt(i10);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        C19981l.m26525g(view, "view");
        m12149a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View view = getChildAt(i13);
            C19981l.m26524f(view, "view");
            m12149a(view);
        }
        super.removeViews(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View view = getChildAt(i13);
            C19981l.m26524f(view, "view");
            m12149a(view);
        }
        super.removeViewsInLayout(i10, i11);
    }

    public final void setDrawDisappearingViewsLast(boolean drawDisappearingViewsFirst) {
        this.f31322d = drawDisappearingViewsFirst;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition transition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        C19981l.m26525g(listener, "listener");
        this.f31321c = listener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        C19981l.m26525g(view, "view");
        if (view.getParent() == this) {
            this.f31320b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i10) {
        String str;
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.f31319a = new ArrayList();
        this.f31320b = new ArrayList();
        this.f31322d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7026a.f23672b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attrs, AbstractC8989G fm) {
        View view;
        super(context, attrs);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(attrs, "attrs");
        C19981l.m26525g(fm, "fm");
        this.f31319a = new ArrayList();
        this.f31320b = new ArrayList();
        this.f31322d = true;
        String classAttribute = attrs.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C7026a.f23672b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id2 = getId();
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = fm.m12157D(id2);
        if (classAttribute != null && componentCallbacksC9028oM12157D == null) {
            if (id2 == -1) {
                throw new IllegalStateException(C1364j.m2297c("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            C9037x c9037xM12163K = fm.m12163K();
            context.getClassLoader();
            ComponentCallbacksC9028o componentCallbacksC9028oMo12219a = c9037xM12163K.mo12219a(classAttribute);
            C19981l.m26524f(componentCallbacksC9028oMo12219a, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            componentCallbacksC9028oMo12219a.mFragmentId = id2;
            componentCallbacksC9028oMo12219a.mContainerId = id2;
            componentCallbacksC9028oMo12219a.mTag = string;
            componentCallbacksC9028oMo12219a.mFragmentManager = fm;
            componentCallbacksC9028oMo12219a.mHost = fm.f31359v;
            componentCallbacksC9028oMo12219a.onInflate(context, attrs, (Bundle) null);
            C9008a c9008a = new C9008a(fm);
            c9008a.f31454p = true;
            componentCallbacksC9028oMo12219a.mContainer = this;
            c9008a.mo12268d(getId(), componentCallbacksC9028oMo12219a, string, 1);
            c9008a.m12299j();
        }
        for (C8997O c8997o : fm.f31340c.m12260d()) {
            ComponentCallbacksC9028o componentCallbacksC9028o = c8997o.f31424c;
            if (componentCallbacksC9028o.mContainerId == getId() && (view = componentCallbacksC9028o.mView) != null && view.getParent() == null) {
                componentCallbacksC9028o.mContainer = this;
                c8997o.m12244a();
            }
        }
    }
}
