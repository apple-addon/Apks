package p941x0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p683i1.EnumC19073p;
import p683i1.InterfaceC19043E;
import p683i1.InterfaceC19060c;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;

/* JADX INFO: renamed from: x0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24778H implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24116i6 f84367a;

    /* JADX INFO: renamed from: x0.H$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isPronunciationRtl}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f84368a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f84369b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC19043E f84370c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C24116i6 f84371d;

        /* JADX INFO: renamed from: x0.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isSelected}, m24906m = "invokeSuspend")
        public static final class C26286a extends AbstractC18780h implements InterfaceC21237p<InterfaceC19060c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public EnumC19073p f84372a;

            /* JADX INFO: renamed from: b */
            public int f84373b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f84374c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC4052G f84375d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C24116i6 f84376e;

            /* JADX INFO: renamed from: x0.H$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.isTableTopPosture}, m24906m = "invokeSuspend")
            public static final class C26287a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f84377a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C24116i6 f84378b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26287a(C24116i6 c24116i6, Continuation continuation) {
                    super(2, continuation);
                    this.f84378b = c24116i6;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C26287a(this.f84378b, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((C26287a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f84377a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        EnumC2970O0 enumC2970O0 = EnumC2970O0.UserInput;
                        this.f84377a = 1;
                        if (this.f84378b.m30381c(enumC2970O0, this) == enumC18475a) {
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
            public C26286a(InterfaceC4052G interfaceC4052G, C24116i6 c24116i6, Continuation continuation) {
                super(2, continuation);
                this.f84375d = interfaceC4052G;
                this.f84376e = c24116i6;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C26286a c26286a = new C26286a(this.f84375d, this.f84376e, continuation);
                c26286a.f84374c = obj;
                return c26286a;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC19060c interfaceC19060c, Continuation<? super Unit> continuation) {
                return ((C26286a) create(interfaceC19060c, continuation)).invokeSuspend(Unit.f64582a);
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
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r7.f84373b
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    i1.p r1 = r7.f84372a
                    java.lang.Object r3 = r7.f84374c
                    i1.c r3 = (p683i1.InterfaceC19060c) r3
                    ai.C8541r.m11034b(r8)
                    goto L32
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1b:
                    ai.C8541r.m11034b(r8)
                    java.lang.Object r8 = r7.f84374c
                    i1.c r8 = (p683i1.InterfaceC19060c) r8
                    i1.p r1 = p683i1.EnumC19073p.Main
                    r3 = r8
                L25:
                    r7.f84374c = r3
                    r7.f84372a = r1
                    r7.f84373b = r2
                    java.lang.Object r8 = r3.mo25269H1(r1, r7)
                    if (r8 != r0) goto L32
                    return r0
                L32:
                    i1.o r8 = (p683i1.C19072o) r8
                    java.lang.Object r4 = r8.f61080a
                    r5 = 0
                    java.lang.Object r4 = r4.get(r5)
                    i1.x r4 = (p683i1.C19081x) r4
                    int r4 = r4.f61101i
                    r5 = 2
                    if (r4 != r5) goto L25
                    int r8 = r8.f61085f
                    r4 = 4
                    w0.i6 r5 = r7.f84376e
                    if (r8 != r4) goto L56
                    x0.H$a$a$a r8 = new x0.H$a$a$a
                    r4 = 0
                    r8.<init>(r5, r4)
                    r5 = 3
                    Nj.G r6 = r7.f84375d
                    p292Nj.C4101g.m6221c(r6, r4, r4, r8, r5)
                    goto L25
                L56:
                    r4 = 5
                    if (r8 != r4) goto L25
                    r5.m30379a()
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: p941x0.C24778H.a.C26286a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC19043E interfaceC19043E, C24116i6 c24116i6, Continuation continuation) {
            super(2, continuation);
            this.f84370c = interfaceC19043E;
            this.f84371d = c24116i6;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f84370c, this.f84371d, continuation);
            aVar.f84369b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f84368a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26286a c26286a = new C26286a((InterfaceC4052G) this.f84369b, this.f84371d, null);
                this.f84368a = 1;
                if (this.f84370c.mo25258F0(c26286a, this) == enumC18475a) {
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

    public C24778H(C24116i6 c24116i6) {
        this.f84367a = c24116i6;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(new a(interfaceC19043E, this.f84367a, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }
}
