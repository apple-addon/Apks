package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p419U0.C6543c;
import p740l0.C20085m1;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;
import p807p0.InterfaceC21358s;

/* JADX INFO: renamed from: b0.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1", m24904f = "CommonContextMenuArea.kt", m24905l = {82, 83}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9652Y extends AbstractC18781i implements InterfaceC21237p<C6543c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f34965a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long f34966b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20448q f34967c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9652Y(C20448q c20448q, Continuation<? super C9652Y> continuation) {
        super(2, continuation);
        this.f34967c = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9652Y c9652y = new C9652Y(this.f34967c, continuation);
        c9652y.f34966b = ((C6543c) obj).f22019a;
        return c9652y;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C6543c c6543c, Continuation<? super Unit> continuation) {
        long j10 = c6543c.f22019a;
        C9652Y c9652y = new C9652Y(this.f34967c, continuation);
        c9652y.f34966b = j10;
        return c9652y.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r8.mo28130a(r3, r4, r7) == r0) goto L17;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f34965a;
        C20448q c20448q = this.f34967c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f34966b = this.f34966b;
            this.f34965a = 1;
            if (c20448q.m26983y() != enumC18475a) {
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
        return Unit.f64582a;
        InterfaceC21358s interfaceC21358s = c20448q.f66395h;
        if (interfaceC21358s != null) {
            C20085m1 c20085m1 = c20448q.f66388a;
            CharSequence charSequence = c20085m1.m26627d().f63340c;
            long j10 = c20085m1.m26627d().f63341d;
            this.f34965a = 2;
        }
        return Unit.f64582a;
    }
}
