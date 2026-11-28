package p292Nj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import p152H1.C1865a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4076S0 {

    /* JADX INFO: renamed from: Nj.S0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "kotlinx.coroutines.TimeoutKt", m24904f = "Timeout.kt", m24905l = {102}, m24906m = "withTimeoutOrNull")
    public static final class a<T> extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC21237p f13757a;

        /* JADX INFO: renamed from: b */
        public C19964F f13758b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f13759c;

        /* JADX INFO: renamed from: d */
        public int f13760d;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f13759c = obj;
            this.f13760d |= Integer.MIN_VALUE;
            return C4076S0.m6185d(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <U, T extends U> Object m6182a(RunnableC4074R0<U, ? super T> runnableC4074R0, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p) {
        C4130u0.m6268l(runnableC4074R0, new C4094c0(C4075S.m6180d(runnableC4074R0.f23252d.getContext()).mo6167h(runnableC4074R0.f13756e, runnableC4074R0, runnableC4074R0.f13773c)));
        return C1865a.m3096l(runnableC4074R0, false, runnableC4074R0, interfaceC21237p);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object m6183b(long j10, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p, Continuation<? super T> continuation) {
        if (j10 <= 0) {
            throw new C4073Q0("Timed out immediately", null);
        }
        Object objM6182a = m6182a(new RunnableC4074R0(j10, continuation), interfaceC21237p);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6182a;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m6184c(long j10, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p, Continuation<? super T> continuation) {
        return m6183b(C4075S.m6181e(j10), interfaceC21237p, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [Nj.R0, T] */
    /* JADX INFO: renamed from: d */
    public static final <T> Object m6185d(long j10, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super T>, ? extends Object> interfaceC21237p, Continuation<? super T> continuation) {
        a aVar;
        C19964F c19964f;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f13760d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13760d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f13759c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f13760d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (j10 <= 0) {
                return null;
            }
            C19964F c19964f2 = new C19964F();
            try {
                aVar.f13757a = interfaceC21237p;
                aVar.f13758b = c19964f2;
                aVar.f13760d = 1;
                ?? r10 = (T) new RunnableC4074R0(j10, aVar);
                c19964f2.f64587a = r10;
                Object objM6182a = m6182a(r10, interfaceC21237p);
                return objM6182a == enumC18475a ? enumC18475a : objM6182a;
            } catch (C4073Q0 e10) {
                e = e10;
                c19964f = c19964f2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = aVar.f13758b;
            try {
                C8541r.m11034b(obj);
                return obj;
            } catch (C4073Q0 e11) {
                e = e11;
            }
        }
        if (e.f13755a == c19964f.f64587a) {
            return null;
        }
        throw e;
    }
}
