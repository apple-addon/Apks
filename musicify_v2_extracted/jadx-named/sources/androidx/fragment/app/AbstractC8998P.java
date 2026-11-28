package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import p118F9.C1357c;
import p968y5.AbstractC25286a;

/* JADX INFO: renamed from: androidx.fragment.app.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC8998P extends AbstractC25286a {

    /* JADX INFO: renamed from: c */
    public final AbstractC8989G f31429c;

    /* JADX INFO: renamed from: d */
    public C9008a f31430d = null;

    /* JADX INFO: renamed from: e */
    public final ArrayList<ComponentCallbacksC9028o.n> f31431e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final ArrayList<ComponentCallbacksC9028o> f31432f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ComponentCallbacksC9028o f31433g = null;

    /* JADX INFO: renamed from: h */
    public boolean f31434h;

    @Deprecated
    public AbstractC8998P(AbstractC8989G abstractC8989G) {
        this.f31429c = abstractC8989G;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: b */
    public final void mo12236b() {
        C9008a c9008a = this.f31430d;
        if (c9008a != null) {
            if (!this.f31434h) {
                try {
                    this.f31434h = true;
                    c9008a.m12299j();
                    this.f31434h = false;
                } catch (Throwable th2) {
                    this.f31434h = false;
                    throw th2;
                }
            }
            this.f31430d = null;
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: g */
    public final boolean mo12238g(View view, Object obj) {
        return ((ComponentCallbacksC9028o) obj).getView() == view;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: h */
    public final void mo12239h(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList<ComponentCallbacksC9028o.n> arrayList = this.f31431e;
            arrayList.clear();
            ArrayList<ComponentCallbacksC9028o> arrayList2 = this.f31432f;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((ComponentCallbacksC9028o.n) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i10 = Integer.parseInt(str.substring(1));
                    ComponentCallbacksC9028o componentCallbacksC9028oM12161I = this.f31429c.m12161I(str, bundle);
                    if (componentCallbacksC9028oM12161I != null) {
                        while (arrayList2.size() <= i10) {
                            arrayList2.add(null);
                        }
                        componentCallbacksC9028oM12161I.setMenuVisibility(false);
                        arrayList2.set(i10, componentCallbacksC9028oM12161I);
                    }
                }
            }
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: i */
    public final Parcelable mo12240i() {
        Bundle bundle;
        ArrayList<ComponentCallbacksC9028o.n> arrayList = this.f31431e;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            ComponentCallbacksC9028o.n[] nVarArr = new ComponentCallbacksC9028o.n[arrayList.size()];
            arrayList.toArray(nVarArr);
            bundle.putParcelableArray("states", nVarArr);
        } else {
            bundle = null;
        }
        int i10 = 0;
        while (true) {
            ArrayList<ComponentCallbacksC9028o> arrayList2 = this.f31432f;
            if (i10 >= arrayList2.size()) {
                return bundle;
            }
            ComponentCallbacksC9028o componentCallbacksC9028o = arrayList2.get(i10);
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f31429c.m12173X(bundle, componentCallbacksC9028o, C1357c.m2282a(i10, "f"));
            }
            i10++;
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: k */
    public final void mo12242k(ViewPager viewPager) {
        if (viewPager.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
