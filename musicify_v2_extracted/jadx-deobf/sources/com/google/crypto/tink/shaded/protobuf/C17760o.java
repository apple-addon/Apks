package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17760o {

    /* JADX INFO: renamed from: b */
    public static volatile C17760o f56974b;

    /* JADX INFO: renamed from: c */
    public static final C17760o f56975c = new C17760o(0);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC17774w.e<?, ?>> f56976a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17722P f56977a;

        /* JADX INFO: renamed from: b */
        public final int f56978b;

        public a(InterfaceC17722P interfaceC17722P, int i10) {
            this.f56977a = interfaceC17722P;
            this.f56978b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f56977a == aVar.f56977a && this.f56978b == aVar.f56978b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f56977a) * 65535) + this.f56978b;
        }
    }

    public C17760o() {
        this.f56976a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public static C17760o m22927a() {
        C17760o c17760o;
        C17760o c17760o2 = f56974b;
        if (c17760o2 != null) {
            return c17760o2;
        }
        synchronized (C17760o.class) {
            try {
                c17760o = f56974b;
                if (c17760o == null) {
                    Class<?> cls = C17758n.f56973a;
                    C17760o c17760o3 = null;
                    if (cls != null) {
                        try {
                            c17760o3 = (C17760o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c17760o = c17760o3 != null ? c17760o3 : f56975c;
                    f56974b = c17760o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c17760o;
    }

    public C17760o(int i10) {
        this.f56976a = Collections.EMPTY_MAP;
    }
}
