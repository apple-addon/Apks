package p184Id;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: renamed from: Id.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class C2379k implements InterfaceC2373e {

    /* JADX INFO: renamed from: a */
    public final a f7688a;

    /* JADX INFO: renamed from: b */
    public final C2377i f7689b;

    /* JADX INFO: renamed from: c */
    public final HashMap f7690c;

    /* JADX INFO: renamed from: Id.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Context f7691a;

        /* JADX INFO: renamed from: b */
        public Map<String, String> f7692b = null;

        public a(Context context) {
            this.f7691a = context;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2372d m3745a(String str) {
            Bundle bundle;
            Map<String, String> map;
            ServiceInfo serviceInfo;
            if (this.f7692b == null) {
                Context context = this.f7691a;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (bundle == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        if ((obj instanceof String) && str2.startsWith("backend:")) {
                            for (String str3 : ((String) obj).split(",", -1)) {
                                String strTrim = str3.trim();
                                if (!strTrim.isEmpty()) {
                                    map2.put(strTrim, str2.substring(8));
                                }
                            }
                        }
                    }
                    map = map2;
                }
                this.f7692b = map;
            }
            String str4 = this.f7692b.get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (InterfaceC2372d) Class.forName(str4).asSubclass(InterfaceC2372d.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException unused2) {
                StringBuilder sb2 = new StringBuilder("Class ");
                sb2.append(str4);
                sb2.append(" is not found.");
                return null;
            } catch (IllegalAccessException unused3) {
                StringBuilder sb3 = new StringBuilder("Could not instantiate ");
                sb3.append(str4);
                sb3.append(".");
                return null;
            } catch (InstantiationException unused4) {
                StringBuilder sb4 = new StringBuilder("Could not instantiate ");
                sb4.append(str4);
                sb4.append(".");
                return null;
            } catch (NoSuchMethodException unused5) {
                "Could not instantiate ".concat(str4);
                return null;
            } catch (InvocationTargetException unused6) {
                "Could not instantiate ".concat(str4);
                return null;
            }
        }
    }

    @Inject
    public C2379k(Context context, C2377i c2377i) {
        a aVar = new a(context);
        this.f7690c = new HashMap();
        this.f7688a = aVar;
        this.f7689b = c2377i;
    }

    @Override // p184Id.InterfaceC2373e
    /* JADX INFO: renamed from: v */
    public final synchronized InterfaceC2381m mo3744v(String str) {
        if (this.f7690c.containsKey(str)) {
            return (InterfaceC2381m) this.f7690c.get(str);
        }
        InterfaceC2372d interfaceC2372dM3745a = this.f7688a.m3745a(str);
        if (interfaceC2372dM3745a == null) {
            return null;
        }
        C2377i c2377i = this.f7689b;
        InterfaceC2381m interfaceC2381mCreate = interfaceC2372dM3745a.create(new C2371c(c2377i.f7684a, c2377i.f7685b, c2377i.f7686c, str));
        this.f7690c.put(str, interfaceC2381mCreate);
        return interfaceC2381mCreate;
    }
}
