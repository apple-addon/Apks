package p233l0;

import F7.C1131j;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import O.n1;
import Q.k;
import U0.c;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.N0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import m0.q.b;
import m0.q.c;
import p020ai.r;
import p033b9.C3095i;
import p150gi.e;
import p150gi.i;
import p173i1.E;
import p233l0.l1;
import p251m0.q;
import p308oi.l;
import p308oi.p;
import p311p0.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f63200a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", f = "TextFieldDecoratorModifier.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f63201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ b1 f63202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f63203c;

        /* JADX INFO: renamed from: l0.e1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", f = "TextFieldDecoratorModifier.kt", l = {BR.isProfileEditMode}, m = "invokeSuspend", v = 1)
        public static final class C0751a extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63204a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f63205b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ E f63206c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0751a(E e10, Continuation continuation, q qVar) {
                super(2, continuation);
                this.f63205b = qVar;
                this.f63206c = e10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0751a(this.f63206c, continuation, this.f63205b);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((C0751a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f63204a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f63204a = 1;
                    if (this.f63205b.i(this.f63206c, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", f = "TextFieldDecoratorModifier.kt", l = {BR.isSeeAllInvisible}, m = "invokeSuspend", v = 1)
        public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b1 f63208b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ q f63209c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ E f63210d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ C3095i f63211e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(b1 b1Var, q qVar, E e10, C3095i c3095i, Continuation continuation) {
                super(2, continuation);
                this.f63208b = b1Var;
                this.f63209c = qVar;
                this.f63210d = e10;
                this.f63211e = c3095i;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f63208b, this.f63209c, this.f63210d, this.f63211e, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f63207a;
                if (i10 == 0) {
                    r.b(obj);
                    b1 b1Var = this.f63208b;
                    k kVar = b1Var.f63160Z;
                    final C1131j c1131j = new C1131j(b1Var, 10);
                    this.f63207a = 1;
                    final q qVar = this.f63209c;
                    qVar.getClass();
                    p251m0.E e10 = new p251m0.E(kVar, qVar, null);
                    final C3095i c3095i = this.f63211e;
                    Object objD = n1.d(this.f63210d, e10, new l() { // from class: m0.D
                        @Override // p308oi.l
                        public final Object invoke(Object obj3) {
                            c cVar = (c) obj3;
                            c3095i.invoke();
                            q qVar2 = qVar;
                            if (qVar2.f64749j && qVar2.f64743d) {
                                c1131j.invoke();
                                if (qVar2.f64740a.d().f61738c.length() > 0) {
                                    qVar2.v(true);
                                }
                                qVar2.w(L.None);
                                long j10 = cVar.f21743a;
                                l1 l1Var = qVar2.f64741b;
                                qVar2.u(N0.f(l1Var, l1Var.a(j10)));
                            }
                            return Unit.f62964a;
                        }
                    }, this);
                    if (objD != obj2) {
                        objD = Unit.f62964a;
                    }
                    if (objD != obj2) {
                        objD = Unit.f62964a;
                    }
                    if (objD != obj2) {
                        objD = Unit.f62964a;
                    }
                    if (objD == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", f = "TextFieldDecoratorModifier.kt", l = {BR.isUsedInSwipingLists}, m = "invokeSuspend", v = 1)
        public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f63212a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q f63213b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ E f63214c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ C3095i f63215d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(q qVar, E e10, C3095i c3095i, Continuation continuation) {
                super(2, continuation);
                this.f63213b = qVar;
                this.f63214c = e10;
                this.f63215d = c3095i;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.f63213b, this.f63214c, this.f63215d, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f63212a;
                if (i10 == 0) {
                    r.b(obj);
                    this.f63212a = 1;
                    q qVar = this.f63213b;
                    qVar.getClass();
                    C3095i c3095i = this.f63215d;
                    Object objC = J.c(this.f63214c, qVar.new b(c3095i), qVar.new c(c3095i), this);
                    if (objC != obj2) {
                        objC = Unit.f62964a;
                    }
                    if (objC != obj2) {
                        objC = Unit.f62964a;
                    }
                    if (objC != obj2) {
                        objC = Unit.f62964a;
                    }
                    if (objC == obj2) {
                        return obj2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b1 b1Var, E e10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f63202b = b1Var;
            this.f63203c = e10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f63202b, this.f63203c, continuation);
            aVar.f63201a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            G g10 = (G) this.f63201a;
            b1 b1Var = this.f63202b;
            q qVar = b1Var.f63155U;
            C3095i c3095i = new C3095i(qVar, 5, b1Var);
            I i10 = I.UNDISPATCHED;
            E e10 = this.f63203c;
            C1699g.c(g10, null, i10, new C0751a(e10, null, qVar), 1);
            C1699g.c(g10, null, i10, new b(b1Var, qVar, e10, c3095i, null), 1);
            C1699g.c(g10, null, i10, new c(qVar, e10, c3095i, null), 1);
            return Unit.f62964a;
        }
    }

    public e1(b1 b1Var) {
        this.f63200a = b1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objE = H.e(new a(this.f63200a, e10, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
