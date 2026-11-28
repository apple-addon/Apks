package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2842o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C2842o f30735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2842o f30736c = new C2842o(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, AbstractC2849w.e<?, ?>> f30737a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Q f30738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f30739b;

        public a(int i10, Q q2) {
            this.f30738a = q2;
            this.f30739b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f30738a == aVar.f30738a && this.f30739b == aVar.f30739b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f30738a) * 65535) + this.f30739b;
        }
    }

    public C2842o() {
        this.f30737a = new HashMap();
    }

    public static C2842o a() {
        C2842o c2842o;
        c0 c0Var = c0.f30647c;
        C2842o c2842o2 = f30735b;
        if (c2842o2 != null) {
            return c2842o2;
        }
        synchronized (C2842o.class) {
            try {
                c2842o = f30735b;
                if (c2842o == null) {
                    Class<?> cls = C2841n.f30734a;
                    C2842o c2842o3 = null;
                    if (cls != null) {
                        try {
                            c2842o3 = (C2842o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c2842o = c2842o3 != null ? c2842o3 : f30736c;
                    f30735b = c2842o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2842o;
    }

    public C2842o(int i10) {
        this.f30737a = Collections.EMPTY_MAP;
    }
}
