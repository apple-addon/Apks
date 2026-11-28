package p867s5;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.apple.android.music.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p892u5.C23421a;

/* JADX INFO: renamed from: s5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23028a {

    /* JADX INFO: renamed from: d */
    public static volatile C23028a f76955d;

    /* JADX INFO: renamed from: e */
    public static final Object f76956e = new Object();

    /* JADX INFO: renamed from: c */
    public final Context f76959c;

    /* JADX INFO: renamed from: b */
    public final HashSet f76958b = new HashSet();

    /* JADX INFO: renamed from: a */
    public final HashMap f76957a = new HashMap();

    public C23028a(Context context) {
        this.f76959c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static C23028a m29357c(Context context) {
        if (f76955d == null) {
            synchronized (f76956e) {
                try {
                    if (f76955d == null) {
                        f76955d = new C23028a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f76955d;
    }

    /* JADX INFO: renamed from: a */
    public final void m29358a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f76959c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f76958b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC23029b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m29359b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e10) {
                throw new C23030c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m29359b(Class cls, HashSet hashSet) {
        Object objMo12116b;
        if (Trace.isEnabled()) {
            try {
                C23421a.m29714b(cls.getSimpleName());
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        HashMap map = this.f76957a;
        if (map.containsKey(cls)) {
            objMo12116b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC23029b interfaceC23029b = (InterfaceC23029b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                List<Class<? extends InterfaceC23029b<?>>> listMo12115a = interfaceC23029b.mo12115a();
                if (!listMo12115a.isEmpty()) {
                    for (Class<? extends InterfaceC23029b<?>> cls2 : listMo12115a) {
                        if (!map.containsKey(cls2)) {
                            m29359b(cls2, hashSet);
                        }
                    }
                }
                objMo12116b = interfaceC23029b.mo12116b(this.f76959c);
                hashSet.remove(cls);
                map.put(cls, objMo12116b);
            } catch (Throwable th3) {
                throw new C23030c(th3);
            }
        }
        Trace.endSection();
        return objMo12116b;
    }
}
