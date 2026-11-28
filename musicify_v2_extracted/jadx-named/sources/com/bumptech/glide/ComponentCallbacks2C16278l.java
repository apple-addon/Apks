package com.bumptech.glide;

import ad.C8488h;
import ad.InterfaceC8484d;
import ad.InterfaceC8487g;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import bd.AbstractC9945d;
import bd.InterfaceC9950i;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p225Kc.AbstractC3271l;
import p450Vc.C7175c;
import p489Xc.C7795b;
import p489Xc.C7796c;
import p489Xc.C7801h;
import p489Xc.C7804k;
import p489Xc.C7807n;
import p489Xc.InterfaceC7794a;
import p489Xc.InterfaceC7797d;
import p489Xc.InterfaceC7799f;
import p489Xc.InterfaceC7803j;
import p622ed.C18279l;
import p742l2.C20117a;

/* JADX INFO: renamed from: com.bumptech.glide.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacks2C16278l implements ComponentCallbacks2, InterfaceC7799f {

    /* JADX INFO: renamed from: l */
    public static final C8488h f53825l = new C8488h().mo9566f(Bitmap.class).mo9571n();

    /* JADX INFO: renamed from: x */
    public static final C8488h f53826x;

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacks2C16267c f53827a;

    /* JADX INFO: renamed from: b */
    public final Context f53828b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7797d f53829c;

    /* JADX INFO: renamed from: d */
    public final C7804k f53830d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC7803j f53831e;

    /* JADX INFO: renamed from: f */
    public final C7807n f53832f;

    /* JADX INFO: renamed from: g */
    public final a f53833g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC7794a f53834h;

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList<InterfaceC8487g<Object>> f53835j;

    /* JADX INFO: renamed from: k */
    public C8488h f53836k;

    /* JADX INFO: renamed from: com.bumptech.glide.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ComponentCallbacks2C16278l componentCallbacks2C16278l = ComponentCallbacks2C16278l.this;
            componentCallbacks2C16278l.f53829c.mo5636c(componentCallbacks2C16278l);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC7794a.a {

        /* JADX INFO: renamed from: a */
        public final C7804k f53838a;

        public c(C7804k c7804k) {
            this.f53838a = c7804k;
        }

        @Override // p489Xc.InterfaceC7794a.a
        /* JADX INFO: renamed from: a */
        public final void mo10252a(boolean z10) {
            if (z10) {
                synchronized (ComponentCallbacks2C16278l.this) {
                    C7804k c7804k = this.f53838a;
                    for (InterfaceC8484d interfaceC8484d : C18279l.m24292e(c7804k.f26656a)) {
                        if (!interfaceC8484d.mo10984a() && !interfaceC8484d.mo10989f()) {
                            interfaceC8484d.clear();
                            if (c7804k.f26658c) {
                                c7804k.f26657b.add(interfaceC8484d);
                            } else {
                                interfaceC8484d.mo10993j();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        new C8488h().mo9566f(C7175c.class).mo9571n();
        f53826x = new C8488h().mo9567g(AbstractC3271l.f10971b).mo9577v(EnumC16271g.LOW).mo9556A(true);
    }

    public ComponentCallbacks2C16278l(ComponentCallbacks2C16267c componentCallbacks2C16267c, InterfaceC7797d interfaceC7797d, InterfaceC7803j interfaceC7803j, Context context) {
        C8488h c8488h;
        C7804k c7804k = new C7804k();
        C7796c c7796c = componentCallbacks2C16267c.f53763f;
        this.f53832f = new C7807n();
        a aVar = new a();
        this.f53833g = aVar;
        this.f53827a = componentCallbacks2C16267c;
        this.f53829c = interfaceC7797d;
        this.f53831e = interfaceC7803j;
        this.f53830d = c7804k;
        this.f53828b = context;
        Context applicationContext = context.getApplicationContext();
        c cVar = new c(c7804k);
        c7796c.getClass();
        boolean z10 = C20117a.m26661a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        InterfaceC7794a c7795b = z10 ? new C7795b(applicationContext, cVar) : new C7801h();
        this.f53834h = c7795b;
        synchronized (componentCallbacks2C16267c.f53764g) {
            if (componentCallbacks2C16267c.f53764g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            componentCallbacks2C16267c.f53764g.add(this);
        }
        char[] cArr = C18279l.f58759a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            interfaceC7797d.mo5636c(this);
        } else {
            C18279l.m24293f().post(aVar);
        }
        interfaceC7797d.mo5636c(c7795b);
        this.f53835j = new CopyOnWriteArrayList<>(componentCallbacks2C16267c.f53760c.f53786e);
        C16269e c16269e = componentCallbacks2C16267c.f53760c;
        synchronized (c16269e) {
            try {
                if (c16269e.f53791j == null) {
                    c16269e.f53785d.getClass();
                    C8488h c8488h2 = new C8488h();
                    c8488h2.f29400L = true;
                    c16269e.f53791j = c8488h2;
                }
                c8488h = c16269e.f53791j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        mo9598v(c8488h);
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final synchronized void mo10253a() {
        this.f53832f.mo10253a();
        m20114t();
    }

    /* JADX INFO: renamed from: c */
    public <ResourceType> C16277k<ResourceType> mo9590c(Class<ResourceType> cls) {
        return new C16277k<>(this.f53827a, this, cls, this.f53828b);
    }

    /* JADX INFO: renamed from: j */
    public C16277k<Bitmap> mo9591j() {
        return mo9590c(Bitmap.class).mo9562a(f53825l);
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final synchronized void mo10254k() {
        m20115u();
        this.f53832f.mo10254k();
    }

    /* JADX INFO: renamed from: l */
    public C16277k<Drawable> mo9592l() {
        return mo9590c(Drawable.class);
    }

    /* JADX INFO: renamed from: m */
    public C16277k<File> mo9593m() {
        C16277k c16277kMo9590c = mo9590c(File.class);
        if (C8488h.f29431W == null) {
            C8488h.f29431W = new C8488h().mo9556A(true).mo9563b();
        }
        return c16277kMo9590c.mo9562a(C8488h.f29431W);
    }

    /* JADX INFO: renamed from: n */
    public final void m20112n(InterfaceC9950i<?> interfaceC9950i) {
        if (interfaceC9950i == null) {
            return;
        }
        boolean zM20116w = m20116w(interfaceC9950i);
        InterfaceC8484d request = interfaceC9950i.getRequest();
        if (zM20116w) {
            return;
        }
        ComponentCallbacks2C16267c componentCallbacks2C16267c = this.f53827a;
        synchronized (componentCallbacks2C16267c.f53764g) {
            try {
                Iterator it = componentCallbacks2C16267c.f53764g.iterator();
                while (it.hasNext()) {
                    if (((ComponentCallbacks2C16278l) it.next()).m20116w(interfaceC9950i)) {
                        return;
                    }
                }
                if (request != null) {
                    interfaceC9950i.mo10996b(null);
                    request.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final synchronized void m20113o() {
        try {
            Iterator it = C18279l.m24292e(this.f53832f.f26672a).iterator();
            while (it.hasNext()) {
                m20112n((InterfaceC9950i) it.next());
            }
            this.f53832f.f26672a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p489Xc.InterfaceC7799f
    public final synchronized void onDestroy() {
        this.f53832f.onDestroy();
        m20113o();
        C7804k c7804k = this.f53830d;
        Iterator it = C18279l.m24292e(c7804k.f26656a).iterator();
        while (it.hasNext()) {
            c7804k.m10261a((InterfaceC8484d) it.next());
        }
        c7804k.f26657b.clear();
        this.f53829c.mo5637d(this);
        this.f53829c.mo5637d(this.f53834h);
        C18279l.m24293f().removeCallbacks(this.f53833g);
        ComponentCallbacks2C16267c componentCallbacks2C16267c = this.f53827a;
        synchronized (componentCallbacks2C16267c.f53764g) {
            if (!componentCallbacks2C16267c.f53764g.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            componentCallbacks2C16267c.f53764g.remove(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public C16277k mo9594p(String str) {
        return mo9595q().mo9586S(str);
    }

    /* JADX INFO: renamed from: q */
    public C16277k<File> mo9595q() {
        return mo9590c(File.class).mo9562a(f53826x);
    }

    /* JADX INFO: renamed from: r */
    public C16277k<Drawable> mo9596r(Integer num) {
        return mo9592l().mo9585R(num);
    }

    /* JADX INFO: renamed from: s */
    public C16277k<Drawable> mo9597s(String str) {
        return mo9592l().mo9587T(str);
    }

    /* JADX INFO: renamed from: t */
    public final synchronized void m20114t() {
        C7804k c7804k = this.f53830d;
        c7804k.f26658c = true;
        for (InterfaceC8484d interfaceC8484d : C18279l.m24292e(c7804k.f26656a)) {
            if (interfaceC8484d.isRunning()) {
                interfaceC8484d.pause();
                c7804k.f26657b.add(interfaceC8484d);
            }
        }
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f53830d + ", treeNode=" + this.f53831e + "}";
    }

    /* JADX INFO: renamed from: u */
    public final synchronized void m20115u() {
        C7804k c7804k = this.f53830d;
        c7804k.f26658c = false;
        for (InterfaceC8484d interfaceC8484d : C18279l.m24292e(c7804k.f26656a)) {
            if (!interfaceC8484d.mo10984a() && !interfaceC8484d.isRunning()) {
                interfaceC8484d.mo10993j();
            }
        }
        c7804k.f26657b.clear();
    }

    /* JADX INFO: renamed from: v */
    public synchronized void mo9598v(C8488h c8488h) {
        this.f53836k = c8488h.clone().mo9563b();
    }

    /* JADX INFO: renamed from: w */
    public final synchronized boolean m20116w(InterfaceC9950i<?> interfaceC9950i) {
        InterfaceC8484d request = interfaceC9950i.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f53830d.m10261a(request)) {
            return false;
        }
        this.f53832f.f26672a.remove(interfaceC9950i);
        interfaceC9950i.mo10996b(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC9945d<View, Object> {
        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: d */
        public final void mo9651d(Object obj) {
        }

        @Override // bd.InterfaceC9950i
        /* JADX INFO: renamed from: i */
        public final void mo11001i(Drawable drawable) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }
}
