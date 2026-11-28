package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p295O1.C4292f;
import p335Q.InterfaceC4708j;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.X3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SelectableChipElevation$animateElevation$2$1", m24904f = "Chip.kt", m24905l = {2562, 2564}, m24906m = "invokeSuspend")
public final class C24028X3 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80546a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<C4292f, C2134o> f80547b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f80548c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f80549d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4708j f80550e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<InterfaceC4708j> f80551f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24028X3(C2098c<C4292f, C2134o> c2098c, float f10, boolean z10, InterfaceC4708j interfaceC4708j, InterfaceC25623t0<InterfaceC4708j> interfaceC25623t0, Continuation<? super C24028X3> continuation) {
        super(2, continuation);
        this.f80547b = c2098c;
        this.f80548c = f10;
        this.f80549d = z10;
        this.f80550e = interfaceC4708j;
        this.f80551f = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24028X3(this.f80547b, this.f80548c, this.f80549d, this.f80550e, this.f80551f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24028X3) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r8.m3482e(r1, r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (p941x0.C24798Z.m30882a(r8, r6, r1, r2, r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80546a;
        InterfaceC4708j interfaceC4708j = this.f80550e;
        InterfaceC25623t0<InterfaceC4708j> interfaceC25623t0 = this.f80551f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C4292f, C2134o> c2098c = this.f80547b;
            float f10 = ((C4292f) c2098c.f6784e.getValue()).f14580a;
            float f11 = this.f80548c;
            if (!C4292f.m6472e(f10, f11)) {
                if (this.f80549d) {
                    InterfaceC4708j value = interfaceC25623t0.getValue();
                    this.f80546a = 2;
                } else {
                    C4292f c4292f = new C4292f(f11);
                    this.f80546a = 1;
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        interfaceC25623t0.setValue(interfaceC4708j);
        return Unit.f64582a;
    }
}
