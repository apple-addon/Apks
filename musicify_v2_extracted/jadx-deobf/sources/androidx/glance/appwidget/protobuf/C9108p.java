package androidx.glance.appwidget.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9108p {

    /* JADX INFO: renamed from: b */
    public static volatile C9108p f31820b;

    /* JADX INFO: renamed from: c */
    public static final C9108p f31821c = new C9108p(0);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC9121x.e<?, ?>> f31822a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC9070S f31823a;

        /* JADX INFO: renamed from: b */
        public final int f31824b;

        public a(int i10, InterfaceC9070S interfaceC9070S) {
            this.f31823a = interfaceC9070S;
            this.f31824b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31823a == aVar.f31823a && this.f31824b == aVar.f31824b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f31823a) * 65535) + this.f31824b;
        }
    }

    public C9108p() {
        this.f31822a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C9108p m12679a() {
        C9108p c9108p;
        C9085d0 c9085d0 = C9085d0.f31729c;
        C9108p c9108p2 = f31820b;
        if (c9108p2 != null) {
            return c9108p2;
        }
        synchronized (C9108p.class) {
            try {
                c9108p = f31820b;
                if (c9108p == null) {
                    Class<?> cls = C9106o.f31819a;
                    C9108p c9108p3 = null;
                    if (cls != null) {
                        try {
                            c9108p3 = (C9108p) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c9108p = c9108p3 != null ? c9108p3 : f31821c;
                    f31820b = c9108p;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c9108p;
    }

    public C9108p(int i10) {
        this.f31822a = Collections.EMPTY_MAP;
    }
}
