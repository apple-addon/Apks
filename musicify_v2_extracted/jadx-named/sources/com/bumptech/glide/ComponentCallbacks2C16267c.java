package com.bumptech.glide;

import ad.InterfaceC8487g;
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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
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
import p071D5.C0793j;
import p089E1.C0984s;
import p106Ei.C1107C;
import p108F.C1199a;
import p225Kc.C3272m;
import p245Lc.C3494c;
import p245Lc.C3498g;
import p245Lc.C3499h;
import p245Lc.InterfaceC3493b;
import p265Mc.C3697d;
import p265Mc.C3698e;
import p285Nc.ExecutorServiceC3970a;
import p315P0.C4569o;
import p489Xc.C7796c;
import p489Xc.C7802i;
import p509Yc.AbstractC7977a;
import p509Yc.C7980d;
import p509Yc.InterfaceC7978b;
import p622ed.C18279l;

/* JADX INFO: renamed from: com.bumptech.glide.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C16267c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h */
    public static volatile ComponentCallbacks2C16267c f53756h;

    /* JADX INFO: renamed from: j */
    public static volatile boolean f53757j;

    /* JADX INFO: renamed from: a */
    public final InterfaceC3493b f53758a;

    /* JADX INFO: renamed from: b */
    public final C3697d f53759b;

    /* JADX INFO: renamed from: c */
    public final C16269e f53760c;

    /* JADX INFO: renamed from: d */
    public final C3498g f53761d;

    /* JADX INFO: renamed from: e */
    public final C7802i f53762e;

    /* JADX INFO: renamed from: f */
    public final C7796c f53763f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f53764g = new ArrayList();

    public ComponentCallbacks2C16267c(Context context, C3272m c3272m, C3697d c3697d, InterfaceC3493b interfaceC3493b, C3498g c3498g, C7802i c7802i, C7796c c7796c, int i10, C16268d.a aVar, C1199a c1199a, List list, List list2, AbstractC7977a abstractC7977a, C16270f c16270f) {
        this.f53758a = interfaceC3493b;
        this.f53761d = c3498g;
        this.f53759b = c3697d;
        this.f53762e = c7802i;
        this.f53763f = c7796c;
        this.f53760c = new C16269e(context, c3498g, new C16273i(this, list2, abstractC7977a), new C0984s(), aVar, c1199a, list, c3272m, c16270f, i10);
    }

    /* JADX INFO: renamed from: a */
    public static ComponentCallbacks2C16267c m20091a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f53756h == null) {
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
            synchronized (ComponentCallbacks2C16267c.class) {
                if (f53756h == null) {
                    if (f53757j) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f53757j = true;
                    try {
                        m20093c(context, generatedAppGlideModule);
                        f53757j = false;
                    } catch (Throwable th2) {
                        f53757j = false;
                        throw th2;
                    }
                }
            }
        }
        return f53756h;
    }

    /* JADX INFO: renamed from: b */
    public static C7802i m20092b(Context context) {
        C4569o.m6867h(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return m20091a(context).f53762e;
    }

    /* JADX INFO: renamed from: c */
    public static void m20093c(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List list;
        C16268d c16268d = new C16268d();
        Context applicationContext = context.getApplicationContext();
        List list2 = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || generatedAppGlideModule.mo10423c()) {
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
                            arrayList.add(C7980d.m10426a(str));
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
        if (generatedAppGlideModule != null && !generatedAppGlideModule.mo20089d().isEmpty()) {
            Set<Class<?>> setMo20089d = generatedAppGlideModule.mo20089d();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC7978b interfaceC7978b = (InterfaceC7978b) it.next();
                if (setMo20089d.contains(interfaceC7978b.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        interfaceC7978b.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC7978b) it2.next()).getClass().toString();
            }
        }
        c16268d.f53778n = generatedAppGlideModule != null ? generatedAppGlideModule.mo20090e() : null;
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((InterfaceC7978b) it3.next()).getClass();
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.mo10422b(applicationContext, c16268d);
        }
        if (c16268d.f53771g == null) {
            ExecutorServiceC3970a.a aVar = new ExecutorServiceC3970a.a();
            if (ExecutorServiceC3970a.f13542c == 0) {
                ExecutorServiceC3970a.f13542c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i10 = ExecutorServiceC3970a.f13542c;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            c16268d.f53771g = new ExecutorServiceC3970a(new ThreadPoolExecutor(i10, i10, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ExecutorServiceC3970a.b(aVar, "source", false)));
        }
        if (c16268d.f53772h == null) {
            int i11 = ExecutorServiceC3970a.f13542c;
            ExecutorServiceC3970a.a aVar2 = new ExecutorServiceC3970a.a();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            c16268d.f53772h = new ExecutorServiceC3970a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ExecutorServiceC3970a.b(aVar2, "disk-cache", true)));
        }
        if (c16268d.f53779o == null) {
            if (ExecutorServiceC3970a.f13542c == 0) {
                ExecutorServiceC3970a.f13542c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i12 = ExecutorServiceC3970a.f13542c >= 4 ? 2 : 1;
            ExecutorServiceC3970a.a aVar3 = new ExecutorServiceC3970a.a();
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            c16268d.f53779o = new ExecutorServiceC3970a(new ThreadPoolExecutor(i12, i12, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new ExecutorServiceC3970a.b(aVar3, "animation", true)));
        }
        if (c16268d.f53774j == null) {
            c16268d.f53774j = new C3698e(new C3698e.a(applicationContext));
        }
        if (c16268d.f53775k == null) {
            c16268d.f53775k = new C7796c();
        }
        if (c16268d.f53768d == null) {
            int i13 = c16268d.f53774j.f12578a;
            if (i13 > 0) {
                c16268d.f53768d = new C3499h(i13);
            } else {
                c16268d.f53768d = new C3494c();
            }
        }
        if (c16268d.f53769e == null) {
            c16268d.f53769e = new C3498g(c16268d.f53774j.f12580c);
        }
        if (c16268d.f53770f == null) {
            c16268d.f53770f = new C3697d(c16268d.f53774j.f12579b);
        }
        if (c16268d.f53773i == null) {
            c16268d.f53773i = new C0793j(new C1107C(applicationContext, 1));
        }
        if (c16268d.f53767c == null) {
            c16268d.f53767c = new C3272m(c16268d.f53770f, c16268d.f53773i, c16268d.f53772h, c16268d.f53771g, ExecutorServiceC3970a.m6059a(), c16268d.f53779o);
        }
        List<InterfaceC8487g<Object>> list3 = c16268d.f53780p;
        if (list3 == null) {
            c16268d.f53780p = Collections.EMPTY_LIST;
        } else {
            c16268d.f53780p = Collections.unmodifiableList(list3);
        }
        C16270f.a aVar4 = c16268d.f53766b;
        aVar4.getClass();
        ComponentCallbacks2C16267c componentCallbacks2C16267c = new ComponentCallbacks2C16267c(applicationContext, c16268d.f53767c, c16268d.f53770f, c16268d.f53768d, c16268d.f53769e, new C7802i(c16268d.f53778n), c16268d.f53775k, c16268d.f53776l, c16268d.f53777m, c16268d.f53765a, c16268d.f53780p, list, generatedAppGlideModule, new C16270f(aVar4));
        applicationContext.registerComponentCallbacks(componentCallbacks2C16267c);
        f53756h = componentCallbacks2C16267c;
    }

    /* JADX INFO: renamed from: d */
    public static ComponentCallbacks2C16278l m20094d(Context context) {
        return m20092b(context).m10258c(context);
    }

    /* JADX INFO: renamed from: e */
    public static ComponentCallbacks2C16278l m20095e(View view) {
        C7802i c7802iM20092b = m20092b(view.getContext());
        c7802iM20092b.getClass();
        char[] cArr = C18279l.f58759a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return c7802iM20092b.m10258c(view.getContext().getApplicationContext());
        }
        C4569o.m6867h(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityM10256a = C7802i.m10256a(view.getContext());
        if (activityM10256a == null) {
            return c7802iM20092b.m10258c(view.getContext().getApplicationContext());
        }
        if (!(activityM10256a instanceof ActivityC9033t)) {
            return c7802iM20092b.m10258c(view.getContext().getApplicationContext());
        }
        ActivityC9033t activityC9033t = (ActivityC9033t) activityM10256a;
        C1199a<View, ComponentCallbacksC9028o> c1199a = c7802iM20092b.f26653c;
        c1199a.clear();
        C7802i.m10257b(activityC9033t.m12337M().f31340c.m12262f(), c1199a);
        View viewFindViewById = activityC9033t.findViewById(R.id.content);
        ComponentCallbacksC9028o componentCallbacksC9028o = null;
        while (!view.equals(viewFindViewById) && (componentCallbacksC9028o = c1199a.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        c1199a.clear();
        if (componentCallbacksC9028o == null) {
            return c7802iM20092b.m10259d(activityC9033t);
        }
        C4569o.m6867h(componentCallbacksC9028o.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return c7802iM20092b.m10258c(componentCallbacksC9028o.getContext().getApplicationContext());
        }
        if (componentCallbacksC9028o.getActivity() != null) {
            componentCallbacksC9028o.getActivity();
            c7802iM20092b.f26654d.getClass();
        }
        AbstractC8989G childFragmentManager = componentCallbacksC9028o.getChildFragmentManager();
        Context context = componentCallbacksC9028o.getContext();
        return c7802iM20092b.f26655e.m10255a(context, m20091a(context.getApplicationContext()), componentCallbacksC9028o.getLifecycle(), childFragmentManager, componentCallbacksC9028o.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C18279l.m24288a();
        this.f53759b.m24285e(0L);
        this.f53758a.mo5417d();
        this.f53761d.m5422a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        long j10;
        C18279l.m24288a();
        synchronized (this.f53764g) {
            try {
                Iterator it = this.f53764g.iterator();
                while (it.hasNext()) {
                    ((ComponentCallbacks2C16278l) it.next()).getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3697d c3697d = this.f53759b;
        c3697d.getClass();
        if (i10 >= 40) {
            c3697d.m24285e(0L);
        } else if (i10 >= 20 || i10 == 15) {
            synchronized (c3697d) {
                j10 = c3697d.f58751b;
            }
            c3697d.m24285e(j10 / 2);
        }
        this.f53758a.mo5414a(i10);
        C3498g c3498g = this.f53761d;
        synchronized (c3498g) {
            try {
                if (i10 >= 40) {
                    c3498g.m5422a();
                } else if (i10 >= 20 || i10 == 15) {
                    c3498g.m5424c(c3498g.f11805e / 2);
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
