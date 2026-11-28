package p822q0;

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

/* JADX INFO: renamed from: q0.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.InternalMutatorMutex$mutate$2", m24904f = "InternalMutatorMutex.kt", m24905l = {C13449BR.horizontalMargin, 103}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21796f0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f70864a;

    /* JADX INFO: renamed from: b */
    public Object f70865b;

    /* JADX INFO: renamed from: c */
    public C21793e0 f70866c;

    /* JADX INFO: renamed from: d */
    public int f70867d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f70868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC2970O0 f70869f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C21793e0 f70870g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18781i f70871h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C21796f0(EnumC2970O0 enumC2970O0, C21793e0 c21793e0, InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super C21796f0> continuation) {
        super(2, continuation);
        this.f70869f = enumC2970O0;
        this.f70870g = c21793e0;
        this.f70871h = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21796f0 c21796f0 = new C21796f0(this.f70869f, this.f70870g, this.f70871h, continuation);
        c21796f0.f70868e = obj;
        return c21796f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C21796f0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C21793e0.a aVar;
        C21793e0 c21793e0;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        C21793e0 c21793e1;
        Throwable th2;
        C21793e0.a aVar2;
        InterfaceC8346a interfaceC8346a2;
        AtomicReference<C21793e0.a> atomicReference;
        AtomicReference<C21793e0.a> atomicReference2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = this.f70867d;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC18310e.a aVar3 = ((InterfaceC4052G) this.f70868e).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar3);
                    aVar = new C21793e0.a(this.f70869f, (InterfaceC4124r0) aVar3);
                    loop2: while (true) {
                        c21793e0 = this.f70870g;
                        AtomicReference<C21793e0.a> atomicReference3 = c21793e0.f70838a;
                        C21793e0.a aVar4 = atomicReference3.get();
                        if (aVar4 != null && aVar.f70840a.compareTo(aVar4.f70840a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(aVar4, aVar)) {
                                if (aVar4 != null) {
                                    aVar4.f70841b.mo6132a(null);
                                }
                                this.f70868e = aVar;
                                interfaceC8346a = c21793e0.f70839b;
                                this.f70864a = interfaceC8346a;
                                AbstractC18781i abstractC18781i = this.f70871h;
                                this.f70865b = abstractC18781i;
                                this.f70866c = c21793e0;
                                this.f70867d = 1;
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
                        c21793e1 = (C21793e0) this.f70865b;
                        interfaceC8346a2 = this.f70864a;
                        aVar2 = (C21793e0.a) this.f70868e;
                        try {
                            C8541r.m11034b(obj);
                            atomicReference2 = c21793e1.f70838a;
                            while (!atomicReference2.compareAndSet(aVar2, null) && atomicReference2.get() == aVar2) {
                            }
                            interfaceC8346a2.mo10874b(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            atomicReference = c21793e1.f70838a;
                            while (!atomicReference.compareAndSet(aVar2, null)) {
                            }
                            throw th2;
                        }
                    }
                    C21793e0 c21793e2 = this.f70866c;
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f70865b;
                    interfaceC8346a = this.f70864a;
                    C21793e0.a aVar5 = (C21793e0.a) this.f70868e;
                    C8541r.m11034b(obj);
                    c21793e0 = c21793e2;
                    aVar = aVar5;
                    r10 = interfaceC21233l;
                }
                this.f70868e = aVar;
                this.f70864a = interfaceC8346a;
                this.f70865b = c21793e0;
                this.f70866c = null;
                this.f70867d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != enumC18475a) {
                    c21793e1 = c21793e0;
                    obj = objInvoke;
                    aVar2 = aVar;
                    interfaceC8346a2 = interfaceC8346a;
                    atomicReference2 = c21793e1.f70838a;
                    while (!atomicReference2.compareAndSet(aVar2, null)) {
                    }
                    interfaceC8346a2.mo10874b(null);
                    return obj;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                c21793e1 = c21793e0;
                th2 = th4;
                aVar2 = aVar;
                atomicReference = c21793e1.f70838a;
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
