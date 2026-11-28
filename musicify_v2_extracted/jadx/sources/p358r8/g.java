package p358r8;

import Nj.G;
import Nj.Y;
import P9.f;
import Qj.C1849y;
import Qj.InterfaceC1833h;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.utils.H;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p144gc.d;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2", f = "FpdiHealthProbe.kt", l = {55}, m = "invokeSuspend")
public final class g extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f74865b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$1", f = "FpdiHealthProbe.kt", l = {54}, m = "invokeSuspend")
    public static final class a extends i implements p<InterfaceC1833h<? super P9.a>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f74867b;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f74867b = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f74866a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1833h interfaceC1833h = (InterfaceC1833h) this.f74867b;
                P9.a aVar2 = new P9.a(com.apple.android.music.viewmodel.e.APP_FOREGROUND, null);
                this.f74866a = 1;
                if (interfaceC1833h.emit(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$2", f = "FpdiHealthProbe.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements p<P9.a, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f74868a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f74868a = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f74868a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(P9.a aVar, Continuation<? super Boolean> continuation) {
            return ((b) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            d.d().getClass();
            return Boolean.valueOf(d.f(this.f74868a));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$3", f = "FpdiHealthProbe.kt", l = {57}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f74870b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f74870b = context;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f74870b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f74869a;
            if (i10 == 0) {
                r.b(obj);
                p358r8.a aVar2 = p358r8.a.f74842a;
                this.f74869a = 1;
                if (p358r8.a.a(aVar2, this.f74870b, "on_app_foreground", this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f74865b = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f74865b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f74864a;
        Context context = this.f74865b;
        if (i10 == 0) {
            r.b(obj);
            f.f15333a.getClass();
            C1849y c1849y = new C1849y(f.f15342j, new a(2, null));
            b bVar = new b(context, null);
            this.f74864a = 1;
            if (Q0.w(c1849y, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        Xj.c cVar = Y.f13596a;
        H.a("FpdiHealthProbe", Xj.b.f26480b, new c(context, null));
        return Unit.f62964a;
    }
}
