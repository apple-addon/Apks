package androidx.paging;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1", m24904f = "LegacyPageFetcher.jvm.kt", m24905l = {53}, m24906m = "invokeSuspend")
public final class C9341t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f33355a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f33356b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9339r<Object, Object> f33357c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC9309b0.a<Object> f33358d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC6285D f33359e;

    /* JADX INFO: renamed from: androidx.paging.t$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.LegacyPageFetcher$scheduleLoad$1$1", m24904f = "LegacyPageFetcher.jvm.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9309b0.b<Object, Object> f33360a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9339r<Object, Object> f33361b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ EnumC6285D f33362c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC9309b0.b<Object, Object> bVar, C9339r<Object, Object> c9339r, EnumC6285D enumC6285D, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33360a = bVar;
            this.f33361b = c9339r;
            this.f33362c = enumC6285D;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33360a, this.f33361b, this.f33362c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AbstractC9309b0.b<Object, Object> bVar = this.f33360a;
            boolean z10 = bVar instanceof AbstractC9309b0.b.C26106b;
            C9339r<Object, Object> c9339r = this.f33361b;
            if (z10) {
                c9339r.m13218a(this.f33362c, (AbstractC9309b0.b.C26106b) bVar);
            } else if (bVar instanceof AbstractC9309b0.b.a) {
                ((AbstractC9309b0.b.a) bVar).getClass();
                if (!c9339r.f33351h.get()) {
                    C19981l.m26525g(null, "error");
                    throw null;
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9341t(C9339r<Object, Object> c9339r, AbstractC9309b0.a<Object> aVar, EnumC6285D enumC6285D, Continuation<? super C9341t> continuation) {
        super(2, continuation);
        this.f33357c = c9339r;
        this.f33358d = aVar;
        this.f33359e = enumC6285D;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9341t c9341t = new C9341t(this.f33357c, this.f33358d, this.f33359e, continuation);
        c9341t.f33356b = obj;
        return c9341t;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9341t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f33355a;
        C9339r<Object, Object> c9339r = this.f33357c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f33356b;
            AbstractC9309b0<Object, Object> abstractC9309b0 = c9339r.f33346c;
            this.f33356b = interfaceC4052G2;
            this.f33355a = 1;
            Object objMo1458d = abstractC9309b0.mo1458d(this.f33358d, this);
            if (objMo1458d == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
            obj = objMo1458d;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.f33356b;
            C8541r.m11034b(obj);
        }
        AbstractC9309b0.b bVar = (AbstractC9309b0.b) obj;
        if (c9339r.f33346c.f33187a.f21104e) {
            c9339r.f33351h.set(true);
            return Unit.f64582a;
        }
        C4101g.m6221c(interfaceC4052G, c9339r.f33347d, null, new a(bVar, c9339r, this.f33359e, null), 2);
        return Unit.f64582a;
    }
}
