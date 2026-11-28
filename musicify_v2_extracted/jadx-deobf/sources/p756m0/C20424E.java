package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.InterfaceC4152E0;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: m0.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2", m24904f = "TextFieldSelectionState.kt", m24905l = {1795}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20424E extends AbstractC18781i implements InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66295a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4152E0 f66296b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ long f66297c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4709k f66298d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20448q f66299e;

    /* JADX INFO: renamed from: m0.E$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1", m24904f = "TextFieldSelectionState.kt", m24905l = {1808, 1816}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f66300a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f66301b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4152E0 f66302c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C20448q f66303d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f66304e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC4709k f66305f;

        /* JADX INFO: renamed from: m0.E$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt$defaultDetectTextFieldTapGestures$2$1$1$1", m24904f = "TextFieldSelectionState.kt", m24905l = {1800, 1805}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26249a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public Object f66306a;

            /* JADX INFO: renamed from: b */
            public int f66307b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C20448q f66308c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ long f66309d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC4709k f66310e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26249a(C20448q c20448q, long j10, InterfaceC4709k interfaceC4709k, Continuation<? super C26249a> continuation) {
                super(2, continuation);
                this.f66308c = c20448q;
                this.f66309d = j10;
                this.f66310e = interfaceC4709k;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26249a(this.f66308c, this.f66309d, this.f66310e, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26249a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0055  */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                C20448q c20448q;
                InterfaceC4711m.b bVar;
                InterfaceC4711m.b bVar2;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f66307b;
                InterfaceC4709k interfaceC4709k = this.f66310e;
                C20448q c20448q2 = this.f66308c;
                if (i10 != 0) {
                    if (i10 == 1) {
                        c20448q = (C20448q) this.f66306a;
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar2 = (InterfaceC4711m.b) this.f66306a;
                        C8541r.m11034b(obj);
                    }
                    c20448q2.f66411x = bVar2;
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                InterfaceC4711m.b bVar3 = c20448q2.f66411x;
                if (bVar3 != null) {
                    InterfaceC4711m.a aVar = new InterfaceC4711m.a(bVar3);
                    this.f66306a = c20448q2;
                    this.f66307b = 1;
                    if (interfaceC4709k.mo6986b(aVar, this) != enumC18475a) {
                        c20448q = c20448q2;
                    }
                } else {
                    bVar = new InterfaceC4711m.b(this.f66309d);
                    this.f66306a = bVar;
                    this.f66307b = 2;
                    if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                        bVar2 = bVar;
                        c20448q2.f66411x = bVar2;
                        return Unit.f64582a;
                    }
                }
                return enumC18475a;
                c20448q.f66411x = null;
                bVar = new InterfaceC4711m.b(this.f66309d);
                this.f66306a = bVar;
                this.f66307b = 2;
                if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                    bVar2 = bVar;
                    c20448q2.f66411x = bVar2;
                    return Unit.f64582a;
                }
                return enumC18475a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC4152E0 interfaceC4152E0, C20448q c20448q, long j10, InterfaceC4709k interfaceC4709k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f66302c = interfaceC4152E0;
            this.f66303d = c20448q;
            this.f66304e = j10;
            this.f66305f = interfaceC4709k;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f66302c, this.f66303d, this.f66304e, this.f66305f, continuation);
            aVar.f66301b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
        
            if (r12.f66305f.mo6986b(r13, r12) == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f66300a;
            C20448q c20448q = this.f66303d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4101g.m6221c((InterfaceC4052G) this.f66301b, null, null, new C26249a(this.f66303d, this.f66304e, this.f66305f, null), 3);
                this.f66300a = 1;
                obj = this.f66302c.mo6311m0(this);
                if (obj != enumC18475a) {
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
            c20448q.f66411x = null;
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            InterfaceC4711m.b bVar = c20448q.f66411x;
            if (bVar != null) {
                InterfaceC4708j cVar = zBooleanValue ? new InterfaceC4711m.c(bVar) : new InterfaceC4711m.a(bVar);
                this.f66300a = 2;
            }
            c20448q.f66411x = null;
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20424E(InterfaceC4709k interfaceC4709k, C20448q c20448q, Continuation<? super C20424E> continuation) {
        super(3, continuation);
        this.f66298d = interfaceC4709k;
        this.f66299e = c20448q;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4152E0 interfaceC4152E0, C6543c c6543c, Continuation<? super Unit> continuation) {
        long j10 = c6543c.f22019a;
        C20424E c20424e = new C20424E(this.f66298d, this.f66299e, continuation);
        c20424e.f66296b = interfaceC4152E0;
        c20424e.f66297c = j10;
        return c20424e.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66295a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4152E0 interfaceC4152E0 = this.f66296b;
            long j10 = this.f66297c;
            InterfaceC4709k interfaceC4709k = this.f66298d;
            if (interfaceC4709k != null) {
                a aVar = new a(interfaceC4152E0, this.f66299e, j10, interfaceC4709k, null);
                this.f66295a = 1;
                if (C4054H.m6146e(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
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
