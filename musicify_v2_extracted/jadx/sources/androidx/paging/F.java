package androidx.paging;

import Nj.C1725t0;
import Qj.InterfaceC1832g;
import T4.InterfaceC2365o;
import T4.InterfaceC2375z;
import T4.z0;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.b0 f32490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E8.h f32491c = new E8.h(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E8.h f32492d = new E8.h(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1832g<W<Value>> f32493e = T4.o0.a(new G(this, null));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final H<Key, Value> f32494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d0<Key, Value> f32495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1725t0 f32496c;

        public a(H h3, d0 d0Var, C1725t0 c1725t0) {
            this.f32494a = h3;
            this.f32495b = d0Var;
            this.f32496c = c1725t0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b<Key, Value> implements InterfaceC2375z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final H<Key, Value> f32497a;

        public b(H h3) {
            this.f32497a = h3;
        }

        public final void a(o0 o0Var) {
            C2940m c2940m = this.f32497a.f32519e;
            c2940m.getClass();
            c2940m.f32813a.a(o0Var instanceof o0.a ? (o0.a) o0Var : null, new C2942o(o0Var));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E8.h f32498a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F<Key, Value> f32499b;

        public c(F f10, E8.h retryEventBus) {
            kotlin.jvm.internal.l.g(retryEventBus, "retryEventBus");
            this.f32499b = f10;
            this.f32498a = retryEventBus;
        }
    }

    public F(p308oi.l lVar, T4.b0 b0Var) {
        this.f32489a = lVar;
        this.f32490b = b0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, oi.l] */
    public static final Object a(F f10, b0 b0Var, p150gi.c cVar) {
        T4.I i10;
        f10.getClass();
        if (cVar instanceof T4.I) {
            i10 = (T4.I) cVar;
            int i11 = i10.f20862e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                i10.f20862e = i11 - Integer.MIN_VALUE;
            } else {
                i10 = new T4.I(f10, cVar);
            }
        } else {
            i10 = new T4.I(f10, cVar);
        }
        Object objInvoke = i10.f20860c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = i10.f20862e;
        if (i12 == 0) {
            p020ai.r.b(objInvoke);
            i10.f20858a = f10;
            i10.f20859b = b0Var;
            i10.f20862e = 1;
            objInvoke = f10.f32489a.invoke(i10);
            if (objInvoke == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b0Var = i10.f20859b;
            f10 = i10.f20858a;
            p020ai.r.b(objInvoke);
        }
        F f11 = f10;
        b0 b0Var2 = (b0) objInvoke;
        if (b0Var2 instanceof InterfaceC2365o) {
            ((InterfaceC2365o) b0Var2).a(f11.f32490b.f20932a);
        }
        if (b0Var2 == b0Var) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        T4.J j10 = new T4.J(0, f11, F.class, "invalidate", "invalidate()V", 0);
        b0Var2.getClass();
        b0Var2.f32690a.b(j10);
        if (b0Var != null) {
            b0Var.f32690a.c(new T4.K(0, f11, F.class, "invalidate", "invalidate()V", 0));
        }
        if (b0Var != null) {
            b0Var.c();
        }
        if (Build.ID != null && Log.isLoggable("Paging", 3)) {
            String message = "Generated new PagingSource " + b0Var2;
            kotlin.jvm.internal.l.g(message, "message");
        }
        return b0Var2;
    }
}
