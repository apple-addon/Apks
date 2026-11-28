package androidx.window.layout.adapter.sidecar;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.window.layout.adapter.sidecar.SidecarCompat;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import bi.C10085x;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p114F5.C1289k;
import p135G5.C1558n;
import p197J5.C2828e;
import p197J5.C2830g;
import p742l2.InterfaceC20118b;
import p922w2.InterfaceC24286a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SidecarCompat {

    /* JADX INFO: renamed from: a */
    public final SidecarInterface f34539a;

    /* JADX INFO: renamed from: b */
    public final C2828e f34540b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f34541c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f34542d;

    /* JADX INFO: renamed from: e */
    public C9546b f34543e;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m26487d2 = {"Landroidx/window/layout/adapter/sidecar/SidecarCompat$TranslatingCallback;", "Landroidx/window/sidecar/SidecarInterface$SidecarCallback;", "Landroidx/window/sidecar/SidecarDeviceState;", "newDeviceState", "", "onDeviceStateChanged", "(Landroidx/window/sidecar/SidecarDeviceState;)V", "Landroid/os/IBinder;", "windowToken", "Landroidx/window/sidecar/SidecarWindowLayoutInfo;", "newLayout", "onWindowLayoutChanged", "(Landroid/os/IBinder;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)V", "window_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public final class TranslatingCallback implements SidecarInterface.SidecarCallback {
        public TranslatingCallback() {
        }

        public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
            SidecarInterface sidecarInterface;
            Window window;
            WindowManager.LayoutParams attributes;
            C19981l.m26525g(newDeviceState, "newDeviceState");
            Collection<Activity> collectionValues = SidecarCompat.this.f34541c.values();
            SidecarCompat sidecarCompat = SidecarCompat.this;
            for (Activity activity : collectionValues) {
                SidecarWindowLayoutInfo windowLayoutInfo = null;
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (iBinder != null && (sidecarInterface = sidecarCompat.f34539a) != null) {
                    windowLayoutInfo = sidecarInterface.getWindowLayoutInfo(iBinder);
                }
                C9546b c9546b = sidecarCompat.f34543e;
                if (c9546b != null) {
                    c9546b.m13923a(activity, sidecarCompat.f34540b.m4676c(windowLayoutInfo, newDeviceState));
                }
            }
        }

        public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
            SidecarDeviceState sidecarDeviceState;
            C19981l.m26525g(windowToken, "windowToken");
            C19981l.m26525g(newLayout, "newLayout");
            Activity activity = (Activity) SidecarCompat.this.f34541c.get(windowToken);
            if (activity == null) {
                return;
            }
            SidecarCompat sidecarCompat = SidecarCompat.this;
            C2828e c2828e = sidecarCompat.f34540b;
            SidecarInterface sidecarInterface = sidecarCompat.f34539a;
            if (sidecarInterface == null || (sidecarDeviceState = sidecarInterface.getDeviceState()) == null) {
                sidecarDeviceState = new SidecarDeviceState();
            }
            C1558n c1558nM4676c = c2828e.m4676c(newLayout, sidecarDeviceState);
            C9546b c9546b = SidecarCompat.this.f34543e;
            if (c9546b != null) {
                c9546b.m13923a(activity, c1558nM4676c);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.SidecarCompat$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9545a {
        /* JADX INFO: renamed from: a */
        public static SidecarInterface m13921a(Context context) {
            return SidecarProvider.getSidecarImpl(context.getApplicationContext());
        }

        /* JADX INFO: renamed from: b */
        public static C1289k m13922b() {
            try {
                String apiVersion = SidecarProvider.getApiVersion();
                if (TextUtils.isEmpty(apiVersion)) {
                    return null;
                }
                C1289k c1289k = C1289k.f3915f;
                return C1289k.a.m2246a(apiVersion);
            } catch (NoClassDefFoundError | UnsupportedOperationException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.SidecarCompat$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9546b {

        /* JADX INFO: renamed from: a */
        public final C2830g.a f34545a;

        /* JADX INFO: renamed from: b */
        public final ReentrantLock f34546b = new ReentrantLock();

        /* JADX INFO: renamed from: c */
        public final WeakHashMap<Activity, C1558n> f34547c = new WeakHashMap<>();

        public C9546b(C2830g.a aVar) {
            this.f34545a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m13923a(Activity activity, C1558n c1558n) {
            C19981l.m26525g(activity, "activity");
            ReentrantLock reentrantLock = this.f34546b;
            reentrantLock.lock();
            WeakHashMap<Activity, C1558n> weakHashMap = this.f34547c;
            try {
                if (c1558n.equals(weakHashMap.get(activity))) {
                    reentrantLock.unlock();
                    return;
                }
                weakHashMap.put(activity, c1558n);
                reentrantLock.unlock();
                Iterator<C2830g.b> it = C2830g.this.f9276b.iterator();
                C19981l.m26524f(it, "iterator(...)");
                while (it.hasNext()) {
                    C2830g.b next = it.next();
                    if (next.f9278a.equals(activity)) {
                        next.f9280c = c1558n;
                        next.f9279b.accept(c1558n);
                    }
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.SidecarCompat$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnAttachStateChangeListenerC9547c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final SidecarCompat f34548a;

        /* JADX INFO: renamed from: b */
        public final WeakReference<Activity> f34549b;

        public ViewOnAttachStateChangeListenerC9547c(SidecarCompat sidecarCompat, Activity activity) {
            C19981l.m26525g(sidecarCompat, "sidecarCompat");
            this.f34548a = sidecarCompat;
            this.f34549b = new WeakReference<>(activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            Window window;
            WindowManager.LayoutParams attributes;
            C19981l.m26525g(view, "view");
            view.removeOnAttachStateChangeListener(this);
            Activity activity = this.f34549b.get();
            IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
            if (activity == null || iBinder == null) {
                return;
            }
            this.f34548a.m13918c(iBinder, activity);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            C19981l.m26525g(view, "view");
        }
    }

    public SidecarCompat(Context context) {
        SidecarInterface sidecarInterfaceM13921a = C9545a.m13921a(context);
        C2828e c2828e = new C2828e(0);
        this.f34539a = sidecarInterfaceM13921a;
        this.f34540b = c2828e;
        this.f34541c = new LinkedHashMap();
        this.f34542d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final C1558n m13916a(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return new C1558n(C10085x.f36819a);
        }
        SidecarInterface sidecarInterface = this.f34539a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinder) : null;
        SidecarInterface sidecarInterface2 = this.f34539a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f34540b.m4676c(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m13917b(Activity activity) {
        SidecarInterface sidecarInterface;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f34539a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinder);
        }
        LinkedHashMap linkedHashMap = this.f34542d;
        InterfaceC24286a<Configuration> interfaceC24286a = (InterfaceC24286a) linkedHashMap.get(activity);
        if (interfaceC24286a != null) {
            if (activity instanceof InterfaceC20118b) {
                ((InterfaceC20118b) activity).mo12340a(interfaceC24286a);
            }
            linkedHashMap.remove(activity);
        }
        C9546b c9546b = this.f34543e;
        if (c9546b != null) {
            ReentrantLock reentrantLock = c9546b.f34546b;
            reentrantLock.lock();
            try {
                c9546b.f34547c.put(activity, null);
                Unit unit = Unit.f64582a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        LinkedHashMap linkedHashMap2 = this.f34541c;
        boolean z10 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinder);
        if (!z10 || (sidecarInterface = this.f34539a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m13918c(IBinder iBinder, final Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f34541c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f34539a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f34539a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C9546b c9546b = this.f34543e;
        if (c9546b != null) {
            c9546b.m13923a(activity, m13916a(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f34542d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof InterfaceC20118b)) {
            InterfaceC24286a<Configuration> interfaceC24286a = new InterfaceC24286a() { // from class: J5.f
                @Override // p922w2.InterfaceC24286a
                public final void accept(Object obj) {
                    SidecarCompat sidecarCompat = this.f9271a;
                    SidecarCompat.C9546b c9546b2 = sidecarCompat.f34543e;
                    if (c9546b2 != null) {
                        Activity activity2 = activity;
                        c9546b2.m13923a(activity2, sidecarCompat.m13916a(activity2));
                    }
                }
            };
            linkedHashMap2.put(activity, interfaceC24286a);
            ((InterfaceC20118b) activity).mo12339F(interfaceC24286a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13919d(C2830g.a aVar) {
        this.f34543e = new C9546b(aVar);
        SidecarInterface sidecarInterface = this.f34539a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f34540b, new TranslatingCallback()));
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: e */
    public final boolean m13920e() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f34539a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!C19981l.m26521c(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f34539a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f34539a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f34539a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!C19981l.m26521c(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f34539a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!C19981l.m26521c(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f34539a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!C19981l.m26521c(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", new Class[0]).invoke(sidecarDeviceState, new Object[0]);
                C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            C19981l.m26524f(rect, "getRect(...)");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", new Class[0]).invoke(sidecarWindowLayoutInfo, new Object[0]);
                C19981l.m26523e(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (!arrayList.equals((List) objInvoke2)) {
                    throw new Exception("Invalid display feature getter/setter");
                }
            }
            return true;
        } catch (Throwable unused3) {
            return false;
        }
    }
}
