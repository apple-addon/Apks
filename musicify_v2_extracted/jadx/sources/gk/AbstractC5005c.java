package gk;

import hk.C5028j;
import hk.C5036s;
import hk.G;
import hk.H;
import hk.I;
import hk.K;
import hk.U;
import hk.X;
import hk.Z;
import hk.a0;

/* JADX INFO: renamed from: gk.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5005c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f58899d = new a(new i(false, false, false, false, true, "    ", false, "type", true, EnumC5003a.POLYMORPHIC), ik.f.f59933a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f58900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ik.c f58901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5036s f58902c = new C5036s();

    /* JADX INFO: renamed from: gk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC5005c {
    }

    public AbstractC5005c(i iVar, ik.c cVar) {
        this.f58900a = iVar;
        this.f58901b = cVar;
    }

    public final <T> T a(p044bk.b<? extends T> deserializer, l element) {
        ek.c d10;
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        kotlin.jvm.internal.l.g(element, "element");
        String str = null;
        if (element instanceof y) {
            d10 = new I(this, (y) element, str, 12);
        } else if (element instanceof C5006d) {
            d10 = new K(this, (C5006d) element);
        } else {
            if (!(element instanceof t) && !element.equals(w.INSTANCE)) {
                throw new p020ai.n();
            }
            d10 = new hk.D(this, (B) element, null);
        }
        return (T) d10.a0(deserializer);
    }

    public final Object b(p044bk.c deserializer, String string) {
        kotlin.jvm.internal.l.g(deserializer, "deserializer");
        kotlin.jvm.internal.l.g(string, "string");
        X x10 = new X(string);
        Object objA0 = new U(this, a0.OBJ, x10, deserializer.getDescriptor(), null).a0(deserializer);
        x10.p();
        return objA0;
    }

    public final l c(p044bk.c serializer, Object obj) {
        kotlin.jvm.internal.l.g(serializer, "serializer");
        return Z.a(this, obj, serializer);
    }

    public final String d(p044bk.c serializer, Object obj) {
        kotlin.jvm.internal.l.g(serializer, "serializer");
        H h3 = new H();
        h3.f59272a = C5028j.f59354c.b(128);
        try {
            G.b(this, h3, serializer, obj);
            return h3.toString();
        } finally {
            C5028j c5028j = C5028j.f59354c;
            char[] array = h3.f59272a;
            c5028j.getClass();
            kotlin.jvm.internal.l.g(array, "array");
            c5028j.a(array);
        }
    }

    public final l e(String string) {
        kotlin.jvm.internal.l.g(string, "string");
        return (l) b(n.f58932a, string);
    }
}
