package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p010Aa.C0095a;
import p116F7.C1339v;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.C4219i0;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: m0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2", m24904f = "TextFieldSelectionState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20420A extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f66266a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66267b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC19043E f66268c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f66269d;

    /* JADX INFO: renamed from: m0.A$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$1", m24904f = "TextFieldSelectionState.kt", m24905l = {506}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66270a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66271b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f66272c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
            super(2, continuation);
            this.f66271b = c20448q;
            this.f66272c = interfaceC19043E;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f66272c, continuation, this.f66271b);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66270a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66270a = 1;
                if (this.f66271b.m26967i(this.f66272c, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: m0.A$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$2", m24904f = "TextFieldSelectionState.kt", m24905l = {508}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66273a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC19043E f66274b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20448q f66275c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f66276d;

        /* JADX INFO: renamed from: m0.A$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20448q f66277a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ boolean f66278b;

            public a(C20448q c20448q, boolean z10) {
                this.f66277a = c20448q;
                this.f66278b = z10;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q, boolean z10) {
            super(2, continuation);
            this.f66274b = interfaceC19043E;
            this.f66275c = c20448q;
            this.f66276d = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f66274b, continuation, this.f66275c, this.f66276d);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66273a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C20448q c20448q = this.f66275c;
                a aVar = new a(c20448q, this.f66276d);
                C1339v c1339v = new C1339v(c20448q, 5);
                this.f66273a = 1;
                Object objM6373b = C4219i0.m6373b(this.f66274b, new C20434c(aVar, c1339v, null), this);
                if (objM6373b != obj2) {
                    objM6373b = Unit.f64582a;
                }
                if (objM6373b == obj2) {
                    return obj2;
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

    /* JADX INFO: renamed from: m0.A$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2$4", m24904f = "TextFieldSelectionState.kt", m24905l = {526}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66279a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20448q f66280b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f66281c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f66282d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q, boolean z10) {
            super(2, continuation);
            this.f66280b = c20448q;
            this.f66281c = interfaceC19043E;
            this.f66282d = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            boolean z10 = this.f66282d;
            return new c(this.f66281c, continuation, this.f66280b, z10);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66279a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f66279a = 1;
                if (C20448q.m26959b(this.f66280b, this.f66281c, this.f66282d, this) == enumC18475a) {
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
    public C20420A(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q, boolean z10) {
        super(2, continuation);
        this.f66267b = c20448q;
        this.f66268c = interfaceC19043E;
        this.f66269d = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        boolean z10 = this.f66269d;
        C20420A c20420a = new C20420A(this.f66268c, continuation, this.f66267b, z10);
        c20420a.f66266a = obj;
        return c20420a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super InterfaceC4124r0> continuation) {
        return ((C20420A) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f66266a;
        EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
        C20448q c20448q = this.f66267b;
        InterfaceC19043E interfaceC19043E = this.f66268c;
        C4101g.m6221c(interfaceC4052G, null, enumC4056I, new a(interfaceC19043E, null, c20448q), 1);
        boolean z10 = this.f66269d;
        C4101g.m6221c(interfaceC4052G, null, enumC4056I, new b(interfaceC19043E, null, c20448q, z10), 1).mo6129G(new C0095a(c20448q, 15));
        return C4101g.m6221c(interfaceC4052G, null, enumC4056I, new c(interfaceC19043E, null, c20448q, z10), 1);
    }
}
