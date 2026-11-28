package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements M {
    @Override // androidx.glance.appwidget.protobuf.M
    public final L a(Object obj, Object obj2) {
        L l;
        L l10 = (L) obj;
        L l11 = (L) obj2;
        if (!l11.isEmpty()) {
            if (!l10.f31236a) {
                if (l10.isEmpty()) {
                    l = new L();
                } else {
                    l = new L(l10);
                    l.f31236a = true;
                }
                l10 = l;
            }
            l10.b();
            if (!l11.isEmpty()) {
                l10.putAll(l11);
            }
        }
        return l10;
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final void b(Object obj) {
        ((K) obj).getClass();
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final L c(Object obj) {
        return (L) obj;
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final L d(Object obj) {
        return (L) obj;
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final Object e(Object obj) {
        ((L) obj).f31236a = false;
        return obj;
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final void f(Object obj, int i10, Object obj2) {
        L l = (L) obj;
        K k10 = (K) obj2;
        if (l.isEmpty()) {
            return;
        }
        Iterator it = l.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            k10.getClass();
            AbstractC2889l.h(i10);
            throw null;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final boolean g(Object obj) {
        return !((L) obj).f31236a;
    }

    @Override // androidx.glance.appwidget.protobuf.M
    public final L h() {
        L<?, ?> l = L.f31235b;
        if (l.isEmpty()) {
            return new L();
        }
        L l10 = new L(l);
        l10.f31236a = true;
        return l10;
    }
}
