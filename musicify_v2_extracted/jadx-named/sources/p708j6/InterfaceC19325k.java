package p708j6;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import p292Nj.C4111l;
import p483X5.C7672k;

/* JADX INFO: renamed from: j6.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC19325k<T extends View> extends InterfaceC19322h {
    /* JADX INFO: renamed from: c */
    static AbstractC19315a m25645c(int i10, int i11, int i12) {
        if (i10 == -2) {
            return AbstractC19315a.b.f61791a;
        }
        int i13 = i10 - i12;
        if (i13 > 0) {
            return new AbstractC19315a.a(i13);
        }
        int i14 = i11 - i12;
        if (i14 > 0) {
            return new AbstractC19315a.a(i14);
        }
        return null;
    }

    @Override // p708j6.InterfaceC19322h
    /* JADX INFO: renamed from: a */
    default Object mo10388a(C7672k c7672k) throws Throwable {
        C19321g size = getSize();
        if (size != null) {
            return size;
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(c7672k));
        c4111l.m6245s();
        ViewTreeObserver viewTreeObserver = getView().getViewTreeObserver();
        ViewTreeObserverOnPreDrawListenerC19324j viewTreeObserverOnPreDrawListenerC19324j = new ViewTreeObserverOnPreDrawListenerC19324j(this, viewTreeObserver, c4111l);
        viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC19324j);
        c4111l.m6247u(new C19323i(this, viewTreeObserver, viewTreeObserverOnPreDrawListenerC19324j));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: e */
    default AbstractC19315a m25646e() {
        int paddingBottom;
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i10 = layoutParams != null ? layoutParams.height : -1;
        int height = getView().getHeight();
        if (mo25644r()) {
            paddingBottom = getView().getPaddingBottom() + getView().getPaddingTop();
        } else {
            paddingBottom = 0;
        }
        return m25645c(i10, height, paddingBottom);
    }

    /* JADX INFO: renamed from: g */
    default AbstractC19315a m25647g() {
        int paddingRight;
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i10 = layoutParams != null ? layoutParams.width : -1;
        int width = getView().getWidth();
        if (mo25644r()) {
            paddingRight = getView().getPaddingRight() + getView().getPaddingLeft();
        } else {
            paddingRight = 0;
        }
        return m25645c(i10, width, paddingRight);
    }

    default C19321g getSize() {
        AbstractC19315a abstractC19315aM25646e;
        AbstractC19315a abstractC19315aM25647g = m25647g();
        if (abstractC19315aM25647g == null || (abstractC19315aM25646e = m25646e()) == null) {
            return null;
        }
        return new C19321g(abstractC19315aM25647g, abstractC19315aM25646e);
    }

    T getView();

    /* JADX INFO: renamed from: p */
    default void m25648p(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    /* JADX INFO: renamed from: r */
    default boolean mo25644r() {
        return true;
    }
}
