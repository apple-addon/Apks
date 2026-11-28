package p984z0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", m24904f = "SnapshotFlow.kt", m24905l = {68, 69}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25642z1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC25539M0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f88138a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f88139b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC18310e f88140c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4864g<Object> f88141d;

    /* JADX INFO: renamed from: z0.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25539M0<Object> f88142a;

        public a(InterfaceC25539M0<Object> interfaceC25539M0) {
            this.f88142a = interfaceC25539M0;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            this.f88142a.setValue(t9);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: z0.z1$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", m24904f = "SnapshotFlow.kt", m24905l = {69}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f88143a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4864g<Object> f88144b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC25539M0<Object> f88145c;

        /* JADX INFO: renamed from: z0.z1$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25539M0<Object> f88146a;

            public a(InterfaceC25539M0<Object> interfaceC25539M0) {
                this.f88146a = interfaceC25539M0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(T t9, Continuation<? super Unit> continuation) {
                this.f88146a.setValue(t9);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC4864g<Object> interfaceC4864g, InterfaceC25539M0<Object> interfaceC25539M0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f88144b = interfaceC4864g;
            this.f88145c = interfaceC25539M0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f88144b, this.f88145c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f88143a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                a aVar = new a(this.f88145c);
                this.f88143a = 1;
                if (this.f88144b.collect(aVar, this) == enumC18475a) {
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
    public C25642z1(InterfaceC18310e interfaceC18310e, InterfaceC4864g<Object> interfaceC4864g, Continuation<? super C25642z1> continuation) {
        super(2, continuation);
        this.f88140c = interfaceC18310e;
        this.f88141d = interfaceC4864g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C25642z1 c25642z1 = new C25642z1(this.f88140c, this.f88141d, continuation);
        c25642z1.f88139b = obj;
        return c25642z1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC25539M0<Object> interfaceC25539M0, Continuation<? super Unit> continuation) {
        return ((C25642z1) create(interfaceC25539M0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r5.collect(r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (p292Nj.C4101g.m6224f(r4, r1, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        return r0;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f88138a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25539M0 interfaceC25539M0 = (InterfaceC25539M0) this.f88139b;
            C18311f c18311f = C18311f.f58862a;
            InterfaceC18310e interfaceC18310e = this.f88140c;
            boolean zM26521c = C19981l.m26521c(interfaceC18310e, c18311f);
            InterfaceC4864g<Object> interfaceC4864g = this.f88141d;
            if (zM26521c) {
                a aVar = new a(interfaceC25539M0);
                this.f88138a = 1;
            } else {
                b bVar = new b(interfaceC4864g, interfaceC25539M0, null);
                this.f88138a = 2;
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
