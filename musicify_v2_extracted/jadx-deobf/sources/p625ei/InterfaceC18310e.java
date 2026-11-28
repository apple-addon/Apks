package p625ei;

import kotlin.jvm.internal.C19981l;
import p480X2.C7622y;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ei.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18310e {

    /* JADX INFO: renamed from: ei.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC18310e {

        /* JADX INFO: renamed from: ei.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26213a {
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: a */
            public static <E extends a> E m24330a(a aVar, b<E> key) {
                C19981l.m26525g(key, "key");
                if (C19981l.m26521c(aVar.getKey(), key)) {
                    return aVar;
                }
                return null;
            }

            /* JADX INFO: renamed from: b */
            public static InterfaceC18310e m24331b(a aVar, b<?> key) {
                C19981l.m26525g(key, "key");
                return C19981l.m26521c(aVar.getKey(), key) ? C18311f.f58862a : aVar;
            }

            /* JADX INFO: renamed from: c */
            public static InterfaceC18310e m24332c(a aVar, InterfaceC18310e context) {
                C19981l.m26525g(context, "context");
                return context == C18311f.f58862a ? aVar : (InterfaceC18310e) context.fold(aVar, new C7622y(2));
            }
        }

        b<?> getKey();
    }

    /* JADX INFO: renamed from: ei.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<E extends a> {
    }

    <R> R fold(R r10, InterfaceC21237p<? super R, ? super a, ? extends R> interfaceC21237p);

    <E extends a> E get(b<E> bVar);

    InterfaceC18310e minusKey(b<?> bVar);

    InterfaceC18310e plus(InterfaceC18310e interfaceC18310e);
}
