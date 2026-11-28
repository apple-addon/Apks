package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4879b0 implements Z {
    @Override // com.google.protobuf.Z
    public final Object a(Object obj, Object obj2) {
        Y y10;
        Y y11 = (Y) obj;
        Y y12 = (Y) obj2;
        if (!y12.isEmpty()) {
            if (!y11.f55844a) {
                if (y11.isEmpty()) {
                    y10 = new Y();
                } else {
                    y10 = new Y(y11);
                    y10.f55844a = true;
                }
                y11 = y10;
            }
            y11.f();
            if (!y12.isEmpty()) {
                y11.putAll(y12);
            }
        }
        return y11;
    }

    @Override // com.google.protobuf.Z
    public final void b(Object obj) {
        ((W) obj).getClass();
    }

    @Override // com.google.protobuf.Z
    public final Map<?, ?> c(Object obj) {
        return (Y) obj;
    }

    @Override // com.google.protobuf.Z
    public final Map<?, ?> d(Object obj) {
        return (Y) obj;
    }

    @Override // com.google.protobuf.Z
    public final Object e(Object obj) {
        ((Y) obj).f55844a = false;
        return obj;
    }

    @Override // com.google.protobuf.Z
    public final void f(Object obj, int i10, Object obj2) {
        Y y10 = (Y) obj;
        W w = (W) obj2;
        if (y10.isEmpty()) {
            return;
        }
        Iterator it = y10.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            w.getClass();
            Logger logger = AbstractC4896k.f55893b;
            throw null;
        }
    }

    @Override // com.google.protobuf.Z
    public final boolean g(Object obj) {
        return !((Y) obj).f55844a;
    }

    @Override // com.google.protobuf.Z
    public final Object h(Object obj) {
        Y<?, ?> y10 = Y.f55843b;
        if (y10.isEmpty()) {
            return new Y();
        }
        Y y11 = new Y(y10);
        y11.f55844a = true;
        return y11;
    }
}
