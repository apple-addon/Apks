package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import p118F9.C1364j;
import p440V2.C7026a;
import p460W2.C7386b;
import p460W2.C7387c;

/* JADX INFO: renamed from: androidx.fragment.app.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C9039z implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8989G f31626a;

    public LayoutInflaterFactory2C9039z(AbstractC8989G abstractC8989G) {
        this.f31626a = abstractC8989G;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        C8997O c8997oM12188g;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        AbstractC8989G abstractC8989G = this.f31626a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, abstractC8989G);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7026a.f23671a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = ComponentCallbacksC9028o.class.isAssignableFrom(C9037x.m12355b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ComponentCallbacksC9028o componentCallbacksC9028oM12157D = resourceId != -1 ? abstractC8989G.m12157D(resourceId) : null;
                    if (componentCallbacksC9028oM12157D == null && string != null) {
                        componentCallbacksC9028oM12157D = abstractC8989G.m12158E(string);
                    }
                    if (componentCallbacksC9028oM12157D == null && id2 != -1) {
                        componentCallbacksC9028oM12157D = abstractC8989G.m12157D(id2);
                    }
                    if (componentCallbacksC9028oM12157D == null) {
                        C9037x c9037xM12163K = abstractC8989G.m12163K();
                        context.getClassLoader();
                        componentCallbacksC9028oM12157D = c9037xM12163K.mo12219a(attributeValue);
                        componentCallbacksC9028oM12157D.mFromLayout = true;
                        componentCallbacksC9028oM12157D.mFragmentId = resourceId != 0 ? resourceId : id2;
                        componentCallbacksC9028oM12157D.mContainerId = id2;
                        componentCallbacksC9028oM12157D.mTag = string;
                        componentCallbacksC9028oM12157D.mInLayout = true;
                        componentCallbacksC9028oM12157D.mFragmentManager = abstractC8989G;
                        AbstractC9038y<?> abstractC9038y = abstractC8989G.f31359v;
                        componentCallbacksC9028oM12157D.mHost = abstractC9038y;
                        componentCallbacksC9028oM12157D.onInflate((Context) abstractC9038y.f31623b, attributeSet, componentCallbacksC9028oM12157D.mSavedFragmentState);
                        c8997oM12188g = abstractC8989G.m12176a(componentCallbacksC9028oM12157D);
                        if (AbstractC8989G.m12151M(2)) {
                            componentCallbacksC9028oM12157D.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (componentCallbacksC9028oM12157D.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        componentCallbacksC9028oM12157D.mInLayout = true;
                        componentCallbacksC9028oM12157D.mFragmentManager = abstractC8989G;
                        AbstractC9038y<?> abstractC9038y2 = abstractC8989G.f31359v;
                        componentCallbacksC9028oM12157D.mHost = abstractC9038y2;
                        componentCallbacksC9028oM12157D.onInflate((Context) abstractC9038y2.f31623b, attributeSet, componentCallbacksC9028oM12157D.mSavedFragmentState);
                        c8997oM12188g = abstractC8989G.m12188g(componentCallbacksC9028oM12157D);
                        if (AbstractC8989G.m12151M(2)) {
                            componentCallbacksC9028oM12157D.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C7386b.b bVar = C7386b.f25058a;
                    C7386b.m9834b(new C7387c(componentCallbacksC9028oM12157D, "Attempting to use <fragment> tag to add fragment " + componentCallbacksC9028oM12157D + " to container " + viewGroup));
                    C7386b.m9833a(componentCallbacksC9028oM12157D).getClass();
                    componentCallbacksC9028oM12157D.mContainer = viewGroup;
                    c8997oM12188g.m12252i();
                    c8997oM12188g.m12251h();
                    View view2 = componentCallbacksC9028oM12157D.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(C1364j.m2297c("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (componentCallbacksC9028oM12157D.mView.getTag() == null) {
                        componentCallbacksC9028oM12157D.mView.setTag(string);
                    }
                    componentCallbacksC9028oM12157D.mView.addOnAttachStateChangeListener(new a(c8997oM12188g));
                    return componentCallbacksC9028oM12157D.mView;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8997O f31627a;

        public a(C8997O c8997o) {
            this.f31627a = c8997o;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            C8997O c8997o = this.f31627a;
            c8997o.m12252i();
            AbstractC9015d0.m12309f((ViewGroup) c8997o.f31424c.mView.getParent(), LayoutInflaterFactory2C9039z.this.f31626a).m12314e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
