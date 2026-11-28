package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18021x {

    /* JADX INFO: renamed from: b */
    public static volatile C18021x f57976b;

    /* JADX INFO: renamed from: c */
    public static final C18021x f57977c = new C18021x(0);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC17943H.d<?, ?>> f57978a;

    /* JADX INFO: renamed from: com.google.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17988g0 f57979a;

        /* JADX INFO: renamed from: b */
        public final int f57980b;

        public a(int i10, InterfaceC17988g0 interfaceC17988g0) {
            this.f57979a = interfaceC17988g0;
            this.f57980b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57979a == aVar.f57979a && this.f57980b == aVar.f57980b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f57979a) * 65535) + this.f57980b;
        }
    }

    public C18021x() {
        this.f57978a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C18021x m23992a() {
        C18021x c18021x;
        C18021x c18021x2 = f57976b;
        if (c18021x2 != null) {
            return c18021x2;
        }
        synchronized (C18021x.class) {
            try {
                c18021x = f57976b;
                if (c18021x == null) {
                    Class<?> cls = C18019w.f57975a;
                    C18021x c18021x3 = null;
                    if (cls != null) {
                        try {
                            c18021x3 = (C18021x) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c18021x = c18021x3 != null ? c18021x3 : f57977c;
                    f57976b = c18021x;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c18021x;
    }

    public C18021x(C18021x c18021x) {
        if (c18021x == f57977c) {
            this.f57978a = Collections.EMPTY_MAP;
        } else {
            this.f57978a = Collections.unmodifiableMap(c18021x.f57978a);
        }
    }

    public C18021x(int i10) {
        this.f57978a = Collections.EMPTY_MAP;
    }
}
