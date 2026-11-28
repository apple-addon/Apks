package p198j6;

import Nj.C1709l;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.apple.android.music.library3.W;
import p129fi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k<T extends View> extends h {
    static a c(int i10, int i11, int i12) {
        if (i10 == -2) {
            return a.b.f60220a;
        }
        int i13 = i10 - i12;
        if (i13 > 0) {
            return new a.C0719a(i13);
        }
        int i14 = i11 - i12;
        if (i14 > 0) {
            return new a.C0719a(i14);
        }
        return null;
    }

    @Override // p198j6.h
    default Object a(X5.k kVar) throws Throwable {
        g size = getSize();
        if (size != null) {
            return size;
        }
        C1709l c1709l = new C1709l(1, W.c(kVar));
        c1709l.s();
        ViewTreeObserver viewTreeObserver = getView().getViewTreeObserver();
        j jVar = new j(this, viewTreeObserver, c1709l);
        viewTreeObserver.addOnPreDrawListener(jVar);
        c1709l.u(new i(this, viewTreeObserver, jVar));
        Object objR = c1709l.r();
        a aVar = a.COROUTINE_SUSPENDED;
        return objR;
    }

    default a e() {
        int paddingBottom;
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i10 = layoutParams != null ? layoutParams.height : -1;
        int height = getView().getHeight();
        if (r()) {
            paddingBottom = getView().getPaddingBottom() + getView().getPaddingTop();
        } else {
            paddingBottom = 0;
        }
        return c(i10, height, paddingBottom);
    }

    default a g() {
        int paddingRight;
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        int i10 = layoutParams != null ? layoutParams.width : -1;
        int width = getView().getWidth();
        if (r()) {
            paddingRight = getView().getPaddingRight() + getView().getPaddingLeft();
        } else {
            paddingRight = 0;
        }
        return c(i10, width, paddingRight);
    }

    default g getSize() {
        a aVarE;
        a aVarG = g();
        if (aVarG == null || (aVarE = e()) == null) {
            return null;
        }
        return new g(aVarG, aVarE);
    }

    T getView();

    default void p(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        } else {
            getView().getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
        }
    }

    default boolean r() {
        return true;
    }
}
