package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", m24904f = "MouseWheelScrollable.kt", m24905l = {135, 138}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4261w0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14482a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14483b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4237o0 f14484c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4261w0(C4237o0 c4237o0, Continuation<? super C4261w0> continuation) {
        super(2, continuation);
        this.f14484c = c4237o0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4261w0 c4261w0 = new C4261w0(this.f14484c, continuation);
        c4261w0.f14483b = obj;
        return c4261w0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4261w0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:7:0x0013, B:18:0x0033, B:20:0x003d, B:24:0x004d, B:15:0x0028), top: B:32:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (p293O.C4237o0.m6404a(r2, r3, r4, r5, r6, r7) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006b -> B:9:0x0017). Please report as a decompilation issue!!! */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        InterfaceC4052G interfaceC4052G2;
        C4261w0 c4261w0;
        Object objMo6939F;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14482a;
        C4237o0 c4237o0 = this.f14484c;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                interfaceC4052G = (InterfaceC4052G) this.f14483b;
                if (C4130u0.m6269m(interfaceC4052G.getCoroutineContext())) {
                    c4237o0.f14330g = null;
                    return Unit.f64582a;
                }
                C4677c c4677c = c4237o0.f14328e;
                this.f14483b = interfaceC4052G;
                this.f14482a = 1;
                objMo6939F = c4677c.mo6939F(this);
                if (objMo6939F == enumC18475a) {
                    interfaceC4052G2 = interfaceC4052G;
                    obj = objMo6939F;
                    C4237o0.a aVar = (C4237o0.a) obj;
                    float fMo6312A1 = c4237o0.f14327d.mo6312A1(C4231m0.f14266a);
                    float fMo6312A2 = c4237o0.f14327d.mo6312A1(C4231m0.f14267b);
                    C4232m1 c4232m1 = c4237o0.f14324a;
                    this.f14483b = interfaceC4052G2;
                    this.f14482a = 2;
                    c4261w0 = this;
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G2 = (InterfaceC4052G) this.f14483b;
                C8541r.m11034b(obj);
                C4237o0.a aVar2 = (C4237o0.a) obj;
                float fMo6312A3 = c4237o0.f14327d.mo6312A1(C4231m0.f14266a);
                float fMo6312A4 = c4237o0.f14327d.mo6312A1(C4231m0.f14267b);
                C4232m1 c4232m2 = c4237o0.f14324a;
                this.f14483b = interfaceC4052G2;
                this.f14482a = 2;
                c4261w0 = this;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G2 = (InterfaceC4052G) this.f14483b;
                C8541r.m11034b(obj);
                c4261w0 = this;
            }
            interfaceC4052G = interfaceC4052G2;
            this = c4261w0;
            if (C4130u0.m6269m(interfaceC4052G.getCoroutineContext())) {
                c4237o0.f14330g = null;
                return Unit.f64582a;
            }
            C4677c c4677c2 = c4237o0.f14328e;
            this.f14483b = interfaceC4052G;
            this.f14482a = 1;
            objMo6939F = c4677c2.mo6939F(this);
            if (objMo6939F == enumC18475a) {
                interfaceC4052G2 = interfaceC4052G;
                obj = objMo6939F;
                C4237o0.a aVar3 = (C4237o0.a) obj;
                float fMo6312A5 = c4237o0.f14327d.mo6312A1(C4231m0.f14266a);
                float fMo6312A6 = c4237o0.f14327d.mo6312A1(C4231m0.f14267b);
                C4232m1 c4232m3 = c4237o0.f14324a;
                this.f14483b = interfaceC4052G2;
                this.f14482a = 2;
                c4261w0 = this;
            }
            return enumC18475a;
        } catch (Throwable th2) {
            c4237o0.f14330g = null;
            throw th2;
        }
    }
}
