package Fj;

import K.C1550o;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class p extends com.apple.android.music.library3.librarypin.q {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Iterator f4501a;

        public a(Iterator it) {
            this.f4501a = it;
        }

        @Override // Fj.i
        public final Iterator<T> iterator() {
            return this.f4501a;
        }
    }

    public static <T> i<T> t(Iterator<? extends T> it) {
        kotlin.jvm.internal.l.g(it, "<this>");
        return u(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> i<T> u(i<? extends T> iVar) {
        return iVar instanceof Fj.a ? iVar : new Fj.a(iVar);
    }

    public static final f v(i iVar, p308oi.l lVar) {
        if (!(iVar instanceof x)) {
            return new f(iVar, new C1550o(1), lVar);
        }
        x xVar = (x) iVar;
        return new f(xVar.f4521a, xVar.f4522b, lVar);
    }

    public static <T> i<T> w(p308oi.a<? extends T> nextFunction) {
        kotlin.jvm.internal.l.g(nextFunction, "nextFunction");
        return u(new g(nextFunction, new n(nextFunction, 0)));
    }

    public static i x(p308oi.l nextFunction, Object obj) {
        kotlin.jvm.internal.l.g(nextFunction, "nextFunction");
        return obj == null ? d.f4468a : new g(new m(obj, 0), nextFunction);
    }
}
