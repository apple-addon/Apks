package p629f0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p087E.C0911a;
import p293O.C4235n1;
import p419U0.C6543c;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: f0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.contextmenu.gestures.RightClickGesturesKt$onRightClickDown$2", m24904f = "RightClickGestures.kt", m24905l = {32, 35}, m24906m = "invokeSuspend", m24907v = 1)
public final class C18353b extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f58990a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f58991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<C6543c, Unit> f58992c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C18353b(InterfaceC21233l<? super C6543c, Unit> interfaceC21233l, Continuation<? super C18353b> continuation) {
        super(2, continuation);
        this.f58992c = interfaceC21233l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C18353b c18353b = new C18353b(this.f58992c, continuation);
        c18353b.f58991b = obj;
        return c18353b;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
        return ((C18353b) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r7 == r0) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC19060c interfaceC19060c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f58990a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC19060c = (InterfaceC19060c) this.f58991b;
            this.f58991b = interfaceC19060c;
            this.f58990a = 1;
            obj = C0911a.m1570b(interfaceC19060c, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC19060c = (InterfaceC19060c) this.f58991b;
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C19081x c19081x = (C19081x) obj;
        if (c19081x != null) {
            c19081x.m25297a();
        }
        return Unit.f64582a;
        C19081x c19081x2 = (C19081x) obj;
        c19081x2.m25297a();
        this.f58992c.invoke(new C6543c(c19081x2.f61095c));
        this.f58991b = null;
        this.f58990a = 2;
        C4235n1.a aVar = C4235n1.f14293a;
        obj = C4235n1.m6403i(interfaceC19060c, EnumC19073p.Main, this);
    }
}
