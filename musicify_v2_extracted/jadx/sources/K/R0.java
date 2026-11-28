package K;

import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.MutatorMutex$mutate$2", f = "MutatorMutex.kt", l = {BR.isDarkBG, 127}, m = "invokeSuspend", v = 1)
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f9524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q0 f9526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O0 f9529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Q0 f9530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f9531h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public R0(O0 o10, Q0 q2, p308oi.l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super R0> continuation) {
        super(2, continuation);
        this.f9529f = o10;
        this.f9530g = q2;
        this.f9531h = (p150gi.i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        R0 r10 = new R0(this.f9529f, this.f9530g, this.f9531h, continuation);
        r10.f9528e = obj;
        return r10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<Object> continuation) {
        return ((R0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Q0.a aVar;
        Q0 q2;
        Zj.a aVar2;
        ?? r10;
        Q0 q10;
        Throwable th2;
        Q0.a aVar3;
        Zj.a aVar4;
        AtomicReference<Q0.a> atomicReference;
        AtomicReference<Q0.a> atomicReference2;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = this.f9527d;
        try {
            try {
                if (r11 == 0) {
                    p020ai.r.b(obj);
                    ei.e.a aVar6 = ((Nj.G) this.f9528e).getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar6);
                    aVar = new Q0.a(this.f9529f, (InterfaceC1721r0) aVar6);
                    q2 = this.f9530g;
                    Q0.a(q2, aVar);
                    this.f9528e = aVar;
                    aVar2 = q2.f9521b;
                    this.f9524a = aVar2;
                    p150gi.i iVar = this.f9531h;
                    this.f9525b = iVar;
                    this.f9526c = q2;
                    this.f9527d = 1;
                    if (aVar2.a(this) != aVar5) {
                        r10 = iVar;
                    }
                    return aVar5;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q10 = (Q0) this.f9525b;
                    aVar4 = this.f9524a;
                    aVar3 = (Q0.a) this.f9528e;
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
                Q0 q11 = this.f9526c;
                p308oi.l lVar = (p308oi.l) this.f9525b;
                aVar2 = this.f9524a;
                Q0.a aVar7 = (Q0.a) this.f9528e;
                p020ai.r.b(obj);
                q2 = q11;
                aVar = aVar7;
                r10 = lVar;
                this.f9528e = aVar;
                this.f9524a = aVar2;
                this.f9525b = q2;
                this.f9526c = null;
                this.f9527d = 2;
                Object objInvoke = r10.invoke(this);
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
