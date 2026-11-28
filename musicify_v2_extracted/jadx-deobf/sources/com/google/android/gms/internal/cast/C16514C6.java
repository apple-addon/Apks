package com.google.android.gms.internal.cast;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.C6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16514C6 {

    /* JADX INFO: renamed from: d */
    public static final C16514C6 f54313d = new C16514C6(0);

    /* JADX INFO: renamed from: a */
    public final C16877t7 f54314a = new C16877t7();

    /* JADX INFO: renamed from: b */
    public boolean f54315b;

    /* JADX INFO: renamed from: c */
    public boolean f54316c;

    public C16514C6() {
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20373d(Map.Entry entry) {
        ((InterfaceC16506B6) entry.getKey()).mo20371c();
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static final int m20374e(Map.Entry entry) {
        InterfaceC16506B6 interfaceC16506B6 = (InterfaceC16506B6) entry.getKey();
        entry.getValue();
        interfaceC16506B6.mo20371c();
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m20375a() {
        if (this.f54315b) {
            return;
        }
        C16877t7 c16877t7 = this.f54314a;
        int i10 = c16877t7.f54810b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = c16877t7.m20721b(i11).f54770b;
            if (obj instanceof AbstractC16578K6) {
                AbstractC16578K6 abstractC16578K6 = (AbstractC16578K6) obj;
                abstractC16578K6.getClass();
                C16832o7.f54673c.m20632a(abstractC16578K6.getClass()).mo20610h(abstractC16578K6);
                abstractC16578K6.m20424n();
            }
        }
        Iterator it = c16877t7.m20722c().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC16578K6) {
                AbstractC16578K6 abstractC16578K7 = (AbstractC16578K6) value;
                abstractC16578K7.getClass();
                C16832o7.f54673c.m20632a(abstractC16578K7.getClass()).mo20610h(abstractC16578K7);
                abstractC16578K7.m20424n();
            }
        }
        c16877t7.mo20705a();
        this.f54315b = true;
    }

    /* JADX INFO: renamed from: b */
    public final Iterator m20376b() {
        C16877t7 c16877t7 = this.f54314a;
        if (c16877t7.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f54316c ? new C16657U6(((C16904w7) c16877t7.entrySet()).iterator()) : ((C16904w7) c16877t7.entrySet()).iterator();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m20377c() {
        C16877t7 c16877t7 = this.f54314a;
        if (c16877t7.f54810b > 0) {
            m20373d(c16877t7.m20721b(0));
            throw null;
        }
        Iterator it = c16877t7.m20722c().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m20373d((Map.Entry) it.next());
        throw null;
    }

    public final Object clone() throws CloneNotSupportedException {
        C16514C6 c16514c6 = new C16514C6();
        C16877t7 c16877t7 = this.f54314a;
        if (c16877t7.f54810b > 0) {
            C16886u7 c16886u7M20721b = c16877t7.m20721b(0);
            InterfaceC16506B6 interfaceC16506B6 = (InterfaceC16506B6) c16886u7M20721b.f54769a;
            Object obj = c16886u7M20721b.f54770b;
            interfaceC16506B6.mo20372f();
            throw null;
        }
        Iterator it = c16877t7.m20722c().iterator();
        if (!it.hasNext()) {
            c16514c6.f54316c = this.f54316c;
            return c16514c6;
        }
        Map.Entry entry = (Map.Entry) it.next();
        InterfaceC16506B6 interfaceC16506B7 = (InterfaceC16506B6) entry.getKey();
        entry.getValue();
        interfaceC16506B7.mo20372f();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16514C6) {
            return this.f54314a.equals(((C16514C6) obj).f54314a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f54314a.hashCode();
    }

    public C16514C6(int i10) {
        m20375a();
        m20375a();
    }
}
