package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C2877z implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f31163a;

    public LayoutInflaterFactory2C2877z(G g10) {
        this.f31163a = g10;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        O oG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        G g10 = this.f31163a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, g10);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, V2.a.f23368a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = ComponentCallbacksC2867o.class.isAssignableFrom(C2875x.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ComponentCallbacksC2867o componentCallbacksC2867oD = resourceId != -1 ? g10.D(resourceId) : null;
                    if (componentCallbacksC2867oD == null && string != null) {
                        componentCallbacksC2867oD = g10.E(string);
                    }
                    if (componentCallbacksC2867oD == null && id2 != -1) {
                        componentCallbacksC2867oD = g10.D(id2);
                    }
                    if (componentCallbacksC2867oD == null) {
                        C2875x c2875xK = g10.K();
                        context.getClassLoader();
                        componentCallbacksC2867oD = c2875xK.a(attributeValue);
                        componentCallbacksC2867oD.mFromLayout = true;
                        componentCallbacksC2867oD.mFragmentId = resourceId != 0 ? resourceId : id2;
                        componentCallbacksC2867oD.mContainerId = id2;
                        componentCallbacksC2867oD.mTag = string;
                        componentCallbacksC2867oD.mInLayout = true;
                        componentCallbacksC2867oD.mFragmentManager = g10;
                        AbstractC2876y<?> abstractC2876y = g10.f30901v;
                        componentCallbacksC2867oD.mHost = abstractC2876y;
                        componentCallbacksC2867oD.onInflate((Context) abstractC2876y.f31160b, attributeSet, componentCallbacksC2867oD.mSavedFragmentState);
                        oG = g10.a(componentCallbacksC2867oD);
                        if (G.M(2)) {
                            componentCallbacksC2867oD.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (componentCallbacksC2867oD.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        componentCallbacksC2867oD.mInLayout = true;
                        componentCallbacksC2867oD.mFragmentManager = g10;
                        AbstractC2876y<?> abstractC2876y2 = g10.f30901v;
                        componentCallbacksC2867oD.mHost = abstractC2876y2;
                        componentCallbacksC2867oD.onInflate((Context) abstractC2876y2.f31160b, attributeSet, componentCallbacksC2867oD.mSavedFragmentState);
                        oG = g10.g(componentCallbacksC2867oD);
                        if (G.M(2)) {
                            componentCallbacksC2867oD.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    W2.b.C0258b c0258b = W2.b.f24733a;
                    W2.b.b(new W2.c(componentCallbacksC2867oD, "Attempting to use <fragment> tag to add fragment " + componentCallbacksC2867oD + " to container " + viewGroup));
                    W2.b.a(componentCallbacksC2867oD).getClass();
                    componentCallbacksC2867oD.mContainer = viewGroup;
                    oG.i();
                    oG.h();
                    View view2 = componentCallbacksC2867oD.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(F9.j.c("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (componentCallbacksC2867oD.mView.getTag() == null) {
                        componentCallbacksC2867oD.mView.setTag(string);
                    }
                    componentCallbacksC2867oD.mView.addOnAttachStateChangeListener(new a(oG));
                    return componentCallbacksC2867oD.mView;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O f31164a;

        public a(O o10) {
            this.f31164a = o10;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            O o10 = this.f31164a;
            o10.i();
            d0.f((ViewGroup) o10.f30964c.mView.getParent(), LayoutInflaterFactory2C2877z.this.f31163a).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
