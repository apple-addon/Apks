package p331q0;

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

/* JADX INFO: renamed from: q0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.InternalMutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {BR.horizontalMargin, 103}, m = "invokeSuspend", v = 1)
public final class C5758f0 extends i implements p<G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f69165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f69166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5756e0 f69167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f69169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O0 f69170f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C5756e0 f69171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f69172h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5758f0(O0 o10, C5756e0 c5756e0, l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super C5758f0> continuation) {
        super(2, continuation);
        this.f69170f = o10;
        this.f69171g = c5756e0;
        this.f69172h = (i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5758f0 c5758f0 = new C5758f0(this.f69170f, this.f69171g, this.f69172h, continuation);
        c5758f0.f69169e = obj;
        return c5758f0;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<Object> continuation) {
        return ((C5758f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C5756e0.a aVar;
        C5756e0 c5756e0;
        a aVar2;
        ?? r10;
        C5756e0 c5756e1;
        Throwable th2;
        C5756e0.a aVar3;
        a aVar4;
        AtomicReference<C5756e0.a> atomicReference;
        AtomicReference<C5756e0.a> atomicReference2;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = this.f69168d;
        try {
            try {
                if (r11 == 0) {
                    r.b(obj);
                    ei.e.a aVar6 = ((G) this.f69169e).getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar6);
                    aVar = new C5756e0.a(this.f69170f, (InterfaceC1721r0) aVar6);
                    loop2: while (true) {
                        c5756e0 = this.f69171g;
                        AtomicReference<C5756e0.a> atomicReference3 = c5756e0.f69140a;
                        C5756e0.a aVar7 = atomicReference3.get();
                        if (aVar7 != null && aVar.f69142a.compareTo(aVar7.f69142a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar7, aVar)) {
                                if (aVar7 != null) {
                                    aVar7.f69143b.a(null);
                                }
                                this.f69169e = aVar;
                                aVar2 = c5756e0.f69141b;
                                this.f69165a = aVar2;
                                i iVar = this.f69172h;
                                this.f69166b = iVar;
                                this.f69167c = c5756e0;
                                this.f69168d = 1;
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
                        c5756e1 = (C5756e0) this.f69166b;
                        aVar4 = this.f69165a;
                        aVar3 = (C5756e0.a) this.f69169e;
                        try {
                            r.b(obj);
                            atomicReference2 = c5756e1.f69140a;
                            while (!atomicReference2.compareAndSet(aVar3, null) && atomicReference2.get() == aVar3) {
                            }
                            aVar4.b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c5756e1.f69140a;
                            while (!atomicReference.compareAndSet(aVar3, null)) {
                            }
                            throw th2;
                        }
                    }
                    C5756e0 c5756e2 = this.f69167c;
                    l lVar = (l) this.f69166b;
                    aVar2 = this.f69165a;
                    C5756e0.a aVar8 = (C5756e0.a) this.f69169e;
                    r.b(obj);
                    c5756e0 = c5756e2;
                    aVar = aVar8;
                    r10 = lVar;
                }
                this.f69169e = aVar;
                this.f69165a = aVar2;
                this.f69166b = c5756e0;
                this.f69167c = null;
                this.f69168d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != aVar5) {
                    c5756e1 = c5756e0;
                    obj = objInvoke;
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    atomicReference2 = c5756e1.f69140a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    aVar4.b(null);
                    return obj;
                }
                return aVar5;
            } catch (Throwable th4) {
                c5756e1 = c5756e0;
                th2 = th4;
                aVar3 = aVar;
                atomicReference = c5756e1.f69140a;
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
