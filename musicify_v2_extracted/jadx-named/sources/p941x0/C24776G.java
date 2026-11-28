package p941x0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p293O.C4219i0;
import p293O.C4235n1;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p683i1.C19074q;
import p683i1.C19081x;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;

/* JADX INFO: renamed from: x0.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24776G implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24116i6 f84335a;

    /* JADX INFO: renamed from: x0.G$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isActionModeActive}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f84336a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f84337b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f84338c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C24116i6 f84339d;

        /* JADX INFO: renamed from: x0.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDigitalMaster, C13449BR.isLyricRtl}, m24906m = "invokeSuspend")
        public static final class C26283a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public InterfaceC4871j0 f84340a;

            /* JADX INFO: renamed from: b */
            public EnumC19073p f84341b;

            /* JADX INFO: renamed from: c */
            public long f84342c;

            /* JADX INFO: renamed from: d */
            public int f84343d;

            /* JADX INFO: renamed from: e */
            public /* synthetic */ Object f84344e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ InterfaceC4052G f84345f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ C24116i6 f84346g;

            /* JADX INFO: renamed from: x0.G$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isDividerVisible}, m24906m = "invokeSuspend")
            public static final class C26284a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super C19081x>, Object> {

                /* JADX INFO: renamed from: a */
                public int f84347a;

                /* JADX INFO: renamed from: b */
                public /* synthetic */ Object f84348b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ EnumC19073p f84349c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26284a(EnumC19073p enumC19073p, Continuation<? super C26284a> continuation) {
                    super(2, continuation);
                    this.f84349c = enumC19073p;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26284a c26284a = new C26284a(this.f84349c, continuation);
                    c26284a.f84348b = obj;
                    return c26284a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super C19081x> continuation) {
                    return ((C26284a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f84347a;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                        return obj;
                    }
                    C8541r.m11034b(obj);
                    InterfaceC19060c interfaceC19060c = (InterfaceC19060c) this.f84348b;
                    this.f84347a = 1;
                    Object objM6403i = C4235n1.m6403i(interfaceC19060c, this.f84349c, this);
                    return objM6403i == enumC18475a ? enumC18475a : objM6403i;
                }
            }

            /* JADX INFO: renamed from: x0.G$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", m24904f = "BasicTooltip.kt", m24905l = {224, C13449BR.isFollowButtonInactive, C13449BR.isFollowButtonInactive}, m24906m = "invokeSuspend")
            public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public Throwable f84350a;

                /* JADX INFO: renamed from: b */
                public int f84351b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4871j0<Boolean> f84352c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C24116i6 f84353d;

                /* JADX INFO: renamed from: x0.G$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", m24904f = "BasicTooltip.kt", m24905l = {}, m24906m = "invokeSuspend")
                public static final class C26285a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ boolean f84354a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C24116i6 f84355b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C26285a(C24116i6 c24116i6, Continuation continuation) {
                        super(2, continuation);
                        this.f84355b = c24116i6;
                    }

                    @Override // gi.AbstractC18773a
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C26285a c26285a = new C26285a(this.f84355b, continuation);
                        c26285a.f84354a = ((Boolean) obj).booleanValue();
                        return c26285a;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                        Boolean bool2 = bool;
                        bool2.booleanValue();
                        return ((C26285a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        C8541r.m11034b(obj);
                        if (!this.f84354a) {
                            this.f84355b.m30379a();
                        }
                        return Unit.f64582a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC4871j0 interfaceC4871j0, C24116i6 c24116i6, Continuation continuation) {
                    super(2, continuation);
                    this.f84352c = interfaceC4871j0;
                    this.f84353d = c24116i6;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f84352c, this.f84353d, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
                
                    if (com.apple.android.music.library3.C12947Q0.m16681k(r6, r9, r8) == r0) goto L30;
                 */
                @Override // gi.AbstractC18773a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Throwable th2;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f84351b;
                    InterfaceC4871j0<Boolean> interfaceC4871j0 = this.f84352c;
                    C24116i6 c24116i6 = this.f84353d;
                    try {
                        if (i10 == 0) {
                            C8541r.m11034b(obj);
                            interfaceC4871j0.mo7104a(Boolean.TRUE);
                            EnumC2970O0 enumC2970O0 = EnumC2970O0.PreventUserInput;
                            this.f84351b = 1;
                            if (c24116i6.m30381c(enumC2970O0, this) != enumC18475a) {
                            }
                            return enumC18475a;
                        }
                        if (i10 == 1) {
                            C8541r.m11034b(obj);
                        } else {
                            if (i10 != 2) {
                                if (i10 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                th2 = this.f84350a;
                                C8541r.m11034b(obj);
                                throw th2;
                            }
                            C8541r.m11034b(obj);
                        }
                        return Unit.f64582a;
                        if (c24116i6.m30380b()) {
                            C26285a c26285a = new C26285a(c24116i6, null);
                            this.f84351b = 2;
                        }
                        return Unit.f64582a;
                    } catch (Throwable th3) {
                        if (!c24116i6.m30380b()) {
                            throw th3;
                        }
                        C26285a c26285a2 = new C26285a(c24116i6, null);
                        this.f84350a = th3;
                        this.f84351b = 3;
                        if (C12947Q0.m16681k(interfaceC4871j0, c26285a2, this) != enumC18475a) {
                            th2 = th3;
                        }
                        return enumC18475a;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26283a(InterfaceC4052G interfaceC4052G, C24116i6 c24116i6, Continuation continuation) {
                super(2, continuation);
                this.f84345f = interfaceC4052G;
                this.f84346g = c24116i6;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26283a c26283a = new C26283a(this.f84345f, this.f84346g, continuation);
                c26283a.f84344e = obj;
                return c26283a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
                return ((C26283a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00be  */
            /* JADX WARN: Code duplicated, block: B:44:0x00c3 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #3 {all -> 0x0019, blocks: (B:8:0x0014, B:42:0x00bf, B:44:0x00c3), top: B:53:0x0014 }] */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC4871j0 interfaceC4871j0M7132a;
                EnumC19073p enumC19073p;
                long j10;
                InterfaceC19060c interfaceC19060c;
                InterfaceC4871j0 interfaceC4871j0;
                InterfaceC4871j0 interfaceC4871j1;
                C19081x c19081x;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f84343d;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    InterfaceC19060c interfaceC19060c2 = (InterfaceC19060c) this.f84344e;
                    interfaceC4871j0M7132a = C4903z0.m7132a(Boolean.FALSE);
                    long jMo27611b = interfaceC19060c2.getViewConfiguration().mo27611b();
                    enumC19073p = EnumC19073p.Initial;
                    this.f84344e = interfaceC19060c2;
                    this.f84340a = interfaceC4871j0M7132a;
                    this.f84341b = enumC19073p;
                    this.f84342c = jMo27611b;
                    this.f84343d = 1;
                    Object objM6397c = C4235n1.m6397c(interfaceC19060c2, enumC19073p, this, 1);
                    if (objM6397c != enumC18475a) {
                        j10 = jMo27611b;
                        interfaceC19060c = interfaceC19060c2;
                        obj = objM6397c;
                    }
                    return enumC18475a;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC4871j1 = (InterfaceC4871j0) this.f84344e;
                        try {
                            C8541r.m11034b(obj);
                            c19081x = (C19081x) obj;
                            if (c19081x != null) {
                                c19081x.m25297a();
                            }
                            interfaceC4871j1.mo7104a(Boolean.FALSE);
                            return Unit.f64582a;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC4871j1.mo7104a(Boolean.FALSE);
                            throw th;
                        }
                    }
                    EnumC19073p enumC19073p2 = this.f84341b;
                    interfaceC4871j0 = this.f84340a;
                    interfaceC19060c = (InterfaceC19060c) this.f84344e;
                    try {
                        C8541r.m11034b(obj);
                        interfaceC4871j0.mo7104a(Boolean.FALSE);
                    } catch (C19074q unused) {
                        enumC19073p = enumC19073p2;
                        interfaceC4871j0M7132a = interfaceC4871j0;
                        C4101g.m6221c(this.f84345f, null, EnumC4056I.UNDISPATCHED, new b(interfaceC4871j0M7132a, this.f84346g, null), 1);
                        this.f84344e = interfaceC4871j0M7132a;
                        this.f84340a = null;
                        this.f84341b = null;
                        this.f84343d = 3;
                        obj = C4235n1.m6403i(interfaceC19060c, enumC19073p, this);
                        if (obj != enumC18475a) {
                            interfaceC4871j1 = interfaceC4871j0M7132a;
                            c19081x = (C19081x) obj;
                            if (c19081x != null) {
                                c19081x.m25297a();
                            }
                            interfaceC4871j1.mo7104a(Boolean.FALSE);
                        }
                        return enumC18475a;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC4871j1 = interfaceC4871j0;
                        interfaceC4871j1.mo7104a(Boolean.FALSE);
                        throw th;
                    }
                    return Unit.f64582a;
                }
                long j11 = this.f84342c;
                EnumC19073p enumC19073p3 = this.f84341b;
                InterfaceC4871j0 interfaceC4871j2 = this.f84340a;
                InterfaceC19060c interfaceC19060c3 = (InterfaceC19060c) this.f84344e;
                C8541r.m11034b(obj);
                enumC19073p = enumC19073p3;
                interfaceC4871j0M7132a = interfaceC4871j2;
                j10 = j11;
                interfaceC19060c = interfaceC19060c3;
                long j12 = j10;
                int i11 = ((C19081x) obj).f61101i;
                if (i11 == 1 || i11 == 3) {
                    try {
                        try {
                            C26284a c26284a = new C26284a(enumC19073p, null);
                            this.f84344e = interfaceC19060c;
                            this.f84340a = interfaceC4871j0M7132a;
                            this.f84341b = enumC19073p;
                            this.f84343d = 2;
                            if (interfaceC19060c.mo25273c1(j12, c26284a, this) != enumC18475a) {
                                interfaceC4871j0 = interfaceC4871j0M7132a;
                                interfaceC4871j0.mo7104a(Boolean.FALSE);
                            }
                        } catch (C19074q unused2) {
                            C4101g.m6221c(this.f84345f, null, EnumC4056I.UNDISPATCHED, new b(interfaceC4871j0M7132a, this.f84346g, null), 1);
                            this.f84344e = interfaceC4871j0M7132a;
                            this.f84340a = null;
                            this.f84341b = null;
                            this.f84343d = 3;
                            obj = C4235n1.m6403i(interfaceC19060c, enumC19073p, this);
                            if (obj != enumC18475a) {
                                interfaceC4871j1 = interfaceC4871j0M7132a;
                                c19081x = (C19081x) obj;
                                if (c19081x != null) {
                                    c19081x.m25297a();
                                }
                                interfaceC4871j1.mo7104a(Boolean.FALSE);
                                return Unit.f64582a;
                            }
                        }
                        return enumC18475a;
                    } catch (Throwable th4) {
                        th = th4;
                        interfaceC4871j1 = interfaceC4871j0M7132a;
                        interfaceC4871j1.mo7104a(Boolean.FALSE);
                        throw th;
                    }
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, C24116i6 c24116i6, Continuation continuation) {
            super(2, continuation);
            this.f84338c = interfaceC19043E;
            this.f84339d = c24116i6;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f84338c, this.f84339d, continuation);
            aVar.f84337b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f84336a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26283a c26283a = new C26283a((InterfaceC4052G) this.f84337b, this.f84339d, null);
                this.f84336a = 1;
                if (C4219i0.m6373b(this.f84338c, c26283a, this) == enumC18475a) {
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

    public C24776G(C24116i6 c24116i6) {
        this.f84335a = c24116i6;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(interfaceC19043E, this.f84335a, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
