package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class L extends p491y5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f30945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2853a f30946d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ComponentCallbacksC2867o f30947e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30948f;

    @Deprecated
    public L(G g10) {
        this.f30945c = g10;
    }

    @Override // p491y5.a
    public final void a(int i10, Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) obj;
        if (this.f30946d == null) {
            G g10 = this.f30945c;
            g10.getClass();
            this.f30946d = new C2853a(g10);
        }
        C2853a c2853a = this.f30946d;
        c2853a.getClass();
        G g11 = componentCallbacksC2867o.mFragmentManager;
        if (g11 != null && g11 != c2853a.f31027r) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC2867o.toString() + " is already attached to a FragmentManager.");
        }
        c2853a.b(new S.a(componentCallbacksC2867o, 6));
        if (componentCallbacksC2867o.equals(this.f30947e)) {
            this.f30947e = null;
        }
    }

    @Override // p491y5.a
    public final void b() {
        C2853a c2853a = this.f30946d;
        if (c2853a != null) {
            if (!this.f30948f) {
                try {
                    this.f30948f = true;
                    c2853a.j();
                    this.f30948f = false;
                } catch (Throwable th2) {
                    this.f30948f = false;
                    throw th2;
                }
            }
            this.f30946d = null;
        }
    }

    @Override // p491y5.a
    public final ComponentCallbacksC2867o f(ViewPager viewPager, int i10) {
        LibraryShowsDetailFragment libraryShowsDetailFragment;
        C2853a c2853a = this.f30946d;
        G g10 = this.f30945c;
        if (c2853a == null) {
            g10.getClass();
            this.f30946d = new C2853a(g10);
        }
        long j10 = i10;
        ComponentCallbacksC2867o componentCallbacksC2867oE = g10.E("android:switcher:" + viewPager.getId() + ":" + j10);
        if (componentCallbacksC2867oE != null) {
            C2853a c2853a2 = this.f30946d;
            c2853a2.getClass();
            c2853a2.b(new S.a(componentCallbacksC2867oE, 7));
        } else {
            if (i10 == 0) {
                libraryShowsDetailFragment = new LibraryShowsDetailFragment();
                Bundle bundle = new Bundle();
                bundle.putInt("content_type", 33);
                libraryShowsDetailFragment.setArguments(bundle);
            } else {
                libraryShowsDetailFragment = new LibraryShowsDetailFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("content_type", 30);
                libraryShowsDetailFragment.setArguments(bundle2);
            }
            componentCallbacksC2867oE = libraryShowsDetailFragment;
            this.f30946d.d(viewPager.getId(), componentCallbacksC2867oE, "android:switcher:" + viewPager.getId() + ":" + j10, 1);
        }
        if (componentCallbacksC2867oE != this.f30947e) {
            componentCallbacksC2867oE.setMenuVisibility(false);
            componentCallbacksC2867oE.setUserVisibleHint(false);
        }
        return componentCallbacksC2867oE;
    }

    @Override // p491y5.a
    public final boolean g(View view, Object obj) {
        return ((ComponentCallbacksC2867o) obj).getView() == view;
    }

    @Override // p491y5.a
    public final Parcelable i() {
        return null;
    }

    @Override // p491y5.a
    public final void j(Object obj) {
        ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) obj;
        ComponentCallbacksC2867o componentCallbacksC2867o2 = this.f30947e;
        if (componentCallbacksC2867o != componentCallbacksC2867o2) {
            if (componentCallbacksC2867o2 != null) {
                componentCallbacksC2867o2.setMenuVisibility(false);
                this.f30947e.setUserVisibleHint(false);
            }
            componentCallbacksC2867o.setMenuVisibility(true);
            componentCallbacksC2867o.setUserVisibleHint(true);
            this.f30947e = componentCallbacksC2867o;
        }
    }

    @Override // p491y5.a
    public final void k(ViewPager viewPager) {
        if (viewPager.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // p491y5.a
    public final void h(Parcelable parcelable, ClassLoader classLoader) {
    }
}
