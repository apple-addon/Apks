package p402T4;

import ai.C8541r;
import androidx.paging.C9285G;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p355Qj.C4900y;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleScan$1", m24904f = "FlowExt.kt", m24905l = {54, 55}, m24906m = "invokeSuspend")
public final class C6349v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public C19964F f21372a;

    /* JADX INFO: renamed from: b */
    public int f21373b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21374c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4900y f21375d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9285G.b f21376e;

    /* JADX INFO: renamed from: T4.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<Object> f21377a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9285G.b f21378b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4866h<Object> f21379c;

        /* JADX INFO: renamed from: T4.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleScan$1$1", m24904f = "FlowExt.kt", m24905l = {56, 57}, m24906m = "emit")
        public static final class C26035a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f21380a;

            /* JADX INFO: renamed from: b */
            public C19964F f21381b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f21382c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f21383d;

            /* JADX INFO: renamed from: e */
            public int f21384e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26035a(a<? super T> aVar, Continuation<? super C26035a> continuation) {
                super(continuation);
                this.f21383d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21382c = obj;
                this.f21384e |= Integer.MIN_VALUE;
                return this.f21383d.emit(null, this);
            }
        }

        public a(C19964F c19964f, C9285G.b bVar, InterfaceC4866h interfaceC4866h) {
            this.f21377a = c19964f;
            this.f21378b = bVar;
            this.f21379c = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
        
            if (r6.emit(r7, r0) == r1) goto L22;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p355Qj.InterfaceC4866h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            C26035a c26035a;
            a<T> aVar;
            C19964F<Object> c19964f;
            if (continuation instanceof C26035a) {
                c26035a = (C26035a) continuation;
                int i10 = c26035a.f21384e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26035a.f21384e = i10 - Integer.MIN_VALUE;
                } else {
                    c26035a = new C26035a(this, continuation);
                }
            } else {
                c26035a = new C26035a(this, continuation);
            }
            T t10 = (T) c26035a.f21382c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26035a.f21384e;
            if (i11 != 0) {
                if (i11 == 1) {
                    c19964f = c26035a.f21381b;
                    aVar = c26035a.f21380a;
                    C8541r.m11034b(t10);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(t10);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(t10);
            C19964F<Object> c19964f2 = this.f21377a;
            Object obj = c19964f2.f64587a;
            c26035a.f21380a = this;
            c26035a.f21381b = c19964f2;
            c26035a.f21384e = 1;
            Object objInvoke = this.f21378b.invoke(obj, t9, c26035a);
            if (objInvoke != enumC18475a) {
                aVar = this;
                c19964f = c19964f2;
                t10 = (T) objInvoke;
            }
            return enumC18475a;
            c19964f.f64587a = t10;
            InterfaceC4866h<Object> interfaceC4866h = aVar.f21379c;
            Object obj2 = aVar.f21377a.f64587a;
            c26035a.f21380a = null;
            c26035a.f21381b = null;
            c26035a.f21384e = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6349v(C4900y c4900y, C9285G.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f21375d = c4900y;
        this.f21376e = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6349v c6349v = new C6349v(this.f21375d, this.f21376e, continuation);
        c6349v.f21374c = obj;
        return c6349v;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<Object> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6349v) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (r6.f21375d.collect(r7, r6) == r0) goto L16;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C19964F c19964f;
        InterfaceC4866h interfaceC4866h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21373b;
        if (i10 != 0) {
            if (i10 == 1) {
                c19964f = this.f21372a;
                interfaceC4866h = (InterfaceC4866h) this.f21374c;
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        InterfaceC4866h interfaceC4866h2 = (InterfaceC4866h) this.f21374c;
        c19964f = new C19964F();
        c19964f.f64587a = null;
        this.f21374c = interfaceC4866h2;
        this.f21372a = c19964f;
        this.f21373b = 1;
        if (interfaceC4866h2.emit(null, this) != enumC18475a) {
            interfaceC4866h = interfaceC4866h2;
        }
        return enumC18475a;
        a aVar = new a(c19964f, this.f21376e, interfaceC4866h);
        this.f21374c = null;
        this.f21372a = null;
        this.f21373b = 2;
    }
}
