package F7;

import com.apple.android.music.playback.BR;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$downloadStateEvents$1", f = "CollectionLibraryStateMachine.kt", l = {BR.hasProfile}, m = "invokeSuspend")
public final class A extends p150gi.i implements p308oi.p<Pj.t<? super Pair<? extends p398t8.b, ? extends p398t8.d>>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f3953c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(x xVar, Continuation<? super A> continuation) {
        super(2, continuation);
        this.f3953c = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        A a10 = new A(this.f3953c, continuation);
        a10.f3952b = obj;
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(Pj.t<? super Pair<? extends p398t8.b, ? extends p398t8.d>> tVar, Continuation<? super Unit> continuation) {
        return ((A) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3951a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Pj.t tVar = (Pj.t) this.f3952b;
            a aVar2 = new a(tVar);
            com.apple.android.music.download.controller.a.q(aVar2);
            x xVar = this.f3953c;
            xVar.f4036k.add(aVar2);
            z zVar = new z(xVar, 0, aVar2);
            this.f3951a = 1;
            if (Pj.r.a(tVar, zVar, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pj.t<Pair<? extends p398t8.b, ? extends p398t8.d>> f3954a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Pj.t<? super Pair<? extends p398t8.b, ? extends p398t8.d>> tVar) {
            this.f3954a = tVar;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            kotlin.jvm.internal.l.g(newState, "newState");
            Objects.toString(bVar);
            newState.toString();
            this.f3954a.e(new Pair<>(bVar, newState));
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
        }
    }
}
