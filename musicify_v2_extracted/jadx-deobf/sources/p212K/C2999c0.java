package p212K;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p066D0.C0732b;
import p292Nj.C4054H;
import p293O.C4235n1;
import p293O.C4244q1;
import p293O.InterfaceC4152E0;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: K.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2999c0 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2990Z f9746a;

    /* JADX INFO: renamed from: K.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", m24904f = "Clickable.kt", m24905l = {1047}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f9747a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4152E0 f9748b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f9749c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2990Z f9750d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2990Z c2990z, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f9750d = c2990z;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4152E0 interfaceC4152E0, C6543c c6543c, Continuation<? super Unit> continuation) {
            long j10 = c6543c.f22019a;
            a aVar = new a(this.f9750d, continuation);
            aVar.f9748b = interfaceC4152E0;
            aVar.f9749c = j10;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objM6146e;
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9747a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4152E0 interfaceC4152E0 = this.f9748b;
                long j10 = this.f9749c;
                C2990Z c2990z = this.f9750d;
                if (c2990z.f9700X) {
                    this.f9747a = 1;
                    InterfaceC4709k interfaceC4709k = c2990z.f9695Q;
                    if (interfaceC4709k == null || (objM6146e = C4054H.m6146e(new C3007f(interfaceC4152E0, j10, interfaceC4709k, c2990z, null), this)) != obj2) {
                        objM6146e = Unit.f64582a;
                    }
                    if (objM6146e == obj2) {
                        return obj2;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    public C2999c0(C2990Z c2990z) {
        this.f9746a = c2990z;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        C2990Z c2990z = this.f9746a;
        C0732b c0732b = (!c2990z.f9700X || c2990z.f9678o0 == null) ? null : new C0732b(c2990z, 1);
        a aVar = new a(c2990z, null);
        C2996b0 c2996b0 = new C2996b0(c2990z, 0);
        C4235n1.a aVar2 = C4235n1.f14293a;
        Object objM6146e = C4054H.m6146e(new C4244q1(interfaceC19043E, aVar, c0732b, null, c2996b0, null), continuation);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6146e != enumC18475a) {
            objM6146e = Unit.f64582a;
        }
        return objM6146e == enumC18475a ? objM6146e : Unit.f64582a;
    }
}
