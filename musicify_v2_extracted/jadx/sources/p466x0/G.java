package p466x0;

import Nj.C1699g;
import Nj.H;
import Nj.I;
import O.C1755i0;
import O.n1;
import Qj.j0;
import Qj.z0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.h;
import p150gi.i;
import p173i1.C5060q;
import p173i1.E;
import p173i1.EnumC5059p;
import p173i1.InterfaceC5046c;
import p173i1.x;
import p308oi.p;
import p446w0.i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i6 f82490a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", l = {BR.isActionModeActive}, m = "invokeSuspend")
    public static final class a extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f82492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ E f82493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i6 f82494d;

        /* JADX INFO: renamed from: x0.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", l = {BR.isCollaborative, BR.isDigitalMaster, BR.isLyricRtl}, m = "invokeSuspend")
        public static final class C0875a extends h implements p<InterfaceC5046c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public j0 f82495a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public EnumC5059p f82496b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f82497c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f82498d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public /* synthetic */ Object f82499e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Nj.G f82500f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ i6 f82501g;

            /* JADX INFO: renamed from: x0.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", l = {BR.isDividerVisible}, m = "invokeSuspend")
            public static final class C0876a extends h implements p<InterfaceC5046c, Continuation<? super x>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f82502a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ Object f82503b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ EnumC5059p f82504c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0876a(EnumC5059p enumC5059p, Continuation<? super C0876a> continuation) {
                    super(2, continuation);
                    this.f82504c = enumC5059p;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0876a c0876a = new C0876a(this.f82504c, continuation);
                    c0876a.f82503b = obj;
                    return c0876a;
                }

                @Override // p308oi.p
                public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super x> continuation) {
                    return ((C0876a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f82502a;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj);
                        return obj;
                    }
                    r.b(obj);
                    InterfaceC5046c interfaceC5046c = (InterfaceC5046c) this.f82503b;
                    this.f82502a = 1;
                    Object objI = n1.i(interfaceC5046c, this.f82504c, this);
                    return objI == aVar ? aVar : objI;
                }
            }

            /* JADX INFO: renamed from: x0.G$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", l = {224, BR.isFollowButtonInactive, BR.isFollowButtonInactive}, m = "invokeSuspend")
            public static final class b extends i implements p<Nj.G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public Throwable f82505a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f82506b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ j0<Boolean> f82507c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i6 f82508d;

                /* JADX INFO: renamed from: x0.G$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @e(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", l = {}, m = "invokeSuspend")
                public static final class C0877a extends i implements p<Boolean, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ boolean f82509a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ i6 f82510b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0877a(i6 i6Var, Continuation continuation) {
                        super(2, continuation);
                        this.f82510b = i6Var;
                    }

                    @Override // p150gi.a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0877a c0877a = new C0877a(this.f82510b, continuation);
                        c0877a.f82509a = ((Boolean) obj).booleanValue();
                        return c0877a;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                        Boolean bool2 = bool;
                        bool2.booleanValue();
                        return ((C0877a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        r.b(obj);
                        if (!this.f82509a) {
                            this.f82510b.a();
                        }
                        return Unit.f62964a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(j0 j0Var, i6 i6Var, Continuation continuation) {
                    super(2, continuation);
                    this.f82507c = j0Var;
                    this.f82508d = i6Var;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f82507c, this.f82508d, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                    return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
                
                    if (com.apple.android.music.library3.Q0.k(r6, r9, r8) == r0) goto L30;
                 */
                @Override // p150gi.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
                    /*
                        r8 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r8.f82506b
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        Qj.j0<java.lang.Boolean> r6 = r8.f82507c
                        w0.i6 r7 = r8.f82508d
                        if (r1 == 0) goto L2c
                        if (r1 == r5) goto L26
                        if (r1 == r4) goto L22
                        if (r1 == r3) goto L1c
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L1c:
                        java.lang.Throwable r8 = r8.f82505a
                        p020ai.r.b(r9)
                        goto L6d
                    L22:
                        p020ai.r.b(r9)
                        goto L53
                    L26:
                        p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2a
                        goto L3f
                    L2a:
                        r9 = move-exception
                        goto L56
                    L2c:
                        p020ai.r.b(r9)
                        java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L2a
                        r6.a(r9)     // Catch: java.lang.Throwable -> L2a
                        K.O0 r9 = K.O0.PreventUserInput     // Catch: java.lang.Throwable -> L2a
                        r8.f82506b = r5     // Catch: java.lang.Throwable -> L2a
                        java.lang.Object r9 = r7.c(r9, r8)     // Catch: java.lang.Throwable -> L2a
                        if (r9 != r0) goto L3f
                        goto L6b
                    L3f:
                        boolean r9 = r7.b()
                        if (r9 == 0) goto L53
                        x0.G$a$a$b$a r9 = new x0.G$a$a$b$a
                        r9.<init>(r7, r2)
                        r8.f82506b = r4
                        java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r6, r9, r8)
                        if (r8 != r0) goto L53
                        goto L6b
                    L53:
                        kotlin.Unit r8 = kotlin.Unit.f62964a
                        return r8
                    L56:
                        boolean r1 = r7.b()
                        if (r1 == 0) goto L6e
                        x0.G$a$a$b$a r1 = new x0.G$a$a$b$a
                        r1.<init>(r7, r2)
                        r8.f82505a = r9
                        r8.f82506b = r3
                        java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r6, r1, r8)
                        if (r8 != r0) goto L6c
                    L6b:
                        return r0
                    L6c:
                        r8 = r9
                    L6d:
                        r9 = r8
                    L6e:
                        throw r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: x0.G.a.C0875a.b.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0875a(Nj.G g10, i6 i6Var, Continuation continuation) {
                super(2, continuation);
                this.f82500f = g10;
                this.f82501g = i6Var;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0875a c0875a = new C0875a(this.f82500f, this.f82501g, continuation);
                c0875a.f82499e = obj;
                return c0875a;
            }

            @Override // p308oi.p
            public final Object invoke(InterfaceC5046c interfaceC5046c, Continuation<? super Unit> continuation) {
                return ((C0875a) create(interfaceC5046c, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00be  */
            /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #3 {all -> 0x0019, blocks: (B:8:0x0014, B:42:0x00bf, B:44:0x00c3), top: B:53:0x0014 }] */
            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                j0 j0VarA;
                EnumC5059p enumC5059p;
                long j10;
                InterfaceC5046c interfaceC5046c;
                j0 j0Var;
                j0 j0Var2;
                x xVar;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f82498d;
                if (i10 == 0) {
                    r.b(obj);
                    InterfaceC5046c interfaceC5046c2 = (InterfaceC5046c) this.f82499e;
                    j0VarA = z0.a(Boolean.FALSE);
                    long jB = interfaceC5046c2.getViewConfiguration().b();
                    enumC5059p = EnumC5059p.Initial;
                    this.f82499e = interfaceC5046c2;
                    this.f82495a = j0VarA;
                    this.f82496b = enumC5059p;
                    this.f82497c = jB;
                    this.f82498d = 1;
                    Object objC = n1.c(interfaceC5046c2, enumC5059p, this, 1);
                    if (objC != aVar) {
                        j10 = jB;
                        interfaceC5046c = interfaceC5046c2;
                        obj = objC;
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j0Var2 = (j0) this.f82499e;
                        try {
                            r.b(obj);
                            xVar = (x) obj;
                            if (xVar != null) {
                                xVar.a();
                            }
                            j0Var2.a(Boolean.FALSE);
                            return Unit.f62964a;
                        } catch (Throwable th2) {
                            th = th2;
                            j0Var2.a(Boolean.FALSE);
                            throw th;
                        }
                    }
                    EnumC5059p enumC5059p2 = this.f82496b;
                    j0Var = this.f82495a;
                    interfaceC5046c = (InterfaceC5046c) this.f82499e;
                    try {
                        r.b(obj);
                        j0Var.a(Boolean.FALSE);
                    } catch (C5060q unused) {
                        enumC5059p = enumC5059p2;
                        j0VarA = j0Var;
                        C1699g.c(this.f82500f, null, I.UNDISPATCHED, new b(j0VarA, this.f82501g, null), 1);
                        this.f82499e = j0VarA;
                        this.f82495a = null;
                        this.f82496b = null;
                        this.f82498d = 3;
                        obj = n1.i(interfaceC5046c, enumC5059p, this);
                        if (obj != aVar) {
                            j0Var2 = j0VarA;
                            xVar = (x) obj;
                            if (xVar != null) {
                                xVar.a();
                            }
                            j0Var2.a(Boolean.FALSE);
                        }
                        return aVar;
                    } catch (Throwable th3) {
                        th = th3;
                        j0Var2 = j0Var;
                        j0Var2.a(Boolean.FALSE);
                        throw th;
                    }
                    return Unit.f62964a;
                }
                long j11 = this.f82497c;
                EnumC5059p enumC5059p3 = this.f82496b;
                j0 j0Var3 = this.f82495a;
                InterfaceC5046c interfaceC5046c3 = (InterfaceC5046c) this.f82499e;
                r.b(obj);
                enumC5059p = enumC5059p3;
                j0VarA = j0Var3;
                j10 = j11;
                interfaceC5046c = interfaceC5046c3;
                long j12 = j10;
                int i11 = ((x) obj).f59539i;
                if (i11 == 1 || i11 == 3) {
                    try {
                        try {
                            C0876a c0876a = new C0876a(enumC5059p, null);
                            this.f82499e = interfaceC5046c;
                            this.f82495a = j0VarA;
                            this.f82496b = enumC5059p;
                            this.f82498d = 2;
                            if (interfaceC5046c.c1(j12, c0876a, this) != aVar) {
                                j0Var = j0VarA;
                                j0Var.a(Boolean.FALSE);
                            }
                        } catch (C5060q unused2) {
                            C1699g.c(this.f82500f, null, I.UNDISPATCHED, new b(j0VarA, this.f82501g, null), 1);
                            this.f82499e = j0VarA;
                            this.f82495a = null;
                            this.f82496b = null;
                            this.f82498d = 3;
                            obj = n1.i(interfaceC5046c, enumC5059p, this);
                            if (obj != aVar) {
                                j0Var2 = j0VarA;
                                xVar = (x) obj;
                                if (xVar != null) {
                                    xVar.a();
                                }
                                j0Var2.a(Boolean.FALSE);
                                return Unit.f62964a;
                            }
                        }
                        return aVar;
                    } catch (Throwable th4) {
                        th = th4;
                        j0Var2 = j0VarA;
                        j0Var2.a(Boolean.FALSE);
                        throw th;
                    }
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(E e10, i6 i6Var, Continuation continuation) {
            super(2, continuation);
            this.f82493c = e10;
            this.f82494d = i6Var;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f82493c, this.f82494d, continuation);
            aVar.f82492b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f82491a;
            if (i10 == 0) {
                r.b(obj);
                C0875a c0875a = new C0875a((Nj.G) this.f82492b, this.f82494d, null);
                this.f82491a = 1;
                if (C1755i0.b(this.f82493c, c0875a, this) == aVar) {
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

    public G(i6 i6Var) {
        this.f82490a = i6Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(E e10, Continuation<? super Unit> continuation) {
        Object objE = H.e(new a(e10, this.f82490a, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
