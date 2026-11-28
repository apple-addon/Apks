package p024b0;

import E1.B;
import E1.L;
import Nj.G;
import U0.d;
import Y.a;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: b0.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", f = "CoreTextField.kt", l = {BR.queueItem}, m = "invokeSuspend", v = 1)
public final class C3055x0 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f34751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ L f34752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U0 f34753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1 f34754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B f34755f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3055x0(a aVar, L l, U0 u9, O1 o10, B b10, Continuation<? super C3055x0> continuation) {
        super(2, continuation);
        this.f34751b = aVar;
        this.f34752c = l;
        this.f34753d = u9;
        this.f34754e = o10;
        this.f34755f = b10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3055x0(this.f34751b, this.f34752c, this.f34753d, this.f34754e, this.f34755f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C3055x0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        d dVar;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f34750a;
        if (i10 == 0) {
            r.b(obj);
            C3018k1 c3018k1 = this.f34753d.f34390a;
            Q q2 = this.f34754e.f34333a;
            this.f34750a = 1;
            int iB = this.f34755f.b(W.f(this.f34752c.f3072b));
            if (iB < q2.f86313a.f86303a.f86347b.length()) {
                dVar = q2.b(iB);
            } else if (iB != 0) {
                dVar = q2.b(iB - 1);
            } else {
                dVar = new d(0.0f, 0.0f, 1.0f, (int) (C3047u1.a(c3018k1.f34567b, c3018k1.f34572g, c3018k1.f34573h, C3047u1.f34695a, 1) & 4294967295L));
            }
            Object objA = this.f34751b.a(dVar, this);
            if (objA != aVar) {
                objA = Unit.f62964a;
            }
            if (objA == aVar) {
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
