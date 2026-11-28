package O;

import Nj.C1699g;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: O.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1745d0 extends T {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public InterfaceC1747e0 f13968k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public D0 f13969l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f13970m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public C1737a0.a f13971n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public p308oi.q<? super Nj.G, ? super Float, ? super Continuation<? super Unit>, ? extends Object> f13972o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f13973p0;

    /* JADX INFO: renamed from: O.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStarted$1", f = "Draggable.kt", l = {326}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f13975b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f13977d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13977d = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C1745d0.this.new a(this.f13977d, continuation);
            aVar.f13975b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13974a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                C1737a0.a aVar2 = C1745d0.this.f13971n0;
                this.f13974a = 1;
                aVar2.getClass();
                if (new C1737a0.a(3, this).invokeSuspend(Unit.f62964a) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: O.d0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.DraggableNode$onDragStopped$1", f = "Draggable.kt", l = {BR.pointerCenterX}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f13979b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F.d f13981d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(F.d dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13981d = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C1745d0.this.new b(this.f13981d, continuation);
            bVar.f13979b = obj;
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f13978a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Nj.G g10 = (Nj.G) this.f13979b;
                C1745d0 c1745d0 = C1745d0.this;
                p308oi.q<? super Nj.G, ? super Float, ? super Continuation<? super Unit>, ? extends Object> qVar = c1745d0.f13972o0;
                long jF = O1.s.f(this.f13981d.f13743a, c1745d0.f13973p0 ? -1.0f : 1.0f);
                D0 d10 = c1745d0.f13969l0;
                C1737a0.a aVar2 = C1737a0.f13929a;
                Float f10 = new Float(d10 == D0.Vertical ? O1.s.c(jF) : O1.s.b(jF));
                this.f13978a = 1;
                if (qVar.invoke(g10, f10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public C1745d0() {
        throw null;
    }

    @Override // O.T
    public final void D2(long j10) {
        if (!this.f14366H || kotlin.jvm.internal.l.c(this.f13971n0, C1737a0.f13929a)) {
            return;
        }
        C1699g.c(f2(), null, Nj.I.UNDISPATCHED, new a(j10, null), 1);
    }

    @Override // O.T
    public final void E2(F.d dVar) {
        if (!this.f14366H || kotlin.jvm.internal.l.c(this.f13972o0, C1737a0.f13930b)) {
            return;
        }
        C1699g.c(f2(), null, Nj.I.UNDISPATCHED, new b(dVar, null), 1);
    }

    @Override // O.T
    public final boolean J2() {
        return this.f13970m0;
    }

    @Override // O.T
    public final Object y2(T.b.a aVar, T.b bVar) {
        Object objA = this.f13968k0.a(K.O0.UserInput, new C1743c0(aVar, this, null), bVar);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
