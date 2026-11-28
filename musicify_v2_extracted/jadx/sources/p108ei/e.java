package p108ei;

import X2.y;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends e {

        /* JADX INFO: renamed from: ei.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0675a {
            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends a> E a(a aVar, b<E> key) {
                l.g(key, "key");
                if (l.c(aVar.getKey(), key)) {
                    return aVar;
                }
                return null;
            }

            public static e b(a aVar, b<?> key) {
                l.g(key, "key");
                return l.c(aVar.getKey(), key) ? f.f57341a : aVar;
            }

            public static e c(a aVar, e context) {
                l.g(context, "context");
                return context == f.f57341a ? aVar : (e) context.fold(aVar, new y(2));
            }
        }

        b<?> getKey();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<E extends a> {
    }

    <R> R fold(R r10, p<? super R, ? super a, ? extends R> pVar);

    <E extends a> E get(b<E> bVar);

    e minusKey(b<?> bVar);

    e plus(e eVar);
}
