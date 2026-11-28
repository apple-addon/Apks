package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class P extends p491y5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f30969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2853a f30970d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<ComponentCallbacksC2867o.n> f30971e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<ComponentCallbacksC2867o> f30972f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ComponentCallbacksC2867o f30973g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30974h;

    @Deprecated
    public P(G g10) {
        this.f30969c = g10;
    }

    @Override // p491y5.a
    public final void b() {
        C2853a c2853a = this.f30970d;
        if (c2853a != null) {
            if (!this.f30974h) {
                try {
                    this.f30974h = true;
                    c2853a.j();
                    this.f30974h = false;
                } catch (Throwable th2) {
                    this.f30974h = false;
                    throw th2;
                }
            }
            this.f30970d = null;
        }
    }

    @Override // p491y5.a
    public final boolean g(View view, Object obj) {
        return ((ComponentCallbacksC2867o) obj).getView() == view;
    }

    @Override // p491y5.a
    public final void h(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList<ComponentCallbacksC2867o.n> arrayList = this.f30971e;
            arrayList.clear();
            ArrayList<ComponentCallbacksC2867o> arrayList2 = this.f30972f;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((ComponentCallbacksC2867o.n) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i10 = Integer.parseInt(str.substring(1));
                    ComponentCallbacksC2867o componentCallbacksC2867oI = this.f30969c.I(str, bundle);
                    if (componentCallbacksC2867oI != null) {
                        while (arrayList2.size() <= i10) {
                            arrayList2.add(null);
                        }
                        componentCallbacksC2867oI.setMenuVisibility(false);
                        arrayList2.set(i10, componentCallbacksC2867oI);
                    }
                }
            }
        }
    }

    @Override // p491y5.a
    public final Parcelable i() {
        Bundle bundle;
        ArrayList<ComponentCallbacksC2867o.n> arrayList = this.f30971e;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            ComponentCallbacksC2867o.n[] nVarArr = new ComponentCallbacksC2867o.n[arrayList.size()];
            arrayList.toArray(nVarArr);
            bundle.putParcelableArray("states", nVarArr);
        } else {
            bundle = null;
        }
        int i10 = 0;
        while (true) {
            ArrayList<ComponentCallbacksC2867o> arrayList2 = this.f30972f;
            if (i10 >= arrayList2.size()) {
                return bundle;
            }
            ComponentCallbacksC2867o componentCallbacksC2867o = arrayList2.get(i10);
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f30969c.X(bundle, componentCallbacksC2867o, F9.c.a(i10, "f"));
            }
            i10++;
        }
    }

    @Override // p491y5.a
    public final void k(ViewPager viewPager) {
        if (viewPager.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
