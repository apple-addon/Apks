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
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p015ad.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends View, Z> implements i<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f35874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f35875b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Integer f35876d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f35877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f35878b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewTreeObserverOnPreDrawListenerC0430a f35879c;

        /* JADX INFO: renamed from: bd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC0430a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final WeakReference<a> f35880a;

            public ViewTreeObserverOnPreDrawListenerC0430a(a aVar) {
                this.f35880a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Log.isLoggable("CustomViewTarget", 2);
                a aVar = this.f35880a.get();
                if (aVar == null) {
                    return true;
                }
                ArrayList arrayList = aVar.f35878b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                View view = aVar.f35877a;
                int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int iA = aVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                int iA2 = aVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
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
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(aVar.f35879c);
                }
                aVar.f35879c = null;
                arrayList.clear();
                return true;
            }
        }

        public a(View view) {
            this.f35877a = view;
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
            View view = this.f35877a;
            if (view.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("CustomViewTarget", 4);
            Context context = view.getContext();
            if (f35876d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                o.h(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f35876d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f35876d.intValue();
        }
    }

    public d(T t9) {
        o.h(t9, "Argument must not be null");
        this.f35875b = t9;
        this.f35874a = new a(t9);
    }

    @Override // p037bd.i
    public final void b(p015ad.d dVar) {
        this.f35875b.setTag(R.id.glide_custom_view_target_tag, dVar);
    }

    @Override // p037bd.i
    public final void e(i iVar) {
        this.f35874a.f35878b.remove(iVar);
    }

    @Override // p037bd.i
    public final void g(Drawable drawable) {
        a aVar = this.f35874a;
        ViewTreeObserver viewTreeObserver = aVar.f35877a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f35879c);
        }
        aVar.f35879c = null;
        aVar.f35878b.clear();
    }

    @Override // p037bd.i
    public final p015ad.d getRequest() {
        Object tag = this.f35875b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof p015ad.d) {
            return (p015ad.d) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // p037bd.i
    public final void h(i iVar) throws Throwable {
        a aVar = this.f35874a;
        View view = aVar.f35877a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = aVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        View view2 = aVar.f35877a;
        int paddingBottom = view2.getPaddingBottom() + view2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        int iA2 = aVar.a(view2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            iVar.c(iA, iA2);
            return;
        }
        ArrayList arrayList = aVar.f35878b;
        if (!arrayList.contains(iVar)) {
            arrayList.add(iVar);
        }
        if (aVar.f35879c == null) {
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0430a viewTreeObserverOnPreDrawListenerC0430a = new a.ViewTreeObserverOnPreDrawListenerC0430a(aVar);
            aVar.f35879c = viewTreeObserverOnPreDrawListenerC0430a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0430a);
        }
    }

    public final String toString() {
        return "Target for: " + this.f35875b;
    }

    @Override // Xc.f
    public final void a() {
    }

    @Override // Xc.f
    public final void k() {
    }

    @Override // Xc.f
    public final void onDestroy() {
    }

    @Override // p037bd.i
    public final void f(Drawable drawable) {
    }
}
