package p558b0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4235n1;
import p293O.InterfaceC4152E0;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p419U0.C6543c;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.E1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9595E1 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4052G f34719a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<InterfaceC4711m.b> f34720b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4709k f34721c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f34722d;

    /* JADX INFO: renamed from: b0.E1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1", m24904f = "TextFieldPressGestureFilter.kt", m24905l = {67}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34723a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC4152E0 f34724b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ long f34725c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4052G f34726d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25623t0<InterfaceC4711m.b> f34727e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC4709k f34728f;

        /* JADX INFO: renamed from: b0.E1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$1", m24904f = "TextFieldPressGestureFilter.kt", m24905l = {60, 64}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26118a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public Object f34729a;

            /* JADX INFO: renamed from: b */
            public int f34730b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC25623t0<InterfaceC4711m.b> f34731c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ long f34732d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC4709k f34733e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26118a(InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t0, long j10, InterfaceC4709k interfaceC4709k, Continuation<? super C26118a> continuation) {
                super(2, continuation);
                this.f34731c = interfaceC25623t0;
                this.f34732d = j10;
                this.f34733e = interfaceC4709k;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26118a(this.f34731c, this.f34732d, this.f34733e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26118a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0053  */
            /* JADX WARN: Code duplicated, block: B:24:0x005e  */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
            
                if (r2.mo6986b(r1, r8) == r0) goto L23;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t0;
                InterfaceC4711m.b bVar;
                InterfaceC4711m.b bVar2;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f34730b;
                InterfaceC4709k interfaceC4709k = this.f34733e;
                InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t1 = this.f34731c;
                if (i10 != 0) {
                    if (i10 == 1) {
                        interfaceC25623t0 = (InterfaceC25623t0) this.f34729a;
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (InterfaceC4711m.b) this.f34729a;
                        C8541r.m11034b(obj);
                    }
                    bVar = bVar2;
                    interfaceC25623t1.setValue(bVar);
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                InterfaceC4711m.b value = interfaceC25623t1.getValue();
                if (value == null) {
                    bVar = new InterfaceC4711m.b(this.f34732d);
                    if (interfaceC4709k != null) {
                        this.f34729a = bVar;
                        this.f34730b = 2;
                        if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                            bVar2 = bVar;
                            bVar = bVar2;
                        }
                    }
                    interfaceC25623t1.setValue(bVar);
                    return Unit.f64582a;
                }
                InterfaceC4711m.a aVar = new InterfaceC4711m.a(value);
                if (interfaceC4709k != null) {
                    this.f34729a = interfaceC25623t1;
                    this.f34730b = 1;
                }
                interfaceC25623t0 = interfaceC25623t1;
                return enumC18475a;
                interfaceC25623t0.setValue(null);
                bVar = new InterfaceC4711m.b(this.f34732d);
                if (interfaceC4709k != null) {
                    this.f34729a = bVar;
                    this.f34730b = 2;
                    if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                        bVar2 = bVar;
                        bVar = bVar2;
                    }
                    return enumC18475a;
                }
                interfaceC25623t1.setValue(bVar);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: b0.E1$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1$1$2", m24904f = "TextFieldPressGestureFilter.kt", m24905l = {76}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public InterfaceC25623t0 f34734a;

            /* JADX INFO: renamed from: b */
            public int f34735b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC25623t0<InterfaceC4711m.b> f34736c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f34737d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC4709k f34738e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t0, boolean z10, InterfaceC4709k interfaceC4709k, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f34736c = interfaceC25623t0;
                this.f34737d = z10;
                this.f34738e = interfaceC4709k;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f34736c, this.f34737d, this.f34738e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t0;
                InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t1;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f34735b;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC25623t0 = this.f34736c;
                    InterfaceC4711m.b value = interfaceC25623t0.getValue();
                    if (value != null) {
                        InterfaceC4708j cVar = this.f34737d ? new InterfaceC4711m.c(value) : new InterfaceC4711m.a(value);
                        InterfaceC4709k interfaceC4709k = this.f34738e;
                        if (interfaceC4709k != null) {
                            this.f34734a = interfaceC25623t0;
                            this.f34735b = 1;
                            if (interfaceC4709k.mo6986b(cVar, this) == enumC18475a) {
                                return enumC18475a;
                            }
                            interfaceC25623t1 = interfaceC25623t0;
                        }
                        interfaceC25623t0.setValue(null);
                    }
                    return Unit.f64582a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC25623t1 = this.f34734a;
                C8541r.m11034b(obj);
                interfaceC25623t0 = interfaceC25623t1;
                interfaceC25623t0.setValue(null);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4052G interfaceC4052G, InterfaceC25623t0<InterfaceC4711m.b> interfaceC25623t0, InterfaceC4709k interfaceC4709k, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f34726d = interfaceC4052G;
            this.f34727e = interfaceC25623t0;
            this.f34728f = interfaceC4709k;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4152E0 interfaceC4152E0, C6543c c6543c, Continuation<? super Unit> continuation) {
            long j10 = c6543c.f22019a;
            a aVar = new a(this.f34726d, this.f34727e, this.f34728f, continuation);
            aVar.f34724b = interfaceC4152E0;
            aVar.f34725c = j10;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34723a;
            InterfaceC4052G interfaceC4052G = this.f34726d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4152E0 interfaceC4152E0 = this.f34724b;
                C4101g.m6221c(interfaceC4052G, null, null, new C26118a(this.f34727e, this.f34725c, this.f34728f, null), 3);
                this.f34723a = 1;
                obj = interfaceC4152E0.mo6311m0(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C4101g.m6221c(interfaceC4052G, null, null, new b(this.f34727e, ((Boolean) obj).booleanValue(), this.f34728f, null), 3);
            return Unit.f64582a;
        }
    }

    public C9595E1(InterfaceC4052G interfaceC4052G, InterfaceC25623t0 interfaceC25623t0, InterfaceC4709k interfaceC4709k, InterfaceC25623t0 interfaceC25623t1) {
        this.f34719a = interfaceC4052G;
        this.f34720b = interfaceC25623t0;
        this.f34721c = interfaceC4709k;
        this.f34722d = interfaceC25623t1;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        Object objM6398d = C4235n1.m6398d(interfaceC19043E, new a(this.f34719a, this.f34720b, this.f34721c, null), new C9592D1(this.f34722d, 0), continuation);
        return objM6398d == EnumC18475a.COROUTINE_SUSPENDED ? objM6398d : Unit.f64582a;
    }
}
