package p410u0;

import I.C1269v0;
import K.O0;
import K.Q0;
import K.R0;
import Nj.G;
import Nj.H;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", f = "PullRefreshState.kt", l = {BR.includedLayoutMargins}, m = "invokeSuspend", v = 1)
public final class l extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f76373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f76374c;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", f = "PullRefreshState.kt", l = {BR.indicatorColor}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements p308oi.l<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ m f76376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f76377c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m mVar, float f10, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f76376b = mVar;
            this.f76377c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new a(this.f76376b, this.f76377c, continuation);
        }

        @Override // p308oi.l
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f76375a;
            if (i10 == 0) {
                r.b(obj);
                m mVar = this.f76376b;
                float fA = mVar.f76382e.a();
                com.apple.android.music.browse.i iVar = new com.apple.android.music.browse.i(mVar, 2);
                this.f76375a = 1;
                if (C1269v0.c(fA, this.f76377c, null, iVar, this, 12) == aVar) {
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
    public l(m mVar, float f10, Continuation<? super l> continuation) {
        super(2, continuation);
        this.f76373b = mVar;
        this.f76374c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l(this.f76373b, this.f76374c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f76372a;
        if (i10 == 0) {
            r.b(obj);
            m mVar = this.f76373b;
            Q0 q2 = mVar.f76386i;
            a aVar2 = new a(mVar, this.f76374c, null);
            this.f76372a = 1;
            O0 o10 = O0.Default;
            q2.getClass();
            if (H.e(new R0(o10, q2, aVar2, null), this) == aVar) {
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
