package p095E7;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116F7.C1342y;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: E7.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.ContainerLibraryAttributesRefresher$refresh$job$1", m24904f = "ContainerLibraryAttributesRefresher.kt", m24905l = {48, 51}, m24906m = "invokeSuspend")
public final class C1019p extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3244a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3245b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1021r f3246c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1019p(C1021r c1021r, Continuation<? super C1019p> continuation) {
        super(2, continuation);
        this.f3246c = c1021r;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1019p c1019p = new C1019p(this.f3246c, continuation);
        c1019p.f3245b = obj;
        return c1019p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1019p) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3244a;
        C1021r c1021r = this.f3246c;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4052G = (InterfaceC4052G) this.f3245b;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            interfaceC4052G = (InterfaceC4052G) this.f3245b;
            C1342y c1342y = c1021r.f3251b;
            this.f3245b = interfaceC4052G;
            this.f3244a = 1;
            obj = c1342y.invoke(this);
            if (obj == enumC18475a) {
            }
            return enumC18475a;
            LibraryAttributes libraryAttributes = (LibraryAttributes) obj;
            C4054H.m6147f(interfaceC4052G);
            c1021r.f3252c.invoke(libraryAttributes);
            C4881o0 c4881o0 = c1021r.f3253d;
            this.f3245b = null;
            this.f3244a = 2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }
}
