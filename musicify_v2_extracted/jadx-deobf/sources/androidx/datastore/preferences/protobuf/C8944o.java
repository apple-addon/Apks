package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8944o {

    /* JADX INFO: renamed from: b */
    public static volatile C8944o f31191b;

    /* JADX INFO: renamed from: c */
    public static final C8944o f31192c = new C8944o(0);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC8957w.e<?, ?>> f31193a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8907Q f31194a;

        /* JADX INFO: renamed from: b */
        public final int f31195b;

        public a(int i10, InterfaceC8907Q interfaceC8907Q) {
            this.f31194a = interfaceC8907Q;
            this.f31195b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31194a == aVar.f31194a && this.f31195b == aVar.f31195b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f31194a) * 65535) + this.f31195b;
        }
    }

    public C8944o() {
        this.f31193a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C8944o m12003a() {
        C8944o c8944o;
        C8921c0 c8921c0 = C8921c0.f31102c;
        C8944o c8944o2 = f31191b;
        if (c8944o2 != null) {
            return c8944o2;
        }
        synchronized (C8944o.class) {
            try {
                c8944o = f31191b;
                if (c8944o == null) {
                    Class<?> cls = C8942n.f31190a;
                    C8944o c8944o3 = null;
                    if (cls != null) {
                        try {
                            c8944o3 = (C8944o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c8944o = c8944o3 != null ? c8944o3 : f31192c;
                    f31191b = c8944o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8944o;
    }

    public C8944o(int i10) {
        this.f31193a = Collections.EMPTY_MAP;
    }
}
