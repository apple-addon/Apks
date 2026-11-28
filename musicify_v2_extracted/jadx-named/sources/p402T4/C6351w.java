package p402T4;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", m24904f = "FlowExt.kt", m24905l = {88}, m24906m = "invokeSuspend")
public final class C6351w extends AbstractC18781i implements InterfaceC21237p<InterfaceC6338p0<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21390a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21391b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4864g<Object> f21392c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC18781i f21393d;

    /* JADX INFO: renamed from: T4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", m24904f = "FlowExt.kt", m24905l = {89}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<Object, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f21394a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f21395b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC18781i f21396c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C6331m<Object> f21397d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21238q<? super InterfaceC4866h<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, C6331m<Object> c6331m, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f21396c = (AbstractC18781i) interfaceC21238q;
            this.f21397d = c6331m;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f21396c, this.f21397d, continuation);
            aVar.f21395b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create(obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f21394a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                Object obj2 = this.f21395b;
                this.f21394a = 1;
                if (this.f21396c.invoke(this.f21397d, obj2, this) == enumC18475a) {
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
    /* JADX WARN: Multi-variable type inference failed */
    public C6351w(InterfaceC4864g<Object> interfaceC4864g, InterfaceC21238q<? super InterfaceC4866h<Object>, Object, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, Continuation<? super C6351w> continuation) {
        super(2, continuation);
        this.f21392c = interfaceC4864g;
        this.f21393d = (AbstractC18781i) interfaceC21238q;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6351w c6351w = new C6351w(this.f21392c, this.f21393d, continuation);
        c6351w.f21391b = obj;
        return c6351w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC6338p0<Object> interfaceC6338p0, Continuation<? super Unit> continuation) {
        return ((C6351w) create(interfaceC6338p0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21390a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a(this.f21393d, new C6331m((InterfaceC6338p0) this.f21391b), null);
            this.f21390a = 1;
            if (C12947Q0.m16681k(this.f21392c, aVar, this) == enumC18475a) {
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
