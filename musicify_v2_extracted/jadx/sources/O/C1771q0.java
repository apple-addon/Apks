package O;

import Nj.C1699g;
import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.C6987m0;

/* JADX INFO: renamed from: O.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", f = "MouseWheelScrollable.kt", l = {BR.initials}, m = "invokeSuspend", v = 1)
public final class C1771q0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C1767o0.a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f14179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pj.c f14180c;

    /* JADX INFO: renamed from: O.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2$job$1", f = "MouseWheelScrollable.kt", l = {BR.impressionIds}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f14182b;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f14182b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Nj.G g10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f14181a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                g10 = (Nj.G) this.f14182b;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (Nj.G) this.f14182b;
                p020ai.r.b(obj);
            }
            while (C1727u0.m(g10.getCoroutineContext())) {
                C1769p0 c1769p0 = new C1769p0(0);
                this.f14182b = g10;
                this.f14181a = 1;
                if (C6987m0.a(getContext()).o(c1769p0, this) == aVar) {
                    return aVar;
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1771q0(Pj.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f14180c = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1771q0 c1771q0 = new C1771q0(this.f14180c, continuation);
        c1771q0.f14179b = obj;
        return c1771q0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super C1767o0.a> continuation) {
        return ((C1771q0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        InterfaceC1721r0 interfaceC1721r0;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f14178a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.J0 j0C = C1699g.c((Nj.G) this.f14179b, null, null, new a(2, null), 3);
            try {
                Pj.c cVar = this.f14180c;
                this.f14179b = j0C;
                this.f14178a = 1;
                Object objF = cVar.F(this);
                if (objF == aVar) {
                    return aVar;
                }
                obj = objF;
                interfaceC1721r0 = j0C;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC1721r0 = j0C;
                interfaceC1721r0.a(null);
                throw th2;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1721r0 = (InterfaceC1721r0) this.f14179b;
            try {
                p020ai.r.b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                interfaceC1721r0.a(null);
                throw th2;
            }
        }
        C1767o0.a aVar2 = (C1767o0.a) obj;
        interfaceC1721r0.a(null);
        return aVar2;
    }
}
