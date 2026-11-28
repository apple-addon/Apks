package com.fasterxml.jackson.core;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p292Nj.C4130u0;
import p649g1.C18623c;
import p684i2.C19084a;
import p715jd.C19501e;
import p715jd.C19502f;
import p736kd.AbstractC19916b;
import p736kd.C19918d;
import p736kd.C19919e;
import p780nd.C20797a;
import p780nd.C20798b;
import p780nd.C20799c;
import p780nd.C20801e;
import p780nd.C20805i;
import p798od.C21198p;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C16300d implements Serializable {

    /* JADX INFO: renamed from: e */
    public static final int f53879e = a.m20134a();

    /* JADX INFO: renamed from: f */
    public static final int f53880f;

    /* JADX INFO: renamed from: g */
    public static final C19501e f53881g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public C21198p f53882a;

    /* JADX INFO: renamed from: b */
    public int f53883b;

    /* JADX INFO: renamed from: c */
    public int f53884c;

    /* JADX INFO: renamed from: d */
    public C19501e f53885d;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        INTERN_FIELD_NAMES,
        CANONICALIZE_FIELD_NAMES,
        FAIL_ON_SYMBOL_HASH_OVERFLOW,
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING;

        private final boolean _defaultState = true;

        a() {
        }

        /* JADX INFO: renamed from: a */
        public static int m20134a() {
            int iOrdinal = 0;
            for (a aVar : values()) {
                if (aVar._defaultState) {
                    iOrdinal |= 1 << aVar.ordinal();
                }
            }
            return iOrdinal;
        }
    }

    static {
        AbstractC16304h.a.m20143a();
        f53880f = AbstractC16302f.b.m20140a();
        f53881g = C20801e.f67529h;
    }

    /* JADX INFO: renamed from: a */
    public final C20797a m20132a() {
        SoftReference<C20797a> softReference;
        if ((this.f53883b & (1 << a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.ordinal())) == 0) {
            return new C20797a();
        }
        ThreadLocal<SoftReference<C20797a>> threadLocal = C20798b.f67517b;
        SoftReference<C20797a> softReference2 = threadLocal.get();
        C20797a c20797a = softReference2 == null ? null : softReference2.get();
        if (c20797a == null) {
            c20797a = new C20797a();
            C20805i c20805i = C20798b.f67516a;
            if (c20805i != null) {
                ReferenceQueue<C20797a> referenceQueue = c20805i.f67550b;
                softReference = new SoftReference<>(c20797a, referenceQueue);
                ConcurrentHashMap concurrentHashMap = c20805i.f67549a;
                concurrentHashMap.put(softReference, Boolean.TRUE);
                while (true) {
                    SoftReference softReference3 = (SoftReference) referenceQueue.poll();
                    if (softReference3 == null) {
                        break;
                    }
                    concurrentHashMap.remove(softReference3);
                }
            } else {
                softReference = new SoftReference<>(c20797a);
            }
            threadLocal.set(softReference);
        }
        return c20797a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC19916b m20133b(C20799c c20799c, EnumC16299c enumC16299c) throws IOException {
        C19084a c19084a = new C19084a(m20132a(), c20799c);
        EnumC16299c enumC16299c2 = EnumC16299c.UTF8;
        C19501e c19501e = this.f53885d;
        int i10 = this.f53884c;
        C19501e c19501e2 = f53881g;
        if (enumC16299c == enumC16299c2) {
            C19918d c19918d = new C19918d(c19084a, i10, this.f53882a, c20799c);
            if (c19501e != c19501e2) {
                c19918d.f64442j = c19501e;
            }
            return c19918d;
        }
        C19919e c19919e = new C19919e(c19084a, i10, this.f53882a, enumC16299c == enumC16299c2 ? new C19502f(c19084a, c20799c) : new OutputStreamWriter(c20799c, enumC16299c.m20131a()));
        if (c19501e != c19501e2) {
            c19919e.f64442j = c19501e;
        }
        return c19919e;
    }

    public Object readResolve() {
        C21198p c21198p = this.f53882a;
        C16300d c16300d = new C16300d();
        System.currentTimeMillis();
        new AtomicReference(new C18623c(7));
        System.currentTimeMillis();
        new AtomicReference(new C4130u0(7));
        c16300d.f53883b = f53879e;
        c16300d.f53884c = f53880f;
        c16300d.f53885d = f53881g;
        c16300d.f53882a = c21198p;
        c16300d.f53883b = this.f53883b;
        c16300d.f53884c = this.f53884c;
        c16300d.f53885d = this.f53885d;
        return c16300d;
    }
}
