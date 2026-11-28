package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17978b0 implements InterfaceC17974Z {
    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: a */
    public final Object mo23421a(Object obj, Object obj2) {
        C17973Y c17973y;
        C17973Y c17973y2 = (C17973Y) obj;
        C17973Y c17973y3 = (C17973Y) obj2;
        if (!c17973y3.isEmpty()) {
            if (!c17973y2.f57322a) {
                if (c17973y2.isEmpty()) {
                    c17973y = new C17973Y();
                } else {
                    c17973y = new C17973Y(c17973y2);
                    c17973y.f57322a = true;
                }
                c17973y2 = c17973y;
            }
            c17973y2.m23420f();
            if (!c17973y3.isEmpty()) {
                c17973y2.putAll(c17973y3);
            }
        }
        return c17973y2;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: b */
    public final void mo23422b(Object obj) {
        ((C17971W) obj).getClass();
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: c */
    public final Map<?, ?> mo23423c(Object obj) {
        return (C17973Y) obj;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: d */
    public final Map<?, ?> mo23424d(Object obj) {
        return (C17973Y) obj;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: e */
    public final Object mo23425e(Object obj) {
        ((C17973Y) obj).f57322a = false;
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: f */
    public final void mo23426f(Object obj, int i10, Object obj2) {
        C17973Y c17973y = (C17973Y) obj;
        C17971W c17971w = (C17971W) obj2;
        if (c17973y.isEmpty()) {
            return;
        }
        Iterator it = c17973y.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            c17971w.getClass();
            Logger logger = AbstractC17995k.f57373b;
            throw null;
        }
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: g */
    public final boolean mo23427g(Object obj) {
        return !((C17973Y) obj).f57322a;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: h */
    public final Object mo23428h(Object obj) {
        C17973Y<?, ?> c17973y = C17973Y.f57321b;
        if (c17973y.isEmpty()) {
            return new C17973Y();
        }
        C17973Y c17973y2 = new C17973Y(c17973y);
        c17973y2.f57322a = true;
        return c17973y2;
    }
}
