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
import p335Q.C4702d;
import p335Q.C4705g;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4711m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.ButtonElevation$animateElevation$2$1", m24904f = "Button.kt", m24905l = {998, 1007}, m24906m = "invokeSuspend")
public final class C23892E extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f79849a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<C4292f, C2134o> f79850b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f79851c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f79852d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23899F f79853e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4708j f79854f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23892E(C2098c<C4292f, C2134o> c2098c, float f10, boolean z10, C23899F c23899f, InterfaceC4708j interfaceC4708j, Continuation<? super C23892E> continuation) {
        super(2, continuation);
        this.f79850b = c2098c;
        this.f79851c = f10;
        this.f79852d = z10;
        this.f79853e = c23899f;
        this.f79854f = interfaceC4708j;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23892E(this.f79850b, this.f79851c, this.f79852d, this.f79853e, this.f79854f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23892E) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r8.m3482e(r1, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        if (p941x0.C24798Z.m30882a(r8, r4, r1, r7.f79854f, r7) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4708j c4702d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f79849a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C4292f, C2134o> c2098c = this.f79850b;
            float f10 = ((C4292f) c2098c.f6784e.getValue()).f14580a;
            float f11 = this.f79851c;
            if (!C4292f.m6472e(f10, f11)) {
                if (this.f79852d) {
                    float f12 = ((C4292f) c2098c.f6784e.getValue()).f14580a;
                    C23899F c23899f = this.f79853e;
                    if (C4292f.m6472e(f12, c23899f.f79901b)) {
                        c4702d = new InterfaceC4711m.b(0L);
                    } else if (C4292f.m6472e(f12, c23899f.f79903d)) {
                        c4702d = new C4705g();
                    } else {
                        c4702d = C4292f.m6472e(f12, c23899f.f79902c) ? new C4702d() : null;
                    }
                    this.f79849a = 2;
                } else {
                    C4292f c4292f = new C4292f(f11);
                    this.f79849a = 1;
                }
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
