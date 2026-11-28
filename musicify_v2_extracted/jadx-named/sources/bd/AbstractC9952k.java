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
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p315P0.C4569o;

/* JADX INFO: renamed from: bd.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC9952k<T extends View, Z> extends AbstractC9942a<Z> {

    /* JADX INFO: renamed from: g */
    public static boolean f36438g = false;

    /* JADX INFO: renamed from: h */
    public static int f36439h = 2131363337;

    /* JADX INFO: renamed from: b */
    public final ImageView f36440b;

    /* JADX INFO: renamed from: c */
    public final a f36441c;

    /* JADX INFO: renamed from: d */
    public ViewOnAttachStateChangeListenerC9951j f36442d;

    /* JADX INFO: renamed from: e */
    public boolean f36443e;

    /* JADX INFO: renamed from: f */
    public boolean f36444f;

    /* JADX INFO: renamed from: bd.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static Integer f36445d;

        /* JADX INFO: renamed from: a */
        public final ImageView f36446a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f36447b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public ViewTreeObserverOnPreDrawListenerC26131a f36448c;

        /* JADX INFO: renamed from: bd.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewTreeObserverOnPreDrawListenerC26131a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a */
            public final WeakReference<a> f36449a;

            public ViewTreeObserverOnPreDrawListenerC26131a(a aVar) {
                this.f36449a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                a aVar = this.f36449a.get();
                if (aVar == null) {
                    return true;
                }
                ArrayList arrayList = aVar.f36447b;
                if (arrayList.isEmpty()) {
                    return true;
                }
                ImageView imageView = aVar.f36446a;
                int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int iM14202a = aVar.m14202a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                int iM14202a2 = aVar.m14202a(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                if (iM14202a <= 0 && iM14202a != Integer.MIN_VALUE) {
                    return true;
                }
                if (iM14202a2 <= 0 && iM14202a2 != Integer.MIN_VALUE) {
                    return true;
                }
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    ((InterfaceC9949h) it.next()).mo11004c(iM14202a, iM14202a2);
                }
                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(aVar.f36448c);
                }
                aVar.f36448c = null;
                arrayList.clear();
                return true;
            }
        }

        public a(ImageView imageView) {
            this.f36446a = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final int m14202a(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            ImageView imageView = this.f36446a;
            if (imageView.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            Context context = imageView.getContext();
            if (f36445d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                C4569o.m6867h(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f36445d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f36445d.intValue();
        }
    }

    public AbstractC9952k(ImageView imageView) {
        C4569o.m6867h(imageView, "Argument must not be null");
        this.f36440b = imageView;
        this.f36441c = new a(imageView);
    }

    @Override // bd.AbstractC9942a, bd.InterfaceC9950i
    /* JADX INFO: renamed from: b */
    public final void mo10996b(InterfaceC8484d interfaceC8484d) {
        f36438g = true;
        this.f36440b.setTag(f36439h, interfaceC8484d);
    }

    /* JADX INFO: renamed from: c */
    public final void m14201c() {
        ViewOnAttachStateChangeListenerC9951j viewOnAttachStateChangeListenerC9951j = this.f36442d;
        if (viewOnAttachStateChangeListenerC9951j == null || this.f36444f) {
            return;
        }
        this.f36440b.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC9951j);
        this.f36444f = true;
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: e */
    public final void mo10998e(C8489i c8489i) {
        this.f36441c.f36447b.remove(c8489i);
    }

    @Override // bd.AbstractC9942a, bd.InterfaceC9950i
    /* JADX INFO: renamed from: g */
    public void mo9652g(Drawable drawable) {
        ViewOnAttachStateChangeListenerC9951j viewOnAttachStateChangeListenerC9951j;
        a aVar = this.f36441c;
        ViewTreeObserver viewTreeObserver = aVar.f36446a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(aVar.f36448c);
        }
        aVar.f36448c = null;
        aVar.f36447b.clear();
        if (this.f36443e || (viewOnAttachStateChangeListenerC9951j = this.f36442d) == null || !this.f36444f) {
            return;
        }
        this.f36440b.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC9951j);
        this.f36444f = false;
    }

    @Override // bd.AbstractC9942a, bd.InterfaceC9950i
    public final InterfaceC8484d getRequest() {
        Object tag = this.f36440b.getTag(f36439h);
        if (tag == null) {
            return null;
        }
        if (tag instanceof InterfaceC8484d) {
            return (InterfaceC8484d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: h */
    public final void mo11000h(C8489i c8489i) throws Throwable {
        a aVar = this.f36441c;
        ImageView imageView = aVar.f36446a;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iM14202a = aVar.m14202a(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = aVar.f36446a;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iM14202a2 = aVar.m14202a(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iM14202a > 0 || iM14202a == Integer.MIN_VALUE) && (iM14202a2 > 0 || iM14202a2 == Integer.MIN_VALUE)) {
            c8489i.mo11004c(iM14202a, iM14202a2);
            return;
        }
        ArrayList arrayList = aVar.f36447b;
        if (!arrayList.contains(c8489i)) {
            arrayList.add(c8489i);
        }
        if (aVar.f36448c == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC26131a viewTreeObserverOnPreDrawListenerC26131a = new a.ViewTreeObserverOnPreDrawListenerC26131a(aVar);
            aVar.f36448c = viewTreeObserverOnPreDrawListenerC26131a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC26131a);
        }
    }

    public final String toString() {
        return "Target for: " + this.f36440b;
    }
}
