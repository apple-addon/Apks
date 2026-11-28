package androidx.paging;

import ai.C8541r;
import android.os.Build;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p096E8.C1037h;
import p292Nj.C4128t0;
import p355Qj.InterfaceC4864g;
import p402T4.C6290I;
import p402T4.C6291J;
import p402T4.C6292K;
import p402T4.C6310b0;
import p402T4.C6336o0;
import p402T4.InterfaceC6335o;
import p402T4.InterfaceC6357z;
import p402T4.InterfaceC6358z0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.paging.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9284F<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final Object f32983a;

    /* JADX INFO: renamed from: b */
    public final C6310b0 f32984b;

    /* JADX INFO: renamed from: c */
    public final C1037h f32985c = new C1037h(0);

    /* JADX INFO: renamed from: d */
    public final C1037h f32986d = new C1037h(0);

    /* JADX INFO: renamed from: e */
    public final InterfaceC4864g<C9302W<Value>> f32987e = C6336o0.m8641a(new C9285G(this, null));

    /* JADX INFO: renamed from: androidx.paging.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a */
        public final C9286H<Key, Value> f32988a;

        /* JADX INFO: renamed from: b */
        public final C9313d0<Key, Value> f32989b;

        /* JADX INFO: renamed from: c */
        public final C4128t0 f32990c;

        public a(C9286H c9286h, C9313d0 c9313d0, C4128t0 c4128t0) {
            this.f32988a = c9286h;
            this.f32989b = c9313d0;
            this.f32990c = c4128t0;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b<Key, Value> implements InterfaceC6357z {

        /* JADX INFO: renamed from: a */
        public final C9286H<Key, Value> f32991a;

        public b(C9286H c9286h) {
            this.f32991a = c9286h;
        }

        /* JADX INFO: renamed from: a */
        public final void m13127a(AbstractC9335o0 abstractC9335o0) {
            C9330m c9330m = this.f32991a.f33013e;
            c9330m.getClass();
            c9330m.f33312a.m13216a(abstractC9335o0 instanceof AbstractC9335o0.a ? (AbstractC9335o0.a) abstractC9335o0 : null, new C9334o(abstractC9335o0));
        }
    }

    /* JADX INFO: renamed from: androidx.paging.F$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC6358z0 {

        /* JADX INFO: renamed from: a */
        public final C1037h f32992a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9284F<Key, Value> f32993b;

        public c(C9284F c9284f, C1037h retryEventBus) {
            C19981l.m26525g(retryEventBus, "retryEventBus");
            this.f32993b = c9284f;
            this.f32992a = retryEventBus;
        }
    }

    public C9284F(InterfaceC21233l interfaceC21233l, C6310b0 c6310b0) {
        this.f32983a = interfaceC21233l;
        this.f32984b = c6310b0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, oi.l] */
    /* JADX INFO: renamed from: a */
    public static final Object m13126a(C9284F c9284f, AbstractC9309b0 abstractC9309b0, AbstractC18775c abstractC18775c) {
        C6290I c6290i;
        c9284f.getClass();
        if (abstractC18775c instanceof C6290I) {
            c6290i = (C6290I) abstractC18775c;
            int i10 = c6290i.f21125e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6290i.f21125e = i10 - Integer.MIN_VALUE;
            } else {
                c6290i = new C6290I(c9284f, abstractC18775c);
            }
        } else {
            c6290i = new C6290I(c9284f, abstractC18775c);
        }
        Object objInvoke = c6290i.f21123c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6290i.f21125e;
        if (i11 == 0) {
            C8541r.m11034b(objInvoke);
            c6290i.f21121a = c9284f;
            c6290i.f21122b = abstractC9309b0;
            c6290i.f21125e = 1;
            objInvoke = c9284f.f32983a.invoke(c6290i);
            if (objInvoke == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC9309b0 = c6290i.f21122b;
            c9284f = c6290i.f21121a;
            C8541r.m11034b(objInvoke);
        }
        C9284F c9284f2 = c9284f;
        AbstractC9309b0 abstractC9309b1 = (AbstractC9309b0) objInvoke;
        if (abstractC9309b1 instanceof InterfaceC6335o) {
            ((InterfaceC6335o) abstractC9309b1).mo8640a(c9284f2.f32984b.f21196a);
        }
        if (abstractC9309b1 == abstractC9309b0) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        C6291J c6291j = new C6291J(0, c9284f2, C9284F.class, "invalidate", "invalidate()V", 0);
        abstractC9309b1.getClass();
        abstractC9309b1.f33187a.m8621b(c6291j);
        if (abstractC9309b0 != null) {
            abstractC9309b0.f33187a.m8622c(new C6292K(0, c9284f2, C9284F.class, "invalidate", "invalidate()V", 0));
        }
        if (abstractC9309b0 != null) {
            abstractC9309b0.m13193c();
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            String message = "Generated new PagingSource " + abstractC9309b1;
            C19981l.m26525g(message, "message");
        }
        return abstractC9309b1;
    }
}
