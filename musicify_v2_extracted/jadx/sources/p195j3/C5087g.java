package p195j3;

import Nj.C1709l;
import Nj.G;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: j3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.InteractiveFrameClock$startInteractive$2", f = "InteractiveFrameClock.kt", l = {132}, m = "invokeSuspend", v = 1)
public final class C5087g extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5088h f60064b;

    /* JADX INFO: renamed from: j3.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements l<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5088h f60065a;

        public a(C5088h c5088h) {
            this.f60065a = c5088h;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            C5088h c5088h = this.f60065a;
            synchronized (c5088h.f60072g) {
                c5088h.f60073h = c5088h.f60067b;
                c5088h.f60075k = null;
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5087g(C5088h c5088h, Continuation<? super C5087g> continuation) {
        super(2, continuation);
        this.f60064b = c5088h;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5087g(this.f60064b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5087g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f60063a;
        if (i10 == 0) {
            r.b(obj);
            this.f60064b.d();
            C5088h c5088h = this.f60064b;
            this.f60063a = 1;
            C1709l c1709l = new C1709l(1, W.c(this));
            c1709l.s();
            synchronized (c5088h.f60072g) {
                c5088h.f60073h = c5088h.f60068c;
                c5088h.f60075k = c1709l;
                Unit unit = Unit.f62964a;
            }
            c1709l.u(new a(c5088h));
            if (c1709l.r() == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
