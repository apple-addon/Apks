package kg;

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
import ch.C10357a;
import com.apple.android.music.library3.librarypin.C13012j;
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
import ne.C20854l;
import ne.C20856m;
import p000A.C0001b;
import p108F.C1199a;
import p118F9.C1364j;
import p269Mg.InterfaceC3745c;
import p289Ng.C3995e;
import p331Pg.InterfaceC4662b;
import p454Vg.C7219a;
import p750le.ComponentCallbacks2C20354b;
import p835qg.EnumC22827p;
import p843r2.C22908i;
import pg.C21639a;
import pg.C21647i;
import pg.C21654p;
import se.C23192f;

/* JADX INFO: renamed from: kg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19945f {

    /* JADX INFO: renamed from: k */
    public static final Object f64508k = new Object();

    /* JADX INFO: renamed from: l */
    public static final C1199a f64509l = new C1199a();

    /* JADX INFO: renamed from: a */
    public final Context f64510a;

    /* JADX INFO: renamed from: b */
    public final String f64511b;

    /* JADX INFO: renamed from: c */
    public final C19946g f64512c;

    /* JADX INFO: renamed from: d */
    public final C21647i f64513d;

    /* JADX INFO: renamed from: g */
    public final C21654p<C7219a> f64516g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4662b<C3995e> f64517h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f64514e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f64515f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f64518i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList f64519j = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: kg.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26413a(boolean z10);
    }

    /* JADX INFO: renamed from: kg.f$b */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(14)
    public static class b implements ComponentCallbacks2C20354b.a {

        /* JADX INFO: renamed from: a */
        public static final AtomicReference<b> f64520a = new AtomicReference<>();

        @Override // p750le.ComponentCallbacks2C20354b.a
        /* JADX INFO: renamed from: a */
        public final void mo26421a(boolean z10) {
            synchronized (C19945f.f64508k) {
                try {
                    for (C19945f c19945f : new ArrayList(C19945f.f64509l.values())) {
                        if (c19945f.f64514e.get()) {
                            Iterator it = c19945f.f64518i.iterator();
                            while (it.hasNext()) {
                                ((a) it.next()).mo26413a(z10);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: kg.f$c */
    /* JADX INFO: compiled from: MusicApp */
    @TargetApi(24)
    public static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: b */
        public static final AtomicReference<c> f64521b = new AtomicReference<>();

        /* JADX INFO: renamed from: a */
        public final Context f64522a;

        public c(Context context) {
            this.f64522a = context;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            synchronized (C19945f.f64508k) {
                try {
                    Iterator it = ((C1199a.e) C19945f.f64509l.values()).iterator();
                    while (it.hasNext()) {
                        ((C19945f) it.next()).m26419e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f64522a.unregisterReceiver(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    public C19945f(final Context context, String str, C19946g c19946g) {
        ?? arrayList;
        this.f64510a = context;
        C20856m.m27424e(str);
        this.f64511b = str;
        this.f64512c = c19946g;
        C19940a c19940a = FirebaseInitProvider.f57079a;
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
            arrayList2.add(new InterfaceC4662b() { // from class: pg.c
                @Override // p331Pg.InterfaceC4662b
                public final Object get() {
                    String str4 = str3;
                    try {
                        Class<?> cls = Class.forName(str4);
                        if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                            return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                        }
                        throw new C21653o("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                    } catch (ClassNotFoundException unused2) {
                        return null;
                    } catch (IllegalAccessException e10) {
                        throw new C21653o(C1364j.m2297c("Could not instantiate ", str4, "."), e10);
                    } catch (InstantiationException e11) {
                        throw new C21653o(C1364j.m2297c("Could not instantiate ", str4, "."), e11);
                    } catch (NoSuchMethodException e12) {
                        throw new C21653o(C0001b.m5e("Could not instantiate ", str4), e12);
                    } catch (InvocationTargetException e13) {
                        throw new C21653o(C0001b.m5e("Could not instantiate ", str4), e13);
                    }
                }
            });
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        EnumC22827p enumC22827p = EnumC22827p.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
        arrayList3.add(new InterfaceC4662b() { // from class: pg.h
            @Override // p331Pg.InterfaceC4662b
            public final Object get() {
                return firebaseCommonRegistrar;
            }
        });
        final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
        arrayList3.add(new InterfaceC4662b() { // from class: pg.h
            @Override // p331Pg.InterfaceC4662b
            public final Object get() {
                return executorsRegistrar;
            }
        });
        arrayList4.add(C21639a.m28298c(context, Context.class, new Class[0]));
        arrayList4.add(C21639a.m28298c(this, C19945f.class, new Class[0]));
        arrayList4.add(C21639a.m28298c(c19946g, C19946g.class, new Class[0]));
        C10357a c10357a = new C10357a();
        if (C22908i.m29234a(context) && FirebaseInitProvider.f57080b.get()) {
            arrayList4.add(C21639a.m28298c(c19940a, AbstractC19947h.class, new Class[0]));
        }
        C21647i c21647i = new C21647i(enumC22827p, arrayList3, arrayList4, c10357a);
        this.f64513d = c21647i;
        Trace.endSection();
        this.f64516g = new C21654p<>(new InterfaceC4662b() { // from class: kg.d
            @Override // p331Pg.InterfaceC4662b
            public final Object get() {
                C19945f c19945f = this.f64505a;
                return new C7219a(context, c19945f.m26418d(), (InterfaceC3745c) c19945f.f64513d.mo28302a(InterfaceC3745c.class));
            }
        });
        this.f64517h = c21647i.mo28307f(C3995e.class);
        a aVar = new a() { // from class: kg.e
            @Override // kg.C19945f.a
            /* JADX INFO: renamed from: a */
            public final void mo26413a(boolean z10) {
                C19945f c19945f = this.f64507a;
                if (z10) {
                    c19945f.getClass();
                } else {
                    c19945f.f64517h.get().m6073c();
                }
            }
        };
        m26416a();
        if (this.f64514e.get() && ComponentCallbacks2C20354b.f66031e.f66032a.get()) {
            aVar.mo26413a(true);
        }
        this.f64518i.add(aVar);
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static C19945f m26414c() {
        C19945f c19945f;
        synchronized (f64508k) {
            try {
                c19945f = (C19945f) f64509l.get("[DEFAULT]");
                if (c19945f == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + C23192f.m29490a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                c19945f.f64517h.get().m6073c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c19945f;
    }

    /* JADX INFO: renamed from: f */
    public static C19945f m26415f(Context context, C19946g c19946g) {
        C19945f c19945f;
        AtomicReference<b> atomicReference = b.f64520a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference<b> atomicReference2 = b.f64520a;
            if (atomicReference2.get() == null) {
                b bVar = new b();
                do {
                    if (atomicReference2.compareAndSet(null, bVar)) {
                        ComponentCallbacks2C20354b.m26815a(application);
                        ComponentCallbacks2C20354b componentCallbacks2C20354b = ComponentCallbacks2C20354b.f66031e;
                        componentCallbacks2C20354b.getClass();
                        synchronized (componentCallbacks2C20354b) {
                            componentCallbacks2C20354b.f66034c.add(bVar);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f64508k) {
            C1199a c1199a = f64509l;
            C20856m.m27429j("FirebaseApp name [DEFAULT] already exists!", !c1199a.containsKey("[DEFAULT]"));
            C20856m.m27428i(context, "Application context cannot be null.");
            c19945f = new C19945f(context, "[DEFAULT]", c19946g);
            c1199a.put("[DEFAULT]", c19945f);
        }
        c19945f.m26419e();
        return c19945f;
    }

    /* JADX INFO: renamed from: a */
    public final void m26416a() {
        C20856m.m27429j("FirebaseApp was deleted", !this.f64515f.get());
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m26417b(Class<T> cls) {
        m26416a();
        return (T) this.f64513d.mo28302a(cls);
    }

    /* JADX INFO: renamed from: d */
    public final String m26418d() {
        StringBuilder sb2 = new StringBuilder();
        m26416a();
        sb2.append(C13012j.m16720e(this.f64511b.getBytes(Charset.defaultCharset())));
        sb2.append("+");
        m26416a();
        sb2.append(C13012j.m16720e(this.f64512c.f64524b.getBytes(Charset.defaultCharset())));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public final void m26419e() {
        HashMap map;
        if (!C22908i.m29234a(this.f64510a)) {
            m26416a();
            Context context = this.f64510a;
            AtomicReference<c> atomicReference = c.f64521b;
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
        m26416a();
        C21647i c21647i = this.f64513d;
        m26416a();
        boolean zEquals = "[DEFAULT]".equals(this.f64511b);
        AtomicReference<Boolean> atomicReference2 = c21647i.f70272f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference2.compareAndSet(null, boolValueOf)) {
            if (atomicReference2.get() != null) {
                this.f64517h.get().m6073c();
            }
        }
        synchronized (c21647i) {
            map = new HashMap(c21647i.f70267a);
        }
        c21647i.m28309h(map, zEquals);
        this.f64517h.get().m6073c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C19945f)) {
            return false;
        }
        C19945f c19945f = (C19945f) obj;
        c19945f.m26416a();
        return this.f64511b.equals(c19945f.f64511b);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26420g() {
        boolean z10;
        m26416a();
        C7219a c7219a = this.f64516g.get();
        synchronized (c7219a) {
            z10 = c7219a.f24559b;
        }
        return z10;
    }

    public final int hashCode() {
        return this.f64511b.hashCode();
    }

    public final String toString() {
        C20854l.a aVar = new C20854l.a(this);
        aVar.m27419a(this.f64511b, "name");
        aVar.m27419a(this.f64512c, "options");
        return aVar.toString();
    }
}
