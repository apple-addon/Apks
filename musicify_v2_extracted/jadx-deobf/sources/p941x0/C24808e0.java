package p941x0;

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
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p537Zj.InterfaceC8346a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: x0.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.InternalMutatorMutex$mutate$2", m24904f = "InternalMutatorMutex.kt", m24905l = {C13449BR.hometown, 103}, m24906m = "invokeSuspend")
public final class C24808e0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f84447a;

    /* JADX INFO: renamed from: b */
    public Object f84448b;

    /* JADX INFO: renamed from: c */
    public C24806d0 f84449c;

    /* JADX INFO: renamed from: d */
    public int f84450d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f84451e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC2970O0 f84452f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C24806d0 f84453g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18781i f84454h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C24808e0(EnumC2970O0 enumC2970O0, C24806d0 c24806d0, InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super C24808e0> continuation) {
        super(2, continuation);
        this.f84452f = enumC2970O0;
        this.f84453g = c24806d0;
        this.f84454h = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C24808e0 c24808e0 = new C24808e0(this.f84452f, this.f84453g, this.f84454h, continuation);
        c24808e0.f84451e = obj;
        return c24808e0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C24808e0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C24806d0.a aVar;
        C24806d0 c24806d0;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        C24806d0 c24806d1;
        Throwable th2;
        C24806d0.a aVar2;
        InterfaceC8346a interfaceC8346a2;
        AtomicReference<C24806d0.a> atomicReference;
        AtomicReference<C24806d0.a> atomicReference2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = this.f84450d;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC18310e.a aVar3 = ((InterfaceC4052G) this.f84451e).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar3);
                    aVar = new C24806d0.a(this.f84452f, (InterfaceC4124r0) aVar3);
                    loop2: while (true) {
                        c24806d0 = this.f84453g;
                        AtomicReference<C24806d0.a> atomicReference3 = c24806d0.f84439a;
                        C24806d0.a aVar4 = atomicReference3.get();
                        if (aVar4 != null && aVar.f84441a.compareTo(aVar4.f84441a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar4, aVar)) {
                                if (aVar4 != null) {
                                    aVar4.f84442b.mo6132a(null);
                                }
                                this.f84451e = aVar;
                                interfaceC8346a = c24806d0.f84440b;
                                this.f84447a = interfaceC8346a;
                                AbstractC18781i abstractC18781i = this.f84454h;
                                this.f84448b = abstractC18781i;
                                this.f84449c = c24806d0;
                                this.f84450d = 1;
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
                        c24806d1 = (C24806d0) this.f84448b;
                        interfaceC8346a2 = this.f84447a;
                        aVar2 = (C24806d0.a) this.f84451e;
                        try {
                            C8541r.m11034b(obj);
                            atomicReference2 = c24806d1.f84439a;
                            while (!atomicReference2.compareAndSet(aVar2, null) && atomicReference2.get() == aVar2) {
                            }
                            interfaceC8346a2.mo10874b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c24806d1.f84439a;
                            while (!atomicReference.compareAndSet(aVar2, null)) {
                            }
                            throw th2;
                        }
                    }
                    C24806d0 c24806d2 = this.f84449c;
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f84448b;
                    interfaceC8346a = this.f84447a;
                    C24806d0.a aVar5 = (C24806d0.a) this.f84451e;
                    C8541r.m11034b(obj);
                    c24806d0 = c24806d2;
                    aVar = aVar5;
                    r10 = interfaceC21233l;
                }
                this.f84451e = aVar;
                this.f84447a = interfaceC8346a;
                this.f84448b = c24806d0;
                this.f84449c = null;
                this.f84450d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != enumC18475a) {
                    c24806d1 = c24806d0;
                    obj = objInvoke;
                    aVar2 = aVar;
                    interfaceC8346a2 = interfaceC8346a;
                    atomicReference2 = c24806d1.f84439a;
                    while (!atomicReference2.compareAndSet(aVar2, null)) {
                    }
                    interfaceC8346a2.mo10874b(null);
                    return obj;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                c24806d1 = c24806d0;
                th2 = th4;
                aVar2 = aVar;
                atomicReference = c24806d1.f84439a;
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
