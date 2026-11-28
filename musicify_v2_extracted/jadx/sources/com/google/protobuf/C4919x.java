package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4919x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C4919x f56479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4919x f56480c = new C4919x(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, H.d<?, ?>> f56481a;

    /* JADX INFO: renamed from: com.google.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC4889g0 f56482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56483b;

        public a(int i10, InterfaceC4889g0 interfaceC4889g0) {
            this.f56482a = interfaceC4889g0;
            this.f56483b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f56482a == aVar.f56482a && this.f56483b == aVar.f56483b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f56482a) * 65535) + this.f56483b;
        }
    }

    public C4919x() {
        this.f56481a = new HashMap();
    }

    public static C4919x a() {
        C4919x c4919x;
        C4919x c4919x2 = f56479b;
        if (c4919x2 != null) {
            return c4919x2;
        }
        synchronized (C4919x.class) {
            try {
                c4919x = f56479b;
                if (c4919x == null) {
                    Class<?> cls = C4918w.f56478a;
                    C4919x c4919x3 = null;
                    if (cls != null) {
                        try {
                            c4919x3 = (C4919x) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c4919x = c4919x3 != null ? c4919x3 : f56480c;
                    f56479b = c4919x;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4919x;
    }

    public C4919x(C4919x c4919x) {
        if (c4919x == f56480c) {
            this.f56481a = Collections.EMPTY_MAP;
        } else {
            this.f56481a = Collections.unmodifiableMap(c4919x.f56481a);
        }
    }

    public C4919x(int i10) {
        this.f56481a = Collections.EMPTY_MAP;
    }
}
