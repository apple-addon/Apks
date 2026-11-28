package com.bumptech.glide;

import Xc.n;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class l implements ComponentCallbacks2, Xc.f {
    public static final p015ad.h l = new p015ad.h().f(Bitmap.class).n();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p015ad.h f52410x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.c f52411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f52412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Xc.d f52413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Xc.k f52414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xc.j f52415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f52416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f52417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Xc.a f52418h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList<p015ad.g<Object>> f52419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p015ad.h f52420k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            lVar.f52413c.c(lVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Xc.a.InterfaceC0277a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Xc.k f52422a;

        public c(Xc.k kVar) {
            this.f52422a = kVar;
        }

        @Override // Xc.a.InterfaceC0277a
        public final void a(boolean z10) {
            if (z10) {
                synchronized (l.this) {
                    Xc.k kVar = this.f52422a;
                    for (p015ad.d dVar : p103ed.l.e(kVar.f26303a)) {
                        if (!dVar.a() && !dVar.f()) {
                            dVar.clear();
                            if (kVar.f26305c) {
                                kVar.f26304b.add(dVar);
                            } else {
                                dVar.j();
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        new p015ad.h().f(Vc.c.class).n();
        f52410x = new p015ad.h().g(Kc.l.f10847b).v(g.LOW).A(true);
    }

    public l(com.bumptech.glide.c cVar, Xc.d dVar, Xc.j jVar, Context context) {
        p015ad.h hVar;
        Xc.k kVar = new Xc.k();
        Xc.c cVar2 = cVar.f52349f;
        this.f52416f = new n();
        a aVar = new a();
        this.f52417g = aVar;
        this.f52411a = cVar;
        this.f52413c = dVar;
        this.f52415e = jVar;
        this.f52414d = kVar;
        this.f52412b = context;
        Context applicationContext = context.getApplicationContext();
        c cVar3 = new c(kVar);
        cVar2.getClass();
        boolean z10 = p235l2.a.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        Xc.a bVar = z10 ? new Xc.b(applicationContext, cVar3) : new Xc.h();
        this.f52418h = bVar;
        synchronized (cVar.f52350g) {
            if (cVar.f52350g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            cVar.f52350g.add(this);
        }
        char[] cArr = p103ed.l.f57242a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            dVar.c(this);
        } else {
            p103ed.l.f().post(aVar);
        }
        dVar.c(bVar);
        this.f52419j = new CopyOnWriteArrayList<>(cVar.f52346c.f52371e);
        e eVar = cVar.f52346c;
        synchronized (eVar) {
            try {
                if (eVar.f52376j == null) {
                    eVar.f52370d.getClass();
                    p015ad.h hVar2 = new p015ad.h();
                    hVar2.f28989L = true;
                    eVar.f52376j = hVar2;
                }
                hVar = eVar.f52376j;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        v(hVar);
    }

    @Override // Xc.f
    public final synchronized void a() {
        this.f52416f.a();
        t();
    }

    public <ResourceType> k<ResourceType> c(Class<ResourceType> cls) {
        return new k<>(this.f52411a, this, cls, this.f52412b);
    }

    public k<Bitmap> j() {
        return c(Bitmap.class).a(l);
    }

    @Override // Xc.f
    public final synchronized void k() {
        u();
        this.f52416f.k();
    }

    public k<Drawable> l() {
        return c(Drawable.class);
    }

    public k<File> m() {
        k kVarC = c(File.class);
        if (p015ad.h.f29019W == null) {
            p015ad.h.f29019W = new p015ad.h().A(true).b();
        }
        return kVarC.a(p015ad.h.f29019W);
    }

    public final void n(p037bd.i<?> iVar) {
        if (iVar == null) {
            return;
        }
        boolean zW = w(iVar);
        p015ad.d request = iVar.getRequest();
        if (zW) {
            return;
        }
        com.bumptech.glide.c cVar = this.f52411a;
        synchronized (cVar.f52350g) {
            try {
                Iterator it = cVar.f52350g.iterator();
                while (it.hasNext()) {
                    if (((l) it.next()).w(iVar)) {
                        return;
                    }
                }
                if (request != null) {
                    iVar.b(null);
                    request.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized void o() {
        try {
            Iterator it = p103ed.l.e(this.f52416f.f26319a).iterator();
            while (it.hasNext()) {
                n((p037bd.i) it.next());
            }
            this.f52416f.f26319a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // Xc.f
    public final synchronized void onDestroy() {
        this.f52416f.onDestroy();
        o();
        Xc.k kVar = this.f52414d;
        Iterator it = p103ed.l.e(kVar.f26303a).iterator();
        while (it.hasNext()) {
            kVar.a((p015ad.d) it.next());
        }
        kVar.f26304b.clear();
        this.f52413c.d(this);
        this.f52413c.d(this.f52418h);
        p103ed.l.f().removeCallbacks(this.f52417g);
        com.bumptech.glide.c cVar = this.f52411a;
        synchronized (cVar.f52350g) {
            if (!cVar.f52350g.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            cVar.f52350g.remove(this);
        }
    }

    public k p(String str) {
        return q().S(str);
    }

    public k<File> q() {
        return c(File.class).a(f52410x);
    }

    public k<Drawable> r(Integer num) {
        return l().R(num);
    }

    public k<Drawable> s(String str) {
        return l().T(str);
    }

    public final synchronized void t() {
        Xc.k kVar = this.f52414d;
        kVar.f26305c = true;
        for (p015ad.d dVar : p103ed.l.e(kVar.f26303a)) {
            if (dVar.isRunning()) {
                dVar.pause();
                kVar.f26304b.add(dVar);
            }
        }
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f52414d + ", treeNode=" + this.f52415e + "}";
    }

    public final synchronized void u() {
        Xc.k kVar = this.f52414d;
        kVar.f26305c = false;
        for (p015ad.d dVar : p103ed.l.e(kVar.f26303a)) {
            if (!dVar.a() && !dVar.isRunning()) {
                dVar.j();
            }
        }
        kVar.f26304b.clear();
    }

    public synchronized void v(p015ad.h hVar) {
        this.f52420k = hVar.clone().b();
    }

    public final synchronized boolean w(p037bd.i<?> iVar) {
        p015ad.d request = iVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f52414d.a(request)) {
            return false;
        }
        this.f52416f.f26319a.remove(iVar);
        iVar.b(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p037bd.d<View, Object> {
        @Override // p037bd.i
        public final void d(Object obj) {
        }

        @Override // p037bd.i
        public final void i(Drawable drawable) {
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }
}
