package p402T4;

import ai.C8541r;
import androidx.paging.AbstractC9281C;
import androidx.paging.C9314e;
import androidx.paging.C9326k;
import bi.C10049A;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19962D;
import p292Nj.InterfaceC4052G;
import p355Qj.C4857c0;
import p355Qj.C4881o0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$job$1", m24904f = "CachedPageEventFlow.kt", m24905l = {76}, m24906m = "invokeSuspend")
public final class C6313d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21213a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4864g<AbstractC9281C<Object>> f21214b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9314e<Object> f21215c;

    /* JADX INFO: renamed from: T4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9314e<T> f21216a;

        /* JADX INFO: renamed from: T4.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.CachedPageEventFlow$job$1$1", m24904f = "CachedPageEventFlow.kt", m24905l = {77, 78}, m24906m = "emit")
        public static final class C26028a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public a f21217a;

            /* JADX INFO: renamed from: b */
            public C10049A f21218b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f21219c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ a<T> f21220d;

            /* JADX INFO: renamed from: e */
            public int f21221e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26028a(a<? super T> aVar, Continuation<? super C26028a> continuation) {
                super(continuation);
                this.f21220d = aVar;
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f21219c = obj;
                this.f21221e |= Integer.MIN_VALUE;
                return this.f21220d.emit(null, this);
            }
        }

        public a(C9314e<T> c9314e) {
            this.f21216a = c9314e;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r5.m13213b(r6, r0) == r1) goto L21;
         */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(C10049A<? extends AbstractC9281C<T>> c10049a, Continuation<? super Unit> continuation) {
            C26028a c26028a;
            if (continuation instanceof C26028a) {
                c26028a = (C26028a) continuation;
                int i10 = c26028a.f21221e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c26028a.f21221e = i10 - Integer.MIN_VALUE;
                } else {
                    c26028a = new C26028a(this, continuation);
                }
            } else {
                c26028a = new C26028a(this, continuation);
            }
            Object obj = c26028a.f21219c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c26028a.f21221e;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C4881o0 c4881o0 = this.f21216a.f33208b;
                c26028a.f21217a = this;
                c26028a.f21218b = c10049a;
                c26028a.f21221e = 1;
                if (c4881o0.emit(c10049a, c26028a) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 == 1) {
                c10049a = c26028a.f21218b;
                this = c26028a.f21217a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            C9326k<T> c9326k = this.f21216a.f33207a;
            c26028a.f21217a = null;
            c26028a.f21218b = null;
            c26028a.f21221e = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6313d(InterfaceC4864g<? extends AbstractC9281C<Object>> interfaceC4864g, C9314e<Object> c9314e, Continuation<? super C6313d> continuation) {
        super(2, continuation);
        this.f21214b = interfaceC4864g;
        this.f21215c = c9314e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6313d(this.f21214b, this.f21215c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6313d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21213a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a(this.f21215c);
            this.f21213a = 1;
            Object objCollect = this.f21214b.collect(new C4857c0(aVar, new C19962D()), this);
            if (objCollect != obj2) {
                objCollect = Unit.f64582a;
            }
            if (objCollect == obj2) {
                return obj2;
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
