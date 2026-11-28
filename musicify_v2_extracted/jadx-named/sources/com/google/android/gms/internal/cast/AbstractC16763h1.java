package com.google.android.gms.internal.cast;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p047C3.C0517c0;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16763h1 implements Map, Serializable {

    /* JADX INFO: renamed from: a */
    public transient C16826o1 f54584a;

    /* JADX INFO: renamed from: b */
    public transient C16835p1 f54585b;

    /* JADX INFO: renamed from: c */
    public transient C16844q1 f54586c;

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
    /* JADX INFO: renamed from: a */
    public static void m20552a(java.util.Set r18) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.AbstractC16763h1.m20552a(java.util.Set):void");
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
        C16844q1 c16844q1 = this.f54586c;
        if (c16844q1 == null) {
            C16853r1 c16853r1 = (C16853r1) this;
            C16844q1 c16844q2 = new C16844q1(c16853r1.f54711e, 1, c16853r1.f54712f);
            this.f54586c = c16844q2;
            c16844q1 = c16844q2;
        }
        return c16844q1.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C16826o1 c16826o1 = this.f54584a;
        if (c16826o1 != null) {
            return c16826o1;
        }
        C16853r1 c16853r1 = (C16853r1) this;
        C16826o1 c16826o2 = new C16826o1(c16853r1, c16853r1.f54711e, c16853r1.f54712f);
        this.f54584a = c16826o2;
        return c16826o2;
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
        C16826o1 c16826o1 = this.f54584a;
        if (c16826o1 == null) {
            C16853r1 c16853r1 = (C16853r1) this;
            C16826o1 c16826o2 = new C16826o1(c16853r1, c16853r1.f54711e, c16853r1.f54712f);
            this.f54584a = c16826o2;
            c16826o1 = c16826o2;
        }
        Iterator it = c16826o1.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((C16853r1) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C16835p1 c16835p1 = this.f54585b;
        if (c16835p1 != null) {
            return c16835p1;
        }
        C16853r1 c16853r1 = (C16853r1) this;
        C16835p1 c16835p2 = new C16835p1(c16853r1, new C16844q1(c16853r1.f54711e, 0, c16853r1.f54712f));
        this.f54585b = c16835p2;
        return c16835p2;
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
        int i10 = ((C16853r1) this).f54712f;
        if (i10 < 0) {
            throw new IllegalArgumentException(C0517c0.m955a(i10, "size cannot be negative but was: ", new StringBuilder(String.valueOf(i10).length() + 33)));
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : (C16826o1) entrySet()) {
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
        C16844q1 c16844q1 = this.f54586c;
        if (c16844q1 != null) {
            return c16844q1;
        }
        C16853r1 c16853r1 = (C16853r1) this;
        C16844q1 c16844q2 = new C16844q1(c16853r1.f54711e, 1, c16853r1.f54712f);
        this.f54586c = c16844q2;
        return c16844q2;
    }
}
