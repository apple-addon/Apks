package I;

import Nj.InterfaceC1721r0;
import com.apple.android.music.playback.BR;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: I.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.MutatorMutex$mutate$2", f = "InternalMutatorMutex.kt", l = {BR.highlighted, 126}, m = "invokeSuspend", v = 1)
public final class C1238f0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zj.a f6756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1236e0 f6758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f6760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EnumC1232c0 f6761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1236e0 f6762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f6763h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1238f0(EnumC1232c0 enumC1232c0, C1236e0 c1236e0, p308oi.l<? super Continuation<Object>, ? extends Object> lVar, Continuation<? super C1238f0> continuation) {
        super(2, continuation);
        this.f6761f = enumC1232c0;
        this.f6762g = c1236e0;
        this.f6763h = (p150gi.i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1238f0 c1238f0 = new C1238f0(this.f6761f, this.f6762g, this.f6763h, continuation);
        c1238f0.f6760e = obj;
        return c1238f0;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<Object> continuation) {
        return ((C1238f0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C1236e0.a aVar;
        C1236e0 c1236e0;
        Zj.a aVar2;
        ?? r10;
        C1236e0 c1236e1;
        Throwable th2;
        C1236e0.a aVar3;
        Zj.a aVar4;
        AtomicReference<C1236e0.a> atomicReference;
        AtomicReference<C1236e0.a> atomicReference2;
        p129fi.a aVar5 = p129fi.a.COROUTINE_SUSPENDED;
        ?? r11 = this.f6759d;
        try {
            try {
                if (r11 == 0) {
                    p020ai.r.b(obj);
                    ei.e.a aVar6 = ((Nj.G) this.f6760e).getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
                    kotlin.jvm.internal.l.d(aVar6);
                    aVar = new C1236e0.a(this.f6761f, (InterfaceC1721r0) aVar6);
                    loop2: while (true) {
                        c1236e0 = this.f6762g;
                        AtomicReference<C1236e0.a> atomicReference3 = c1236e0.f6739a;
                        C1236e0.a aVar7 = atomicReference3.get();
                        if (aVar7 != null && aVar.f6741a.compareTo(aVar7.f6741a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar7, aVar)) {
                                if (aVar7 != null) {
                                    aVar7.f6742b.a(new C1234d0("Mutation interrupted"));
                                }
                                this.f6760e = aVar;
                                aVar2 = c1236e0.f6740b;
                                this.f6756a = aVar2;
                                p150gi.i iVar = this.f6763h;
                                this.f6757b = iVar;
                                this.f6758c = c1236e0;
                                this.f6759d = 1;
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
                        c1236e1 = (C1236e0) this.f6757b;
                        aVar4 = this.f6756a;
                        aVar3 = (C1236e0.a) this.f6760e;
                        try {
                            p020ai.r.b(obj);
                            atomicReference2 = c1236e1.f6739a;
                            while (!atomicReference2.compareAndSet(aVar3, null) && atomicReference2.get() == aVar3) {
                            }
                            aVar4.b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c1236e1.f6739a;
                            while (!atomicReference.compareAndSet(aVar3, null)) {
                            }
                            throw th2;
                        }
                    }
                    C1236e0 c1236e2 = this.f6758c;
                    p308oi.l lVar = (p308oi.l) this.f6757b;
                    aVar2 = this.f6756a;
                    C1236e0.a aVar8 = (C1236e0.a) this.f6760e;
                    p020ai.r.b(obj);
                    c1236e0 = c1236e2;
                    aVar = aVar8;
                    r10 = lVar;
                }
                this.f6760e = aVar;
                this.f6756a = aVar2;
                this.f6757b = c1236e0;
                this.f6758c = null;
                this.f6759d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != aVar5) {
                    c1236e1 = c1236e0;
                    obj = objInvoke;
                    aVar3 = aVar;
                    aVar4 = aVar2;
                    atomicReference2 = c1236e1.f6739a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    aVar4.b(null);
                    return obj;
                }
                return aVar5;
            } catch (Throwable th4) {
                c1236e1 = c1236e0;
                th2 = th4;
                aVar3 = aVar;
                atomicReference = c1236e1.f6739a;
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
