package p515z9;

import Ij.b;
import Pj.t;
import X8.C2735t;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.others.SuspendableUtilsKt$asFlow$1", f = "SuspendableUtils.kt", l = {BR.footnote}, m = "invokeSuspend")
public final class h extends i implements p<t<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f87309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p522zh.i f87310c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends Sh.a<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ t<Object> f87311b;

        public a(t<Object> tVar) {
            this.f87311b = tVar;
        }

        @Override // p522zh.k
        public final void b() {
            this.f87311b.H(null);
        }

        @Override // p522zh.k
        public final void c(Object t9) {
            l.g(t9, "t");
            try {
                b.i(this.f87311b, t9);
            } catch (InterruptedException unused) {
            }
        }

        @Override // p522zh.k
        public final void onError(Throwable e10) {
            l.g(e10, "e");
            this.f87311b.H(e10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(p522zh.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f87310c = iVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.f87310c, continuation);
        hVar.f87309b = obj;
        return hVar;
    }

    @Override // p308oi.p
    public final Object invoke(t<Object> tVar, Continuation<? super Unit> continuation) {
        return ((h) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f87308a;
        if (i10 == 0) {
            r.b(obj);
            t tVar = (t) this.f87309b;
            a aVar2 = new a(tVar);
            this.f87310c.d(aVar2);
            C2735t c2735t = new C2735t(aVar2, 7);
            this.f87308a = 1;
            if (Pj.r.a(tVar, c2735t, this) == aVar) {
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
