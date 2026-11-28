package p807p0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p170I.C2098c;
import p170I.C2137p;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p389Sb.C6166w1;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: p0.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", m24904f = "SelectionMagnifier.kt", m24905l = {83}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21318W extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69242a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69243b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25516D1<C6543c> f69244c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2098c<C6543c, C2137p> f69245d;

    /* JADX INFO: renamed from: p0.W$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2098c<C6543c, C2137p> f69246a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4052G f69247b;

        public a(C2098c<C6543c, C2137p> c2098c, InterfaceC4052G interfaceC4052G) {
            this.f69246a = c2098c;
            this.f69247b = interfaceC4052G;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            long j10 = ((C6543c) obj).f22019a;
            C2098c<C6543c, C2137p> c2098c = this.f69246a;
            if ((c2098c.m3481d().f22019a & 9223372034707292159L) == 9205357640488583168L || (j10 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (c2098c.m3481d().f22019a & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                Object objM3482e = c2098c.m3482e(new C6543c(j10), continuation);
                return objM3482e == EnumC18475a.COROUTINE_SUSPENDED ? objM3482e : Unit.f64582a;
            }
            C4101g.m6221c(this.f69247b, null, null, new C21317V(c2098c, j10, null), 3);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21318W(InterfaceC25516D1<C6543c> interfaceC25516D1, C2098c<C6543c, C2137p> c2098c, Continuation<? super C21318W> continuation) {
        super(2, continuation);
        this.f69244c = interfaceC25516D1;
        this.f69245d = c2098c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21318W c21318w = new C21318W(this.f69244c, this.f69245d, continuation);
        c21318w.f69243b = obj;
        return c21318w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21318W) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69242a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f69243b;
            C4877m0 c4877m0M1097l = C0558f.m1097l(new C6166w1(this.f69244c, 12));
            a aVar = new a(this.f69245d, interfaceC4052G);
            this.f69242a = 1;
            if (c4877m0M1097l.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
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
