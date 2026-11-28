package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17333I1 extends LinkedHashMap {

    /* JADX INFO: renamed from: b */
    public static final C17333I1 f55408b;

    /* JADX INFO: renamed from: a */
    public boolean f55409a = true;

    static {
        C17333I1 c17333i1 = new C17333I1();
        f55408b = c17333i1;
        c17333i1.f55409a = false;
    }

    /* JADX INFO: renamed from: b */
    public static int m21823b(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC17489r1) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = C17506v1.f55619a;
        int length = bArr.length;
        int iM22168a = C17506v1.m22168a(length, 0, length, bArr);
        if (iM22168a == 0) {
            return 1;
        }
        return iM22168a;
    }

    /* JADX INFO: renamed from: a */
    public final C17333I1 m21824a() {
        if (isEmpty()) {
            return new C17333I1();
        }
        C17333I1 c17333i1 = new C17333I1(this);
        c17333i1.f55409a = true;
        return c17333i1;
    }

    /* JADX INFO: renamed from: c */
    public final void m21825c() {
        if (!this.f55409a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m21825c();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM21823b = 0;
        for (Map.Entry entry : entrySet()) {
            iM21823b += m21823b(entry.getValue()) ^ m21823b(entry.getKey());
        }
        return iM21823b;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        m21825c();
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        m21825c();
        for (Object obj : map.keySet()) {
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m21825c();
        return super.remove(obj);
    }
}
