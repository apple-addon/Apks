package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.music.library.fragments.LibraryShowsDetailFragment;
import p968y5.AbstractC25286a;

/* JADX INFO: renamed from: androidx.fragment.app.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC8994L extends AbstractC25286a {

    /* JADX INFO: renamed from: c */
    public final AbstractC8989G f31404c;

    /* JADX INFO: renamed from: d */
    public C9008a f31405d = null;

    /* JADX INFO: renamed from: e */
    public ComponentCallbacksC9028o f31406e = null;

    /* JADX INFO: renamed from: f */
    public boolean f31407f;

    @Deprecated
    public AbstractC8994L(AbstractC8989G abstractC8989G) {
        this.f31404c = abstractC8989G;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: a */
    public final void mo12235a(int i10, Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) obj;
        if (this.f31405d == null) {
            AbstractC8989G abstractC8989G = this.f31404c;
            abstractC8989G.getClass();
            this.f31405d = new C9008a(abstractC8989G);
        }
        C9008a c9008a = this.f31405d;
        c9008a.getClass();
        AbstractC8989G abstractC8989G2 = componentCallbacksC9028o.mFragmentManager;
        if (abstractC8989G2 != null && abstractC8989G2 != c9008a.f31488r) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + componentCallbacksC9028o.toString() + " is already attached to a FragmentManager.");
        }
        c9008a.m12266b(new AbstractC9000S.a(componentCallbacksC9028o, 6));
        if (componentCallbacksC9028o.equals(this.f31406e)) {
            this.f31406e = null;
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: b */
    public final void mo12236b() {
        C9008a c9008a = this.f31405d;
        if (c9008a != null) {
            if (!this.f31407f) {
                try {
                    this.f31407f = true;
                    c9008a.m12299j();
                    this.f31407f = false;
                } catch (Throwable th2) {
                    this.f31407f = false;
                    throw th2;
                }
            }
            this.f31405d = null;
        }
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: f */
    public final ComponentCallbacksC9028o mo12237f(ViewPager viewPager, int i10) {
        LibraryShowsDetailFragment libraryShowsDetailFragment;
        C9008a c9008a = this.f31405d;
        AbstractC8989G abstractC8989G = this.f31404c;
        if (c9008a == null) {
            abstractC8989G.getClass();
            this.f31405d = new C9008a(abstractC8989G);
        }
        long j10 = i10;
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E = abstractC8989G.m12158E("android:switcher:" + viewPager.getId() + ":" + j10);
        if (componentCallbacksC9028oM12158E != null) {
            C9008a c9008a2 = this.f31405d;
            c9008a2.getClass();
            c9008a2.m12266b(new AbstractC9000S.a(componentCallbacksC9028oM12158E, 7));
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
            componentCallbacksC9028oM12158E = libraryShowsDetailFragment;
            this.f31405d.mo12268d(viewPager.getId(), componentCallbacksC9028oM12158E, "android:switcher:" + viewPager.getId() + ":" + j10, 1);
        }
        if (componentCallbacksC9028oM12158E != this.f31406e) {
            componentCallbacksC9028oM12158E.setMenuVisibility(false);
            componentCallbacksC9028oM12158E.setUserVisibleHint(false);
        }
        return componentCallbacksC9028oM12158E;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: g */
    public final boolean mo12238g(View view, Object obj) {
        return ((ComponentCallbacksC9028o) obj).getView() == view;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: i */
    public final Parcelable mo12240i() {
        return null;
    }

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: j */
    public final void mo12241j(Object obj) {
        ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) obj;
        ComponentCallbacksC9028o componentCallbacksC9028o2 = this.f31406e;
        if (componentCallbacksC9028o != componentCallbacksC9028o2) {
            if (componentCallbacksC9028o2 != null) {
                componentCallbacksC9028o2.setMenuVisibility(false);
                this.f31406e.setUserVisibleHint(false);
            }
            componentCallbacksC9028o.setMenuVisibility(true);
            componentCallbacksC9028o.setUserVisibleHint(true);
            this.f31406e = componentCallbacksC9028o;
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

    @Override // p968y5.AbstractC25286a
    /* JADX INFO: renamed from: h */
    public final void mo12239h(Parcelable parcelable, ClassLoader classLoader) {
    }
}
