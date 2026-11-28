package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17718L implements InterfaceC17717K {
    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: a */
    public final C17716J mo22616a(Object obj, Object obj2) {
        C17716J c17716j;
        C17716J c17716j2 = (C17716J) obj;
        C17716J c17716j3 = (C17716J) obj2;
        if (!c17716j3.isEmpty()) {
            if (!c17716j2.f56863a) {
                if (c17716j2.isEmpty()) {
                    c17716j = new C17716J();
                } else {
                    c17716j = new C17716J(c17716j2);
                    c17716j.f56863a = true;
                }
                c17716j2 = c17716j;
            }
            c17716j2.m22615b();
            if (!c17716j3.isEmpty()) {
                c17716j2.putAll(c17716j3);
            }
        }
        return c17716j2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: b */
    public final void mo22617b(Object obj) {
        ((C17715I) obj).getClass();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: c */
    public final C17716J mo22618c(Object obj) {
        return (C17716J) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: d */
    public final C17716J mo22619d(Object obj) {
        return (C17716J) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: e */
    public final Object mo22620e(Object obj) {
        ((C17716J) obj).f56863a = false;
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: f */
    public final int mo22621f(Object obj, int i10, Object obj2) {
        C17716J c17716j = (C17716J) obj;
        C17715I c17715i = (C17715I) obj2;
        if (c17716j.isEmpty()) {
            return 0;
        }
        Iterator it = c17716j.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        c17715i.getClass();
        AbstractC17752k.m22865q1(i10);
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: g */
    public final boolean mo22622g(Object obj) {
        return !((C17716J) obj).f56863a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17717K
    /* JADX INFO: renamed from: h */
    public final C17716J mo22623h() {
        C17716J c17716j = C17716J.f56862b;
        if (c17716j.isEmpty()) {
            return new C17716J();
        }
        C17716J c17716j2 = new C17716J(c17716j);
        c17716j2.f56863a = true;
        return c17716j2;
    }
}
