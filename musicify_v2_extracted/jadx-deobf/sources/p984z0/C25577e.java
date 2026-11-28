package p984z0;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p151H0.C1847c;
import p292Nj.C4111l;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25577e implements InterfaceC25596k0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<Unit> f87918a;

    /* JADX INFO: renamed from: b */
    public final C1847c<a<?>> f87919b = new C1847c<>();

    /* JADX INFO: renamed from: z0.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<R> extends C1847c.a {

        /* JADX INFO: renamed from: a */
        public C4111l f87920a;

        /* JADX INFO: renamed from: b */
        public InterfaceC21233l<? super Long, ? extends R> f87921b;

        public a() {
            throw null;
        }

        @Override // p151H0.C1847c.a
        /* JADX INFO: renamed from: a */
        public final void mo3060a() {
            this.f87921b = null;
            this.f87920a = null;
        }

        @Override // p151H0.C1847c.a
        /* JADX INFO: renamed from: b */
        public final void mo3061b(Throwable th2) {
            C4111l c4111l = this.f87920a;
            if (c4111l != null) {
                c4111l.resumeWith(C8541r.m11033a(th2));
            }
        }
    }

    /* JADX INFO: renamed from: z0.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25580f f87922a;

        public b(InterfaceC25580f interfaceC25580f) {
            this.f87922a = interfaceC25580f;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            this.f87922a.cancel();
            return Unit.f64582a;
        }
    }

    public C25577e(InterfaceC21222a<Unit> interfaceC21222a) {
        this.f87918a = interfaceC21222a;
    }

    @Override // p625ei.InterfaceC18310e
    public final <R> R fold(R r10, InterfaceC21237p<? super R, ? super InterfaceC18310e.a, ? extends R> interfaceC21237p) {
        return interfaceC21237p.invoke(r10, this);
    }

    @Override // p625ei.InterfaceC18310e
    public final <E extends InterfaceC18310e.a> E get(InterfaceC18310e.b<E> bVar) {
        return (E) InterfaceC18310e.a.C26213a.m24330a(this, bVar);
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e minusKey(InterfaceC18310e.b<?> bVar) {
        return InterfaceC18310e.a.C26213a.m24331b(this, bVar);
    }

    @Override // p984z0.InterfaceC25596k0
    /* JADX INFO: renamed from: o */
    public final <R> Object mo25628o(InterfaceC21233l<? super Long, ? extends R> interfaceC21233l, Continuation<? super R> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        a aVar = new a();
        aVar.f87920a = c4111l;
        aVar.f87921b = interfaceC21233l;
        c4111l.m6247u(new b(this.f87919b.m3058a(aVar, this.f87918a)));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
