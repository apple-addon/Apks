package K;

import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", f = "MutatorMutex.kt", l = {BR.isDarkBG, BR.hiddenOnSocialProfile}, m = "invokeSuspend", v = 1)
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f9536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q0 f9539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O0 f9542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q0 f9543h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f9544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f9545k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public S0(O0 o10, Q0 q2, p308oi.p<Object, ? super Continuation<Object>, ? extends Object> pVar, Object obj, Continuation<? super S0> continuation) {
        super(2, continuation);
        this.f9542g = o10;
        this.f9543h = q2;
        this.f9544j = (p150gi.i) pVar;
        this.f9545k = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        S0 s10 = new S0(this.f9542g, this.f9543h, this.f9544j, this.f9545k, continuation);
        s10.f9541f = obj;
        return s10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<Object> continuation) {
        return ((S0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [oi.p] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Q0.a aVar;
        Q0 q2;
        Zj.a aVar2;
        Object obj2;
        ?? r10;
        Q0 q10;
        Throwable th2;
        Q0.a aVar3;
        Zj.a aVar4;
        AtomicReference<Q0.a> atomicReference;
        AtomicReference<Q0.a> atomicReference2;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = this.f9540e;
        try {
            try {
                if (r11 == 0) {
                    p020ai.r.b(obj);
                    ei.e.a aVar6 = ((Nj.G) this.f9541f).getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar6);
                    aVar = new Q0.a(this.f9542g, (InterfaceC1721r0) aVar6);
                    q2 = this.f9543h;
                    Q0.a(q2, aVar);
                    this.f9541f = aVar;
                    aVar2 = q2.f9521b;
                    this.f9536a = aVar2;
                    p150gi.i iVar = this.f9544j;
                    this.f9537b = iVar;
                    Object obj3 = this.f9545k;
                    this.f9538c = obj3;
                    this.f9539d = q2;
                    this.f9540e = 1;
                    if (aVar2.a(this) != aVar5) {
                        obj2 = obj3;
                        r10 = iVar;
                    }
                    return aVar5;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q10 = (Q0) this.f9537b;
                    aVar4 = this.f9536a;
                    aVar3 = (Q0.a) this.f9541f;
                    try {
                        p020ai.r.b(obj);
                        atomicReference2 = q10.f9520a;
                        while (!atomicReference2.compareAndSet(aVar3, null) && atomicReference2.get() == aVar3) {
                        }
                        aVar4.b(null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        atomicReference = q10.f9520a;
                        while (!atomicReference.compareAndSet(aVar3, null)) {
                        }
                        throw th2;
                    }
                }
                Q0 q11 = this.f9539d;
                obj2 = this.f9538c;
                p308oi.p pVar = (p308oi.p) this.f9537b;
                Zj.a aVar7 = this.f9536a;
                Q0.a aVar8 = (Q0.a) this.f9541f;
                p020ai.r.b(obj);
                r10 = pVar;
                aVar2 = aVar7;
                q2 = q11;
                aVar = aVar8;
                this.f9541f = aVar;
                this.f9536a = aVar2;
                this.f9537b = q2;
                this.f9538c = null;
                this.f9539d = null;
                this.f9540e = 2;
                Object objInvoke = r10.invoke(obj2, this);
                if (objInvoke != aVar5) {
                    q10 = q2;
                    obj = objInvoke;
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    atomicReference2 = q10.f9520a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    aVar4.b(null);
                    return obj;
                }
                return aVar5;
            } catch (Throwable th4) {
                q10 = q2;
                th2 = th4;
                aVar3 = aVar;
                atomicReference = q10.f9520a;
                while (!atomicReference.compareAndSet(aVar3, null) && atomicReference.get() == aVar3) {
                }
                throw th2;
            }
        } catch (Throwable th5) {
            r11.b(null);
            throw th5;
        }
    }
}
