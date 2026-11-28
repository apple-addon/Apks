package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p293O.InterfaceC4152E0;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", m24904f = "Clickable.kt", m24905l = {1750, 1752, 1759, 1760, 1770}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3007f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public boolean f9770a;

    /* JADX INFO: renamed from: b */
    public int f9771b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f9772c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4152E0 f9773d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f9774e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4709k f9775f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC2998c f9776g;

    /* JADX INFO: renamed from: K.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", m24904f = "Clickable.kt", m24905l = {1744, 1747}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4711m.b f9777a;

        /* JADX INFO: renamed from: b */
        public int f9778b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC2998c f9779c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f9780d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC4709k f9781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2998c abstractC2998c, long j10, InterfaceC4709k interfaceC4709k, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9779c = abstractC2998c;
            this.f9780d = j10;
            this.f9781e = interfaceC4709k;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9779c, this.f9780d, this.f9781e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4711m.b bVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f9778b;
            AbstractC2998c abstractC2998c = this.f9779c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (abstractC2998c.m4830w2()) {
                    long j10 = C2984W.f9667a;
                    this.f9778b = 1;
                    if (C4075S.m6178b(j10, this) != enumC18475a) {
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = this.f9777a;
                C8541r.m11034b(obj);
            }
            abstractC2998c.f9706d0 = bVar;
            return Unit.f64582a;
            InterfaceC4711m.b bVar2 = new InterfaceC4711m.b(this.f9780d);
            this.f9777a = bVar2;
            this.f9778b = 2;
            if (this.f9781e.mo6986b(bVar2, this) != enumC18475a) {
                bVar = bVar2;
                abstractC2998c.f9706d0 = bVar;
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3007f(InterfaceC4152E0 interfaceC4152E0, long j10, InterfaceC4709k interfaceC4709k, AbstractC2998c abstractC2998c, Continuation<? super C3007f> continuation) {
        super(2, continuation);
        this.f9773d = interfaceC4152E0;
        this.f9774e = j10;
        this.f9775f = interfaceC4709k;
        this.f9776g = abstractC2998c;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3007f c3007f = new C3007f(this.f9773d, this.f9774e, this.f9775f, this.f9776g, continuation);
        c3007f.f9772c = obj;
        return c3007f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3007f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        if (r10.mo6986b(r2, r17) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (r10.mo6986b(r3, r17) == r1) goto L40;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC4124r0 interfaceC4124r0M6221c;
        Object objMo6311m0;
        boolean z10;
        InterfaceC4711m.b bVar;
        InterfaceC4711m.c cVar;
        InterfaceC4711m.c cVar2;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9771b;
        AbstractC2998c abstractC2998c = this.f9776g;
        InterfaceC4709k interfaceC4709k = this.f9775f;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            interfaceC4124r0M6221c = C4101g.m6221c((InterfaceC4052G) this.f9772c, null, null, new a(this.f9776g, this.f9774e, this.f9775f, null), 3);
            this.f9772c = interfaceC4124r0M6221c;
            this.f9771b = 1;
            objMo6311m0 = this.f9773d.mo6311m0(this);
            if (objMo6311m0 != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC4124r0M6221c = (InterfaceC4124r0) this.f9772c;
            C8541r.m11034b(obj);
            objMo6311m0 = obj;
        } else if (i10 == 2) {
            z10 = this.f9770a;
            C8541r.m11034b(obj);
            if (z10) {
                bVar = new InterfaceC4711m.b(this.f9774e);
                cVar = new InterfaceC4711m.c(bVar);
                this.f9772c = cVar;
                this.f9771b = 3;
                if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                    cVar2 = cVar;
                    this.f9772c = null;
                    this.f9771b = 4;
                }
                return enumC18475a;
            }
        } else if (i10 == 3) {
            cVar2 = (InterfaceC4711m.c) this.f9772c;
            C8541r.m11034b(obj);
            this.f9772c = null;
            this.f9771b = 4;
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        abstractC2998c.f9706d0 = null;
        return Unit.f64582a;
        boolean zBooleanValue = ((Boolean) objMo6311m0).booleanValue();
        if (!interfaceC4124r0M6221c.isActive()) {
            InterfaceC4711m.b bVar2 = abstractC2998c.f9706d0;
            if (bVar2 != null) {
                InterfaceC4708j cVar3 = zBooleanValue ? new InterfaceC4711m.c(bVar2) : new InterfaceC4711m.a(bVar2);
                this.f9772c = null;
                this.f9771b = 5;
            }
            abstractC2998c.f9706d0 = null;
            return Unit.f64582a;
        }
        this.f9772c = null;
        this.f9770a = zBooleanValue;
        this.f9771b = 2;
        if (C4130u0.m6263g(interfaceC4124r0M6221c, this) != enumC18475a) {
            z10 = zBooleanValue;
            if (z10) {
                bVar = new InterfaceC4711m.b(this.f9774e);
                cVar = new InterfaceC4711m.c(bVar);
                this.f9772c = cVar;
                this.f9771b = 3;
                if (interfaceC4709k.mo6986b(bVar, this) != enumC18475a) {
                    cVar2 = cVar;
                    this.f9772c = null;
                    this.f9771b = 4;
                }
            }
            abstractC2998c.f9706d0 = null;
            return Unit.f64582a;
        }
        return enumC18475a;
    }
}
