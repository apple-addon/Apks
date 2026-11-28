package p740l0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.C12941N0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p116F7.C1327j;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p293O.C4235n1;
import p335Q.InterfaceC4709k;
import p419U0.C6543c;
import p567b9.C9888i;
import p683i1.InterfaceC19043E;
import p740l0.C20082l1;
import p756m0.C20424E;
import p756m0.C20448q;
import p756m0.C20448q.b;
import p756m0.C20448q.c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21306J;

/* JADX INFO: renamed from: l0.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20061e1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20052b1 f64821a;

    /* JADX INFO: renamed from: l0.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f64822a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C20052b1 f64823b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f64824c;

        /* JADX INFO: renamed from: l0.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {C13449BR.isProfileEditMode}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26240a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f64825a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C20448q f64826b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC19043E f64827c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26240a(InterfaceC19043E interfaceC19043E, Continuation continuation, C20448q c20448q) {
                super(2, continuation);
                this.f64826b = c20448q;
                this.f64827c = interfaceC19043E;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26240a(this.f64827c, continuation, this.f64826b);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26240a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f64825a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f64825a = 1;
                    if (this.f64826b.m26967i(this.f64827c, this) == enumC18475a) {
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

        /* JADX INFO: renamed from: l0.e1$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {C13449BR.isSeeAllInvisible}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f64828a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C20052b1 f64829b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C20448q f64830c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC19043E f64831d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C9888i f64832e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C20052b1 c20052b1, C20448q c20448q, InterfaceC19043E interfaceC19043E, C9888i c9888i, Continuation continuation) {
                super(2, continuation);
                this.f64829b = c20052b1;
                this.f64830c = c20448q;
                this.f64831d = interfaceC19043E;
                this.f64832e = c9888i;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f64829b, this.f64830c, this.f64831d, this.f64832e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f64828a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20052b1 c20052b1 = this.f64829b;
                    InterfaceC4709k interfaceC4709k = c20052b1.f64781Z;
                    final C1327j c1327j = new C1327j(c20052b1, 10);
                    this.f64828a = 1;
                    final C20448q c20448q = this.f64830c;
                    c20448q.getClass();
                    C20424E c20424e = new C20424E(interfaceC4709k, c20448q, null);
                    final C9888i c9888i = this.f64832e;
                    Object objM6398d = C4235n1.m6398d(this.f64831d, c20424e, new InterfaceC21233l() { // from class: m0.D
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj3) {
                            C6543c c6543c = (C6543c) obj3;
                            c9888i.invoke();
                            C20448q c20448q2 = c20448q;
                            if (c20448q2.f66397j && c20448q2.f66391d) {
                                c1327j.invoke();
                                if (c20448q2.f66388a.m26627d().f63340c.length() > 0) {
                                    c20448q2.m26980v(true);
                                }
                                c20448q2.m26981w(EnumC20431L.None);
                                long j10 = c6543c.f22019a;
                                C20082l1 c20082l1 = c20448q2.f66389b;
                                c20448q2.m26979u(C12941N0.m16658f(c20082l1, c20082l1.m26615a(j10)));
                            }
                            return Unit.f64582a;
                        }
                    }, this);
                    if (objM6398d != obj2) {
                        objM6398d = Unit.f64582a;
                    }
                    if (objM6398d != obj2) {
                        objM6398d = Unit.f64582a;
                    }
                    if (objM6398d != obj2) {
                        objM6398d = Unit.f64582a;
                    }
                    if (objM6398d == obj2) {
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

        /* JADX INFO: renamed from: l0.e1$a$c */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {C13449BR.isUsedInSwipingLists}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f64833a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C20448q f64834b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC19043E f64835c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C9888i f64836d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C20448q c20448q, InterfaceC19043E interfaceC19043E, C9888i c9888i, Continuation continuation) {
                super(2, continuation);
                this.f64834b = c20448q;
                this.f64835c = interfaceC19043E;
                this.f64836d = c9888i;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f64834b, this.f64835c, this.f64836d, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f64833a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f64833a = 1;
                    C20448q c20448q = this.f64834b;
                    c20448q.getClass();
                    C9888i c9888i = this.f64836d;
                    Object objM28066c = C21306J.m28066c(this.f64835c, c20448q.new b(c9888i), c20448q.new c(c9888i), this);
                    if (objM28066c != obj2) {
                        objM28066c = Unit.f64582a;
                    }
                    if (objM28066c != obj2) {
                        objM28066c = Unit.f64582a;
                    }
                    if (objM28066c != obj2) {
                        objM28066c = Unit.f64582a;
                    }
                    if (objM28066c == obj2) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C20052b1 c20052b1, InterfaceC19043E interfaceC19043E, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64823b = c20052b1;
            this.f64824c = interfaceC19043E;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f64823b, this.f64824c, continuation);
            aVar.f64822a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f64822a;
            C20052b1 c20052b1 = this.f64823b;
            C20448q c20448q = c20052b1.f64776U;
            C9888i c9888i = new C9888i(c20448q, 5, c20052b1);
            EnumC4056I enumC4056I = EnumC4056I.UNDISPATCHED;
            InterfaceC19043E interfaceC19043E = this.f64824c;
            C4101g.m6221c(interfaceC4052G, null, enumC4056I, new C26240a(interfaceC19043E, null, c20448q), 1);
            C4101g.m6221c(interfaceC4052G, null, enumC4056I, new b(c20052b1, c20448q, interfaceC19043E, c9888i, null), 1);
            C4101g.m6221c(interfaceC4052G, null, enumC4056I, new c(c20448q, interfaceC19043E, c9888i, null), 1);
            return Unit.f64582a;
        }
    }

    public C20061e1(C20052b1 c20052b1) {
        this.f64821a = c20052b1;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(this.f64821a, interfaceC19043E, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
