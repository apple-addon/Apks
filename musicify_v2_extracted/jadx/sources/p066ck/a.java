package p066ck;

import fk.L;
import fk.Y;
import fk.o0;
import kotlin.jvm.internal.l;
import p044bk.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final L a(c valueSerializer) {
        o0 o0Var = o0.f58340a;
        l.g(valueSerializer, "valueSerializer");
        return new L(o0Var, valueSerializer);
    }

    public static final <T> c<T> b(c<T> cVar) {
        l.g(cVar, "<this>");
        return cVar.getDescriptor().b() ? cVar : new Y(cVar);
    }
}
