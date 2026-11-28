package p756m0;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p048C4.C0558f;
import p212K.C2964L0;
import p212K.C3034o;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4877m0;
import p355Qj.C4890t;
import p377S.C5570Z;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2", m24904f = "TextFieldSelectionState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20422C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f66286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66287b;

    /* JADX INFO: renamed from: m0.C$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$1", m24904f = "TextFieldSelectionState.kt", m24905l = {538}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66288a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66289b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20448q c20448q, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66289b = c20448q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66289b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66288a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66288a = 1;
                C20448q c20448q = this.f66289b;
                c20448q.getClass();
                C4877m0 c4877m0M1097l = C0558f.m1097l(new C0319i(c20448q, 9));
                C20453v c20453v = C20453v.f66459a;
                C3034o c3034o = C4890t.f16409a;
                C19981l.m26523e(c20453v, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
                C19968J.m26506d(2, c20453v);
                Object objCollect = C12947Q0.m16686p(C4890t.m7128a(c4877m0M1097l, c3034o, c20453v), 1).collect(new C20454w(c20448q), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    /* JADX INFO: renamed from: m0.C$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$startToolbarAndHandlesVisibilityObserver$2$2", m24904f = "TextFieldSelectionState.kt", m24905l = {539}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66290a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66291b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C20448q c20448q, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f66291b = c20448q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f66291b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66290a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66290a = 1;
                C20448q c20448q = this.f66291b;
                c20448q.getClass();
                Object objCollect = C4890t.m7128a(C0558f.m1097l(new C2964L0(c20448q, 7)), new C5570Z(6), C4890t.f16410b).collect(new C20455x(c20448q), this);
                if (objCollect != enumC18475a) {
                    objCollect = Unit.f64582a;
                }
                if (objCollect == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20422C(C20448q c20448q, Continuation<? super C20422C> continuation) {
        super(2, continuation);
        this.f66287b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20422C c20422c = new C20422C(this.f66287b, continuation);
        c20422c.f66286a = obj;
        return c20422c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InterfaceC4124r0> continuation) {
        return ((C20422C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f66286a;
        C20448q c20448q = this.f66287b;
        C4101g.m6221c(interfaceC4052G, null, null, new a(c20448q, null), 3);
        return C4101g.m6221c(interfaceC4052G, null, null, new b(c20448q, null), 3);
    }
}
