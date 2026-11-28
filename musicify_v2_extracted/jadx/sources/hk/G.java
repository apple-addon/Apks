package hk;

import gk.AbstractC5005c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {
    public static final Object a(gk.r json, p044bk.c deserializer, Hi.K k10) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        T tC = R6.b.c(json, k10, C5030l.f59357c.b(com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK));
        try {
            Object objA0 = new U(json, a0.OBJ, tC, deserializer.getDescriptor(), null).a0(deserializer);
            tC.p();
            return objA0;
        } finally {
            tC.F();
        }
    }

    public static final void b(AbstractC5005c json, H h3, p044bk.c serializer, Object obj) {
        kotlin.jvm.internal.l.g(json, "json");
        kotlin.jvm.internal.l.g(serializer, "serializer");
        a0 mode = a0.OBJ;
        gk.p[] pVarArr = new gk.p[a0.a().size()];
        kotlin.jvm.internal.l.g(mode, "mode");
        new V(json.f58900a.f58924d ? new r(h3, json) : new C5033o(h3), json, mode, pVarArr).P(serializer, obj);
    }
}
