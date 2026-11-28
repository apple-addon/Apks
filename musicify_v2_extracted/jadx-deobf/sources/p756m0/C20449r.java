package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116F7.C1335r;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4235n1;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2", m24904f = "TextFieldSelectionState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20449r extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f66433a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66434b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19043E f66435c;

    /* JADX INFO: renamed from: m0.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$1", m24904f = "TextFieldSelectionState.kt", m24905l = {493}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66436a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66437b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f66438c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
            super(2, continuation);
            this.f66437b = c20448q;
            this.f66438c = interfaceC19043E;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66438c, continuation, this.f66437b);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66436a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66436a = 1;
                if (this.f66437b.m26967i(this.f66438c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: m0.r$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$2", m24904f = "TextFieldSelectionState.kt", m24905l = {494}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66439a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66440b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f66441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
            super(2, continuation);
            this.f66440b = c20448q;
            this.f66441c = interfaceC19043E;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f66441c, continuation, this.f66440b);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66439a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66439a = 1;
                if (C20448q.m26958a(this.f66440b, this.f66441c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: m0.r$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2$3", m24904f = "TextFieldSelectionState.kt", m24905l = {496}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66442a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC19043E f66443b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20448q f66444c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
            super(2, continuation);
            this.f66443b = interfaceC19043E;
            this.f66444c = c20448q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f66443b, continuation, this.f66444c);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66442a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C1335r c1335r = new C1335r(this.f66444c, 13);
                this.f66442a = 1;
                if (C4235n1.m6399e(this.f66443b, null, null, c1335r, this, 7) == enumC18475a) {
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
    public C20449r(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
        super(2, continuation);
        this.f66434b = c20448q;
        this.f66435c = interfaceC19043E;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20449r c20449r = new C20449r(this.f66435c, continuation, this.f66434b);
        c20449r.f66433a = obj;
        return c20449r;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InterfaceC4124r0> continuation) {
        return ((C20449r) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f66433a;
        EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
        C20448q c20448q = this.f66434b;
        InterfaceC19043E interfaceC19043E = this.f66435c;
        C4101g.m6221c(interfaceC4052G, null, enumC4056I, new a(interfaceC19043E, null, c20448q), 1);
        C4101g.m6221c(interfaceC4052G, null, enumC4056I, new b(interfaceC19043E, null, c20448q), 1);
        return C4101g.m6221c(interfaceC4052G, null, enumC4056I, new c(interfaceC19043E, null, c20448q), 1);
    }
}
