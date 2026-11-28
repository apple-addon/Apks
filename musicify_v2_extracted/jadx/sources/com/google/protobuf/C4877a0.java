package com.google.protobuf;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4877a0 implements Z {
    @Override // com.google.protobuf.Z
    public final Object a(Object obj, Object obj2) {
        X x10 = (X) obj;
        X x11 = (X) obj2;
        if (!x10.f55829a) {
            new X(x10.f55833e, X.c.MAP, Y.c(x10.e()));
        }
        x10.g().putAll(Y.c(x11.e()));
        return x10;
    }

    @Override // com.google.protobuf.Z
    public final void b(Object obj) {
        ((V) obj).getClass();
    }

    @Override // com.google.protobuf.Z
    public final Map<?, ?> c(Object obj) {
        return ((X) obj).g();
    }

    @Override // com.google.protobuf.Z
    public final Map<?, ?> d(Object obj) {
        return ((X) obj).e();
    }

    @Override // com.google.protobuf.Z
    public final Object e(Object obj) {
        ((X) obj).f55829a = false;
        return obj;
    }

    @Override // com.google.protobuf.Z
    public final void f(Object obj, int i10, Object obj2) {
        if (obj == null) {
            return;
        }
        Map mapE = ((X) obj).e();
        V v9 = (V) obj2;
        if (mapE.isEmpty()) {
            return;
        }
        Iterator it = mapE.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Logger logger = AbstractC4896k.f55893b;
            v9.getClass();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    @Override // com.google.protobuf.Z
    public final boolean g(Object obj) {
        return !((X) obj).f55829a;
    }

    @Override // com.google.protobuf.Z
    public final Object h(Object obj) {
        return new X(new X.a((V) obj), X.c.MAP, new LinkedHashMap());
    }
}
