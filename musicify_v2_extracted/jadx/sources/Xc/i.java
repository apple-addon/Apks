package Xc;

import F.C1093a;
import M5.C1643c;
import Rc.s;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.library3.W;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f26297f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.l f26298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f26299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1093a<View, ComponentCallbacksC2867o> f26300c = new C1093a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W f26301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f26302e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // Xc.i.b
        public final com.bumptech.glide.l a(com.bumptech.glide.c cVar, d dVar, j jVar, Context context) {
            return new com.bumptech.glide.l(cVar, dVar, jVar, context);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        com.bumptech.glide.l a(com.bumptech.glide.c cVar, d dVar, j jVar, Context context);
    }

    public i(b bVar) {
        bVar = bVar == null ? f26297f : bVar;
        this.f26299b = bVar;
        this.f26302e = new g(bVar);
        File file = s.f17141d;
        this.f26301d = new W();
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void b(List list, C1093a c1093a) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentCallbacksC2867o componentCallbacksC2867o = (ComponentCallbacksC2867o) it.next();
            if (componentCallbacksC2867o != null && componentCallbacksC2867o.getView() != null) {
                c1093a.put(componentCallbacksC2867o.getView(), componentCallbacksC2867o);
                b(componentCallbacksC2867o.getChildFragmentManager().f30883c.f(), c1093a);
            }
        }
    }

    public final com.bumptech.glide.l c(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = p103ed.l.f57242a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof ActivityC2871t) {
                return d((ActivityC2871t) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return c(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f26298a == null) {
            synchronized (this) {
                try {
                    if (this.f26298a == null) {
                        this.f26298a = this.f26299b.a(com.bumptech.glide.c.a(context.getApplicationContext()), new C1643c(3), new Oc.c(4), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f26298a;
    }

    public final com.bumptech.glide.l d(ActivityC2871t activityC2871t) {
        char[] cArr = p103ed.l.f57242a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return c(activityC2871t.getApplicationContext());
        }
        if (activityC2871t.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f26301d.getClass();
        Activity activityA = a(activityC2871t);
        return this.f26302e.a(activityC2871t, com.bumptech.glide.c.a(activityC2871t.getApplicationContext()), activityC2871t.f61764a, activityC2871t.M(), activityA == null || !activityA.isFinishing());
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public final boolean handleMessage(Message message) {
        return false;
    }
}
