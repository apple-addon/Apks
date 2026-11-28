package p466x0;

import K.O0;
import Nj.G;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.h;
import p150gi.i;
import p173i1.E;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;
import p308oi.p;
import p446w0.i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i6 f82522a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", l = {BR.isPronunciationRtl}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f82524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f82525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i6 f82526d;

        /* JADX INFO: renamed from: x0.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", l = {BR.isSelected}, m = "invokeSuspend")
        public static final class C0878a extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public EnumC5059p f82527a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f82528b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f82529c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ G f82530d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ i6 f82531e;

            /* JADX INFO: renamed from: x0.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", l = {BR.isTableTopPosture}, m = "invokeSuspend")
            public static final class C0879a extends i implements p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f82532a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i6 f82533b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0879a(i6 i6Var, Continuation continuation) {
                    super(2, continuation);
                    this.f82533b = i6Var;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0879a(this.f82533b, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((C0879a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f82532a;
                    if (i10 == 0) {
                        r.b(obj);
                        O0 o10 = O0.UserInput;
                        this.f82532a = 1;
                        if (this.f82533b.c(o10, this) == aVar) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0878a(G g10, i6 i6Var, Continuation continuation) {
                super(2, continuation);
                this.f82530d = g10;
                this.f82531e = i6Var;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0878a c0878a = new C0878a(this.f82530d, this.f82531e, continuation);
                c0878a.f82529c = obj;
                return c0878a;
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
                return ((C0878a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0031 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0042  */
            /* JADX WARN: Code duplicated, block: B:16:0x0049  */
            /* JADX WARN: Code duplicated, block: B:17:0x0056  */
            /* JADX WARN: Code duplicated, block: B:19:0x0059  */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002f -> B:12:0x0032). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f82528b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    i1.p r1 = r7.f82527a
                    java.lang.Object r3 = r7.f82529c
                    i1.c r3 = (p173i1.InterfaceC5046c) r3
                    p020ai.r.b(r8)
                    goto L32
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1b:
                    p020ai.r.b(r8)
                    java.lang.Object r8 = r7.f82529c
                    i1.c r8 = (p173i1.InterfaceC5046c) r8
                    i1.p r1 = p173i1.EnumC5059p.Main
                    r3 = r8
                L25:
                    r7.f82529c = r3
                    r7.f82527a = r1
                    r7.f82528b = r2
                    java.lang.Object r8 = r3.H1(r1, r7)
                    if (r8 != r0) goto L32
                    return r0
                L32:
                    i1.o r8 = (p173i1.C5058o) r8
                    java.lang.Object r4 = r8.f59518a
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    i1.x r4 = (p173i1.x) r4
                    int r4 = r4.f59539i
                    r5 = 2
                    if (r4 != r5) goto L25
                    int r8 = r8.f59523f
                    r4 = 4
                    w0.i6 r5 = r7.f82531e
                    if (r8 != r4) goto L56
                    x0.H$a$a$a r8 = new x0.H$a$a$a
                    r4 = 0
                    r8.<init>(r5, r4)
                    r5 = 3
                    Nj.G r6 = r7.f82530d
                    Nj.C1699g.c(r6, r4, r4, r8, r5)
                    goto L25
                L56:
                    r4 = 5
                    if (r8 != r4) goto L25
                    r5.a()
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: x0.H.a.C0878a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E e10, i6 i6Var, Continuation continuation) {
            super(2, continuation);
            this.f82525c = e10;
            this.f82526d = i6Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f82525c, this.f82526d, continuation);
            aVar.f82524b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f82523a;
            if (i10 == 0) {
                r.b(obj);
                C0878a c0878a = new C0878a((G) this.f82524b, this.f82526d, null);
                this.f82523a = 1;
                if (this.f82525c.F0(c0878a, this) == aVar) {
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

    public H(i6 i6Var) {
        this.f82522a = i6Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objE = Nj.H.e(new a(e10, this.f82522a, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
