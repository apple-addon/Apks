package p229kg;

import A.b;
import F.C1093a;
import F9.j;
import Mg.c;
import Ng.e;
import Vg.a;
import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p245le.ComponentCallbacks2C5397b;
import p283ne.C5537l;
import p283ne.C5538m;
import p326pg.i;
import p326pg.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f62892k = new Object();
    public static final C1093a l = new C1093a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f62893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f62895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f62896d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p<Vg.a> f62899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pg.b<e> f62900h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f62897e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f62898f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f62901i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f62902j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(boolean z10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(14)
    public static class b implements ComponentCallbacks2C5397b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final AtomicReference<b> f62903a = new AtomicReference<>();

        @Override // p245le.ComponentCallbacks2C5397b.a
        public final void a(boolean z10) {
            synchronized (f.f62892k) {
                try {
                    for (f fVar : new ArrayList(f.l.values())) {
                        if (fVar.f62897e.get()) {
                            Iterator it = fVar.f62901i.iterator();
                            while (it.hasNext()) {
                                ((a) it.next()).a(z10);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final AtomicReference<c> f62904b = new AtomicReference<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f62905a;

        public c(Context context) {
            this.f62905a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (f.f62892k) {
                try {
                    Iterator it = ((C1093a.e) f.l.values()).iterator();
                    while (it.hasNext()) {
                        ((f) it.next()).e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f62905a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    public f(final Context context, String str, g gVar) {
        ?? arrayList;
        this.f62893a = context;
        C5538m.e(str);
        this.f62894b = str;
        this.f62895c = gVar;
        p229kg.a aVar = FirebaseInitProvider.f55604a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Objects.toString(ComponentDiscoveryService.class);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        for (final String str3 : arrayList) {
            arrayList2.add(new Pg.b() { // from class: pg.c
                @Override // Pg.b
                public final Object get() {
                    String str4 = str3;
                    try {
                        Class<?> cls = Class.forName(str4);
                        if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                            return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                        throw new o("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                    } catch (ClassNotFoundException unused2) {
                        return null;
                    } catch (IllegalAccessException e10) {
                        throw new o(j.c("Could not instantiate ", str4, "."), e10);
                    } catch (InstantiationException e11) {
                        throw new o(j.c("Could not instantiate ", str4, "."), e11);
                    } catch (NoSuchMethodException e12) {
                        throw new o(b.e("Could not instantiate ", str4), e12);
                    } catch (InvocationTargetException e13) {
                        throw new o(b.e("Could not instantiate ", str4), e13);
                    }
                }
            });
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        p345qg.p pVar = p345qg.p.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
        arrayList3.add(new Pg.b() { // from class: pg.h
            @Override // Pg.b
            public final Object get() {
                return firebaseCommonRegistrar;
            }
        });
        final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
        arrayList3.add(new Pg.b() { // from class: pg.h
            @Override // Pg.b
            public final Object get() {
                return executorsRegistrar;
            }
        });
        arrayList4.add(p326pg.a.c(context, Context.class, new Class[0]));
        arrayList4.add(p326pg.a.c(this, f.class, new Class[0]));
        arrayList4.add(p326pg.a.c(gVar, g.class, new Class[0]));
        p063ch.a aVar2 = new p063ch.a();
        if (p352r2.i.a(context) && FirebaseInitProvider.f55605b.get()) {
            arrayList4.add(p326pg.a.c(aVar, h.class, new Class[0]));
        }
        i iVar = new i(pVar, arrayList3, arrayList4, aVar2);
        this.f62896d = iVar;
        Trace.endSection();
        this.f62899g = new p<>(new Pg.b() { // from class: kg.d
            @Override // Pg.b
            public final Object get() {
                f fVar = this.f62889a;
                return new a(context, fVar.d(), (c) fVar.f62896d.a(c.class));
            }
        });
        this.f62900h = iVar.f(e.class);
        a aVar3 = new a() { // from class: kg.e
            @Override // kg.f.a
            public final void a(boolean z10) {
                f fVar = this.f62891a;
                if (z10) {
                    fVar.getClass();
                } else {
                    fVar.f62900h.get().c();
                }
            }
        };
        a();
        if (this.f62897e.get() && ComponentCallbacks2C5397b.f64388e.f64389a.get()) {
            aVar3.a(true);
        }
        this.f62901i.add(aVar3);
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f c() {
        f fVar;
        synchronized (f62892k) {
            try {
                fVar = (f) l.get("[DEFAULT]");
                if (fVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + p384se.f.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                fVar.f62900h.get().c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public static f f(Context context, g gVar) {
        f fVar;
        AtomicReference<b> atomicReference = b.f62903a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<b> atomicReference2 = b.f62903a;
            if (atomicReference2.get() == null) {
                b bVar = new b();
                do {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        ComponentCallbacks2C5397b.a(application);
                        ComponentCallbacks2C5397b componentCallbacks2C5397b = ComponentCallbacks2C5397b.f64388e;
                        componentCallbacks2C5397b.getClass();
                        synchronized (componentCallbacks2C5397b) {
                            componentCallbacks2C5397b.f64391c.add(bVar);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f62892k) {
            C1093a c1093a = l;
            C5538m.j("FirebaseApp name [DEFAULT] already exists!", !c1093a.containsKey("[DEFAULT]"));
            C5538m.i(context, "Application context cannot be null.");
            fVar = new f(context, "[DEFAULT]", gVar);
            c1093a.put("[DEFAULT]", fVar);
        }
        fVar.e();
        return fVar;
    }

    public final void a() {
        C5538m.j("FirebaseApp was deleted", !this.f62898f.get());
    }

    public final <T> T b(Class<T> cls) {
        a();
        return (T) this.f62896d.a(cls);
    }

    public final String d() {
        StringBuilder sb2 = new StringBuilder();
        a();
        sb2.append(com.apple.android.music.library3.librarypin.j.e(this.f62894b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        a();
        sb2.append(com.apple.android.music.library3.librarypin.j.e(this.f62895c.f62907b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    public final void e() {
        HashMap map;
        if (!p352r2.i.a(this.f62893a)) {
            a();
            Context context = this.f62893a;
            AtomicReference<c> atomicReference = c.f62904b;
            if (atomicReference.get() == null) {
                c cVar = new c(context);
                while (!atomicReference.compareAndSet(null, cVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(cVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        a();
        i iVar = this.f62896d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.f62894b);
        AtomicReference<Boolean> atomicReference2 = iVar.f68581f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                this.f62900h.get().c();
            }
        }
        synchronized (iVar) {
            map = new HashMap(iVar.f68576a);
        }
        iVar.h(map, zEquals);
        this.f62900h.get().c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        fVar.a();
        return this.f62894b.equals(fVar.f62894b);
    }

    public final boolean g() {
        boolean z10;
        a();
        Vg.a aVar = this.f62899g.get();
        synchronized (aVar) {
            z10 = aVar.f24240b;
        }
        return z10;
    }

    public final int hashCode() {
        return this.f62894b.hashCode();
    }

    public final String toString() {
        C5537l.a aVar = new C5537l.a(this);
        aVar.a(this.f62894b, "name");
        aVar.a(this.f62895c, "options");
        return aVar.toString();
    }
}
