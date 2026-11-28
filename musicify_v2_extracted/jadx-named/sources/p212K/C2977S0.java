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
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.MutatorMutex$mutateWith$2", m24904f = "MutatorMutex.kt", m24905l = {C13449BR.isDarkBG, C13449BR.hiddenOnSocialProfile}, m24906m = "invokeSuspend", m24907v = 1)
public final class C2977S0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public InterfaceC8346a f9648a;

    /* JADX INFO: renamed from: b */
    public Object f9649b;

    /* JADX INFO: renamed from: c */
    public Object f9650c;

    /* JADX INFO: renamed from: d */
    public C2974Q0 f9651d;

    /* JADX INFO: renamed from: e */
    public int f9652e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9653f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ EnumC2970O0 f9654g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2974Q0 f9655h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC18781i f9656j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f9657k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2977S0(EnumC2970O0 enumC2970O0, C2974Q0 c2974q0, InterfaceC21237p<Object, ? super Continuation<Object>, ? extends Object> interfaceC21237p, Object obj, Continuation<? super C2977S0> continuation) {
        super(2, continuation);
        this.f9654g = enumC2970O0;
        this.f9655h = c2974q0;
        this.f9656j = (AbstractC18781i) interfaceC21237p;
        this.f9657k = obj;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2977S0 c2977s0 = new C2977S0(this.f9654g, this.f9655h, this.f9656j, this.f9657k, continuation);
        c2977s0.f9653f = obj;
        return c2977s0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<Object> continuation) {
        return ((C2977S0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Zj.a, int] */
    /* JADX WARN: Type inference failed for: r6v1, types: [oi.p] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C2974Q0.a aVar;
        C2974Q0 c2974q0;
        InterfaceC8346a interfaceC8346a;
        Object obj2;
        ?? r10;
        C2974Q0 c2974q1;
        Throwable th2;
        C2974Q0.a aVar2;
        InterfaceC8346a interfaceC8346a2;
        AtomicReference<C2974Q0.a> atomicReference;
        AtomicReference<C2974Q0.a> atomicReference2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = this.f9652e;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC18310e.a aVar3 = ((InterfaceC4052G) this.f9653f).getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
                    C19981l.m26522d(aVar3);
                    aVar = new C2974Q0.a(this.f9654g, (InterfaceC4124r0) aVar3);
                    c2974q0 = this.f9655h;
                    C2974Q0.m4798a(c2974q0, aVar);
                    this.f9653f = aVar;
                    interfaceC8346a = c2974q0.f9633b;
                    this.f9648a = interfaceC8346a;
                    AbstractC18781i abstractC18781i = this.f9656j;
                    this.f9649b = abstractC18781i;
                    Object obj3 = this.f9657k;
                    this.f9650c = obj3;
                    this.f9651d = c2974q0;
                    this.f9652e = 1;
                    if (interfaceC8346a.mo10873a(this) != enumC18475a) {
                        obj2 = obj3;
                        r10 = abstractC18781i;
                    }
                    return enumC18475a;
                }
                if (r11 != 1) {
                    if (r11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c2974q1 = (C2974Q0) this.f9649b;
                    interfaceC8346a2 = this.f9648a;
                    aVar2 = (C2974Q0.a) this.f9653f;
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
                C2974Q0 c2974q2 = this.f9651d;
                obj2 = this.f9650c;
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) this.f9649b;
                InterfaceC8346a interfaceC8346a3 = this.f9648a;
                C2974Q0.a aVar4 = (C2974Q0.a) this.f9653f;
                C8541r.m11034b(obj);
                r10 = interfaceC21237p;
                interfaceC8346a = interfaceC8346a3;
                c2974q0 = c2974q2;
                aVar = aVar4;
                this.f9653f = aVar;
                this.f9648a = interfaceC8346a;
                this.f9649b = c2974q0;
                this.f9650c = null;
                this.f9651d = null;
                this.f9652e = 2;
                Object objInvoke = r10.invoke(obj2, this);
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
