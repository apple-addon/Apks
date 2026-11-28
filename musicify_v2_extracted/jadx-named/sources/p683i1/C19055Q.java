package p683i1;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: i1.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", m24904f = "SuspendingPointerInputFilter.kt", m24905l = {882, 883}, m24906m = "invokeSuspend", m24907v = 1)
public final class C19055Q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f61012a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f61013b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19057T.a<Object> f61014c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19055Q(long j10, C19057T.a<Object> aVar, Continuation<? super C19055Q> continuation) {
        super(2, continuation);
        this.f61013b = j10;
        this.f61014c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19055Q(this.f61013b, this.f61014c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19055Q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (p292Nj.C4075S.m6178b(8, r10) == r0) goto L15;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f61012a;
        long j10 = this.f61013b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f61012a = 1;
            if (C4075S.m6178b(j10 - 8, this) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C4111l c4111l = this.f61014c.f61031c;
        if (c4111l != null) {
            c4111l.resumeWith(C8541r.m11033a(new C19074q(j10)));
        }
        return Unit.f64582a;
        this.f61012a = 2;
    }
}
