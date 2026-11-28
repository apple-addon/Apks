package p808p1;

import ai.C8541r;
import android.view.Choreographer;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25596k0;

/* JADX INFO: renamed from: p1.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21416U implements InterfaceC25596k0 {

    /* JADX INFO: renamed from: a */
    public final Choreographer f69537a;

    /* JADX INFO: renamed from: b */
    public final C21414T f69538b;

    /* JADX INFO: renamed from: p1.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21414T f69539a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ c f69540b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C21414T c21414t, c cVar) {
            super(1);
            this.f69539a = c21414t;
            this.f69540b = cVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            C21414T c21414t = this.f69539a;
            c cVar = this.f69540b;
            synchronized (c21414t.f69525d) {
                c21414t.f69527f.remove(cVar);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: p1.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ c f69542b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar) {
            super(1);
            this.f69542b = cVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            C21416U.this.f69537a.removeFrameCallback(this.f69542b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: p1.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Choreographer.FrameCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4111l f69543a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l<Long, R> f69544b;

        public c(C4111l c4111l, C21416U c21416u, InterfaceC21233l interfaceC21233l) {
            this.f69543a = c4111l;
            this.f69544b = interfaceC21233l;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            Object objM11033a;
            try {
                objM11033a = this.f69544b.invoke(Long.valueOf(j10));
            } catch (Throwable th2) {
                objM11033a = C8541r.m11033a(th2);
            }
            this.f69543a.resumeWith(objM11033a);
        }
    }

    public C21416U(Choreographer choreographer, C21414T c21414t) {
        this.f69537a = choreographer;
        this.f69538b = c21414t;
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
        C21414T c21414t = this.f69538b;
        if (c21414t == null) {
            InterfaceC18310e.a aVar = continuation.getContext().get(InterfaceC18309d.a.f58861a);
            c21414t = aVar instanceof C21414T ? (C21414T) aVar : null;
        }
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c cVar = new c(c4111l, this, interfaceC21233l);
        if (c21414t == null || !C19981l.m26521c(c21414t.f69523b, this.f69537a)) {
            this.f69537a.postFrameCallback(cVar);
            c4111l.m6247u(new b(cVar));
        } else {
            synchronized (c21414t.f69525d) {
                try {
                    c21414t.f69527f.add(cVar);
                    if (!c21414t.f69530j) {
                        c21414t.f69530j = true;
                        c21414t.f69523b.postFrameCallback(c21414t.f69531k);
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c4111l.m6247u(new a(c21414t, cVar));
        }
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    @Override // p625ei.InterfaceC18310e
    public final InterfaceC18310e plus(InterfaceC18310e interfaceC18310e) {
        return InterfaceC18310e.a.C26213a.m24332c(this, interfaceC18310e);
    }
}
