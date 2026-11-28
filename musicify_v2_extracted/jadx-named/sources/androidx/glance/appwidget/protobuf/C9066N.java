package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9066N implements InterfaceC9065M {
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: a */
    public final C9064L mo12399a(Object obj, Object obj2) {
        C9064L c9064l;
        C9064L c9064l2 = (C9064L) obj;
        C9064L c9064l3 = (C9064L) obj2;
        if (!c9064l3.isEmpty()) {
            if (!c9064l2.f31699a) {
                if (c9064l2.isEmpty()) {
                    c9064l = new C9064L();
                } else {
                    c9064l = new C9064L(c9064l2);
                    c9064l.f31699a = true;
                }
                c9064l2 = c9064l;
            }
            c9064l2.m12398b();
            if (!c9064l3.isEmpty()) {
                c9064l2.putAll(c9064l3);
            }
        }
        return c9064l2;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: b */
    public final void mo12400b(Object obj) {
        ((C9063K) obj).getClass();
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: c */
    public final C9064L mo12401c(Object obj) {
        return (C9064L) obj;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: d */
    public final C9064L mo12402d(Object obj) {
        return (C9064L) obj;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: e */
    public final Object mo12403e(Object obj) {
        ((C9064L) obj).f31699a = false;
        return obj;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: f */
    public final void mo12404f(Object obj, int i10, Object obj2) {
        C9064L c9064l = (C9064L) obj;
        C9063K c9063k = (C9063K) obj2;
        if (c9064l.isEmpty()) {
            return;
        }
        Iterator it = c9064l.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            c9063k.getClass();
            AbstractC9100l.m12621h(i10);
            throw null;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: g */
    public final boolean mo12405g(Object obj) {
        return !((C9064L) obj).f31699a;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9065M
    /* JADX INFO: renamed from: h */
    public final C9064L mo12406h() {
        C9064L<?, ?> c9064l = C9064L.f31698b;
        if (c9064l.isEmpty()) {
            return new C9064L();
        }
        C9064L c9064l2 = new C9064L(c9064l);
        c9064l2.f31699a = true;
        return c9064l2;
    }
}
