package androidx.lifecycle;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4045C0;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p334Pj.InterfaceC4694t;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4899x0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p840r.C22896c;

/* JADX INFO: renamed from: androidx.lifecycle.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9180n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", m24904f = "FlowLiveData.kt", m24905l = {105, 106, 108}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a<T> extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f32043a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f32044b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC9138H<T> f32045c;

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", m24904f = "FlowLiveData.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26096a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC9138H<T> f32046a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C9179m f32047b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26096a(AbstractC9138H abstractC9138H, C9179m c9179m, Continuation continuation) {
                super(2, continuation);
                this.f32046a = abstractC9138H;
                this.f32047b = c9179m;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26096a(this.f32046a, this.f32047b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((C26096a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f32046a.observeForever(this.f32047b);
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.n$a$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", m24904f = "FlowLiveData.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC9138H<T> f32048a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC9141K<T> f32049b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC9138H<T> abstractC9138H, InterfaceC9141K<T> interfaceC9141K, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f32048a = abstractC9138H;
                this.f32049b = interfaceC9141K;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f32048a, this.f32049b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f32048a.removeObserver((InterfaceC9141K<? super T>) this.f32049b);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9138H<T> abstractC9138H, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32045c = abstractC9138H;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f32045c, continuation);
            aVar.f32044b = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((InterfaceC4694t) obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.K] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC9141K interfaceC9141K;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            ?? r10 = this.f32043a;
            AbstractC9138H<T> abstractC9138H = this.f32045c;
            try {
                if (r10 == 0) {
                    C8541r.m11034b(obj);
                    C9179m c9179m = new C9179m((InterfaceC4694t) this.f32044b, 0);
                    C7858c c7858c = C4087Y.f13770a;
                    AbstractC4538e abstractC4538eMo6852z0 = C6890q.f23247a.mo6852z0();
                    C26096a c26096a = new C26096a(abstractC9138H, c9179m, null);
                    this.f32044b = c9179m;
                    this.f32043a = 1;
                    interfaceC9141K = c9179m;
                    if (C4101g.m6224f(abstractC4538eMo6852z0, c26096a, this) == enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    InterfaceC9141K interfaceC9141K2 = (InterfaceC9141K) this.f32044b;
                    C8541r.m11034b(obj);
                    interfaceC9141K = interfaceC9141K2;
                } else {
                    if (r10 != 2) {
                        if (r10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.f32044b;
                        C8541r.m11034b(obj);
                        throw th2;
                    }
                    InterfaceC9141K interfaceC9141K3 = (InterfaceC9141K) this.f32044b;
                    C8541r.m11034b(obj);
                    r10 = interfaceC9141K3;
                }
                throw new C8531h();
                this.f32044b = interfaceC9141K;
                this.f32043a = 2;
                r10 = interfaceC9141K;
                if (C4075S.m6177a(this) == enumC18475a) {
                    return enumC18475a;
                }
                throw new C8531h();
            } catch (Throwable th3) {
                C7858c c7858c2 = C4087Y.f13770a;
                InterfaceC18310e interfaceC18310ePlus = C6890q.f23247a.mo6852z0().plus(C4045C0.f13734a);
                b bVar = new b(abstractC9138H, r10, null);
                this.f32044b = th3;
                this.f32043a = 3;
                if (C4101g.m6224f(interfaceC18310ePlus, bVar, this) != enumC18475a) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC4864g<T> m12818a(AbstractC9138H<T> abstractC9138H) {
        C19981l.m26525g(abstractC9138H, "<this>");
        return C12947Q0.m16677g(C12947Q0.m16678h(new a(abstractC9138H, null)), -1);
    }

    /* JADX INFO: renamed from: b */
    public static CoroutineLiveData m12819b(InterfaceC4864g interfaceC4864g, InterfaceC18310e context, int i10) {
        if ((i10 & 1) != 0) {
            context = C18311f.f58862a;
        }
        C19981l.m26525g(interfaceC4864g, "<this>");
        C19981l.m26525g(context, "context");
        CoroutineLiveData coroutineLiveData = new CoroutineLiveData(context, 5000L, new C9181o(interfaceC4864g, null));
        if (interfaceC4864g instanceof InterfaceC4899x0) {
            if (C22896c.m29223h1().f76370b.m29225h1()) {
                coroutineLiveData.setValue(((InterfaceC4899x0) interfaceC4864g).getValue());
                return coroutineLiveData;
            }
            coroutineLiveData.postValue(((InterfaceC4899x0) interfaceC4864g).getValue());
        }
        return coroutineLiveData;
    }
}
