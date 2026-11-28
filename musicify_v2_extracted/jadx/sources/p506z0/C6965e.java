package p506z0;

import H0.c;
import Nj.C1709l;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p108ei.e;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: z0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6965e implements InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<Unit> f86009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<a<?>> f86010b = new c<>();

    /* JADX INFO: renamed from: z0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C1709l f86011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l<? super Long, ? extends R> f86012b;

        public a() {
            throw null;
        }

        @Override // H0.c.a
        public final void a() {
            this.f86012b = null;
            this.f86011a = null;
        }

        @Override // H0.c.a
        public final void b(Throwable th2) {
            C1709l c1709l = this.f86011a;
            if (c1709l != null) {
                c1709l.resumeWith(r.a(th2));
            }
        }
    }

    /* JADX INFO: renamed from: z0.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6968f f86013a;

        public b(InterfaceC6968f interfaceC6968f) {
            this.f86013a = interfaceC6968f;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            this.f86013a.cancel();
            return Unit.f62964a;
        }
    }

    public C6965e(p308oi.a<Unit> aVar) {
        this.f86009a = aVar;
    }

    @Override // p108ei.e
    public final <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> pVar) {
        return pVar.invoke(r10, this);
    }

    @Override // p108ei.e
    public final <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // p108ei.e
    public final e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> Object o(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        a aVar = new a();
        aVar.f86011a = c1709l;
        aVar.f86012b = lVar;
        c1709l.u(new b(this.f86010b.a(aVar, this.f86009a)));
        Object objR = c1709l.r();
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    @Override // p108ei.e
    public final e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
