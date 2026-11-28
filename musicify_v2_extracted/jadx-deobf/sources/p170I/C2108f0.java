package p170I;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p537Zj.InterfaceC8346a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: I.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.core.MutatorMutex$mutate$2", m24904f = "InternalMutatorMutex.kt", m24905l = {C13449BR.highlighted, 126}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2108f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f6821a;

    /* JADX INFO: renamed from: b */
    public Object f6822b;

    /* JADX INFO: renamed from: c */
    public C2105e0 f6823c;

    /* JADX INFO: renamed from: d */
    public int f6824d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f6825e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC2099c0 f6826f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2105e0 f6827g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18781i f6828h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2108f0(EnumC2099c0 enumC2099c0, C2105e0 c2105e0, InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super C2108f0> continuation) {
        super(2, continuation);
        this.f6826f = enumC2099c0;
        this.f6827g = c2105e0;
        this.f6828h = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2108f0 c2108f0 = new C2108f0(this.f6826f, this.f6827g, this.f6828h, continuation);
        c2108f0.f6825e = obj;
        return c2108f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C2108f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2105e0.a aVar;
        C2105e0 c2105e0;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        C2105e0 c2105e1;
        Throwable th2;
        C2105e0.a aVar2;
        InterfaceC8346a interfaceC8346a2;
        AtomicReference<C2105e0.a> atomicReference;
        AtomicReference<C2105e0.a> atomicReference2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = this.f6824d;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC18310e.a aVar3 = ((InterfaceC4052G) this.f6825e).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar3);
                    aVar = new C2105e0.a(this.f6826f, (InterfaceC4124r0) aVar3);
                    loop2: while (true) {
                        c2105e0 = this.f6827g;
                        AtomicReference<C2105e0.a> atomicReference3 = c2105e0.f6804a;
                        C2105e0.a aVar4 = atomicReference3.get();
                        if (aVar4 != null && aVar.f6806a.compareTo(aVar4.f6806a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar4, aVar)) {
                                if (aVar4 != null) {
                                    aVar4.f6807b.mo6132a(new C2102d0("Mutation interrupted"));
                                }
                                this.f6825e = aVar;
                                interfaceC8346a = c2105e0.f6805b;
                                this.f6821a = interfaceC8346a;
                                AbstractC18781i abstractC18781i = this.f6828h;
                                this.f6822b = abstractC18781i;
                                this.f6823c = c2105e0;
                                this.f6824d = 1;
                                if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                                    r10 = abstractC18781i;
                                    break loop2;
                                }
                                return enumC18475a;
                            }
                        } while (atomicReference3.get() == aVar4);
                    }
                } else {
                    if (r11 != 1) {
                        if (r11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2105e1 = (C2105e0) this.f6822b;
                        interfaceC8346a2 = this.f6821a;
                        aVar2 = (C2105e0.a) this.f6825e;
                        try {
                            C8541r.m11034b(obj);
                            atomicReference2 = c2105e1.f6804a;
                            while (!atomicReference2.compareAndSet(aVar2, null) && atomicReference2.get() == aVar2) {
                            }
                            interfaceC8346a2.mo10874b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c2105e1.f6804a;
                            while (!atomicReference.compareAndSet(aVar2, null)) {
                            }
                            throw th2;
                        }
                    }
                    C2105e0 c2105e2 = this.f6823c;
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f6822b;
                    interfaceC8346a = this.f6821a;
                    C2105e0.a aVar5 = (C2105e0.a) this.f6825e;
                    C8541r.m11034b(obj);
                    c2105e0 = c2105e2;
                    aVar = aVar5;
                    r10 = interfaceC21233l;
                }
                this.f6825e = aVar;
                this.f6821a = interfaceC8346a;
                this.f6822b = c2105e0;
                this.f6823c = null;
                this.f6824d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != enumC18475a) {
                    c2105e1 = c2105e0;
                    obj = objInvoke;
                    aVar2 = aVar;
                    interfaceC8346a2 = interfaceC8346a;
                    atomicReference2 = c2105e1.f6804a;
                    while (!atomicReference2.compareAndSet(aVar2, null)) {
                    }
                    interfaceC8346a2.mo10874b(null);
                    return obj;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                c2105e1 = c2105e0;
                th2 = th4;
                aVar2 = aVar;
                atomicReference = c2105e1.f6804a;
                while (!atomicReference.compareAndSet(aVar2, null) && atomicReference.get() == aVar2) {
                }
                throw th2;
            }
        } catch (Throwable th5) {
            r11.mo10874b(null);
            throw th5;
        }
    }
}
