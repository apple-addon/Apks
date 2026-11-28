package Id;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Singleton
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f7608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f7609c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f7610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, String> f7611b = null;

        public a(Context context) {
            this.f7610a = context;
        }

        public final d a(String str) {
            Bundle bundle;
            Map<String, String> map;
            ServiceInfo serviceInfo;
            if (this.f7611b == null) {
                Context context = this.f7610a;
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
                this.f7611b = map;
            }
            String str4 = this.f7611b.get(str);
            if (str4 == null) {
                return null;
            }
            try {
                return (d) Class.forName(str4).asSubclass(d.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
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
    public k(Context context, i iVar) {
        a aVar = new a(context);
        this.f7609c = new HashMap();
        this.f7607a = aVar;
        this.f7608b = iVar;
    }

    @Override // Id.e
    public final synchronized m v(String str) {
        if (this.f7609c.containsKey(str)) {
            return (m) this.f7609c.get(str);
        }
        d dVarA = this.f7607a.a(str);
        if (dVarA == null) {
            return null;
        }
        i iVar = this.f7608b;
        m mVarCreate = dVarA.create(new c(iVar.f7603a, iVar.f7604b, iVar.f7605c, str));
        this.f7609c.put(str, mVarCreate);
        return mVarCreate;
    }
}
