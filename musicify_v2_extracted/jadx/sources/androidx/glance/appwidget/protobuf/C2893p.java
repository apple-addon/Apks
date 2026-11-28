package androidx.glance.appwidget.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2893p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C2893p f31355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2893p f31356c = new C2893p(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, AbstractC2900x.e<?, ?>> f31357a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S f31358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31359b;

        public a(int i10, S s10) {
            this.f31358a = s10;
            this.f31359b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31358a == aVar.f31358a && this.f31359b == aVar.f31359b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f31358a) * 65535) + this.f31359b;
        }
    }

    public C2893p() {
        this.f31357a = new HashMap();
    }

    public static C2893p a() {
        C2893p c2893p;
        d0 d0Var = d0.f31265c;
        C2893p c2893p2 = f31355b;
        if (c2893p2 != null) {
            return c2893p2;
        }
        synchronized (C2893p.class) {
            try {
                c2893p = f31355b;
                if (c2893p == null) {
                    Class<?> cls = C2892o.f31354a;
                    C2893p c2893p3 = null;
                    if (cls != null) {
                        try {
                            c2893p3 = (C2893p) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c2893p = c2893p3 != null ? c2893p3 : f31356c;
                    f31355b = c2893p;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2893p;
    }

    public C2893p(int i10) {
        this.f31357a = Collections.EMPTY_MAP;
    }
}
