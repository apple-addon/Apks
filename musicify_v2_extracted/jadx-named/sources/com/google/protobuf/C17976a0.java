package com.google.protobuf;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17976a0 implements InterfaceC17974Z {
    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: a */
    public final Object mo23421a(Object obj, Object obj2) {
        C17972X c17972x = (C17972X) obj;
        C17972X c17972x2 = (C17972X) obj2;
        if (!c17972x.f57307a) {
            new C17972X(c17972x.f57311e, C17972X.c.MAP, C17973Y.m23418c(c17972x.m23413e()));
        }
        c17972x.m23415g().putAll(C17973Y.m23418c(c17972x2.m23413e()));
        return c17972x;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: b */
    public final void mo23422b(Object obj) {
        ((C17970V) obj).getClass();
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: c */
    public final Map<?, ?> mo23423c(Object obj) {
        return ((C17972X) obj).m23415g();
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: d */
    public final Map<?, ?> mo23424d(Object obj) {
        return ((C17972X) obj).m23413e();
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: e */
    public final Object mo23425e(Object obj) {
        ((C17972X) obj).f57307a = false;
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: f */
    public final void mo23426f(Object obj, int i10, Object obj2) {
        if (obj == null) {
            return;
        }
        Map mapM23413e = ((C17972X) obj).m23413e();
        C17970V c17970v = (C17970V) obj2;
        if (mapM23413e.isEmpty()) {
            return;
        }
        Iterator it = mapM23413e.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Logger logger = AbstractC17995k.f57373b;
            c17970v.getClass();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: g */
    public final boolean mo23427g(Object obj) {
        return !((C17972X) obj).f57307a;
    }

    @Override // com.google.protobuf.InterfaceC17974Z
    /* JADX INFO: renamed from: h */
    public final Object mo23428h(Object obj) {
        return new C17972X(new C17972X.a((C17970V) obj), C17972X.c.MAP, new LinkedHashMap());
    }
}
