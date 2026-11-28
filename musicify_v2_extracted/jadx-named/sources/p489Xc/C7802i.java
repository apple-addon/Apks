package p489Xc;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.library3.C12957W;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p108F.C1199a;
import p258M5.C3624c;
import p306Oc.C4446c;
import p369Rc.C5104s;
import p622ed.C18279l;

/* JADX INFO: renamed from: Xc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7802i implements Handler.Callback {

    /* JADX INFO: renamed from: f */
    public static final a f26650f = new a();

    /* JADX INFO: renamed from: a */
    public volatile ComponentCallbacks2C16278l f26651a;

    /* JADX INFO: renamed from: b */
    public final b f26652b;

    /* JADX INFO: renamed from: c */
    public final C1199a<View, ComponentCallbacksC9028o> f26653c = new C1199a<>();

    /* JADX INFO: renamed from: d */
    public final C12957W f26654d;

    /* JADX INFO: renamed from: e */
    public final C7800g f26655e;

    /* JADX INFO: renamed from: Xc.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements b {
        @Override // p489Xc.C7802i.b
        /* JADX INFO: renamed from: a */
        public final ComponentCallbacks2C16278l mo10260a(ComponentCallbacks2C16267c componentCallbacks2C16267c, InterfaceC7797d interfaceC7797d, InterfaceC7803j interfaceC7803j, Context context) {
            return new ComponentCallbacks2C16278l(componentCallbacks2C16267c, interfaceC7797d, interfaceC7803j, context);
        }
    }

    /* JADX INFO: renamed from: Xc.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        ComponentCallbacks2C16278l mo10260a(ComponentCallbacks2C16267c componentCallbacks2C16267c, InterfaceC7797d interfaceC7797d, InterfaceC7803j interfaceC7803j, Context context);
    }

    public C7802i(b bVar) {
        bVar = bVar == null ? f26650f : bVar;
        this.f26652b = bVar;
        this.f26655e = new C7800g(bVar);
        File file = C5104s.f17360d;
        this.f26654d = new C12957W();
    }

    /* JADX INFO: renamed from: a */
    public static Activity m10256a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m10256a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m10257b(List list, C1199a c1199a) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ComponentCallbacksC9028o componentCallbacksC9028o = (ComponentCallbacksC9028o) it.next();
            if (componentCallbacksC9028o != null && componentCallbacksC9028o.getView() != null) {
                c1199a.put(componentCallbacksC9028o.getView(), componentCallbacksC9028o);
                m10257b(componentCallbacksC9028o.getChildFragmentManager().f31340c.m12262f(), c1199a);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ComponentCallbacks2C16278l m10258c(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = C18279l.f58759a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof ActivityC9033t) {
                return m10259d((ActivityC9033t) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m10258c(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f26651a == null) {
            synchronized (this) {
                try {
                    if (this.f26651a == null) {
                        this.f26651a = this.f26652b.mo10260a(ComponentCallbacks2C16267c.m20091a(context.getApplicationContext()), new C3624c(3), new C4446c(4), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f26651a;
    }

    /* JADX INFO: renamed from: d */
    public final ComponentCallbacks2C16278l m10259d(ActivityC9033t activityC9033t) {
        char[] cArr = C18279l.f58759a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return m10258c(activityC9033t.getApplicationContext());
        }
        if (activityC9033t.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f26654d.getClass();
        Activity activityM10256a = m10256a(activityC9033t);
        return this.f26655e.m10255a(activityC9033t, ComponentCallbacks2C16267c.m20091a(activityC9033t.getApplicationContext()), activityC9033t.f63366a, activityC9033t.m12337M(), activityM10256a == null || !activityM10256a.isFinishing());
    }

    @Override // android.os.Handler.Callback
    @Deprecated
    public final boolean handleMessage(Message message) {
        return false;
    }
}
