package com.fasterxml.jackson.core;

import Nj.C1727u0;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p303od.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f52463e = a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f52464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p205jd.e f52465g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f52466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p205jd.e f52469d;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        INTERN_FIELD_NAMES,
        CANONICALIZE_FIELD_NAMES,
        FAIL_ON_SYMBOL_HASH_OVERFLOW,
        USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING;

        private final boolean _defaultState = true;

        a() {
        }

        public static int a() {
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
        h.a.a();
        f52464f = f.b.a();
        f52465g = p282nd.e.f65873h;
    }

    public final p282nd.a a() {
        SoftReference<p282nd.a> softReference;
        if ((this.f52467b & (1 << a.USE_THREAD_LOCAL_FOR_BUFFER_RECYCLING.ordinal())) == 0) {
            return new p282nd.a();
        }
        ThreadLocal<SoftReference<p282nd.a>> threadLocal = p282nd.b.f65861b;
        SoftReference<p282nd.a> softReference2 = threadLocal.get();
        p282nd.a aVar = softReference2 == null ? null : softReference2.get();
        if (aVar == null) {
            aVar = new p282nd.a();
            p282nd.i iVar = p282nd.b.f65860a;
            if (iVar != null) {
                ReferenceQueue<p282nd.a> referenceQueue = iVar.f65894b;
                softReference = new SoftReference<>(aVar, referenceQueue);
                ConcurrentHashMap concurrentHashMap = iVar.f65893a;
                concurrentHashMap.put(softReference, Boolean.TRUE);
                while (true) {
                    SoftReference softReference3 = (SoftReference) referenceQueue.poll();
                    if (softReference3 == null) {
                        break;
                    }
                    concurrentHashMap.remove(softReference3);
                }
            } else {
                softReference = new SoftReference<>(aVar);
            }
            threadLocal.set(softReference);
        }
        return aVar;
    }

    public final p226kd.b b(p282nd.c cVar, c cVar2) throws IOException {
        p174i2.a aVar = new p174i2.a(a(), cVar);
        c cVar3 = c.UTF8;
        p205jd.e eVar = this.f52469d;
        int i10 = this.f52468c;
        p205jd.e eVar2 = f52465g;
        if (cVar2 == cVar3) {
            p226kd.d dVar = new p226kd.d(aVar, i10, this.f52466a, cVar);
            if (eVar != eVar2) {
                dVar.f62826j = eVar;
            }
            return dVar;
        }
        p226kd.e eVar3 = new p226kd.e(aVar, i10, this.f52466a, cVar2 == cVar3 ? new p205jd.f(aVar, cVar) : new OutputStreamWriter(cVar, cVar2.a()));
        if (eVar != eVar2) {
            eVar3.f62826j = eVar;
        }
        return eVar3;
    }

    public Object readResolve() {
        p pVar = this.f52466a;
        d dVar = new d();
        System.currentTimeMillis();
        new AtomicReference(new p133g1.c(7));
        System.currentTimeMillis();
        new AtomicReference(new C1727u0(7));
        dVar.f52467b = f52463e;
        dVar.f52468c = f52464f;
        dVar.f52469d = f52465g;
        dVar.f52466a = pVar;
        dVar.f52467b = this.f52467b;
        dVar.f52468c = this.f52468c;
        dVar.f52469d = this.f52469d;
        return dVar;
    }
}
