package p037bd;

import P0.o;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p015ad.d;
import p015ad.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class k<T extends View, Z> extends p037bd.a<Z> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f35883g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f35884h = 2131363337;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f35885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f35886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f35887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35889f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Integer f35890d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ImageView f35891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f35892b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewTreeObserverOnPreDrawListenerC0431a f35893c;

        /* JADX INFO: renamed from: bd.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC0431a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f35894a;

            public ViewTreeObserverOnPreDrawListenerC0431a(a aVar) {
                this.f35894a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                a aVar = this.f35894a.get();
                if (aVar == null) {
                    return true;
                }
                ArrayList arrayList = aVar.f35892b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                ImageView imageView = aVar.f35891a;
                int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int iA = aVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                int iA2 = aVar.a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                if (iA <= 0 && iA != Integer.MIN_VALUE) {
                    return true;
                }
                if (iA2 <= 0 && iA2 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((h) it.next()).c(iA, iA2);
                }
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(aVar.f35893c);
                }
                aVar.f35893c = null;
                arrayList.clear();
                return true;
            }
        }

        public a(ImageView imageView) {
            this.f35891a = imageView;
        }

        public final int a(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            ImageView imageView = this.f35891a;
            if (imageView.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            Context context = imageView.getContext();
            if (f35890d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                o.h(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f35890d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f35890d.intValue();
        }
    }

    public k(ImageView imageView) {
        o.h(imageView, "Argument must not be null");
        this.f35885b = imageView;
        this.f35886c = new a(imageView);
    }

    @Override // p037bd.a, p037bd.i
    public final void b(d dVar) {
        f35883g = true;
        this.f35885b.setTag(f35884h, dVar);
    }

    public final void c() {
        j jVar = this.f35887d;
        if (jVar == null || this.f35889f) {
            return;
        }
        this.f35885b.addOnAttachStateChangeListener(jVar);
        this.f35889f = true;
    }

    @Override // p037bd.i
    public final void e(i iVar) {
        this.f35886c.f35892b.remove(iVar);
    }

    @Override // p037bd.a, p037bd.i
    public void g(Drawable drawable) {
        j jVar;
        a aVar = this.f35886c;
        ViewTreeObserver viewTreeObserver = aVar.f35891a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f35893c);
        }
        aVar.f35893c = null;
        aVar.f35892b.clear();
        if (this.f35888e || (jVar = this.f35887d) == null || !this.f35889f) {
            return;
        }
        this.f35885b.removeOnAttachStateChangeListener(jVar);
        this.f35889f = false;
    }

    @Override // p037bd.a, p037bd.i
    public final d getRequest() {
        Object tag = this.f35885b.getTag(f35884h);
        if (tag == null) {
            return null;
        }
        if (tag instanceof d) {
            return (d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p037bd.i
    public final void h(i iVar) throws Throwable {
        a aVar = this.f35886c;
        ImageView imageView = aVar.f35891a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iA = aVar.a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = aVar.f35891a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iA2 = aVar.a(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            iVar.c(iA, iA2);
            return;
        }
        ArrayList arrayList = aVar.f35892b;
        if (!arrayList.contains(iVar)) {
            arrayList.add(iVar);
        }
        if (aVar.f35893c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0431a viewTreeObserverOnPreDrawListenerC0431a = new a.ViewTreeObserverOnPreDrawListenerC0431a(aVar);
            aVar.f35893c = viewTreeObserverOnPreDrawListenerC0431a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0431a);
        }
    }

    public final String toString() {
        return "Target for: " + this.f35885b;
    }
}
