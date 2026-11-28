package Ck;

import O.C1755i0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Ck.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1018c {

    /* JADX INFO: renamed from: Ck.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1018c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2302a = new a();

        @Override // Ck.InterfaceC1018c
        public final Object a(p173i1.E e10, C1021f c1021f, C1022g c1022g, C1023h c1023h, p308oi.p pVar, Continuation continuation) {
            float f10 = O.S.f13850a;
            Object objB = C1755i0.b(e10, new O.O(c1021f, c1022g, c1023h, pVar, null), continuation);
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (objB != aVar) {
                objB = Unit.f62964a;
            }
            return objB == aVar ? objB : Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Ck.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC1018c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2303a = new b();

        @Override // Ck.InterfaceC1018c
        public final Object a(p173i1.E e10, C1021f c1021f, C1022g c1022g, C1023h c1023h, p308oi.p pVar, Continuation continuation) {
            Object objE = O.S.e(e10, c1021f, c1022g, c1023h, pVar, continuation);
            return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
        }
    }

    Object a(p173i1.E e10, C1021f c1021f, C1022g c1022g, C1023h c1023h, p308oi.p pVar, Continuation continuation);
}
