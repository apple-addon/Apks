package com.apple.android.music.utils;

import Nj.C1699g;
import Qj.C1825c;
import Uj.C2505d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pj.c f51194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1825c f51195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2505d f51196c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.DialogEventDispatcher$sendUiEvent$1", f = "DialogEventDispatcher.kt", l = {62}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V f51198b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V v9, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f51198b = v9;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f51198b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f51197a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Pj.c cVar = W.f51194a;
                this.f51197a = 1;
                if (cVar.I(this.f51198b, this) == aVar) {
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

    static {
        Pj.c cVarA = Pj.k.a(5, 4, Pj.a.DROP_OLDEST);
        f51194a = cVarA;
        f51195b = com.apple.android.music.library3.Q0.D(cVarA);
        Nj.L0 l0C = Gj.p.c();
        Xj.c cVar = Nj.Y.f13596a;
        f51196c = Nj.H.a(ei.e.a.C0675a.c(l0C, Uj.q.f22955a.z0()));
    }

    public static void a(V dialogEvent) {
        kotlin.jvm.internal.l.g(dialogEvent, "dialogEvent");
        if ((dialogEvent instanceof O) || (dialogEvent instanceof M) || (dialogEvent instanceof Q) || (dialogEvent instanceof T)) {
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.MODAL_DISMISSED, null));
        }
        C1699g.c(f51196c, null, null, new a(dialogEvent, null), 3);
    }
}
