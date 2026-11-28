package T4;

import Qj.InterfaceC1833h;
import androidx.paging.C2932e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", l = {102}, m = "invokeSuspend")
public final class C2353c extends p150gi.i implements p308oi.p<InterfaceC1833h<? super androidx.paging.C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f20938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2932e<Object> f20939c;

    /* JADX INFO: renamed from: T4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<p042bi.A<? extends androidx.paging.C<Object>>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f20940a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f20940a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(p042bi.A<? extends androidx.paging.C<Object>> a10, Continuation<? super Boolean> continuation) {
            return ((a) create(a10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(((p042bi.A) this.f20940a) != null);
        }
    }

    /* JADX INFO: renamed from: T4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.D f20941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1833h<androidx.paging.C<T>> f20942b;

        /* JADX INFO: renamed from: T4.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", l = {105}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public b f20943a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p042bi.A f20944b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f20945c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ b<T> f20946d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f20947e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f20946d = bVar;
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f20945c = obj;
                this.f20947e |= Integer.MIN_VALUE;
                return this.f20946d.emit(null, this);
            }
        }

        public b(InterfaceC1833h interfaceC1833h, kotlin.jvm.internal.D d10) {
            this.f20941a = d10;
            this.f20942b = interfaceC1833h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(p042bi.A<? extends androidx.paging.C<T>> a10, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f20947e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f20947e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.f20945c;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = aVar.f20947e;
            if (i11 == 0) {
                p020ai.r.b(obj);
                kotlin.jvm.internal.l.d(a10);
                if (a10.f36208a > this.f20941a.f62967a) {
                    aVar.f20943a = this;
                    aVar.f20944b = a10;
                    aVar.f20947e = 1;
                    if (this.f20942b.emit((androidx.paging.C<T>) a10.f36209b, aVar) == aVar2) {
                        return aVar2;
                    }
                }
                return Unit.f62964a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a10 = aVar.f20944b;
            this = aVar.f20943a;
            p020ai.r.b(obj);
            this.f20941a.f62967a = a10.f36208a;
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2353c(C2932e<Object> c2932e, Continuation<? super C2353c> continuation) {
        super(2, continuation);
        this.f20939c = c2932e;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2353c c2353c = new C2353c(this.f20939c, continuation);
        c2353c.f20938b = obj;
        return c2353c;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super androidx.paging.C<Object>> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((C2353c) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20937a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f20938b;
            kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
            d10.f62967a = Integer.MIN_VALUE;
            Qj.K k10 = new Qj.K(this.f20939c.f32712c, new a(2, null));
            b bVar = new b(interfaceC1833h, d10);
            this.f20937a = 1;
            if (k10.collect(bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
