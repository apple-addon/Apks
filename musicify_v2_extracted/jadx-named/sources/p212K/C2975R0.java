package p212K;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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

/* JADX INFO: renamed from: K.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.MutatorMutex$mutate$2", m24904f = "MutatorMutex.kt", m24905l = {C13449BR.isDarkBG, 127}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2975R0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f9636a;

    /* JADX INFO: renamed from: b */
    public Object f9637b;

    /* JADX INFO: renamed from: c */
    public C2974Q0 f9638c;

    /* JADX INFO: renamed from: d */
    public int f9639d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f9640e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC2970O0 f9641f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C2974Q0 f9642g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18781i f9643h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2975R0(EnumC2970O0 enumC2970O0, C2974Q0 c2974q0, InterfaceC21233l<? super Continuation<Object>, ? extends Object> interfaceC21233l, Continuation<? super C2975R0> continuation) {
        super(2, continuation);
        this.f9641f = enumC2970O0;
        this.f9642g = c2974q0;
        this.f9643h = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.l] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2975R0 c2975r0 = new C2975R0(this.f9641f, this.f9642g, this.f9643h, continuation);
        c2975r0.f9640e = obj;
        return c2975r0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C2975R0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [oi.l] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2974Q0.a aVar;
        C2974Q0 c2974q0;
        InterfaceC8346a interfaceC8346a;
        ?? r10;
        C2974Q0 c2974q1;
        Throwable th2;
        C2974Q0.a aVar2;
        InterfaceC8346a interfaceC8346a2;
        AtomicReference<C2974Q0.a> atomicReference;
        AtomicReference<C2974Q0.a> atomicReference2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = this.f9639d;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC18310e.a aVar3 = ((InterfaceC4052G) this.f9640e).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar3);
                    aVar = new C2974Q0.a(this.f9641f, (InterfaceC4124r0) aVar3);
                    c2974q0 = this.f9642g;
                    C2974Q0.m4798a(c2974q0, aVar);
                    this.f9640e = aVar;
                    interfaceC8346a = c2974q0.f9633b;
                    this.f9636a = interfaceC8346a;
                    AbstractC18781i abstractC18781i = this.f9643h;
                    this.f9637b = abstractC18781i;
                    this.f9638c = c2974q0;
                    this.f9639d = 1;
                    if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                        r10 = abstractC18781i;
                    }
                    return enumC18475a;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2974q1 = (C2974Q0) this.f9637b;
                    interfaceC8346a2 = this.f9636a;
                    aVar2 = (C2974Q0.a) this.f9640e;
                    try {
                        C8541r.m11034b(obj);
                        atomicReference2 = c2974q1.f9632a;
                        while (!atomicReference2.compareAndSet(aVar2, null) && atomicReference2.get() == aVar2) {
                        }
                        interfaceC8346a2.mo10874b(null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        atomicReference = c2974q1.f9632a;
                        while (!atomicReference.compareAndSet(aVar2, null)) {
                        }
                        throw th2;
                    }
                }
                C2974Q0 c2974q2 = this.f9638c;
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f9637b;
                interfaceC8346a = this.f9636a;
                C2974Q0.a aVar4 = (C2974Q0.a) this.f9640e;
                C8541r.m11034b(obj);
                c2974q0 = c2974q2;
                aVar = aVar4;
                r10 = interfaceC21233l;
                this.f9640e = aVar;
                this.f9636a = interfaceC8346a;
                this.f9637b = c2974q0;
                this.f9638c = null;
                this.f9639d = 2;
                Object objInvoke = r10.invoke(this);
                if (objInvoke != enumC18475a) {
                    c2974q1 = c2974q0;
                    obj = objInvoke;
                    aVar2 = aVar;
                    interfaceC8346a2 = interfaceC8346a;
                    atomicReference2 = c2974q1.f9632a;
                    while (!atomicReference2.compareAndSet(aVar2, null)) {
                    }
                    interfaceC8346a2.mo10874b(null);
                    return obj;
                }
                return enumC18475a;
            } catch (Throwable th4) {
                c2974q1 = c2974q0;
                th2 = th4;
                aVar2 = aVar;
                atomicReference = c2974q1.f9632a;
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
