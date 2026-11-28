package p268mh;

import Nj.G;
import Qj.InterfaceC1833h;
import Qj.l0;
import V0.I;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.library3.Q0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.h;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p291o1.C5567i;
import p308oi.p;
import p312p1.C5675o0;

/* JADX INFO: renamed from: mh.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "dev.chrisbanes.haze.HazeSourceNode_androidKt$clearHazeAreaLayerOnStop$1", f = "HazeSourceNode.android.kt", l = {18}, m = "invokeSuspend")
public final class C5524v extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p089e.i f65607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5523u f65608c;

    /* JADX INFO: renamed from: mh.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5523u f65609a;

        public a(C5523u c5523u) {
            this.f65609a = c5523u;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(Object obj, Continuation continuation) {
            if (((AbstractC2922u.b) obj).compareTo(AbstractC2922u.b.CREATED) <= 0) {
                C5523u c5523u = this.f65609a;
                C5510g c5510g = c5523u.f65602L;
                l.g(c5510g, "<this>");
                Y0.e eVarA = c5510g.a();
                if (eVarA != null) {
                    ((I) C5567i.a(c5523u, C5675o0.f67965g)).a(eVarA);
                }
                c5510g.f65559f.setValue(null);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5524v(p089e.i iVar, C5523u c5523u, Continuation<? super C5524v> continuation) {
        super(2, continuation);
        this.f65607b = iVar;
        this.f65608c = c5523u;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5524v(this.f65607b, this.f65608c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5524v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f65606a;
        if (i10 == 0) {
            r.b(obj);
            l0 l0VarF = Q0.f(this.f65607b.f61764a.f31437j);
            a aVar2 = new a(this.f65608c);
            this.f65606a = 1;
            if (l0VarF.f16135a.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
