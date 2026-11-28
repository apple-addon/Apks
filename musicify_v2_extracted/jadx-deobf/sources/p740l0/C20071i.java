package p740l0;

import ai.C8531h;
import ai.C8541r;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p089E1.C0982q;
import p170I.C2085W0;
import p252M.AbstractC3563a;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p377S.C5591g0;
import p723k0.C19631a;
import p723k0.C19632b;
import p723k0.C19635e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21408P0;
import p808p1.InterfaceC21417U0;
import p808p1.InterfaceC21475p1;
import p984z0.C25602m0;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", m24904f = "AndroidTextInputSession.android.kt", m24905l = {127}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20071i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<?>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64864a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f64865b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4869i0<Unit> f64866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20085m1 f64867d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20082l1 f64868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20092p f64869f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21417U0 f64870g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0982q f64871h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ AbstractC3563a f64872j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C20052b1.e.a.C26239a f64873k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0319i f64874l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21475p1 f64875x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C5591g0 f64876y;

    /* JADX INFO: renamed from: l0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", m24904f = "AndroidTextInputSession.android.kt", m24905l = {89}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64877a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20085m1 f64878b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20092p f64879c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20085m1 c20085m1, C20092p c20092p, Continuation continuation) {
            super(2, continuation);
            this.f64878b = c20085m1;
            this.f64879c = c20092p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64878b, this.f64879c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [l0.h] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64877a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final C20092p c20092p = this.f64879c;
                ?? r10 = new C19635e.a() { // from class: l0.h
                    @Override // p723k0.C19635e.a
                    /* JADX INFO: renamed from: a */
                    public final void mo26205a(C19632b c19632b, C19632b c19632b2, boolean z10) {
                        long j10 = c19632b.f63341d;
                        long j11 = c19632b2.f63341d;
                        C20092p c20092p2 = c20092p;
                        if (z10) {
                            c20092p2.m26638a().restartInput(c20092p2.f64974a);
                            return;
                        }
                        boolean zM31987c = C25664W.m31987c(j10, j11);
                        C25664W c25664w = c19632b2.f63342e;
                        if (zM31987c && C19981l.m26521c(c19632b.f63342e, c25664w)) {
                            return;
                        }
                        c20092p2.m26638a().updateSelection(c20092p2.f64974a, C25664W.m31991g(j11), C25664W.m31990f(j11), c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1, c25664w != null ? C25664W.m31990f(c25664w.f88247a) : -1);
                    }
                };
                this.f64877a = 1;
                if (this.f64878b.m26625b(r10, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: l0.i$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", m24904f = "AndroidTextInputSession.android.kt", m24905l = {114, 115}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64880a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4869i0<Unit> f64881b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20092p f64882c;

        /* JADX INFO: renamed from: l0.i$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C20092p f64883a;

            public a(C20092p c20092p) {
                this.f64883a = c20092p;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f64883a.mo26639b();
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4869i0 interfaceC4869i0, C20092p c20092p, Continuation continuation) {
            super(2, continuation);
            this.f64881b = interfaceC4869i0;
            this.f64882c = c20092p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f64881b, this.f64882c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (r4.f64881b.collect(r5, r4) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64880a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C2085W0 c2085w0 = new C2085W0(8);
                this.f64880a = 1;
                if (C25602m0.m31794b(c2085w0, this) != enumC18475a) {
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
            throw new C8531h();
            a aVar = new a(this.f64882c);
            this.f64880a = 2;
        }
    }

    /* JADX INFO: renamed from: l0.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20004E f64884a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20085m1 f64885b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20092p f64886c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20052b1.e.a.C26239a f64887d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractC3563a f64888e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C19998B f64889f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C20082l1 f64890g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C0319i f64891h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC21475p1 f64892i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C5591g0 f64893j;

        public c(C20004E c20004e, C20085m1 c20085m1, C20092p c20092p, C20052b1.e.a.C26239a c26239a, AbstractC3563a abstractC3563a, C19998B c19998b, C20082l1 c20082l1, C0319i c0319i, InterfaceC21475p1 interfaceC21475p1, C5591g0 c5591g0) {
            this.f64885b = c20085m1;
            this.f64886c = c20092p;
            this.f64887d = c26239a;
            this.f64888e = abstractC3563a;
            this.f64889f = c19998b;
            this.f64890g = c20082l1;
            this.f64891h = c0319i;
            this.f64892i = interfaceC21475p1;
            this.f64893j = c5591g0;
            this.f64884a = c20004e;
        }

        /* JADX INFO: renamed from: a */
        public final void m26590a(InterfaceC21233l<? super C19631a, Unit> interfaceC21233l) {
            C20004E c20004e = this.f64884a;
            c20004e.m26541a();
            c20004e.f64650c.m403e(interfaceC21233l);
            c20004e.m26542b();
        }

        /* JADX INFO: renamed from: b */
        public final long m26591b(long j10) {
            return this.f64884a.f64648a.m26628e(j10);
        }

        /* JADX INFO: renamed from: c */
        public final long m26592c(long j10) {
            return this.f64884a.f64648a.m26629f(j10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20071i(InterfaceC4869i0 interfaceC4869i0, C20085m1 c20085m1, C20082l1 c20082l1, C20092p c20092p, InterfaceC21417U0 interfaceC21417U0, C0982q c0982q, AbstractC3563a abstractC3563a, C20052b1.e.a.C26239a c26239a, C0319i c0319i, InterfaceC21475p1 interfaceC21475p1, C5591g0 c5591g0, Continuation continuation) {
        super(2, continuation);
        this.f64866c = interfaceC4869i0;
        this.f64867d = c20085m1;
        this.f64868e = c20082l1;
        this.f64869f = c20092p;
        this.f64870g = interfaceC21417U0;
        this.f64871h = c0982q;
        this.f64872j = abstractC3563a;
        this.f64873k = c26239a;
        this.f64874l = c0319i;
        this.f64875x = interfaceC21475p1;
        this.f64876y = c5591g0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C20071i c20071i = new C20071i(this.f64866c, this.f64867d, this.f64868e, this.f64869f, this.f64870g, this.f64871h, this.f64872j, this.f64873k, this.f64874l, this.f64875x, this.f64876y, continuation);
        c20071i.f64865b = obj;
        return c20071i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<?> continuation) {
        return ((C20071i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64864a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f64865b;
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            C20085m1 c20085m1 = this.f64867d;
            C20092p c20092p = this.f64869f;
            C4101g.m6221c(interfaceC4052G, null, enumC4056I, new a(c20085m1, c20092p, null), 1);
            InterfaceC4869i0<Unit> interfaceC4869i0 = this.f64866c;
            if (interfaceC4869i0 != null) {
                C4101g.m6221c(interfaceC4052G, null, null, new b(interfaceC4869i0, c20092p, null), 3);
            }
            final C19998B c19998b = new C19998B(c20085m1, this.f64868e, c20092p, interfaceC4052G);
            final InterfaceC21475p1 interfaceC21475p1 = this.f64875x;
            final C5591g0 c5591g0 = this.f64876y;
            final C20085m1 c20085m2 = this.f64867d;
            final C0982q c0982q = this.f64871h;
            final AbstractC3563a abstractC3563a = this.f64872j;
            final C20092p c20092p2 = this.f64869f;
            final C20052b1.e.a.C26239a c26239a = this.f64873k;
            final C20082l1 c20082l1 = this.f64868e;
            final C0319i c0319i = this.f64874l;
            InterfaceC21408P0 interfaceC21408P0 = new InterfaceC21408P0() { // from class: l0.g
                @Override // p808p1.InterfaceC21408P0
                /* JADX INFO: renamed from: a */
                public final InputConnection mo26537a(EditorInfo editorInfo) {
                    C20085m1 c20085m3 = c20085m2;
                    C20004E c20004e = new C20004E(c20085m3);
                    C19998B c19998b2 = c19998b;
                    InterfaceC21475p1 interfaceC21475p2 = interfaceC21475p1;
                    C5591g0 c5591g1 = c5591g0;
                    C20092p c20092p3 = c20092p2;
                    C20052b1.e.a.C26239a c26239a2 = c26239a;
                    AbstractC3563a abstractC3563a2 = abstractC3563a;
                    C20071i.c cVar = new C20071i.c(c20004e, c20085m3, c20092p3, c26239a2, abstractC3563a2, c19998b2, c20082l1, c0319i, interfaceC21475p2, c5591g1);
                    C20008G.m26549a(editorInfo, c20085m3.m26627d(), c20085m3.m26627d().f63341d, c0982q, abstractC3563a2 != null ? C20074j.f64924a : null);
                    return new InputConnectionC20017K0(cVar, editorInfo);
                }
            };
            this.f64864a = 1;
            if (this.f64870g.mo28154a(interfaceC21408P0, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
