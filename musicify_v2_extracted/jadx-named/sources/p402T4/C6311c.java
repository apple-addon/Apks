package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import androidx.paging.C9314e;
import bi.C10049A;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p355Qj.C4837K;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", m24904f = "CachedPageEventFlow.kt", m24905l = {102}, m24906m = "invokeSuspend")
public final class C6311c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super AbstractC9281C<Object>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21201a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f21202b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9314e<Object> f21203c;

    /* JADX INFO: renamed from: T4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", m24904f = "CachedPageEventFlow.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<C10049A<? extends AbstractC9281C<Object>>, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f21204a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f21204a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C10049A<? extends AbstractC9281C<Object>> c10049a, Continuation<? super Boolean> continuation) {
            return ((a) create(c10049a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            return Boolean.valueOf(((C10049A) this.f21204a) != null);
        }
    }

    /* JADX INFO: renamed from: T4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19962D f21205a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4866h<AbstractC9281C<T>> f21206b;

        /* JADX INFO: renamed from: T4.c$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", m24904f = "CachedPageEventFlow.kt", m24905l = {105}, m24906m = "emit")
        public static final class a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public b f21207a;

            /* JADX INFO: renamed from: b */
            public C10049A f21208b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f21209c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ b<T> f21210d;

            /* JADX INFO: renamed from: e */
            public int f21211e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(b<? super T> bVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f21210d = bVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21209c = obj;
                this.f21211e |= Integer.MIN_VALUE;
                return this.f21210d.emit(null, this);
            }
        }

        public b(InterfaceC4866h interfaceC4866h, C19962D c19962d) {
            this.f21205a = c19962d;
            this.f21206b = interfaceC4866h;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(C10049A<? extends AbstractC9281C<T>> c10049a, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f21211e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f21211e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.f21209c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = aVar.f21211e;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C19981l.m26522d(c10049a);
                if (c10049a.f36769a > this.f21205a.f64585a) {
                    aVar.f21207a = this;
                    aVar.f21208b = c10049a;
                    aVar.f21211e = 1;
                    if (this.f21206b.emit((AbstractC9281C<T>) c10049a.f36770b, aVar) == enumC18475a) {
                        return enumC18475a;
                    }
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c10049a = aVar.f21208b;
            this = aVar.f21207a;
            C8541r.m11034b(obj);
            this.f21205a.f64585a = c10049a.f36769a;
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6311c(C9314e<Object> c9314e, Continuation<? super C6311c> continuation) {
        super(2, continuation);
        this.f21203c = c9314e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6311c c6311c = new C6311c(this.f21203c, continuation);
        c6311c.f21202b = obj;
        return c6311c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super AbstractC9281C<Object>> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6311c) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21201a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = (InterfaceC4866h) this.f21202b;
            C19962D c19962d = new C19962D();
            c19962d.f64585a = Integer.MIN_VALUE;
            C4837K c4837k = new C4837K(this.f21203c.f33209c, new a(2, null));
            b bVar = new b(interfaceC4866h, c19962d);
            this.f21201a = 1;
            if (c4837k.collect(bVar, this) == enumC18475a) {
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
