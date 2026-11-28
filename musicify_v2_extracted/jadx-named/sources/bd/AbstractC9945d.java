package bd;

import ad.C8489i;
import ad.InterfaceC8484d;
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
import p315P0.C4569o;

/* JADX INFO: renamed from: bd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9945d<T extends View, Z> implements InterfaceC9950i<Z> {

    /* JADX INFO: renamed from: a */
    public final a f36429a;

    /* JADX INFO: renamed from: b */
    public final T f36430b;

    /* JADX INFO: renamed from: bd.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static Integer f36431d;

        /* JADX INFO: renamed from: a */
        public final View f36432a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f36433b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public ViewTreeObserverOnPreDrawListenerC26130a f36434c;

        /* JADX INFO: renamed from: bd.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC26130a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a */
            public final WeakReference<a> f36435a;

            public ViewTreeObserverOnPreDrawListenerC26130a(a aVar) {
                this.f36435a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Log.isLoggable("CustomViewTarget", 2);
                a aVar = this.f36435a.get();
                if (aVar == null) {
                    return true;
                }
                ArrayList arrayList = aVar.f36433b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                View view = aVar.f36432a;
                int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int iM14200a = aVar.m14200a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                int iM14200a2 = aVar.m14200a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                if (iM14200a <= 0 && iM14200a != Integer.MIN_VALUE) {
                    return true;
                }
                if (iM14200a2 <= 0 && iM14200a2 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((InterfaceC9949h) it.next()).mo11004c(iM14200a, iM14200a2);
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(aVar.f36434c);
                }
                aVar.f36434c = null;
                arrayList.clear();
                return true;
            }
        }

        public a(View view) {
            this.f36432a = view;
        }

        /* JADX INFO: renamed from: a */
        public final int m14200a(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            View view = this.f36432a;
            if (view.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("CustomViewTarget", 4);
            Context context = view.getContext();
            if (f36431d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                C4569o.m6867h(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f36431d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f36431d.intValue();
        }
    }

    public AbstractC9945d(T t9) {
        C4569o.m6867h(t9, "Argument must not be null");
        this.f36430b = t9;
        this.f36429a = new a(t9);
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: b */
    public final void mo10996b(InterfaceC8484d interfaceC8484d) {
        this.f36430b.setTag(R.id.glide_custom_view_target_tag, interfaceC8484d);
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: e */
    public final void mo10998e(C8489i c8489i) {
        this.f36429a.f36433b.remove(c8489i);
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: g */
    public final void mo9652g(Drawable drawable) {
        a aVar = this.f36429a;
        ViewTreeObserver viewTreeObserver = aVar.f36432a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f36434c);
        }
        aVar.f36434c = null;
        aVar.f36433b.clear();
    }

    @Override // bd.InterfaceC9950i
    public final InterfaceC8484d getRequest() {
        Object tag = this.f36430b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof InterfaceC8484d) {
            return (InterfaceC8484d) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: h */
    public final void mo11000h(C8489i c8489i) throws Throwable {
        a aVar = this.f36429a;
        View view = aVar.f36432a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iM14200a = aVar.m14200a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        View view2 = aVar.f36432a;
        int paddingBottom = view2.getPaddingBottom() + view2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
        int iM14200a2 = aVar.m14200a(view2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iM14200a > 0 || iM14200a == Integer.MIN_VALUE) && (iM14200a2 > 0 || iM14200a2 == Integer.MIN_VALUE)) {
            c8489i.mo11004c(iM14200a, iM14200a2);
            return;
        }
        ArrayList arrayList = aVar.f36433b;
        if (!arrayList.contains(c8489i)) {
            arrayList.add(c8489i);
        }
        if (aVar.f36434c == null) {
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC26130a viewTreeObserverOnPreDrawListenerC26130a = new a.ViewTreeObserverOnPreDrawListenerC26130a(aVar);
            aVar.f36434c = viewTreeObserverOnPreDrawListenerC26130a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC26130a);
        }
    }

    public final String toString() {
        return "Target for: " + this.f36430b;
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
    }

    @Override // p489Xc.InterfaceC7799f
    public final void onDestroy() {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: f */
    public final void mo10999f(Drawable drawable) {
    }
}
