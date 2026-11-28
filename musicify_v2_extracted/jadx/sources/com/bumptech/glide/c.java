package com.bumptech.glide;

import E1.C1059s;
import Ei.C;
import F.C1093a;
import P0.o;
import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile c f52342h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f52343j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f52344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mc.d f52345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f52346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lc.g f52347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xc.i f52348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xc.c f52349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f52350g = new ArrayList();

    public c(Context context, Kc.m mVar, Mc.d dVar, Lc.b bVar, Lc.g gVar, Xc.i iVar, Xc.c cVar, int i10, d.a aVar, C1093a c1093a, List list, List list2, Yc.a aVar2, f fVar) {
        this.f52344a = bVar;
        this.f52347d = gVar;
        this.f52345b = dVar;
        this.f52348e = iVar;
        this.f52349f = cVar;
        this.f52346c = new e(context, gVar, new i(this, list2, aVar2), new C1059s(), aVar, c1093a, list, mVar, fVar, i10);
    }

    public static c a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f52342h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                Log.isLoggable("Glide", 5);
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            } catch (InvocationTargetException e13) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e13);
            }
            synchronized (c.class) {
                if (f52342h == null) {
                    if (f52343j) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f52343j = true;
                    try {
                        c(context, generatedAppGlideModule);
                        f52343j = false;
                    } catch (Throwable th2) {
                        f52343j = false;
                        throw th2;
                    }
                }
            }
        }
        return f52342h;
    }

    public static Xc.i b(Context context) {
        o.h(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).f52348e;
    }

    public static void c(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List list;
        d dVar = new d();
        Context applicationContext = context.getApplicationContext();
        List list2 = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            Log.isLoggable("ManifestParser", 3);
            ArrayList arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo == null || applicationInfo.metaData == null) {
                    Log.isLoggable("ManifestParser", 3);
                } else {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Objects.toString(applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(Yc.d.a(str));
                            Log.isLoggable("ManifestParser", 3);
                        }
                    }
                    Log.isLoggable("ManifestParser", 3);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("ManifestParser", 6);
            }
            list = arrayList;
        } else {
            list = list2;
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Yc.b bVar = (Yc.b) it.next();
                if (setD.contains(bVar.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        bVar.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((Yc.b) it2.next()).getClass().toString();
            }
        }
        dVar.f52363n = generatedAppGlideModule != null ? generatedAppGlideModule.e() : null;
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((Yc.b) it3.next()).getClass();
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, dVar);
        }
        if (dVar.f52357g == null) {
            Nc.a.ThreadFactoryC0129a threadFactoryC0129a = new Nc.a.ThreadFactoryC0129a();
            if (Nc.a.f13372c == 0) {
                Nc.a.f13372c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i10 = Nc.a.f13372c;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            dVar.f52357g = new Nc.a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new Nc.a.b(threadFactoryC0129a, "source", false)));
        }
        if (dVar.f52358h == null) {
            int i11 = Nc.a.f13372c;
            Nc.a.ThreadFactoryC0129a threadFactoryC0129a2 = new Nc.a.ThreadFactoryC0129a();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            dVar.f52358h = new Nc.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new Nc.a.b(threadFactoryC0129a2, "disk-cache", true)));
        }
        if (dVar.f52364o == null) {
            if (Nc.a.f13372c == 0) {
                Nc.a.f13372c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i12 = Nc.a.f13372c >= 4 ? 2 : 1;
            Nc.a.ThreadFactoryC0129a threadFactoryC0129a3 = new Nc.a.ThreadFactoryC0129a();
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            dVar.f52364o = new Nc.a(new ThreadPoolExecutor(i12, i12, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new Nc.a.b(threadFactoryC0129a3, "animation", true)));
        }
        if (dVar.f52360j == null) {
            dVar.f52360j = new Mc.e(new Mc.e.a(applicationContext));
        }
        if (dVar.f52361k == null) {
            dVar.f52361k = new Xc.c();
        }
        if (dVar.f52354d == null) {
            int i13 = dVar.f52360j.f12426a;
            if (i13 > 0) {
                dVar.f52354d = new Lc.h(i13);
            } else {
                dVar.f52354d = new Lc.c();
            }
        }
        if (dVar.f52355e == null) {
            dVar.f52355e = new Lc.g(dVar.f52360j.f12428c);
        }
        if (dVar.f52356f == null) {
            dVar.f52356f = new Mc.d(dVar.f52360j.f12427b);
        }
        if (dVar.f52359i == null) {
            dVar.f52359i = new D5.j(new C(applicationContext, 1));
        }
        if (dVar.f52353c == null) {
            dVar.f52353c = new Kc.m(dVar.f52356f, dVar.f52359i, dVar.f52358h, dVar.f52357g, Nc.a.a(), dVar.f52364o);
        }
        List<p015ad.g<Object>> list3 = dVar.f52365p;
        if (list3 == null) {
            dVar.f52365p = Collections.EMPTY_LIST;
        } else {
            dVar.f52365p = Collections.unmodifiableList(list3);
        }
        f.a aVar = dVar.f52352b;
        aVar.getClass();
        c cVar = new c(applicationContext, dVar.f52353c, dVar.f52356f, dVar.f52354d, dVar.f52355e, new Xc.i(dVar.f52363n), dVar.f52361k, dVar.l, dVar.f52362m, dVar.f52351a, dVar.f52365p, list, generatedAppGlideModule, new f(aVar));
        applicationContext.registerComponentCallbacks(cVar);
        f52342h = cVar;
    }

    public static l d(Context context) {
        return b(context).c(context);
    }

    public static l e(View view) {
        Xc.i iVarB = b(view.getContext());
        iVarB.getClass();
        char[] cArr = p103ed.l.f57242a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return iVarB.c(view.getContext().getApplicationContext());
        }
        o.h(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityA = Xc.i.a(view.getContext());
        if (activityA == null) {
            return iVarB.c(view.getContext().getApplicationContext());
        }
        if (!(activityA instanceof ActivityC2871t)) {
            return iVarB.c(view.getContext().getApplicationContext());
        }
        ActivityC2871t activityC2871t = (ActivityC2871t) activityA;
        C1093a<View, ComponentCallbacksC2867o> c1093a = iVarB.f26300c;
        c1093a.clear();
        Xc.i.b(activityC2871t.M().f30883c.f(), c1093a);
        View viewFindViewById = activityC2871t.findViewById(R.id.content);
        ComponentCallbacksC2867o componentCallbacksC2867o = null;
        while (!view.equals(viewFindViewById) && (componentCallbacksC2867o = c1093a.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        c1093a.clear();
        if (componentCallbacksC2867o == null) {
            return iVarB.d(activityC2871t);
        }
        o.h(componentCallbacksC2867o.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return iVarB.c(componentCallbacksC2867o.getContext().getApplicationContext());
        }
        if (componentCallbacksC2867o.getActivity() != null) {
            componentCallbacksC2867o.getActivity();
            iVarB.f26301d.getClass();
        }
        G childFragmentManager = componentCallbacksC2867o.getChildFragmentManager();
        Context context = componentCallbacksC2867o.getContext();
        return iVarB.f26302e.a(context, a(context.getApplicationContext()), componentCallbacksC2867o.getLifecycle(), childFragmentManager, componentCallbacksC2867o.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        p103ed.l.a();
        this.f52345b.e(0L);
        this.f52344a.d();
        this.f52347d.a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        long j10;
        p103ed.l.a();
        synchronized (this.f52350g) {
            try {
                Iterator it = this.f52350g.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Mc.d dVar = this.f52345b;
        dVar.getClass();
        if (i10 >= 40) {
            dVar.e(0L);
        } else if (i10 >= 20 || i10 == 15) {
            synchronized (dVar) {
                j10 = dVar.f57234b;
            }
            dVar.e(j10 / 2);
        }
        this.f52344a.a(i10);
        Lc.g gVar = this.f52347d;
        synchronized (gVar) {
            try {
                if (i10 >= 40) {
                    gVar.a();
                } else if (i10 >= 20 || i10 == 15) {
                    gVar.c(gVar.f11670e / 2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
