package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4410h1 implements Map, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient C4466o1 f53145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient C4474p1 f53146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient C4482q1 f53147c;

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r4v4 ??, r4v10 ??, r4v5 ??, r4v8 ??, r4v6 ??, r4v7 ??, r4v9 ??, r4v12 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:818)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        */
    public static void a(java.util.Set r18) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.AbstractC4410h1.a(java.util.Set):void");
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C4482q1 c4482q1 = this.f53147c;
        if (c4482q1 == null) {
            C4489r1 c4489r1 = (C4489r1) this;
            C4482q1 c4482q2 = new C4482q1(c4489r1.f53271e, 1, c4489r1.f53272f);
            this.f53147c = c4482q2;
            c4482q1 = c4482q2;
        }
        return c4482q1.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C4466o1 c4466o1 = this.f53145a;
        if (c4466o1 != null) {
            return c4466o1;
        }
        C4489r1 c4489r1 = (C4489r1) this;
        C4466o1 c4466o2 = new C4466o1(c4489r1, c4489r1.f53271e, c4489r1.f53272f);
        this.f53145a = c4466o2;
        return c4466o2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C4466o1 c4466o1 = this.f53145a;
        if (c4466o1 == null) {
            C4489r1 c4489r1 = (C4489r1) this;
            C4466o1 c4466o2 = new C4466o1(c4489r1, c4489r1.f53271e, c4489r1.f53272f);
            this.f53145a = c4466o2;
            c4466o1 = c4466o2;
        }
        Iterator it = c4466o1.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C4489r1) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C4474p1 c4474p1 = this.f53146b;
        if (c4474p1 != null) {
            return c4474p1;
        }
        C4489r1 c4489r1 = (C4489r1) this;
        C4474p1 c4474p2 = new C4474p1(c4489r1, new C4482q1(c4489r1.f53271e, 0, c4489r1.f53272f));
        this.f53146b = c4474p2;
        return c4474p2;
    }

    @Override // java.util.Map
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int i10 = ((C4489r1) this).f53272f;
        if (i10 < 0) {
            throw new IllegalArgumentException(C3.c0.a(i10, "size cannot be negative but was: ", new StringBuilder(String.valueOf(i10).length() + 33)));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : (C4466o1) entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C4482q1 c4482q1 = this.f53147c;
        if (c4482q1 != null) {
            return c4482q1;
        }
        C4489r1 c4489r1 = (C4489r1) this;
        C4482q1 c4482q2 = new C4482q1(c4489r1.f53271e, 1, c4489r1.f53272f);
        this.f53147c = c4482q2;
        return c4482q2;
    }
}
