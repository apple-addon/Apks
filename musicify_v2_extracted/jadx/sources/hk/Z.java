package hk;

import gk.AbstractC5005c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z {
    public static final <T> gk.l a(AbstractC5005c json, T t9, p044bk.j<? super T> serializer) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        new J(json, new K.F(f10, 6)).P(serializer, t9);
        T t10 = f10.f62969a;
        if (t10 != null) {
            return (gk.l) t10;
        }
        kotlin.jvm.internal.l.m("result");
        throw null;
    }
}
