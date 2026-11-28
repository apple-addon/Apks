package p466x0;

import K.O0;
import Nj.G;
import Nj.InterfaceC1721r0;
import Zj.a;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: renamed from: x0.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {BR.hometown, 103}, m = "invokeSuspend")
public final class C6731e0 extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f82601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f82602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C6729d0 f82603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f82604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f82605e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O0 f82606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C6729d0 f82607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f82608h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6731e0(O0 o10, C6729d0 c6729d0, l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super C6731e0> continuation) {
        super(2, continuation);
        this.f82606f = o10;
        this.f82607g = c6729d0;
        this.f82608h = (i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6731e0 c6731e0 = new C6731e0(this.f82606f, this.f82607g, this.f82608h, continuation);
        c6731e0.f82605e = obj;
        return c6731e0;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((C6731e0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C6729d0.a aVar;
        C6729d0 c6729d0;
        a aVar2;
        ?? r10;
        C6729d0 c6729d1;
        Throwable th2;
        C6729d0.a aVar3;
        a aVar4;
        AtomicReference<C6729d0.a> atomicReference;
        AtomicReference<C6729d0.a> atomicReference2;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = this.f82604d;
        try {
            try {
                if (r11 == 0) {
                    r.b(obj);
                    ei.e.a aVar6 = ((G) this.f82605e).getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar6);
                    aVar = new C6729d0.a(this.f82606f, (InterfaceC1721r0) aVar6);
                    loop2: while (true) {
                        c6729d0 = this.f82607g;
                        AtomicReference<C6729d0.a> atomicReference3 = c6729d0.f82593a;
                        C6729d0.a aVar7 = atomicReference3.get();
                        if (aVar7 != null && aVar.f82595a.compareTo(aVar7.f82595a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar7, aVar)) {
                                if (aVar7 != null) {
                                    aVar7.f82596b.a(null);
                                }
                                this.f82605e = aVar;
                                aVar2 = c6729d0.f82594b;
                                this.f82601a = aVar2;
                                i iVar = this.f82608h;
                                this.f82602b = iVar;
                                this.f82603c = c6729d0;
                                this.f82604d = 1;
                                if (aVar2.a(this) != aVar5) {
                                    r10 = iVar;
                                    break loop2;
                                }
                                return aVar5;
                            }
                        } while (atomicReference3.get() == aVar7);
                    }
                } else {
                    if (r11 != 1) {
                        if (r11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6729d1 = (C6729d0) this.f82602b;
                        aVar4 = this.f82601a;
                        aVar3 = (C6729d0.a) this.f82605e;
                        try {
                            r.b(obj);
                            atomicReference2 = c6729d1.f82593a;
                            while (!atomicReference2.compareAndSet(aVar3, null) && atomicReference2.get() == aVar3) {
                            }
                            aVar4.b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c6729d1.f82593a;
                            while (!atomicReference.compareAndSet(aVar3, null)) {
                            }
                            throw th2;
                        }
                    }
                    C6729d0 c6729d2 = this.f82603c;
                    l lVar = (l) this.f82602b;
                    aVar2 = this.f82601a;
                    C6729d0.a aVar8 = (C6729d0.a) this.f82605e;
                    r.b(obj);
                    c6729d0 = c6729d2;
                    aVar = aVar8;
                    r10 = lVar;
                }
                this.f82605e = aVar;
                this.f82601a = aVar2;
                this.f82602b = c6729d0;
                this.f82603c = null;
                this.f82604d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != aVar5) {
                    c6729d1 = c6729d0;
                    obj = objInvoke;
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    atomicReference2 = c6729d1.f82593a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    aVar4.b(null);
                    return obj;
                }
                return aVar5;
            } catch (Throwable th4) {
                c6729d1 = c6729d0;
                th2 = th4;
                aVar3 = aVar;
                atomicReference = c6729d1.f82593a;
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
