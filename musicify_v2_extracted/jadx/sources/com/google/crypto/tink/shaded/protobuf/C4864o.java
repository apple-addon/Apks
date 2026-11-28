package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4864o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C4864o f55500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4864o f55501c = new C4864o(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, AbstractC4871w.e<?, ?>> f55502a;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P f55503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55504b;

        public a(P p8, int i10) {
            this.f55503a = p8;
            this.f55504b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f55503a == aVar.f55503a && this.f55504b == aVar.f55504b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f55503a) * 65535) + this.f55504b;
        }
    }

    public C4864o() {
        this.f55502a = new HashMap();
    }

    public static C4864o a() {
        C4864o c4864o;
        C4864o c4864o2 = f55500b;
        if (c4864o2 != null) {
            return c4864o2;
        }
        synchronized (C4864o.class) {
            try {
                c4864o = f55500b;
                if (c4864o == null) {
                    Class<?> cls = C4863n.f55499a;
                    C4864o c4864o3 = null;
                    if (cls != null) {
                        try {
                            c4864o3 = (C4864o) cls.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);
                        } catch (Exception unused) {
                        }
                    }
                    c4864o = c4864o3 != null ? c4864o3 : f55501c;
                    f55500b = c4864o;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c4864o;
    }

    public C4864o(int i10) {
        this.f55502a = Collections.EMPTY_MAP;
    }
}
